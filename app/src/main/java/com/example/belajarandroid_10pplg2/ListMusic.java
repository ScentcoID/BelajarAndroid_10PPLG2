package com.example.belajarandroid_10pplg2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListMusic extends AppCompatActivity {

    RecyclerView RvListMusic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_music);


        RvListMusic = findViewById(R.id.RvListMusic);

        //Data List Musik
        ArrayList<DataModelMusic> ListMusik = new ArrayList<>();
        ListMusik.add(new DataModelMusic("Kamu-Kamulah Surgaku", "Master Master Ahmad Dhani", "The Rock",
                "4.51 Menit", "F#", R.drawable.mastermister));

        ListMusik.add(new DataModelMusic("Resah", "Dunia Batas", "Payung Teduh",
                "4 Menit", "E Mayor", R.drawable.duniabatas));

        ListMusik.add(new DataModelMusic("o,Tuan", "Membangun dan Menghancurkan", ".Feast",
                "5.05 Menit","D minor", R.drawable.feast));

        ListMusik.add(new DataModelMusic("Sialan", "HARAP HARAP EMAS", "Adrian Khalif & Juicy Luicy",
                "4.01 Menit", "Bb Mayor", R.drawable.sialan));

        ListMusik.add(new DataModelMusic("Planetarium", "Planetarium", "Jirapah",
                "8.01 Menit", "E Mayor", R.drawable.jirapah));

        ListMusik.add(new DataModelMusic("Angin", "Cintailah Cinta", "Dewa 19",
                "4.11 Menit", "B Minor", R.drawable.cintailahcinta));

        ListMusik.add(new DataModelMusic("Cemburu", "Bintang Lima", "Dewa 19",
                "3.07 Menit", "E Minor", R.drawable.bintanglima));

        ListMusik.add(new DataModelMusic("Nematomorpha", "Nalar", "fourtwnty",
                "3.44 Menit", "F# Minor", R.drawable.nalar));

        ListMusik.add(new DataModelMusic("Bat Country", "City Of Evil", "Avenged Sevenfold",
                "5.11", "C Mayor", R.drawable.cityof));

        ListMusik.add(new DataModelMusic("Cukup Siti Nurbaya", "Terbaik Terbaik", "Dewa 19",
                "4.47 Menit", "A Mayor", R.drawable.terbaikterbaik));

        ListMusik.add(new DataModelMusic("Aku Cinta Kau dan Dia", "Master Mister Ahmad Dhani", "The Rock",
                "4.51 Menit", "D Mayor", R.drawable.mastermister));

        ListMusik.add(new DataModelMusic("How To Dissapear Completely","Kid Amnesia","Radiohead",
                "5.56 Menit", "F# Minor", R.drawable.kid_a));

        ListMusik.add(new DataModelMusic("Motion Picture Soundtrack","Kid Amnesia","Radiohead",
                "3.20", "G Mayor", R.drawable.kid_a));

        ListMusik.add(new DataModelMusic("Aku Disini Untukmu","Pandawa Lima","Dewa 19",
                "4.48 Menit", "E Mayor", R.drawable.pandawalima));

        ListMusik.add(new DataModelMusic("IPS","Terbaik Terbaik","Dewa 19",
                "1.10 Menit", "E Mayor", R.drawable.terbaikterbaik));

        AdapterListMusic adapterListMusic = new AdapterListMusic(ListMusik, data -> {

            Intent intent = new Intent(ListMusic.this,DetailMusic.class);
            intent.putExtra("Nama Lagu", data.getNamaLagu());
            intent.putExtra("Nama Band ", data.getNamaBand());
            intent.putExtra("Nama Album", data.getNamaAlbum());
            intent.putExtra("Durasi", data.getDurasi());
            intent.putExtra("Key", data.getKey());
            intent.putExtra("Gambar Album", data.getGambar());
            startActivity(intent);
        });
        RvListMusic.setLayoutManager(new LinearLayoutManager(this));
        RvListMusic.setAdapter(adapterListMusic);





    }

}