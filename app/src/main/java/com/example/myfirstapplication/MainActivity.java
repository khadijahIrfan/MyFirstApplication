package com.example.myfirstapplication;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    EditText e1, e2;
    TextView result_view;
    Button b1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        e1 = findViewById(R.id.et1);
        e2 = findViewById(R.id.et2);
        result_view = findViewById(R.id.tv2);
        b1 = findViewById(R.id.btn1);
        b1.setOnClickListener(this);
    }
    @Override
    public void onClick(View v) {
        String s = e1.getText().toString();
        Integer v1 = Integer.parseInt(s);
        Integer v2 = Integer.parseInt(e2.getText().toString());
        Integer result = (v1*100/v2);
        result_view.setText("" + result);
    }
}