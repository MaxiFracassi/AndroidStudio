package com.fracassi858.miagenda;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.fracassi858.miagenda.ui.HomeActivity;
import com.fracassi858.miagenda.ui.LoginActivity;
import com.fracassi858.miagenda.util.SesionManager;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

       new Handler().postDelayed(new Runnable() {
           @Override
           public void run() {
               SesionManager sesionManager = SesionManager.getInstance(getApplicationContext());
               if (sesionManager.isSesionActiva()){
                   startActivity(new Intent( MainActivity.this, HomeActivity.class));
               }else {
                   startActivity(new Intent( MainActivity.this, LoginActivity.class));
                   finish();
               }

           }
       }, 1000);





    }
}