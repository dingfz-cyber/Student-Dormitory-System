package com.dormitory.model;

import java.sql.Timestamp;

public class Message {
    private int id;
    private int userId;          // 接收者用户ID
    private String type;         // 消息类型: notice, approve, repair, payment
    private String title;        // 消息标题
    private String content;      // 消息内容
    private int status;          // 0-未读, 1-已读
    private String linkUrl;      // 跳转链接
    private Timestamp createTime;

    // 关联字段
    private String receiverName;
    private String receiverRole;

    public Message() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getLinkUrl() { return linkUrl; }
    public void setLinkUrl(String linkUrl) { this.linkUrl = linkUrl; }

    public Timestamp getCreateTime() { return createTime; }
    public void setCreateTime(Timestamp createTime) { this.createTime = createTime; }

    public String getReceiverName() { return receiverName; }
    public void setReceiverName(String receiverName) { this.receiverName = receiverName; }

    public String getReceiverRole() { return receiverRole; }
    public void setReceiverRole(String receiverRole) { this.receiverRole = receiverRole; }

    public String getStatusName() {
        return status == 0 ? "未读" : "已读";
    }

    public String getTypeName() {
        switch (type) {
            case "notice": return "系统通知";
            case "approve": return "审批通知";
            case "repair": return "报修通知";
            case "payment": return "缴费通知";
            default: return "其他";
        }
    }
}