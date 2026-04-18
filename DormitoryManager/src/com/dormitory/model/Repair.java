package com.dormitory.model;

import java.util.Date;

public class Repair {
    private int id;
    private int studentId;
    private int dormId;
    private String repairType;   // 报修类型
    private String description;  // 问题描述
    private int status;          // 0-待派单, 1-已派单, 2-维修中, 3-已完成
    private Integer workerId;    // 派单维修人员ID
    private Date applyTime;
    private Date finishTime;

    // 关联字段
    private String studentName;
    private String studentNo;
    private String dormName;
    private String workerName;
    private String workerPhone;

    public Repair() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getDormId() { return dormId; }
    public void setDormId(int dormId) { this.dormId = dormId; }

    public String getRepairType() { return repairType; }
    public void setRepairType(String repairType) { this.repairType = repairType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public Integer getWorkerId() { return workerId; }
    public void setWorkerId(Integer workerId) { this.workerId = workerId; }

    public Date getApplyTime() { return applyTime; }
    public void setApplyTime(Date applyTime) { this.applyTime = applyTime; }

    public Date getFinishTime() { return finishTime; }
    public void setFinishTime(Date finishTime) { this.finishTime = finishTime; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }

    public String getDormName() { return dormName; }
    public void setDormName(String dormName) { this.dormName = dormName; }

    public String getWorkerName() { return workerName; }
    public void setWorkerName(String workerName) { this.workerName = workerName; }

    public String getWorkerPhone() { return workerPhone; }
    public void setWorkerPhone(String workerPhone) { this.workerPhone = workerPhone; }

    public String getStatusName() {
        switch (status) {
            case 0: return "待派单";
            case 1: return "已派单";
            case 2: return "维修中";
            case 3: return "已完成";
            default: return "未知";
        }
    }
}