package com.fracassi858.miagenda.singleton;

import com.fracassi858.miagenda.contacto.Contacto;

import java.util.ArrayList;
import java.util.List;

public class ContactoProvider {
private static ContactoProvider instance;
private List<Contacto> contactoList;


private ContactoProvider (){
    this.contactoList = new ArrayList<>();
    cargarContactos();
}

public static synchronized ContactoProvider getInstance(){
    if (instance == null){
        instance = new ContactoProvider();
    }
    return instance;

}


public void cargarContactos(){
    contactoList.add(new Contacto("Juan", "Maidana", 354178545, "Juan B. justo 102", "Masculino"));
    contactoList.add(new Contacto("Mauri", "Ramirez", 354893545, "San martin 102", "Masculino"));
    contactoList.add(new Contacto("Marina", "Oviedo", 354153545, "San martin 102", "Masculino"));
    contactoList.add(new Contacto("Agos", "Fracassi ", 354184525, "San martin 102", "Masculino"));
    contactoList.add(new Contacto("Gorda", "Loca", 354183565, "San martin 102", "Masculino"));
    contactoList.add(new Contacto("Pampilo", "Wilo", 354183123, "San martin 102", "Masculino"));
}

public List<Contacto> getContactos() {
    return contactoList;
}



}
