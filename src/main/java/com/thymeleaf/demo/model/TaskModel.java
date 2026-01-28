package com.thymeleaf.demo.model;

// import lombok.Data;

//@Data
public class TaskModel {

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public boolean isSelesai() {
        return selesai;
    }

    public void setSelesai(boolean selesai) {
        this.selesai = selesai;
    }

    private String deskripsi;
    private boolean selesai;

    public TaskModel(String deskripsi, boolean selesai){
        this.deskripsi = deskripsi;
        this.selesai = selesai;
    }

}
