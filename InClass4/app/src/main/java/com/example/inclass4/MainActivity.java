package com.example.inclass4;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements WelcomeFragment.WelcomeListener, CreateUserFragment.CreateUserListener, ProfileFragment.ProfileListener, EditUserFragment.EditUserListener {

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

        getSupportFragmentManager().beginTransaction().add(R.id.main, new WelcomeFragment()).commit();



    }

    @Override
    public void goToCreateUser() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new CreateUserFragment())
                .addToBackStack(null)
                .commit();
    }



    @Override
    public void setUser(User user) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main, ProfileFragment.newInstance(user), "profile")
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void goToUpdate(User user) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main, EditUserFragment.newInstance(user))
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void cancelEdit() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void submitEdit(User user) {
        /*
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main, ProfileFragment.newInstance(user))
                .addToBackStack(null)
                .commit();
        */

        ProfileFragment profileFragment = (ProfileFragment) getSupportFragmentManager().findFragmentByTag("profile");
        if (profileFragment != null) {
            profileFragment.setUser(user);
            getSupportFragmentManager().popBackStack();
        }

    }
}