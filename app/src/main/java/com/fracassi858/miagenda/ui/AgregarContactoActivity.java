package com.fracassi858.miagenda.ui;

import static java.security.AccessController.getContext;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.fracassi858.miagenda.R;
import com.fracassi858.miagenda.contacto.Contacto;
import com.fracassi858.miagenda.repository.ContactoRepository;
import com.fracassi858.miagenda.singleton.ContactoProvider;

public class AgregarContactoActivity extends AppCompatActivity {

    EditText nombre,apellido,numero,direccion, genero;
    ImageButton btnAgregar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_agregar_contacto);

       nombre = findViewById(R.id.txtNombre);
       apellido = findViewById(R.id.txtApellido);
       numero = findViewById(R.id.txtNumero);
       direccion = findViewById(R.id.txtDireccion);
       genero = findViewById(R.id.Genero);
       btnAgregar = findViewById(R.id.imageButton);

     btnAgregar.setOnClickListener(new View.OnClickListener() {
         @Override
         public void onClick(View v) {

             String nombreEdit = nombre.getText().toString().trim();
             String apellidoEdit = apellido.getText().toString().trim();
             int numeroEdit = Integer.parseInt(numero.getText().toString().trim());
             String direccionEdit = direccion.getText().toString().trim();
             String generoEdit = genero.getText().toString().trim();



             if (nombreEdit.isEmpty() || apellidoEdit.isEmpty()){
                 Toast.makeText(AgregarContactoActivity.this, "Faltan campos obligatorios", Toast.LENGTH_SHORT).show();
             }else {
                 Contacto nuevo = new Contacto(nombreEdit,apellidoEdit,numeroEdit,direccionEdit,generoEdit);
                 ContactoProvider.getInstance().getContactos().add(nuevo);
                 //ContactoRepository.getInstance(getApplicationContext()).getContacto().add(nuevo);
                 finish();
             }

         }


     }
     );



    }
}