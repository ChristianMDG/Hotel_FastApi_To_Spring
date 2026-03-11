package com.example.hotel.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Booking {
    private Long id;
    private String  name;
    private String  email;
    private int roomNumber;
    private String label;
    private LocalDateTime startTime;

    public Booking(Long id, String name, String email, int roomNumber, String label, LocalDateTime startTime) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.roomNumber = roomNumber;
        this.label = label;
        this.startTime = startTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Booking that = (Booking) o;
        return id == that.id && roomNumber == that.roomNumber && Objects.equals(name, that.name) && Objects.equals(email, that.email) && Objects.equals(label, that.label) && Objects.equals(startTime, that.startTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email, roomNumber, label, startTime);
    }

    @Override
    public String toString() {
        return "reservation{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", roomNumber=" + roomNumber +
                ", label='" + label + '\'' +
                ", startTime=" + startTime +
                '}';
    }
}
