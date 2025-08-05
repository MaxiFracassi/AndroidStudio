package com.fracassi858.miagenda.repository;

import android.content.Context;

import com.fracassi858.miagenda.contacto.Contacto;
import com.fracassi858.miagenda.localDb.ContactoDbSource;

import java.security.AccessControlContext;
import java.util.List;

public class ContactoRepository {

    private static ContactoRepository instance;
    private final ContactoDbSource dbContacto;

    public  ContactoRepository (Context context){
        dbContacto = new ContactoDbSource(context);
    }
    public static  ContactoRepository getInstance(Context context){
        if (instance == null){
            instance = new ContactoRepository(context.getApplicationContext());
        }
        return instance;

    }

    private void cargarContactosdb() {
        saveContacto(new Contacto("Juan", "Maidana", 354178545, "Juan B. justo 102", "Masculino"));
        saveContacto(new Contacto("Mauri", "Ramirez", 354893545, "San martin 102", "Masculino"));
        saveContacto(new Contacto("Marina", "Oviedo", 354153545, "San martin 102", "Masculino"));
        saveContacto(new Contacto("Agos", "Fracassi ", 354184525, "San martin 102", "Masculino"));
        saveContacto(new Contacto("Gorda", "Loca", 354183565, "San martin 102", "Masculino"));
        saveContacto(new Contacto("Pampilo", "Wilo", 354183123, "San martin 102", "Masculino"));

    }

    public void saveContacto (Contacto contacto){
        dbContacto.insert(contacto);
    }

    public List<Contacto> getContacto(){
       return dbContacto.getAllContactos();
    }




}
