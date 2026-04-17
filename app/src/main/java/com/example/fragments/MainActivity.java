package com.example.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void toSecond(View view) {
        EditText editText1 = findViewById(R.id.editText1);
        String str = editText1.getText().toString();

        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra("data", str);
        startActivity(intent);
    }

    public void hideEditText(View view) {
        EditText editText1 = findViewById(R.id.editText1);

        if(editText1.getVisibility() == View.VISIBLE) {
            editText1.setVisibility(View.INVISIBLE);
        } else {
            editText1.setVisibility(View.VISIBLE);
        }
    }

    public void hideImageView(View view) {
        ImageView imageView = findViewById(R.id.image);

        if(imageView.getVisibility() == View.VISIBLE) {
            imageView.setVisibility(View.INVISIBLE);
        } else {
            imageView.setVisibility(View.VISIBLE);
        }
    }

    public void hideTextView3(View view) {
        TextView textView = findViewById(R.id.textView3);
        ImageView imageView = findViewById(R.id.image);

        if(textView.getVisibility() == View.VISIBLE) {
            textView.setVisibility(View.INVISIBLE);
        } else {
            textView.setVisibility(View.VISIBLE);
        }
    }


}