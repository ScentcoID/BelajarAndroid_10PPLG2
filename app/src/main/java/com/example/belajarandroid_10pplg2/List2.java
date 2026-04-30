package com.example.belajarandroid_10pplg2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class List2 extends AppCompatActivity {

    RecyclerView RvListSiswa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RvListSiswa = findViewById(R.id.RvListSiswa);

        // Data siswa
        ArrayList<DataModel> listData = new ArrayList<>();
        listData.add(new DataModel("Albay Haqy", "Absen 1", "Jati, Kudus", R.drawable.dummyman));
        listData.add(new DataModel("Ananda Abdillah", "Absen 2", "Ngembal", R.drawable.dummyman));
        listData.add(new DataModel("Arbitro Collina", "Absen 3", "Mayong, Jepara", R.drawable.dummyman));
        listData.add(new DataModel("Rahman Abdurahman", "Absen 4", "Damaran, Kudus", R.drawable.dummyman));
        listData.add(new DataModel("Arhaqi", "Absen 5", "Kuningan, Cirebon", R.drawable.dummyman));
        listData.add(new DataModel("Bhisma Astain", "Absen 6", "Jakarta, DKI Jakarta", R.drawable.dummyman));
        listData.add(new DataModel("Daniswara", "Absen 7", "Gebog, Kudus", R.drawable.dummywomen));
        listData.add(new DataModel("Dayisnil Diwa", "Absen 8", "Blora", R.drawable.dummyman));
        listData.add(new DataModel("Devo Gampang", "Absen 9", "Kaliputu, Kudus", R.drawable.dummyman));
        listData.add(new DataModel("Dzaki", "Absen 10", "Ploso, Kudus", R.drawable.dummyman));


        AdapterList adapter = new AdapterList(listData, data -> {
            android.widget.Toast.makeText(List2.this, "Hallo " + data.getNama(), android.widget.Toast.LENGTH_SHORT).show();
            Intent in = new Intent(List2.this, DetailListSiswa.class);
            in.putExtra("nama", data.getNama());
            in.putExtra("alamat", data.getAlamat());
            startActivity(in);
        });
        RvListSiswa.setLayoutManager(new LinearLayoutManager(this));
        RvListSiswa.setAdapter(adapter);
    }
}