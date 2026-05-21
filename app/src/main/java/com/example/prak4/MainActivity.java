package com.example.prak4;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity
        implements View.OnClickListener {
    EditText etLName;
    TextView tvName;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etLName = (EditText) findViewById(R.id.etLName);
        tvName = (TextView) findViewById(R.id.tvName);
        findViewById(R.id.btnName).setOnClickListener(this);

        findViewById(R.id.btnTime).setOnClickListener(this);
        findViewById(R.id.btnDate).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {

        Intent intent;

        if (v.getId() == R.id.btnTime) {

            intent = new Intent(
                    "ru.startandroid.intent.action.showtime");

            intent.putExtra(
                    "lname",
                    etLName.getText().toString());

            startActivity(intent);
        }

        if (v.getId() == R.id.btnDate) {

            intent = new Intent(
                    "ru.startandroid.intent.action.showdate");

            intent.putExtra(
                    "lname",
                    etLName.getText().toString());

            startActivity(intent);
        }

        if (v.getId() == R.id.btnName) {

            intent = new Intent(
                    this,
                    NameActivity.class);

            startActivityForResult(intent, 1);
        }
    }
    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data) {

        super.onActivityResult(
                requestCode,
                resultCode,
                data);

        if (data == null) {
            return;
        }

        String name =
                data.getStringExtra("name");

        tvName.setText("Your name is " + name);
    }
}