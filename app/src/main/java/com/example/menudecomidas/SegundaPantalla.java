package com.example.menudecomidas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SegundaPantalla extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_segunda_pantalla);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ///  conectamos
        ImageView imagenplato=findViewById(R.id.imagePlato);
        TextView textodescriptivo=findViewById(R.id.txtinfo);
        ///recibimos
        Intent recibido=getIntent();
        String plato=recibido.getStringExtra("PLATO");
        /// ESCUDO (Buena práctica por si llega vacío)
        if (plato == null) {
            plato = "";
        }

        /// INFORMACION DE LOS PLATOS
        if (plato.equals("Ceviche")) {
            textodescriptivo.setText("Pescado marinado en limón. S/ 35. Promo: Dúo Marino S/ 45");
            imagenplato.setImageResource(R.mipmap.ceviche);
        } else if (plato.equals("Anticuchos")) {
            textodescriptivo.setText("Corazón a la parrilla. S/ 25. Promo: Gaseosa gratis");
            imagenplato.setImageResource(R.mipmap.anticuchos);
        } else if (plato.equals("Cabrito a la Norteña")) {
            textodescriptivo.setText("Cabrito tierno con frijoles. S/ 38. Promo: Incluye entrada");
            imagenplato.setImageResource(R.mipmap.cabrito);
        } else if (plato.equals("Tallarines verdes")) {
            textodescriptivo.setText("Pasta en salsa de albahaca. S/ 30. Promo: Con bistec +S/ 5");
            imagenplato.setImageResource(R.mipmap.tallarines);
        } else if (plato.equals("Caldo de gallina")) {
            textodescriptivo.setText("Caldo con fideo, huevo y presa S/16. Promo de los Lunes: S/15");
            imagenplato.setImageResource(R.mipmap.caldo);
        } else if (plato.equals("Causa")) {
            textodescriptivo.setText("Papa rellena de pollo. S/ 18. Promo: 2 por S/ 30");
            imagenplato.setImageResource(R.mipmap.causa);
        } else if (plato.equals("Arroz con chaufa")) {
            textodescriptivo.setText("Arroz frito oriental. S/ 20. Promo: Combo con wantán");
            imagenplato.setImageResource(R.mipmap.chaufa);
        } else if (plato.equals("Pollo a la brasa")) {
            textodescriptivo.setText("Pollo con papas fritas. S/ 65. Promo: 1/4 pollo S/ 20");
            imagenplato.setImageResource(R.mipmap.pollo);
        } else if (plato.equals("Mostrito")) {
            textodescriptivo.setText("Pollo a la brasa + Chaufa. S/ 25. Promo: Popular");
            imagenplato.setImageResource(R.mipmap.mostrito);
        } else if (plato.equals("Arroz con Mariscos")) {
            textodescriptivo.setText("Arroz con frutos del mar. S/ 40. Promo: Trío marino S/ 50");
            imagenplato.setImageResource(R.mipmap.mariscos);
        }

        /// Creamos el boton
        Button Regresar = findViewById(R.id.btnRegresar);
        /// cerramos la pantalla
        Regresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}