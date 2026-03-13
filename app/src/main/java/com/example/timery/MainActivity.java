package com.example.timery;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private int ileSekund;
    private boolean czyidzie = false;
    TextView textView;
    Button buttonStart;
    Button buttonStop;
    Button button3;
    Button button4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        textView = findViewById(R.id.textView);
        buttonStart = findViewById(R.id.button);
        buttonStop = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);

        Handler handler = new Handler();
        handler.post(
                new Runnable() {
                    @Override
                    public void run() {
                        if (czyidzie) {
                            ileSekund++;
                            textView.setText();
                        }
                        handler.postDelayed(this, 1000);
                    }
                }
        );
        buttonStart.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        czyidzie = true;
                    }
                }
        );
        buttonStop.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        czyidzie = false;
                    }
                }
        );

        private String zwrocLadnyCzas(int ileSekund){
            int sekundy = ileSekund;
            int minuty = (ileSekund/60)%60;
            int godziny = ileSekund/3600;
            return String.format("%02d:%02d:%02d", godziny, minuty, sekundy)
        }
    };
}