package com.example.alug.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alug.R;
import com.example.alug.model.Brinquedo;

import java.util.List;

public class BrinquedoAdapter extends RecyclerView.Adapter<BrinquedoAdapter.MyViewHolder> {

    private List<Brinquedo> listaBrinquedo;

    public BrinquedoAdapter(List<Brinquedo> listaBrinquedo) {
        this.listaBrinquedo = listaBrinquedo;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View itemLista = LayoutInflater.from(parent.getContext()).inflate(R.layout.lista_brinquedo_adapter, parent, false);

        return new MyViewHolder(itemLista);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
            Brinquedo brinquedo = listaBrinquedo.get(position);
            holder.nomeBrinquedo.setText(brinquedo.getNomeBrinquedo());
            holder.valorBrinquedo.setText(brinquedo.getPrecoBrinquedo());
    }

    @Override
    public int getItemCount() {
        return this.listaBrinquedo.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{

        TextView nomeBrinquedo;
        TextView valorBrinquedo;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            nomeBrinquedo = itemView.findViewById(R.id.textViewNomeBrinquedo);
            valorBrinquedo = itemView.findViewById(R.id.textViewValorBrinquedo);
        }
    }
}
