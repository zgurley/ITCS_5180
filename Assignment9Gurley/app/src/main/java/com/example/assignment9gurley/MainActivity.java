package com.example.assignment9gurley;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.assignment9gurley.models.Trivia;

public class MainActivity extends AppCompatActivity implements SelectFragment.SelectFragmentListener, TriviaFragment.TriviaListener, StatsFragment.StatListener {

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
                .add(R.id.main, new SelectFragment())
                .commit();
    }


    @Override
    public void goToTrivia(Trivia trivia) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, TriviaFragment.newInstance(trivia))
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void closeTrivia() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void goToStat(int questionNum, int correctNum) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, StatsFragment.newInstance(questionNum, correctNum))
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void restartGame() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main, new SelectFragment())
                .commit();
    }
}