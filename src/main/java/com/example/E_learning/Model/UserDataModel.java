package com.example.E_learning.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "userdata")
public class UserDataModel {

    @Id
    private Long id;
    private String name;
    private String email;
    private String password;
    private String address;
    private Integer phoneNumber;
    private String AvaterPath;
    private String course;
    private String qualification;
    private String DOB;
    private String gender;
    private String otp;
    private LocalDateTime otpGeneratedTime;


    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public LocalDateTime getOtpGeneratedTime() {
        return otpGeneratedTime;
    }

    public void setOtpGeneratedTime(LocalDateTime otpGeneratedTime) {
        this.otpGeneratedTime = otpGeneratedTime;
    }

    public String getDOB() {
        return DOB;
    }

    public String getCourse() {
        return course;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setDOB(String DOB) {
        this.DOB = DOB;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public Integer getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Integer phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public String getAvaterPath() {
        return AvaterPath;
    }

    public void setAvaterPath(String avaterPath) {
        AvaterPath = avaterPath;
    }

}
