package com.example.atv05;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.atv05.ContatoDAO;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ContatoDAO contatoDAO;
    private ContatoAdapter adapter;
    private final List<Contato> listaContatos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        contatoDAO = new ContatoDAO(this);

        Button btnAbrirCadastro = findViewById(R.id.btnAbrirCadastro);
        Button btnAbrirEstatisticas = findViewById(R.id.btnAbrirEstatisticas);
        ListView listContatos = findViewById(R.id.listContatos);

        adapter = new ContatoAdapter(this, listaContatos);
        listContatos.setAdapter(adapter);

        btnAbrirCadastro.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CadastroActivity.class))
        );

        btnAbrirEstatisticas.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, EstatisticasActivity.class))
        );

        listContatos.setOnItemClickListener((parent, view, position, id) -> {
            Contato selecionado = listaContatos.get(position);
            Intent intent = new Intent(MainActivity.this, DetalhesActivity.class);
            intent.putExtra("ID", selecionado.getId());
            intent.putExtra("NOME", selecionado.getNome());
            intent.putExtra("TELEFONE", selecionado.getTelefone());
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarLista();
    }

    private void carregarLista() {
        listaContatos.clear();
        listaContatos.addAll(contatoDAO.listar());
        adapter.notifyDataSetChanged();
    }
}