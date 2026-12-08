package com.praktikum.myfourthandroid;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    static final String tag = "Main";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.v(tag, "ini di oncreate");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.v(tag, "ini di onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.v(tag, "ini di onpause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.v(tag, "ini di onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.v(tag, "ini di ondestroy");
    }

    // Handler untuk atribut android:onClick pada activity_main.xml (Percobaan 2).
    // Tanpa method ini aplikasi akan crash saat tombol/teks diklik.
    public void login(View view) {
        Toast.makeText(this, "Login diklik", Toast.LENGTH_SHORT).show();
    }

    public void register(View view) {
        Toast.makeText(this, "Register diklik", Toast.LENGTH_SHORT).show();
    }

    public void resetpass(View view) {
        Toast.makeText(this, "Reset password diklik", Toast.LENGTH_SHORT).show();
    }
}
