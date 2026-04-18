package com.dormitory.model;

import java.util.Date;

public class StudentModifyApplication {
    private int id;
    private int studentId;
    private String fieldName;   // 修改字段名
    private String oldValue;    // 原值
    private String newValue;    // 新值
    private int status;         // 0-待审批, 1-已通过, 2-已拒绝
    private Date applyTime;
    private Date approveTime;

    // 关联字段
    private String studentName;
    private String studentNo;

    public StudentModifyApplication() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getFieldName() { return fieldName; }
    public void setFieldName(String fieldName) { this.fieldName = fieldName; }

    public String getOldValue() { return oldValue; }
    public void setOldValue(String oldValue) { this.oldValue = oldValue; }

    public String getNewValue() { return newValue; }
    public void setNewValue(String newValue) { this.newValue = newValue; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public Date getApplyTime() { return applyTime; }
    public void setApplyTime(Date applyTime) { this.applyTime = applyTime; }

    public Date getApproveTime() { return approveTime; }
    public void setApproveTime(Date approveTime) { this.approveTime = approveTime; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }

    public String getTypeName() { return "信息修改申请"; }

    public String getFieldNameCn() {
        if ("name".equals(fieldName)) return "姓名";
        if ("phone".equals(fieldName)) return "电话";
        return fieldName;
    }

    public String getApplyContent() {
        return "将" + getFieldNameCn() + "从【" + oldValue + "】改为【" + newValue + "】";
    }

    public String getStatusName() {
        if (status == 0) return "待审批";
        if (status == 1) return "已通过";
        if (status == 2) return "已拒绝";
        return "未知";
    }
}