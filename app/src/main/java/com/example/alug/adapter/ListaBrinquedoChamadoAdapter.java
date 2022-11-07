package com.example.alug.adapter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alug.R;
import com.example.alug.model.Brinquedo;

import java.text.DecimalFormat;
import java.util.List;

public class ListaBrinquedoChamadoAdapter extends RecyclerView.Adapter<ListaBrinquedoChamadoAdapter.MyViewHolder> {

    private List<Brinquedo> listaBrinquedo;
    private int qtdInt = 0;
    String idBrinquedo;
    String textNomeCliente;
    String textEndereco;
    String textContato;
    String textData;
    String textHoraInicial;
    String textHoraFinal;
    String textDataVencimento;

    public ListaBrinquedoChamadoAdapter(List<Brinquedo> listaBrinquedo){
        this.listaBrinquedo = listaBrinquedo;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View itemLista = LayoutInflater.from(parent.getContext()).inflate(R.layout.lista_chamado_brinquedos_adapter, parent, false);

        return new MyViewHolder(itemLista);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        DecimalFormat df = new DecimalFormat("0.00");
        Brinquedo brinquedo = listaBrinquedo.get(position);
        holder.nomeBrinquedo.setText(brinquedo.getNomeBrinquedo());
        holder.precoBrinquedo.setText(brinquedo.getPrecoBrinquedo());

        holder.cifrao.setText("R$");
    }


    @Override
    public int getItemCount() {
        return this.listaBrinquedo.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{

        TextView nomeBrinquedo;
        TextView precoBrinquedo;
        TextView cifrao;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            nomeBrinquedo = itemView.findViewById(R.id.textNomeBrinquedo);
            precoBrinquedo = itemView.findViewById(R.id.textPrecoBrinquedo);
            cifrao = itemView.findViewById(R.id.textCifrao);

        }
    }
}
