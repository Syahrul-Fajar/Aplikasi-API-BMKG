package com.bmkg.retrofit;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.bmkg.retrofit.model.Location;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView rvLokasi;
    Button btnProvinsi;
    TextView tvTitle;
    LocationAdapter adapter;

    // Data utama dari JSON
    List<Location> listKabupaten = new ArrayList<>();

    // Penanda status kita sedang di halaman apa
    // 0 = Awal (Tombol Provinsi), 1 = Pilih Kabupaten, 2 = Pilih Kecamatan
    int currentLevel = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTitle = findViewById(R.id.tvTitle);
        btnProvinsi = findViewById(R.id.btnProvinsi);
        rvLokasi = findViewById(R.id.rvLokasi);

        rvLokasi.setLayoutManager(new LinearLayoutManager(this));

        // Load data JSON sekali saja saat aplikasi dibuka
        listKabupaten = loadLocations();

        // 1. Tampilan Awal: Hanya Tombol
        showProvinceView();

        // 2. Klik Tombol Provinsi -> Masuk ke List Kabupaten
        btnProvinsi.setOnClickListener(v -> showKabupatenList());
    }

    private void showProvinceView() {
        currentLevel = 0;
        tvTitle.setText("Pilih Wilayah");
        btnProvinsi.setVisibility(View.VISIBLE); // Munculkan tombol
        rvLokasi.setVisibility(View.GONE);       // Sembunyikan list
    }

    private void showKabupatenList() {
        currentLevel = 1;
        tvTitle.setText("Pilih Kabupaten/Kota");
        btnProvinsi.setVisibility(View.GONE);    // Sembunyikan tombol
        rvLokasi.setVisibility(View.VISIBLE);    // Munculkan list

        // Pasang adapter dengan data Kabupaten
        adapter = new LocationAdapter(listKabupaten, kabupaten -> {
            // Klik Kabupaten -> Masuk ke List Kecamatan
            showKecamatanList(kabupaten);
        });
        rvLokasi.setAdapter(adapter);
    }

    private void showKecamatanList(Location kabupaten) {
        currentLevel = 2;
        tvTitle.setText("Kecamatan di " + kabupaten.getName());

        // Ambil data kecamatan dari kabupaten yang dipilih
        List<Location> listKecamatan = kabupaten.getKecamatan();

        // Pasang adapter dengan data Kecamatan
        adapter = new LocationAdapter(listKecamatan, kecamatan -> {
            // Klik Kecamatan -> Buka WeatherActivity (Ramalan Cuaca)
            Intent intent = new Intent(MainActivity.this, WeatherActivity.class);
            intent.putExtra("kode_wilayah", kecamatan.getCode());
            startActivity(intent);
        });
        rvLokasi.setAdapter(adapter);
    }

    // Fungsi tombol BACK di HP
    @Override
    public void onBackPressed() {
        if (currentLevel == 2) {
            // Kalau sedang di Kecamatan, kembali ke Kabupaten
            showKabupatenList();
        } else if (currentLevel == 1) {
            // Kalau sedang di Kabupaten, kembali ke Tombol Awal
            showProvinceView();
        } else {
            // Kalau di Awal, keluar aplikasi
            super.onBackPressed();
        }
    }

    private List<Location> loadLocations() {
        List<Location> list = new ArrayList<>();
        try {
            InputStream is = getAssets().open("lokasi.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, "UTF-8");
            Gson gson = new Gson();
            Type listType = new TypeToken<List<Location>>() {}.getType();
            list = gson.fromJson(json, listType);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}