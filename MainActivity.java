package com.java.tareafinal;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void irEjercicio14a(View v) {
        Intent intent = new Intent(this, Ejercicio14aActivity.class);
        startActivity(intent);
    }

    public void irEjercicio14b(View v) {
        Intent intent = new Intent(this, Ejercicio14bActivity.class);
        startActivity(intent);
    }

    public void irEjercicio15(View v) {
        Intent intent = new Intent(this, Ejercicio15Activity.class);
        startActivity(intent);
    }

    public void irEjercicio16(View v) {
        Intent intent = new Intent(this, Ejercicio16Activity.class);
        startActivity(intent);
    }
}
