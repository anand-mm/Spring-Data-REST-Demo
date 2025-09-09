package com.codeforyou.spring_rest_data_demo;

import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Table(schema = "master")
@Entity
public class SupportUser {

    @Id
    @Column(name = "support_user_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    @Column(name = "mobile_number")
    private String mobileNumber;
    @JsonIgnore
    private String password;
    @Column(name = "file_type")
    @JsonIgnore
    private String filetype;
    @Column(name = "file_content")
    @JsonIgnore
    private Byte filecontent;
    @Column(name = "isactive")
    private Boolean isActive;
    private Long createdby;
    private Timestamp createddate;
}
