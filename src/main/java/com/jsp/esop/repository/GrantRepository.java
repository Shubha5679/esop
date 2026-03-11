package com.jsp.esop.repository;

import com.jsp.esop.dto.GrantDTO;
import com.jsp.esop.entity.GrantEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;

public interface GrantRepository extends JpaRepository<GrantEntity, BigInteger> {

    @Query(value = "from GrantEntity where planId=:planId ")
    List<GrantEntity> getGrantByPlanId(BigInteger planId); // 1st m() then query

    @Query(value = "from GrantEntity  where planId=:pid  AND grantStatus=:gs AND allocationStatus=:as")
    List<GrantEntity> getGrantByPIdGSAS(
            @Param("planId") BigInteger pid,
            @Param("grantStatus") String gs,
            @Param("allocationStatus") String as);

    @Transactional
    @Modifying
    @Query(value = "update GrantEntity  set  grantStatus=:gs,  grantDate=:gd  where altKey IN: altKeyList")
    void updateGrantStatusAndGrantDate(String gs, Date gd, List<BigInteger> altKeyList);

    @Transactional
    @Modifying
    @Query(value = "update GrantEntity  set  grantStatus=:gs, acceptedDate=:ad  where altKey IN: altKeyList")
    void updateGrantStatusAndAcceptedDate
            (@Param("grantStatus") String gs,
             @Param("acceptedDate") Date ad,
             @Param("altKeyList") List<GrantDTO> altKeyList);

    @Transactional
    @Modifying
    @Query(value = "update  GrantEntity set grantStatus=:gs  where altKey IN : altKeyList")
    void approveGrantStatus(
            @Param("grantStatus") String gs,
            @Param("altKeyList") List<GrantDTO> grantdto);
}

