// Assignment 3, ProfileActivity.java, Zachary Gurley & Carson Jones
package com.example.assignment3;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfileActivity extends AppCompatActivity{
    User user;
    ActivityResultLauncher<Intent> startSecondActivityForResult =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    new ActivityResultCallback<ActivityResult>() {
                        @Override
                        public void onActivityResult(ActivityResult result) {
                            if (result.getResultCode() == RESULT_OK && result.getData() != null && result.getData().getSerializableExtra("USERDATA") != null) {
                                user = (User) result.getData().getSerializableExtra("USERDATA");
                                TextView nameView = findViewById(R.id.textViewProfileName);
                                TextView emailView = findViewById(R.id.textViewProfileEmail);
                                TextView roleView = findViewById(R.id.textViewProfileRole);

                                String name = user.getName();
                                String email = user.getEmail();
                                String role = user.getRole();

                                nameView.setText(name);
                                emailView.setText(email);
                                roleView.setText(role);


                            } else {
                                user = null;
                                TextView nameView = findViewById(R.id.textViewProfileName);
                                TextView emailView = findViewById(R.id.textViewProfileEmail);
                                TextView roleView = findViewById(R.id.textViewProfileRole);


                                nameView.setText("N/A");
                                emailView.setText("N/A");
                                roleView.setText("N/A");
                            }
                        }
                    });


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        User user = (User) getIntent().getSerializableExtra("USERDATA");

        TextView nameView = findViewById(R.id.textViewProfileName);
        TextView emailView = findViewById(R.id.textViewProfileEmail);
        TextView roleView = findViewById(R.id.textViewProfileRole);

        if (user != null) {
            String name = user.getName();
            String email = user.getEmail();
            String role = user.getRole();

            nameView.setText(name);
            emailView.setText(email);
            roleView.setText(role);
        }



        findViewById(R.id.buttonProfileUpdate).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, UpdateUserActivity.class);
                intent.putExtra("PROFILEDATA", user);
                //startActivity(intent);
                //finish();
                startSecondActivityForResult.launch(intent);
            }
        });
    }
}
