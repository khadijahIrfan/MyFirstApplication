package com.example.myfirstapplication;

import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;


public class MainActivity2 extends AppCompatActivity implements View.OnClickListener {
    Button but1, but2;
    Intent i;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        but1 = findViewById(R.id.btn3);
        but2 = findViewById(R.id.btn4);
        but1.setOnClickListener(this);
        but2.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v == findViewById(R.id.btn3))
        {
            Toast.makeText(getApplicationContext(), "Percentage Clickled", Toast.LENGTH_SHORT).show();
            i = new Intent(getApplicationContext(), Sum_Sub.class);
            startActivity(i);
        }
        else
        {
            Toast.makeText(getApplicationContext(), "Contact Clicked", Toast.LENGTH_SHORT).show();
            i = new Intent(Intent.ACTION_DIAL);
            i.setData(Uri.parse("tel: 03234144303"));
            startActivity(i);
        }

    }
}