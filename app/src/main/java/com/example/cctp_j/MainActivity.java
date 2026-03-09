package com.example.cctp_j;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

private int min_size=12;
private int max_size=72;

private ToggleButton ital;
private Button hasard;
private  SeekBar barre,barre1,barre2,barre3;
private TextView android_txt;



// Fonction pour récupérer et changer les couleurs
    private void updateColor() {

        int r = barre1.getProgress();
        int g = barre2.getProgress();
        int b = barre3.getProgress();

        int color = Color.rgb(r, g, b);
        android_txt.setTextColor(color);

        // Couleur trop clair ou trop foncé
        double luminosite = (0.299 * r) + (0.587 * g) + (0.114 * b);

        if (luminosite > 128) {
            // Couleur claire → fond noir

            android_txt.setBackgroundColor(Color.BLACK);
        } else {
            // Couleur foncée → fond blanc
            android_txt.setBackgroundColor(Color.WHITE);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Importation de tout les éléments
        ital = findViewById(R.id.ital_btn);
        hasard = findViewById(R.id.buton_hasard);
        barre = findViewById(R.id.barre);
        barre1 = findViewById(R.id.barre1);
        barre2 = findViewById(R.id.barre2);
        barre3 = findViewById(R.id.barre3);
        android_txt = findViewById(R.id.android_id);


        // Gestion du bouton pour le mode italique ou normal
        ital.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(ital.isChecked()){
                    android_txt.setTypeface(null, Typeface.ITALIC);
                }else{
                    android_txt.setTypeface(null, Typeface.NORMAL);
                }
            }
        });

        // Changement de la taille du texte
        barre.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int max = barre.getMax();
                float textSize = min_size + (progress * (max_size - min_size) / (float) max);
                android_txt.setTextSize(textSize);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        // Gestion des changements des couleur au déplacement du curseur
        barre1.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateColor();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        barre2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateColor();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        barre3.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateColor();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        hasard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Random random = new Random();

                //Couleur aléatoire
                int r = random.nextInt(256);
                int g = random.nextInt(256);
                int b = random.nextInt(256);

                barre1.setProgress(r);
                barre2.setProgress(g);
                barre3.setProgress(b);

                android_txt.setTextColor(Color.rgb(r, g, b));

                // Taille aléatoire
                int randomSize = random.nextInt(max_size - min_size + 1) + min_size;
                android_txt.setTextSize(randomSize);

                // Mise à jour de la SeekBar de taille
                int max = barre.getMax();
                int progress = (int) ((randomSize - min_size) * max / (float)(max_size - min_size));
                barre.setProgress(progress);
            }
        });
    }
}