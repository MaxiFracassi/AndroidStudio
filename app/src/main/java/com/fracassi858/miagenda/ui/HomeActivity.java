package com.fracassi858.miagenda.ui;

import static java.security.AccessController.getContext;

import android.content.Intent;
import android.os.Bundle;

import com.fracassi858.miagenda.adapter.ContactoAdapter;
import com.fracassi858.miagenda.contacto.Contacto;
import com.fracassi858.miagenda.localDb.ContactoDbSource;
import com.fracassi858.miagenda.repository.ContactoRepository;
import com.fracassi858.miagenda.singleton.ContactoProvider;
import com.fracassi858.miagenda.util.SesionManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.ImageButton;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.recyclerview.widget.RecyclerView;

import com.fracassi858.miagenda.databinding.ActivityHomeBinding;

import com.fracassi858.miagenda.R;

import java.util.List;

public class HomeActivity extends AppCompatActivity {

   FloatingActionButton fab;
   ImageButton CerrarSesion;
    SesionManager sesionManager;
    private ActivityHomeBinding binding;
    private ContactoAdapter contactoAdapter;
    private SearchView searchView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        fab= findViewById(R.id.floatingActionButton);
        searchView = findViewById(R.id.searchView);
        CerrarSesion = findViewById(R.id.buttomCerrarSesion);
        sesionManager = SesionManager.getInstance(getApplicationContext());

        List<Contacto> contactoList = ContactoProvider.getInstance().getContactos();
        RecyclerView recyclerView = binding.recycleContacto;
        contactoAdapter = new ContactoAdapter(this,contactoList);
        recyclerView.setAdapter(contactoAdapter);
       /* ContactoRepository repository = new ContactoRepository(this);
        List<Contacto> contactoList = ContactoRepository.getInstance(this).getContacto();
        RecyclerView recyclerContacto = binding.recycleContacto;
        contactoAdapter = new ContactoAdapter(this,contactoList);
        recyclerContacto.setAdapter(contactoAdapter);*/



        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, AgregarContactoActivity.class);
                startActivity(intent);

            }
        });

        CerrarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               sesionManager.logout();
                Toast.makeText(HomeActivity.this, "Sesion finalizada", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(HomeActivity.this,LoginActivity.class ));
            }
        });
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                contactoAdapter.filtrar(newText);
                return true;
            }
        });



    }

    @Override
    protected void onResume() {
        super.onResume();
       // contactoAdapter.actualizarLista(ContactoRepository.getInstance(this).getContacto());
        List<Contacto> contactoList = ContactoProvider.getInstance().getContactos();
       contactoAdapter.actualizarLista(contactoList);
    }


}