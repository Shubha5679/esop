package com.jsp.esop.service;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;
import com.jsp.esop.entity.GrantEntity;
import com.jsp.esop.repository.GrantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

    @Component
    public class GrantServiceImpl  implements GrantService{

        @Autowired
        private GrantRepository grantRepository;

        @Override
        public AppResponseDTO processUploadGrant(List<GrantDTO> grantDTOList) {
            AppResponseDTO appResponseDTO=null;
            try{
                List<GrantEntity> grantEntityList= grantDTOList.stream().map(GrantEntity:: new).collect(Collectors.toList());
                grantEntityList = grantRepository.saveAll(grantEntityList);
                appResponseDTO = new AppResponseDTO("200", null, "SUCCESS", grantEntityList);
            } catch (Exception e) {
                appResponseDTO=new AppResponseDTO("500", e.getMessage(), "FAILURE",null);
            }
            return appResponseDTO;
        }

        @Override
        public AppResponseDTO processGetGrants() {
            AppResponseDTO appResponseDTO=null;
            try{
                List<GrantEntity> grantEntityList=grantRepository.findAll();
                appResponseDTO= new AppResponseDTO("200", null, "SUCCESS", grantEntityList);
            } catch (Exception e) {
                appResponseDTO= new AppResponseDTO("500", e.getMessage(), "FAILURE", null);
            }
            return appResponseDTO;
        }

        @Override
        public AppResponseDTO processGetGrantById(BigInteger altKey) {
            AppResponseDTO appResponseDTO=null;
            try{
                Optional<GrantEntity> grantEntityOptional = grantRepository.findById(altKey);
                appResponseDTO=new AppResponseDTO("500" , "SUCCESS", null  ,grantEntityOptional.get());// probably optional so written get()
            } catch (Exception e) {
                appResponseDTO=new AppResponseDTO("200", "FAILURE" ,e.getMessage() ,null);
            }
            return appResponseDTO;
        }

        @Override
        public AppResponseDTO processgetGrantByPlanId(BigInteger planId) {
 AppResponseDTO appResponseDTO=null;
 try{
 List<GrantEntity> grantEntityList   = grantRepository.getGrantByPlanId(planId);
 appResponseDTO =  new AppResponseDTO("200","SUCCESS",null, grantEntityList);
 } catch (Exception e) {
 appResponseDTO = new AppResponseDTO("500", "FAILURE", e.getMessage(), null);
 }
 return appResponseDTO;
 }

        @Override
        public AppResponseDTO processgetGrantByPIdGSAS(BigInteger planId, String grantStatus, String allocationStatus) {
            AppResponseDTO appResponseDTO=null;
            try{
                List<GrantEntity> grantEntityList   = grantRepository.getGrantByPIdGSAS( planId, grantStatus, allocationStatus);
                appResponseDTO =  new AppResponseDTO("200", "SUCCESS", null, grantEntityList);
            } catch (Exception e) {
                appResponseDTO = new AppResponseDTO("500", "FAILURE", e.getMessage(),  null);
            }
            return appResponseDTO;
        }

 @Override
 public AppResponseDTO processupdateGrantStatusAndAcceptedDate( List<BigInteger> altKeyList) { // taking list
 AppResponseDTO appResponseDTO=null;
 try{
 grantRepository.updateGrantStatusAndAcceptedDate("APPROVED" , new Date(), altKeyList); //giving that list to  update
 appResponseDTO =  new AppResponseDTO("200", "SUCCESS", null,null);
 } catch (Exception e) {
 appResponseDTO = new AppResponseDTO("500", "FAILURE", e.getMessage(), null);
 }
 return appResponseDTO;
 }

        @Override
        public AppResponseDTO processupdateGrantStatusAndGrantDate(List<BigInteger> altKeyList) { // taking list
            AppResponseDTO appResponseDTO=null;
            try{
                grantRepository.updateGrantStatusAndGrantDate("APPROVED" , new Date(), altKeyList); //giving that list to  update
                appResponseDTO =  new AppResponseDTO("200", "SUCCESS", null,null);
            } catch (Exception e) {
                appResponseDTO = new AppResponseDTO("500", "FAILURE", e.getMessage(), null);
            }
            return appResponseDTO;
        }

        @Override
        public AppResponseDTO processApproveGrantStatus(List<BigInteger> altKeyList) {
            AppResponseDTO appResponseDTO=null;
            try{
                grantRepository.updateApproveGrantStatus("APPROVED"  , altKeyList);
                appResponseDTO =  new AppResponseDTO("200", "SUCCESS", null,null);
            } catch (Exception e) {
                appResponseDTO = new AppResponseDTO("500", "FAILURE", e.getMessage(), null);
            }
            return appResponseDTO;

        }

    }
