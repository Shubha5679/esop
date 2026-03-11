package com.jsp.esop.entity;

import com.jsp.esop.dto.GrantDTO;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;

import java.math.BigInteger;
import java.util.Date;
import java.util.concurrent.ThreadLocalRandom;

@Data
    @Entity
    @Table(name="grant_master")
    public class GrantEntity {

        @Id
        @Column(name="alt_key")
        @GeneratedValue
        private BigInteger altKey= geneartePrimaryKey();

        @Column(name = "emp_id")
        private BigInteger empId;

        @Column(name = "grant_number")
        private Long grantNumber;

        @Column(name="grant_price")
        private Double grantPrice;

        @Column(name="grant_status")
        private String grantStatus = "PENDING";

        @Column(name ="grant_Date")
        private Date grantDate;

        @Column(name= "allocation_status")
        private String allocationStatus=  "PENDING";

        @Column(name = "is_accepted")
        private String isAccepted = "No";

        @Column(name = "accepted_date")
        private Date acceptedDate;

        @Column(name = "frequency")
        private Long frequency;

        @Column(name="plan_id")
        private BigInteger planId;

        @Column(name = "created_date")
        private Date createdDate = new Date();

        @Column(name="modified_date")
        private Date modifiedDate;

        public GrantEntity(GrantDTO grantDTO) {
            this.empId = grantDTO.getEmpId();
            this.grantNumber = grantDTO.getGrantNumber();
            this.grantPrice = grantDTO.getGrantPrice();
            this.frequency = grantDTO.getFrequency();
            this.planId= grantDTO.getPlanId();
        }

        public GrantEntity() {

        }

    private BigInteger geneartePrimaryKey() {
            return ThreadLocalRandom.current().nextLong(Long.MAX_VALUE);
    }
}
