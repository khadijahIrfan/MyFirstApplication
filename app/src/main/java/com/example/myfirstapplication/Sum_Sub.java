package com.example.myfirstapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Sum_Sub extends AppCompatActivity implements View.OnClickListener {
    EditText    e1, e2;
    Button      b1, b2;
    TextView    tv1;
    int         n1, n2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sum_sub);
        e1 = findViewById(R.id.et1);
        e2 = findViewById(R.id.et2);
        b1 = findViewById(R.id.btn1);
        b2 = findViewById(R.id.btn2);
        tv1 = findViewById(R.id.tv2);
        b1.setOnClickListener(this);
        b2.setOnClickListener(this);
    }
    public int check_empty (EditText e)
    {
        if (e.getText().toString().equals(""))
        {
            Toast.makeText(getApplicationContext(),"Enter Values", Toast.LENGTH_LONG).show();
            return  0;
        }
        else
        {
            return Integer.parseInt(e.getText().toString());
        }
    }
    @Override
    public void onClick(View view) {
        n1 = check_empty(e1);
        n2 = check_empty(e2);
        if(view.getId() == R.id.btn1)
        {
            int s = n1 + n2;
            tv1.setText("Sum= " + s);
        }
        else
        {
            int sub = n1-n2;
            tv1.setText("Sub= "+sub);
        }

    }
}
