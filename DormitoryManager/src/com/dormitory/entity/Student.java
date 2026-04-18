package com.dormitory.entity;

import java.math.BigDecimal;
import java.util.Date;

public class Student {
    private int id;           // 学生ID
    private String studentNo; // 学号
    private String name;      // 姓名
    private String gender;    // 性别
    private String phone;     // 电话
    private Integer dormId;   // 宿舍ID
    private int status;       // 状态：1-在校，0-已离校
    private Date createTime;  // 创建时间

    // 无参构造方法
    public Student() {}

    // 有参构造方法
    public Student(String studentNo, String name, String gender, String phone, Integer dormId) {
        this.studentNo = studentNo;
        this.name = name;
        this.gender = gender;
        this.phone = phone;
        this.dormId = dormId;
        this.status = 1;
    }

    // Getter和Setter方法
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
}