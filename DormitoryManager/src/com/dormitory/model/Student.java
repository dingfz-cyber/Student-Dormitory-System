package com.dormitory.model;

import java.util.Date;

public class Student {
    private int id;
    private String studentNo;
    private String name;
    private String gender;
    private String phone;
    private Integer dormId;
    private int status;
    private Date createTime;
    private String dormName;  // 新增：宿舍名称（楼栋-房间号）

    public Student() {}

    public Student(String studentNo, String name, String gender, String phone, Integer dormId) {
        this.studentNo = studentNo;
        this.name = name;
        this.gender = gender;
        this.phone = phone;
        this.dormId = dormId;
        this.status = 1;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Integer getDormId() { return dormId; }
    public void setDormId(Integer dormId) { this.dormId = dormId; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public String getDormName() { return dormName; }
    public void setDormName(String dormName) { this.dormName = dormName; }
}