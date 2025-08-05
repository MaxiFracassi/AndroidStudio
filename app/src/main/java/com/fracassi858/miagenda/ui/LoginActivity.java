package com.fracassi858.miagenda.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.fracassi858.miagenda.MainActivity;
import com.fracassi858.miagenda.R;
import com.fracassi858.miagenda.databinding.ActivityLoginBinding;
import com.fracassi858.miagenda.util.SesionManager;

public class LoginActivity extends AppCompatActivity {
  ActivityLoginBinding binding;
    EditText usuario, contraseña;
    Button iniciarSesion;
    String usuarioSet = "fracassimaxi@gmail.com";
    String contraseñaSet = "Maxi1234";
    SesionManager sesionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
sesionManager = SesionManager.getInstance(getApplicationContext());
        if (sesionManager.isSesionActiva()){
            startActivity(new Intent( LoginActivity.this, HomeActivity.class));
        }

            usuario = binding.editTextUsuario;
            contraseña = binding.editTextContraseA;
            iniciarSesion = binding.buttonIniciarSesion;

            iniciarSesion.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String inPutUsuario = usuario.getText().toString().trim();
                    String inPutContraseña = contraseña.getText().toString().trim();

                    if (inPutContraseña.equals(contraseñaSet) && inPutUsuario.equals(usuarioSet)) {
                        sesionManager.CrearLoginSesion(inPutUsuario);

                         startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                    } else {
                        Toast.makeText(LoginActivity.this, "Datos invalidos", Toast.LENGTH_SHORT).show();
                    }



                }
            });
        }
    }
