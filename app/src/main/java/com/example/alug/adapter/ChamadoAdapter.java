package com.example.alug.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alug.R;
import com.example.alug.model.Chamado;

import java.text.DecimalFormat;
import java.util.List;

public class ChamadoAdapter extends RecyclerView.Adapter<ChamadoAdapter.MyViewHolder> {

    private List<Chamado> listaChamado;

    public ChamadoAdapter(List<Chamado> listaChamado) {
        this.listaChamado = listaChamado;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemList = LayoutInflater.from(parent.getContext()).inflate(R.layout.lista_chamado_adapter, parent, false);

        return new MyViewHolder(itemList);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        DecimalFormat format = new DecimalFormat("0.#");
        Chamado chamado = listaChamado.get(position);
        holder.nomeChamado.setText(chamado.getNomeCliente());
        holder.dataChamado.setText(chamado.getDataVencimento());
        holder.precoChamado.setText(format.format(chamado.getValorTotal()));
        holder.idChamado.setText(format.format(chamado.getId()));
    }


    @Override
    public int getItemCount() {
        return this.listaChamado.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{

        TextView nomeChamado;
        TextView dataChamado;
        TextView precoChamado;
        TextView idChamado;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            nomeChamado = itemView.findViewById(R.id.textNomeChamado);
            dataChamado = itemView.findViewById(R.id.textDataChamado);
            precoChamado = itemView.findViewById(R.id.textPrecoChamado);
            idChamado = itemView.findViewById(R.id.textIdChamado);

        }
    }
}
