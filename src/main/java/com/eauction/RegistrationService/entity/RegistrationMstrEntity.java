package com.eauction.RegistrationService.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.sql.Timestamp;

@Data
@Entity
@Table(name = "registration_mstr")
public class RegistrationMstrEntity {
    @Id
    private String userId;
    @Column(name = "phone_no")
    private String phoneNo;
    private String email;
    private String status;
    private Timestamp createdDate;
    private String createdBy;
    private String password;
    private String firmName;



}
