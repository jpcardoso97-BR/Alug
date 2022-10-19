package com.example.alug.helper;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class DbHelper extends SQLiteOpenHelper {
    public static int VERSION  = 1;
    public static String NOME_DB = "DB_ALUGMAIS";
    public static String TABELA_CHAMADOS = "chamados";
    public static String TABELA_BRINQUEDOS = "brinquedos";

    public DbHelper(@Nullable Context context) {
        super(context, NOME_DB, null, VERSION);
    }
//teste brench

    @Override
    public void onCreate(SQLiteDatabase db) {
        String slq = "CREATE TABLE IF NOT EXISTS " + TABELA_BRINQUEDOS + " (id INTEGER PRIMARY KEY AUTOINCREMENT, nome TEXT NOT NULL, preco TEXT NOT NULL); ";

        try{
            db.execSQL(slq);
            Log.i("INFO DB", "Sucesso ao criar as tabelas");
        }catch (Exception e){
            Log.i("INFO DB", "Erro ao criar as tabelas" + e.getMessage());
        }

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
