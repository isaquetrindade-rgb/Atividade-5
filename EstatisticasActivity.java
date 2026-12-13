package com.example.atv05;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class EstatisticasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_estatisticas);

        ContatoDAO contatoDAO = new ContatoDAO(this);
        List<Contato> lista = contatoDAO.listar();

        TextView txtTotal = findViewById(R.id.txtTotal);
        TextView txtPrimeiro = findViewById(R.id.txtPrimeiro);
        TextView txtUltimo = findViewById(R.id.txtUltimo);
        Button btnVoltar = findViewById(R.id.btnVoltarStats);

        txtTotal.setText("Total de contatos: " + lista.size());

        if (!lista.isEmpty()) {
            txtPrimeiro.setText("Primeiro (A-Z): " + lista.get(0).getNome());
            txtUltimo.setText("Último (A-Z): " + lista.get(lista.size() - 1).getNome());
        } else {
            txtPrimeiro.setText("Primeiro (A-Z): Nenhum contato");
            txtUltimo.setText("Último (A-Z): Nenhum contato");
        }

        btnVoltar.setOnClickListener(v -> finish());
    }
}