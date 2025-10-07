package com.example.baitaponghuy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    ImageView imgSetting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile); // file XML mà bạn gửi ở trên

        // Ánh xạ view
        imgSetting = findViewById(R.id.imgSetting);

        // Bắt sự kiện nhấn vào icon setting
        imgSetting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Trở về trang đăng nhập (MainActivity)
                Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
                startActivity(intent);
                finish(); // Đóng trang hiện tại để không quay lại bằng nút Back
            }
        });
    }
}
