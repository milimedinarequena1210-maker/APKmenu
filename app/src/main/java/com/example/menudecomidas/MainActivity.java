package com.example.menudecomidas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;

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

        String[] platos={"Ceviche", "Anticuchos", "Cabrito a la Norteña", "Tallarines verdes", "Caldo de gallina", "Causa", "Arroz con chaufa", "Pollo a la brasa", "Mostrito", "Arroz con Mariscos"};

        ListView lista = findViewById(R.id.ltsview);
        ArrayAdapter<String> Adaptador = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, platos);
        lista.setAdapter(Adaptador);

        /// vinculamos la lista con un plato
        lista.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                /// identificamos la posición
                String plataoelegido = platos[position];

                /// hacemos el envio a la otra pantalla
                Intent mienviador = new Intent(MainActivity.this, SegundaPantalla.class);
                /// envolvemos el envio en una etiqueta
                mienviador.putExtra("PLATO", plataoelegido);

                /// hacemos que aparezca en la segunda pantalla
                startActivity(mienviador);
            }
        });
    }
}