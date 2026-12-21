
package com.mcclnonwovenindustries.backend.entity;

import java.time.LocalTime;
import jakarta.persistence.*;

@Entity
@Table(name = "lorry_loading_details")
public class LorryLoadingDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sr")
    private Integer sr;

    @Column(name = "unit")
    private Integer unit;

    @Column(name = "party_name")
    private String partyName;

    @Column(name = "vehicle_name")
    private String vehicleName;

    @Column(name = "in_time")
    private LocalTime inTime;

    @Column(name = "out_time")
    private LocalTime outTime;

    @Column(name = "material")
    private String material;

    @Column(name = "color")
    private String color;

    @Column(name = "width")
    private String width;

    @Column(name = "length")
    private String length;

    @Column(name = "qnty")
    private Integer qnty;

    @Column(name = "loading_by")
    private String loadingBy;

    @Column(name = "pending_status_reason")
    private String pendingStatusReason;

    public LorryLoadingDetails() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getSr() {
        return sr;
    }

    public void setSr(Integer sr) {
        this.sr = sr;
    }

    public Integer getUnit() {
        return unit;
    }

    public void setUnit(Integer unit) {
        this.unit = unit;
    }

    public String getPartyName() {
        return partyName;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public void setVehicleName(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public LocalTime getInTime() {
        return inTime;
    }

    public void setInTime(LocalTime inTime) {
        this.inTime = inTime;
    }

    public LocalTime getOutTime() {
        return outTime;
    }

    public void setOutTime(LocalTime outTime) {
        this.outTime = outTime;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getWidth() {
        return width;
    }

    public void setWidth(String width) {
        this.width = width;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    public Integer getQnty() {
        return qnty;
    }

    public void setQnty(Integer qnty) {
        this.qnty = qnty;
    }

    public String getLoadingBy() {
        return loadingBy;
    }

    public void setLoadingBy(String loadingBy) {
        this.loadingBy = loadingBy;
    }

    public String getPendingStatusReason() {
        return pendingStatusReason;
    }

    public void setPendingStatusReason(String pendingStatusReason) {
        this.pendingStatusReason = pendingStatusReason;
    }
}
