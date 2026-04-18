package com.dormitory.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Payment {
    private int id;
    private int studentId;
    private BigDecimal amount;
    private String paymentType;  // 住宿费、水电费
    private Timestamp paymentTime;     // 缴费时间（改为 Timestamp）
    private int status;           // 0-未缴费, 1-已缴费
    private String payMethod;     // wechat, alipay
    private String remark;
    private Timestamp createTime;  // 创建时间也改为 Timestamp

    // 关联字段
    private String studentName;
    private String studentNo;

    public Payment() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getPaymentType() { return paymentType; }
    public void setPaymentType(String paymentType) { this.paymentType = paymentType; }

    public Timestamp getPaymentTime() { return paymentTime; }
    public void setPaymentTime(Timestamp paymentTime) { this.paymentTime = paymentTime; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getPayMethod() { return payMethod; }
    public void setPayMethod(String payMethod) { this.payMethod = payMethod; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public Timestamp getCreateTime() { return createTime; }
    public void setCreateTime(Timestamp createTime) { this.createTime = createTime; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentNo() { return studentNo; }
    public void setStudentNo(String studentNo) { this.studentNo = studentNo; }

    public String getStatusName() {
        return status == 1 ? "已缴费" : "未缴费";
    }
}