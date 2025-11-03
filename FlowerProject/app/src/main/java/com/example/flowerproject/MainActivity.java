package com.example.flowerproject;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.flowerproject.fragments.FlowerDetailsFragment;
import com.example.flowerproject.fragments.FlowerListFragment;
import com.example.flowerproject.fragments.HomeFragment;
import com.example.flowerproject.fragments.ImageFragment;
import com.example.flowerproject.models.Data;
import com.example.flowerproject.models.Flower;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements HomeFragment.HomeListener, FlowerDetailsFragment.FlowerDetailsListener, FlowerListFragment.FlowerListListener, ImageFragment.FlowerImageListener {

    ArrayList<Flower> flowerList = new ArrayList<>();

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

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new HomeFragment())
                .commit();

        Data.setupFlowerList(flowerList);
        Data.setupFlowerList(flowerList);
        Data.setupFlowerList(flowerList);
        Data.setupFlowerList(flowerList);
        Data.setupFlowerList(flowerList);
        Data.setupFlowerList(flowerList);
        Data.setupFlowerList(flowerList);
        Data.setupFlowerList(flowerList);
        Data.setupFlowerList(flowerList);

    }

    @Override
    public void goToFlowerList() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new FlowerListFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void goToSubmitImage() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new ImageFragment())
                .addToBackStack(null)
                .commit();
    }

    @Override
    public ArrayList getFlowerList() {
        return flowerList;
    }

    @Override
    public void goToFlowerDetails(Flower flower) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, FlowerDetailsFragment.newInstance(flower))
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void goBackToHome() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void returnToList() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void returnToHome() {
        getSupportFragmentManager().popBackStack();
    }
}