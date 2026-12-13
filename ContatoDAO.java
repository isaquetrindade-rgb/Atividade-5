package com.example.atv05;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class ContatoDAO {

    private final AppDatabaseHelper dbHelper;

    public ContatoDAO(Context context) {
        this.dbHelper = new AppDatabaseHelper(context);
    }

    public void adicionar(Contato contato) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        try {
            ContentValues values = new ContentValues();
            values.put(AppDatabaseHelper.COL_NOME, contato.getNome());
            values.put(AppDatabaseHelper.COL_TELEFONE, contato.getTelefone());
            db.insert(AppDatabaseHelper.TABLE_CONTATOS, null, values);
        } finally {
            db.close();
        }
    }

    public List<Contato> listar() {
        List<Contato> lista = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = null;

        try {
            String sql = "SELECT "
                    + AppDatabaseHelper.COL_ID + ", "
                    + AppDatabaseHelper.COL_NOME + ", "
                    + AppDatabaseHelper.COL_TELEFONE
                    + " FROM " + AppDatabaseHelper.TABLE_CONTATOS
                    + " ORDER BY " + AppDatabaseHelper.COL_NOME + " ASC";

            cursor = db.rawQuery(sql, null);

            while (cursor.moveToNext()) {
                long id = cursor.getLong(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COL_ID));
                String nome = cursor.getString(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COL_NOME));
                String telefone = cursor.getString(cursor.getColumnIndexOrThrow(AppDatabaseHelper.COL_TELEFONE));
                lista.add(new Contato(id, nome, telefone));
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return lista;


    }
    public void excluir(long id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        try {
            db.delete(
                    AppDatabaseHelper.TABLE_CONTATOS,
                    AppDatabaseHelper.COL_ID + " = ?",
                    new String[]{String.valueOf(id)}
            );
        } finally {
            db.close();
        }
    }

}