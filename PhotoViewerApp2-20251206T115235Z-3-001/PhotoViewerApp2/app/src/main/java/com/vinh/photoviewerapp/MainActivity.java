package com.vinh.photoviewerapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private ImageView ivImageDisplay;
    private Button btnPrevious, btnNext;

    private final int[] imageIds = {
            R.drawable.pic1,
            R.drawable.pic2,
            R.drawable.pic3,
            R.drawable.pic4,
            R.drawable.pic5,
    };

    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ivImageDisplay = findViewById(R.id.iv_image_display);
        btnPrevious = findViewById(R.id.btn_previous);
        btnNext = findViewById(R.id.btn_next);

        updateImage();

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentIndex++;
                if (currentIndex >= imageIds.length) {
                    currentIndex = 0;
                }
                updateImage();
            }
        });

        btnPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentIndex--;
                if (currentIndex < 0) {
                    currentIndex = imageIds.length - 1;
                }
                updateImage();
            }
        });
    }

    private void updateImage() {
        if (imageIds.length > 0) {
            ivImageDisplay.setImageResource(imageIds[currentIndex]);
            Toast.makeText(this, "Image " + (currentIndex + 1) + " / " + imageIds.length, Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No images found.", Toast.LENGTH_LONG).show();
        }
    }
}
