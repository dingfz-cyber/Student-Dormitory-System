package com.dormitory.model;

public class DormitoryStat {
    private int id;
    private String building;
    private String roomNo;
    private int capacity;
    private int currentCount;

    public DormitoryStat() {}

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

    public int getRemaining() { return capacity - currentCount; }
    public double getOccupancyRate() {
        return capacity > 0 ? (currentCount * 100.0 / capacity) : 0;
    }
}