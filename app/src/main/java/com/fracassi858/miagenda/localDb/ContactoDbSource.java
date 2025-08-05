package com.fracassi858.miagenda.localDb;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.fracassi858.miagenda.contacto.Contacto;

import java.util.ArrayList;
import java.util.List;

public class ContactoDbSource {

    public static final String SQL_CREATE =
            "CREATE TABLE " + DbContract.ContactoEntry.TABLE_NAME + " (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT,"+
                    DbContract.ContactoEntry.NOMBRE + " TEXT," +
                    DbContract.ContactoEntry.APELLIDO + " TEXT," +
                    DbContract.ContactoEntry.NUMERO + " INT," +
                    DbContract.ContactoEntry.DOMICILIO + " TEXT," +
                    DbContract.ContactoEntry.GENERO + " TEXT," +
                    DbContract.ContactoEntry.IS_CONTACTO + "BOOLEAN" + ");";
    public static final String SQL_DELETE =
            "DROP TABLE IF EXISTS " + DbContract.ContactoEntry.TABLE_NAME;

private final SQLiteDatabase db;
    public ContactoDbSource (Context context){
      db = AppDbHelper.getInstance(context).getWritableDatabase();


    }

   public void insert (Contacto contacto){
       ContentValues values = new ContentValues();
       values.put(DbContract.ContactoEntry.NOMBRE,contacto.getNombre());
       values.put(DbContract.ContactoEntry.APELLIDO,contacto.getApellido());
       values.put(DbContract.ContactoEntry.NUMERO,contacto.getNumero());
       values.put(DbContract.ContactoEntry.DOMICILIO,contacto.getDomicilio());
       values.put(DbContract.ContactoEntry.GENERO,contacto.getGenero());


     db.insert(DbContract.ContactoEntry.TABLE_NAME,null,values);


   }

   public List <Contacto> getAllContactos(){
        List<Contacto> contactoList = new ArrayList<>();

       Cursor cursor = db.query(DbContract.ContactoEntry.TABLE_NAME,null,null,null,null,null,null);

      if (cursor.moveToFirst()){

          do {
              Contacto contacto = new Contacto(
                cursor.getString(cursor.getColumnIndexOrThrow(DbContract.ContactoEntry.NOMBRE)),
                cursor.getString(cursor.getColumnIndexOrThrow(DbContract.ContactoEntry.APELLIDO)),
                cursor.getInt(cursor.getColumnIndexOrThrow(DbContract.ContactoEntry.NUMERO)),
                cursor.getString(cursor.getColumnIndexOrThrow(DbContract.ContactoEntry.DOMICILIO)),
                cursor.getString(cursor.getColumnIndexOrThrow(DbContract.ContactoEntry.GENERO))



              );
              contactoList.add(contacto);
          }while ( cursor.moveToNext());
          }
      cursor.close();
      return contactoList;

      }





   }







