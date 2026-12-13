package com.example.atv05;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class ContatoAdapter extends ArrayAdapter<Contato> {

    public ContatoAdapter(@NonNull Context context, @NonNull List<Contato> contatos) {
        super(context, android.R.layout.simple_list_item_2, contatos);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(android.R.layout.simple_list_item_2, parent, false);
        }

        Contato contato = getItem(position);
        TextView txt1 = convertView.findViewById(android.R.id.text1);
        TextView txt2 = convertView.findViewById(android.R.id.text2);

        if (contato != null) {
            txt1.setText(contato.getNome());
            txt2.setText(contato.getTelefone());
        }

        return convertView;
    }
}