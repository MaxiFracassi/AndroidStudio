package com.fracassi858.miagenda.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.fracassi858.miagenda.contacto.Contacto;
import com.fracassi858.miagenda.databinding.ItemContactoBinding;

import java.security.AccessControlContext;
import java.util.ArrayList;
import java.util.List;

public class ContactoAdapter extends RecyclerView.Adapter<ContactoAdapter.ContactoViewHolder> {
 private List<Contacto> contactoList;
 private List<Contacto> contactoFiltrado;
 private Context context;

 public ContactoAdapter (Context context, List<Contacto> lista){

     this.contactoList = new ArrayList<>(lista);
     this.contactoFiltrado = lista;
     this.context = context;

 }

    @NonNull
    @Override
    public ContactoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemContactoBinding binding = ItemContactoBinding.inflate(LayoutInflater.from(context),parent,false);

        return new ContactoViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactoViewHolder holder, int position) {
     Contacto contacto = contactoFiltrado.get(position);
     holder.textViewnombre.setText(contacto.getNombre());
     holder.textViewapellido.setText(contacto.getApellido());
     holder.textViewnumero.setText(String.valueOf(contacto.getNumero()));

    }

    @Override
    public int getItemCount() {
        return contactoFiltrado.size();
    }

    public class ContactoViewHolder extends RecyclerView.ViewHolder {
    TextView textViewnombre;
    TextView textViewapellido;
    TextView textViewnumero;


     public ContactoViewHolder(@NonNull ItemContactoBinding itemView) {
         super(itemView.getRoot());
         textViewnombre = itemView.nombre;
         textViewapellido = itemView.apellido;
         textViewnumero = itemView.numero;
     }
 }
    public void filtrar(String texto) {
        texto = texto.toLowerCase();
        contactoFiltrado = new ArrayList<>();

        for (Contacto c : contactoList) {
            if (c.getNombre().toLowerCase().contains(texto) ||
                    c.getApellido().toLowerCase().contains(texto)) {
                contactoFiltrado.add(c);
            }
        }

        notifyDataSetChanged();
    }
    public void actualizarLista(List<Contacto> nuevaLista) {
        this.contactoList.clear();
        this.contactoList.addAll(nuevaLista);
        this.contactoFiltrado = new ArrayList<>(nuevaLista);
        notifyDataSetChanged();
    }
}
