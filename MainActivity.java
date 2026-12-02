 package com.example.mrpotatoapk;


 import android.os.Bundle;
 import android.util.Log;
 import android.view.View;
 import android.widget.Button;
 import android.widget.CheckBox;
 import android.widget.ImageView;
 import android.widget.Toast;

 import androidx.appcompat.app.AppCompatActivity;

 public class MainActivity extends AppCompatActivity {

     private static final String TAG = "MrPotato";

     private CheckBox cbArms, cbEars, cbEyes, cbEyebrows;
     private CheckBox cbGlasses, cbHat, cbMouth, cbMustache;
     private CheckBox cbNose, cbShoes;

     private ImageView imgArms, imgEars, imgEyes, imgEyebrows;
     private ImageView imgGlasses, imgHat, imgMouth, imgMustache;
     private ImageView imgNose, imgShoes;

     @Override
     protected void onCreate(Bundle savedInstanceState) {
         super.onCreate(savedInstanceState);
         setContentView(R.layout.activity_main);

         Log.d(TAG, "onCreate: Aplikasi MrPotato dibuat");

         // Menghubungkan CheckBox
         cbArms = findViewById(R.id.cbArms);
         cbEars = findViewById(R.id.cbEars);
         cbEyes = findViewById(R.id.cbEyes);
         cbEyebrows = findViewById(R.id.cbEyebrows);
         cbGlasses = findViewById(R.id.cbGlasses);
         cbHat = findViewById(R.id.cbHat);
         cbMouth = findViewById(R.id.cbMouth);
         cbMustache = findViewById(R.id.cbMustache);
         cbNose = findViewById(R.id.cbNose);
         cbShoes = findViewById(R.id.cbShoes);

         // Menghubungkan ImageView
         imgArms = findViewById(R.id.imgArms);
         imgEars = findViewById(R.id.imgEars);
         imgEyes = findViewById(R.id.imgEyes);
         imgEyebrows = findViewById(R.id.imgEyebrows);
         imgGlasses = findViewById(R.id.imgGlasses);
         imgHat = findViewById(R.id.imgHat);
         imgMouth = findViewById(R.id.imgMouth);
         imgMustache = findViewById(R.id.imgMustache);
         imgNose = findViewById(R.id.imgNose);
         imgShoes = findViewById(R.id.imgShoes);

         // Menghubungkan tombol
         Button btnShowAll = findViewById(R.id.btnShowAll);
         Button btnHideAll = findViewById(R.id.btnHideAll);

         // Mengatur fungsi setiap CheckBox
         setupCheckBox(cbArms, imgArms, "Arms");
         setupCheckBox(cbEars, imgEars, "Ears");
         setupCheckBox(cbEyes, imgEyes, "Eyes");
         setupCheckBox(cbEyebrows, imgEyebrows, "Eyebrows");
         setupCheckBox(cbGlasses, imgGlasses, "Glasses");
         setupCheckBox(cbHat, imgHat, "Hat");
         setupCheckBox(cbMouth, imgMouth, "Mouth");
         setupCheckBox(cbMustache, imgMustache, "Mustache");
         setupCheckBox(cbNose, imgNose, "Nose");
         setupCheckBox(cbShoes, imgShoes, "Shoes");

         // Tombol tampilkan semua
         btnShowAll.setOnClickListener(v -> {
             setAllParts(true);
             Toast.makeText(this,
                     "All character parts shown",
                     Toast.LENGTH_SHORT).show();

             Log.d(TAG, "Semua bagian karakter ditampilkan");
         });

         // Tombol sembunyikan semua
         btnHideAll.setOnClickListener(v -> {
             setAllParts(false);
             Toast.makeText(this,
                     "All character parts hidden",
                     Toast.LENGTH_SHORT).show();

             Log.d(TAG, "Semua bagian karakter disembunyikan");
         });
     }

     // Fungsi untuk mengatur setiap CheckBox
     private void setupCheckBox(CheckBox checkBox,
                                ImageView imageView,
                                String partName) {

         checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {

             if (isChecked) {
                 imageView.setVisibility(View.VISIBLE);

                 Toast.makeText(this,
                         partName + " shown",
                         Toast.LENGTH_SHORT).show();

                 Log.d(TAG, partName + " ditampilkan");

             } else {
                 imageView.setVisibility(View.GONE);

                 Toast.makeText(this,
                         partName + " hidden",
                         Toast.LENGTH_SHORT).show();

                 Log.d(TAG, partName + " disembunyikan");
             }
         });
     }

     // Fungsi untuk menampilkan atau menyembunyikan semua bagian
     private void setAllParts(boolean show) {

         int visibility = show ? View.VISIBLE : View.GONE;

         cbArms.setChecked(show);
         cbEars.setChecked(show);
         cbEyes.setChecked(show);
         cbEyebrows.setChecked(show);
         cbGlasses.setChecked(show);
         cbHat.setChecked(show);
         cbMouth.setChecked(show);
         cbMustache.setChecked(show);
         cbNose.setChecked(show);
         cbShoes.setChecked(show);

         imgArms.setVisibility(visibility);
         imgEars.setVisibility(visibility);
         imgEyes.setVisibility(visibility);
         imgEyebrows.setVisibility(visibility);
         imgGlasses.setVisibility(visibility);
         imgHat.setVisibility(visibility);
         imgMouth.setVisibility(visibility);
         imgMustache.setVisibility(visibility);
         imgNose.setVisibility(visibility);
         imgShoes.setVisibility(visibility);
     }

     @Override
     protected void onStart() {
         super.onStart();
         Log.d(TAG, "onStart: Aplikasi mulai terlihat");
     }

     @Override
     protected void onResume() {
         super.onResume();
         Log.d(TAG, "onResume: Aplikasi aktif");
     }

     @Override
     protected void onPause() {
         super.onPause();
         Log.d(TAG, "onPause: Aplikasi dijeda");
     }

     @Override
     protected void onStop() {
         super.onStop();
         Log.d(TAG, "onStop: Aplikasi tidak terlihat");
     }

     @Override
     protected void onDestroy() {
         super.onDestroy();
         Log.d(TAG, "onDestroy: Activity dihancurkan");
     }
 }
