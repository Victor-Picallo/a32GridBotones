package com.example.a32gridboton;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        //Array de botones
        String [] botones = {
                "BTN0", "BTN1", "BTN2",
                "BTN3", "BTN4", "BTN5",
                "BTN6", "BTN7", "BTN8",
                "BTN9", "BTN10", "BTN11",
                "BTN12", "BTN13", "BTN14",
                "BTN15", "BTN16", "SET"
        };

        //Array de colores
        int[] colores = {
                Color.LTGRAY, Color.LTGRAY, Color.rgb(240, 128, 128),
                Color.rgb(0,100,0), Color.LTGRAY, Color.rgb(47, 79, 79),
                Color.rgb(60,179,113), Color.LTGRAY, Color.rgb(65,105,225),
                Color.rgb(128,0,128), Color.YELLOW, Color.LTGRAY,
                Color.LTGRAY, Color.rgb(0,100,0), Color.rgb(0,0,0),
                Color.rgb(210,180,140), Color.rgb(205,92,92), Color.LTGRAY
        };

        //Referencia al GridLayout del XML
        GridLayout gridLayout = findViewById(R.id.gridLayout);

        //Bucle para crear los botones y asignarles propiedades
        for (int i = 0; i < botones.length; i++) {
            Button button = new Button(this);

            //Asignamos texto y color
            button.setText(botones[i]);
            button.setBackgroundColor(colores[i]);

            //Añadimos padding a los botones
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.setMargins(10, 10, 10, 10);
            button.setLayoutParams(params);

            //Para saber que funcion concreto se ha pulsado
            final int index = i;

            //Añadimos el listener para que sea funcional
            button.setOnClickListener(v ->{
                Toast.makeText(this, "Boton " + botones[index] + " pulsado", Toast.LENGTH_SHORT).show();
            });

            //Añadimos los botones al GridLayout
            gridLayout.addView(button);
        }

    }
}