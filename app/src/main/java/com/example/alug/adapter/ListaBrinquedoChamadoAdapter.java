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
        Brinquedo brinquedo = listaBrinquedo.get(position);
        holder.nomeBrinquedo.setText(brinquedo.getNomeBrinquedo());
        holder.precoBrinquedo.setText(brinquedo.getPrecoBrinquedo());
    }


    @Override
    public int getItemCount() {
        return this.listaBrinquedo.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{

        TextView nomeBrinquedo;
        TextView precoBrinquedo;
        TextView qtdBrinquedo;
        Button add, menos;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            nomeBrinquedo = itemView.findViewById(R.id.textNomeBrinquedo);
            precoBrinquedo = itemView.findViewById(R.id.textPrecoBrinquedo);
            qtdBrinquedo = itemView.findViewById(R.id.textQuantidadeBrinquedo);


            add = itemView.findViewById(R.id.buttonAdd);
            menos = itemView.findViewById(R.id.buttonMenos);


            add.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String qtdString;
                    qtdInt = qtdInt + 1;
                    qtdString = String.valueOf(qtdInt);
                    qtdBrinquedo.setText(qtdString);
                }
            });

            menos.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String qtdString;
                    qtdInt = qtdInt - 1;
                    qtdString = String.valueOf(qtdInt);
                    qtdBrinquedo.setText(qtdString);
                }
            });


        }
    }
}
