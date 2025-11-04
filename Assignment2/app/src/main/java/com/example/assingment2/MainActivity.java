//Assignment 2, Assingment2, Zachary Gurley & Carson Jones

package com.example.assingment2;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    // Store grid spaces and available tile options
    private final int[] imageViewCardIds = {R.id.imageViewCard0, R.id.imageViewCard1, R.id.imageViewCard2, R.id.imageViewCard3, R.id.imageViewCard4, R.id.imageViewCard5, R.id.imageViewCard6, R.id.imageViewCard7, R.id.imageViewCard8};
    private final int[] drawableCardIds = {R.drawable.card1_new, R.drawable.card2_new, R.drawable.grid};
    private boolean isGameActive = true;
    int playerId = 0;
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


        // Reset the game when the reset button is clicked
        findViewById(R.id.buttonReset).setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                setupNewGame();
                Toast.makeText(getApplicationContext(), "Game Reset", Toast.LENGTH_SHORT).show();
            }

        });
        setupNewGame();

    }



    private void setupNewGame() {
        isGameActive = true;
        playerId = 0;
        TextView playerView = findViewById(R.id.textView2);
        playerView.setText("Player " + (playerId+1) + " Turn");
        // Reset grid
        for (int i = 0; i<imageViewCardIds.length; i++) {
            int imageViewId = imageViewCardIds[i];
            // drawableCardIds[2] is the blank grid
            int drawableId = drawableCardIds[2];

            CardInfo cardInfo = new CardInfo(imageViewId, drawableId);
            ImageView imageView = findViewById(imageViewId);
            imageView.setImageResource(drawableId);
            imageView.setTag(cardInfo);
            imageView.setOnClickListener(this);
        }
    }


    @Override
    public void onClick(View v) {
        if (isGameActive == false) {
            return;
        }
        ImageView imageView = (ImageView) v;
        CardInfo cardInfo = (CardInfo) imageView.getTag();
        Log.d("Demo", "onClick" + cardInfo);

        if (!cardInfo.getIsFilled()) {
            Log.d("Demo", "In if block" + playerId);
            cardInfo.setDrawableId(drawableCardIds[playerId]);
            imageView.setImageResource(cardInfo.getDrawableId());
            cardInfo.setIsFilled(true);

            if (checkWin() == true) {
                isGameActive = false;
                Toast.makeText(getApplicationContext(), "Player " + (playerId+1) + " Wins!", Toast.LENGTH_LONG).show();
                TextView playerView = findViewById(R.id.textView2);
                playerView.setText("Game Over!");
                return;
            }
            if (checkTie() == true) {
                isGameActive = false;
                Toast.makeText(getApplicationContext(), "The game is a Tie", Toast.LENGTH_LONG).show();
                TextView playerView = findViewById(R.id.textView2);
                playerView.setText("Game Over!");
                return;
            }

            playerId++;
            playerId = playerId % 2;

            TextView playerView = findViewById(R.id.textView2);
            playerView.setText("Player " + (playerId+1) + " Turn");

        }


    }

    private boolean checkWin() {
        int[][] winPositions = {
                {0,1,2}, {3,4,5}, {6,7,8},
                {0,3,6}, {1,4,7}, {2,5,8},
                {0,4,8}, {2,4,6}
        };

        for (int[] pos : winPositions) {
            CardInfo c1 = (CardInfo) findViewById(imageViewCardIds[pos[0]]).getTag();
            CardInfo c2 = (CardInfo) findViewById(imageViewCardIds[pos[1]]).getTag();
            CardInfo c3 = (CardInfo) findViewById(imageViewCardIds[pos[2]]).getTag();

            if (c1.getIsFilled() && c2.getIsFilled() && c3.getIsFilled()) {
                if (c1.getDrawableId() == c2.getDrawableId() && c2.getDrawableId() == c3.getDrawableId()) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean checkTie() {
        int [][] grid = {
                {0,1,2,3,4,5,6,7,8}
        };

        for (int[] pos : grid) {
            CardInfo c1 = (CardInfo) findViewById(imageViewCardIds[pos[0]]).getTag();
            CardInfo c2 = (CardInfo) findViewById(imageViewCardIds[pos[1]]).getTag();
            CardInfo c3 = (CardInfo) findViewById(imageViewCardIds[pos[2]]).getTag();
            CardInfo c4 = (CardInfo) findViewById(imageViewCardIds[pos[3]]).getTag();
            CardInfo c5 = (CardInfo) findViewById(imageViewCardIds[pos[4]]).getTag();
            CardInfo c6 = (CardInfo) findViewById(imageViewCardIds[pos[5]]).getTag();
            CardInfo c7 = (CardInfo) findViewById(imageViewCardIds[pos[6]]).getTag();
            CardInfo c8 = (CardInfo) findViewById(imageViewCardIds[pos[7]]).getTag();
            CardInfo c9 = (CardInfo) findViewById(imageViewCardIds[pos[8]]).getTag();

            if (c1.getIsFilled() && c2.getIsFilled() && c3.getIsFilled() && c4.getIsFilled() && c5.getIsFilled() && c6.getIsFilled() && c7.getIsFilled() && c8.getIsFilled() && c9.getIsFilled()) {
                if (!checkWin()) {
                    return true;
                }
            }
        }

        return false;
    }
}