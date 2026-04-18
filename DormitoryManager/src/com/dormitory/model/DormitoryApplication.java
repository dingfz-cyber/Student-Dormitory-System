package com.dormitory.model;

import java.util.Date;

public class DormitoryApplication {
    private int id;
    private int studentId;
    private String type;        // change-调宿, leave-退宿
    private Integer targetDormId; // 目标宿舍ID（调宿时使用）
    private String reason;       // 申请原因
    private int status;          // 0-待审批, 1-已通过, 2-已拒绝
    private Date applyTime;
    private Date approveTime;
    private String approveRemark;

    // 关联字段（用于显示）
    private String studentName;
    private String studentNo;
    private String targetDormName; // 目标宿舍名称

    public DormitoryApplication() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Integer getTargetDormId() { return targetDormId; }
    public void setTargetDormId(Integer targetDormId) { this.targetDormId = targetDormId; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public Date getApplyTime() { return applyTime; }
    public void setApplyTime(Date applyTime) { this.applyTime = applyTime; }

    public Date getApproveTime() { return approveTime; }
    public void setApproveTime(Date approveTime) { this.approveTime = approveTime; }

    public String getApproveRemark() { return approveRemark; }
    public void setApproveRemark(String approveRemark) { this.approveRemark = approveRemark; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }

    public String getTargetDormName() { return targetDormName; }
    public void setTargetDormName(String targetDormName) { this.targetDormName = targetDormName; }

    public String getTypeName() {
        if ("change".equals(type)) return "调宿申请";
        if ("leave".equals(type)) return "退宿申请";
        return type;
    }

    public String getStatusName() {
        if (status == 0) return "待审批";
        if (status == 1) return "已通过";
        if (status == 2) return "已拒绝";
        return "未知";
    }
}