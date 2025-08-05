package com.fracassi858.miagenda.localDb;

import android.provider.BaseColumns;

public class DbContract {
    public static class ContactoEntry implements BaseColumns {
        public static final String TABLE_NAME = "contactos";
        public static final String NOMBRE = "nombre";
        public static final String APELLIDO = "apellido";
        public static final String NUMERO = "numero";
        public static final String DOMICILIO = "domicilio";
        public static final String GENERO = "genero";
        public static final boolean IS_CONTACTO = false;
    }
}
