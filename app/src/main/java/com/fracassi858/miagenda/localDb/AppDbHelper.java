package com.fracassi858.miagenda.localDb;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class AppDbHelper extends SQLiteOpenHelper {
    private static AppDbHelper instance;
    private static  final String DATABASE_NAME = "Mi_Agenda.db";
    private  static final int DATABASE_VERSION = 1;

    public AppDbHelper (@Nullable Context context){
        super(context,DATABASE_NAME,null, DATABASE_VERSION);
    }
    public static synchronized AppDbHelper getInstance(Context context){
        if (instance == null){
            instance = new AppDbHelper(context.getApplicationContext());
        }
        return instance;
    }

    @Override
    public void onCreate(SQLiteDatabase db){
      db.execSQL(ContactoDbSource.SQL_CREATE);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
     db.execSQL(ContactoDbSource.SQL_DELETE);
     onCreate(db);
    }

}
