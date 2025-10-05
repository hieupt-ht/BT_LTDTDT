package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Intent intent_2110 = getIntent();
        Bundle bundle_2110 = intent_2110.getExtras();
        int follow_2110 = bundle_2110.getInt("follow");
        int follower_2110 = bundle_2110.getInt("follower");
        String name_2110 = bundle_2110.getString("name");
        int age_2110 = bundle_2110.getInt("age");
        String phone_2110 = bundle_2110.getString("phone");
        TextView text_follow_2110 = findViewById(R.id.text_follow);
        text_follow_2110.setText( String.valueOf(follower_2110));

        TextView text_follower_2110 = findViewById(R.id.text_follower);
        text_follower_2110.setText(String.valueOf(follower_2110));

        TextView text_user_2110 = findViewById(R.id.text_user);
        text_user_2110.setText("Name: " + name_2110);

        TextView text_phone_2110 = findViewById(R.id.text_phone);
        text_phone_2110.setText("Phone: " + phone_2110);

        TextView text_age_2110 = findViewById(R.id.text_age);
        text_age_2110.setText("Age: " + String.valueOf(age_2110));
        //
        ImageView imageView_2110 = findViewById(R.id.setting);
        imageView_2110.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent_2110 = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent_2110);
            }
        });
    }
}