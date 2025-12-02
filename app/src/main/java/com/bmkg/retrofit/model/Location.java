package com.bmkg.retrofit.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class Location implements Serializable {

    // Memaksa aplikasi membaca field "nama" dari JSON
    @SerializedName(value = "nama", alternate = {"name", "Name"})
    private String name;

    // Memaksa aplikasi membaca field "kode" dari JSON
    @SerializedName(value = "kode", alternate = {"code", "Code"})
    private String code;

    // Membaca list kecamatan
    @SerializedName(value = "kecamatan", alternate = {"sub_district"})
    private List<Location> kecamatan;

    // Getter tetap menggunakan nama bahasa Inggris agar Adapter tidak Error
    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public List<Location> getKecamatan() {
        return kecamatan;
    }
}