package com.jsp.esop.service;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;

import java.math.BigInteger;
import java.util.List;

public interface GrantService {

    public AppResponseDTO processUploadGrant(List<GrantDTO> grantDTOList);

    public AppResponseDTO processGetGrants();

    public AppResponseDTO processGetGrantById(BigInteger altKey);

    public  AppResponseDTO processgetGrantByPlanId(BigInteger planId);

    public AppResponseDTO processgetGrantByPIdGSAS(BigInteger planId, String grantStatus, String allocationStatus);

    public AppResponseDTO processupdateGrantStatusAndAcceptedDate(List<BigInteger> altKeyList );

    AppResponseDTO processupdateGrantStatusAndGrantDate(List<BigInteger> altKeyList);

    public AppResponseDTO processApproveGrantStatus(List<BigInteger> altKeyList );

}
