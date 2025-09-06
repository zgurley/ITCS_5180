//Assignment 2, Assingment2, Zachary Gurley & Carson Jones

package com.example.assingment2;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    //TextView textViewGameStatus;
    private final int[] imageViewCardIds = {R.id.imageViewCard0, R.id.imageViewCard1, R.id.imageViewCard2, R.id.imageViewCard3, R.id.imageViewCard4, R.id.imageViewCard5, R.id.imageViewCard6, R.id.imageViewCard7, R.id.imageViewCard8};
    private final int[] drawableCardIds = {R.drawable.card1, R.drawable.card2, R.drawable.grid};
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

        findViewById(R.id.buttonReset).setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                setupNewGame();
            }
        });
        setupNewGame();
    }



    private void setupNewGame() {
        // Reset grid
        for (int i = 0; i<imageViewCardIds.length; i++) {
            int imageViewId = imageViewCardIds[i];
            int drawableId = drawableCardIds[2];

            CardInfo cardInfo = new CardInfo(imageViewId, drawableId);
            ImageView imageView = findViewById(imageViewId);
            imageView.setTag(cardInfo);
            imageView.setOnClickListener(this);
        }

    }

    int playerId = 0;
    @Override
    public void onClick(View v) {
        ImageView imageView = (ImageView) v;
        CardInfo cardInfo = (CardInfo) imageView.getTag();
        Log.d("Demo", "onClick" + cardInfo);

        if (!cardInfo.getIsFilled()) {
            Log.d("Demo", "In if block" + playerId);
            cardInfo.setDrawableId(drawableCardIds[playerId]);
            imageView.setImageResource(cardInfo.getDrawableId());
            cardInfo.setIsFilled(true);
            playerId++;
            playerId = playerId % 2;

        }


    }
}