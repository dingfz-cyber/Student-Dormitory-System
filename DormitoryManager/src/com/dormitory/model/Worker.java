package com.dormitory.model;

import java.util.Date;

public class Worker {
    private int id;
    private String workerNo;
    private String name;
    private String phone;
    private int status;  // 1-在职, 0-离职
    private Date createTime;

    public Worker() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getWorkerNo() { return workerNo; }
    public void setWorkerNo(String workerNo) { this.workerNo = workerNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}