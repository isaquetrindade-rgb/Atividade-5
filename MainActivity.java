package com.example.atv05;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText edtNome;
    private EditText edtTelefone;
    private ContatoDAO contatoDAO;
    private ContatoAdapter adapter;
    private final List<Contato> listaContatos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        contatoDAO = new ContatoDAO(this);

        edtNome = findViewById(R.id.edtNome);
        edtTelefone = findViewById(R.id.edtTelefone);
        Button btnSalvar = findViewById(R.id.btnSalvar);
        ListView listContatos = findViewById(R.id.listContatos);

        adapter = new ContatoAdapter(this, listaContatos);
        listContatos.setAdapter(adapter);

        carregarLista();

        btnSalvar.setOnClickListener(v -> {
            String nome = edtNome.getText().toString().trim();
            String telefone = edtTelefone.getText().toString().trim();

            try {
                ContatoValidator.validar(nome, telefone);

                Contato contato = new Contato(nome, telefone);
                contatoDAO.adicionar(contato);

                edtNome.setText("");
                edtTelefone.setText("");
                carregarLista();

                Toast.makeText(this, "Contato salvo!", Toast.LENGTH_SHORT).show();
            } catch (Validar e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void carregarLista() {
        listaContatos.clear();
        listaContatos.addAll(contatoDAO.listar());
        adapter.notifyDataSetChanged();
    }
}