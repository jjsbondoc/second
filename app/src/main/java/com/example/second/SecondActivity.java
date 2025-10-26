package com.example.second;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    com.example.second.DatabaseHelper dbHelper;
    LinearLayout containerDetails;
    TextView tvNoSchedules;
    ImageButton btnAdd;
    ScrollView scrollDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        dbHelper = new com.example.second.DatabaseHelper(this);
        containerDetails = findViewById(R.id.containerDetails);
        tvNoSchedules = findViewById(R.id.tvNoSchedules);
        btnAdd = findViewById(R.id.btnAdd);
        scrollDetails = findViewById(R.id.scrollDetails);

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(SecondActivity.this, EnterinfoActivity.class);
            startActivity(intent);
        });

        loadSchedules();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSchedules();
    }

    private void loadSchedules() {
        Cursor cursor = dbHelper.getAllSchedules();
        containerDetails.removeAllViews();

        if (cursor.getCount() == 0) {
            scrollDetails.setVisibility(View.GONE);
            tvNoSchedules.setVisibility(View.VISIBLE);
        } else {
            scrollDetails.setVisibility(View.VISIBLE);
            tvNoSchedules.setVisibility(View.GONE);

            while (cursor.moveToNext()) {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String email = cursor.getString(2);
                String number = cursor.getString(3);
                String time = cursor.getString(4);
                String section = cursor.getString(5);

                LinearLayout infoCard = new LinearLayout(this);
                infoCard.setOrientation(LinearLayout.VERTICAL);
                infoCard.setBackgroundResource(R.drawable.info_box);
                infoCard.setPadding(16, 16, 16, 16);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                params.setMargins(0, 0, 0, 16);
                infoCard.setLayoutParams(params);

                TextView text = new TextView(this);
                text.setText("Name: " + name +
                        "\nEmail: " + email +
                        "\nNumber: " + number +
                        "\nTime: " + time +
                        "\nSection: " + section);
                text.setPadding(8, 8, 8, 8);
                text.setTextColor(getResources().getColor(android.R.color.black));

                ImageButton btnDelete = new ImageButton(this);
                btnDelete.setImageResource(R.drawable.ic_delete);
                btnDelete.setBackgroundResource(R.drawable.rounded_button);
                btnDelete.setColorFilter(getResources().getColor(android.R.color.holo_red_dark));
                btnDelete.setPadding(12, 12, 12, 12);

                LinearLayout.LayoutParams deleteParams = new LinearLayout.LayoutParams(
                        80, 80
                );
                deleteParams.gravity = Gravity.END;
                btnDelete.setLayoutParams(deleteParams);

                btnDelete.setOnClickListener(v -> {
                    dbHelper.deleteSchedule(id);
                    loadSchedules();
                });

                infoCard.addView(text);
                infoCard.addView(btnDelete);

                containerDetails.addView(infoCard);
            }
        }
        cursor.close();
    }
}
