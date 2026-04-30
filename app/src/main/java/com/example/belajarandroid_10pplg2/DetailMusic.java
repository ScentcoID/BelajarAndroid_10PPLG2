package com.example.belajarandroid_10pplg2;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailMusic extends AppCompatActivity {

    TextView tvNamaAlbum;
    TextView tvKey;
    TextView tvDurasi;
    TextView tvJudul;
    ImageView ivAlbum;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail_music);

        tvNamaAlbum        = (findViewById(R.id.tvNamaAlbum));
        tvKey              = (findViewById(R.id.tvKey));
        tvDurasi           = (findViewById(R.id.tvDurasi));
        tvJudul            = (findViewById(R.id.tvJudul));
        ivAlbum            = (findViewById(R.id.ivAlbum));

        String About     = getIntent().getStringExtra("Nama Band");
        String NamaAlbum = getIntent().getStringExtra("Nama Album");
        String Key       = getIntent().getStringExtra("Key");
        int foto         = getIntent().getIntExtra("Gambar Album", 0);
        String Durasi    = getIntent().getStringExtra("Durasi");
        String judul     = getIntent().getStringExtra("Judul");


        tvDurasi.setText(Durasi);
        tvNamaAlbum.setText(About);
        tvKey.setText(Key);
        tvNamaAlbum.setText(NamaAlbum);
        ivAlbum.setImageResource(foto);
        tvJudul.setText(judul);






    }
}