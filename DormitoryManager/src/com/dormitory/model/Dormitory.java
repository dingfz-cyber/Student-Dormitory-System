package com.dormitory.model;

public class Dormitory {
    private int id;
    private String building;
    private String roomNo;
    private int capacity;
    private int currentCount;
    private int status;  // 1-可用，0-已满

    public Dormitory() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getBuilding() { return building; }
    public void setBuilding(String building) { this.building = building; }

    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public int getCurrentCount() { return currentCount; }
    public void setCurrentCount(int currentCount) { this.currentCount = currentCount; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    // 获取剩余床位
    public int getRemaining() {
        return capacity - currentCount;
    }
}