package com.fracassi858.miagenda.util;

import android.content.Context;
import android.content.SharedPreferences;

public class SesionManager {

    private static final String PREF_NOMBRE = "app_sesion";
    private static final String KEY_SESION_ACTIVA = "sesionActiva";
    private static final String KEY_USUARIO = "usuario";

    private static SesionManager instance;
    private static SharedPreferences prefs;
    private static SharedPreferences.Editor editor;

    public SesionManager (Context context){
        prefs = context.getSharedPreferences(PREF_NOMBRE, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public static synchronized SesionManager getInstance(Context context){
        if (instance == null){
            instance = new SesionManager(context);
        }
        return instance;
    }

    public void CrearLoginSesion (String usuario) {
        editor.putBoolean(KEY_SESION_ACTIVA, true);
        editor.putString(KEY_USUARIO, usuario);

        editor.apply();
    }
    public boolean isSesionActiva(){
        return prefs.getBoolean(KEY_SESION_ACTIVA,false);
    }
    public String getUsuario(){
        return prefs.getString(KEY_USUARIO,"");

    }
    public void logout(){
        editor.clear();
        editor.apply();
    }
}
