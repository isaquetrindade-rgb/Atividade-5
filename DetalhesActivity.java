package com.example.atv05;


import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetalhesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela2);

        ContatoDAO contatoDAO = new ContatoDAO(this);

        TextView txtNome = findViewById(R.id.txtDetalheNome);
        TextView txtTelefone = findViewById(R.id.txtDetalheTelefone);
        Button btnExcluir = findViewById(R.id.btnExcluir);
        Button btnVoltar = findViewById(R.id.btnVoltarDetalhes);

        long id = getIntent().getLongExtra("ID", -1);
        String nome = getIntent().getStringExtra("NOME");
        String telefone = getIntent().getStringExtra("TELEFONE");

        txtNome.setText("Nome: " + (nome != null ? nome : "-"));
        txtTelefone.setText("Telefone: " + (telefone != null ? telefone : "-"));

        btnExcluir.setOnClickListener(v -> {
            if (id != -1) {
                contatoDAO.excluir(id);
                Toast.makeText(this, "Contato excluído!", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        btnVoltar.setOnClickListener(v -> finish());
    }
}