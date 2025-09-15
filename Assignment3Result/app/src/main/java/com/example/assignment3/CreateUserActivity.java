// Assignment 3, CreateUserActivity.java, Zachary Gurley & Carson Jones
package com.example.assignment3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CreateUserActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_user);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText nameText = findViewById(R.id.editUserTextName);
        EditText emailText = findViewById(R.id.editUserTextEmail);
        RadioGroup radioGroup = findViewById(R.id.radioGroup);

        findViewById(R.id.buttonSubmitEditUser).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameText.getText().toString();
                String email = emailText.getText().toString();
                String role = "";
                int radioOption = radioGroup.getCheckedRadioButtonId();
                if (radioOption != -1) {
                    RadioButton selectedButton = findViewById(radioOption);
                    role = selectedButton.getText().toString();
                } else {
                    Toast.makeText(getApplicationContext(), "Please select your role", Toast.LENGTH_SHORT).show();
                }

                if(name.isBlank()) {
                    Toast.makeText(getApplicationContext(), "Please enter your Name", Toast.LENGTH_SHORT).show();

                }

                if (email.isBlank()) {
                    Toast.makeText(getApplicationContext(), "Please enter your Email", Toast.LENGTH_SHORT).show();
                }

                if (!name.isBlank() && !email.isBlank() && !role.isBlank()) {
                    User user = new User(name, email, role);
                    Intent intent = new Intent(CreateUserActivity.this, ProfileActivity.class);
                    intent.putExtra("USERDATA", user);
                    startActivity(intent);
                    finish();
                }



            }
        });
    }
}