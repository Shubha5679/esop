package com.jsp.esop.controller;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;
import com.jsp.esop.service.GrantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

    @RestController
    public class GrantController {

        @Autowired
        private GrantService grantService;

        @RequestMapping(value = "/uploadGrant")
        public @ResponseBody AppResponseDTO uploadGrant(@RequestBody List<GrantDTO> grantDTO) {
            return grantService.processUploadGrant( grantDTO);
        }

        @RequestMapping(value = "/getUsers")
        public @ResponseBody AppResponseDTO getGrants() {
            return grantService.processGetGrants();
        }

        @RequestMapping(value = "/getGrantById/{altKey}")
        public @ResponseBody AppResponseDTO getGrantById(@PathVariable("altKey") BigInteger altKey) {
            return grantService.processGetGrantById(altKey);
        }

 @RequestMapping(value = "/getGrantsByPlanId/{planId}")//  DTO object receive
 public AppResponseDTO getGrantsByPlanId(@PathVariable("planId") BigInteger planId) {
 return grantService.processgetGrantByPlanId(planId);
 }

 @RequestMapping(value = "/getGrantsByPIdGSAS/{planId}/{grantStatus}/{allocationSTatus}")
 public @ResponseBody AppResponseDTO getGrantsByPIdGSAS(
         @PathVariable("planId") BigInteger planId,
         @PathVariable("grantStatus") String grantStatus,
         @PathVariable("allocationStatus") String allocationStatus) {
     return grantService.processgetGrantByPIdGSAS(planId, grantStatus, allocationStatus);
 }

  @RequestMapping(value="/uploadGsGd")
 public @ResponseBody AppResponseDTO uploadGsGd(@RequestBody List<BigInteger>  altKeyList) {
      return grantService.processupdateGrantStatusAndGrantDate( altKeyList);
  }

@RequestMapping(value="/uploadGsAd")
   public @ResponseBody  AppResponseDTO uploadGsAd(@RequestBody List<BigInteger> altKeyList) {
      return  grantService.processupdateGrantStatusAndAcceptedDate(  altKeyList);
   }

    @RequestMapping(value = "/approveGs")
    public AppResponseDTO processupdateGrantStatusAndAcceptedDate(@RequestBody List<BigInteger> altKeyList){
        return grantService.processApproveGrantStatus( altKeyList);
    }
    }

