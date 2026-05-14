package com.express.entity;

import java.time.LocalDateTime;

public class Package {
    private String id;
    private String packageNo;
    private String phone;
    private String pickCode;
    private String shelfLocation;
    private String status;
    private String courier;
    private LocalDateTime inTime;
    private LocalDateTime outTime;
    private Integer storageDays;
    private Boolean isOverdue;
    private String overdueLevel;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPackageNo() { return packageNo; }
    public void setPackageNo(String packageNo) { this.packageNo = packageNo; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getPickCode() { return pickCode; }
    public void setPickCode(String pickCode) { this.pickCode = pickCode; }
    public String getShelfLocation() { return shelfLocation; }
    public void setShelfLocation(String shelfLocation) { this.shelfLocation = shelfLocation; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCourier() { return courier; }
    public void setCourier(String courier) { this.courier = courier; }
    public LocalDateTime getInTime() { return inTime; }
    public void setInTime(LocalDateTime inTime) { this.inTime = inTime; }
    public LocalDateTime getOutTime() { return outTime; }
    public void setOutTime(LocalDateTime outTime) { this.outTime = outTime; }
    public Integer getStorageDays() { return storageDays; }
    public void setStorageDays(Integer storageDays) { this.storageDays = storageDays; }
    public Boolean getIsOverdue() { return isOverdue; }
    public void setIsOverdue(Boolean isOverdue) { this.isOverdue = isOverdue; }
    public String getOverdueLevel() { return overdueLevel; }
    public void setOverdueLevel(String overdueLevel) { this.overdueLevel = overdueLevel; }
}
