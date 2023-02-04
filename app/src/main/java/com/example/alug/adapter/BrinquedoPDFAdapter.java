package com.example.alug.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alug.R;
import com.example.alug.model.ItemChamado;

import java.text.DecimalFormat;
import java.util.List;

public class BrinquedoPDFAdapter extends RecyclerView.Adapter<BrinquedoPDFAdapter.MyViewHolder> {

    private List<ItemChamado> listaBrinquedoPDF;
    private String qtdString;

    public BrinquedoPDFAdapter(List<ItemChamado> listaBrinquedoPDF) {
        this.listaBrinquedoPDF = listaBrinquedoPDF;
    }


    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View brinquedoPDF = LayoutInflater.from(parent.getContext()).inflate(R.layout.brinquedo_pdf_adapter, parent, false);

        return new MyViewHolder(brinquedoPDF);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        DecimalFormat format = new DecimalFormat("0.#");
        ItemChamado itemPDF = listaBrinquedoPDF.get(position);
        holder.nome.setText(itemPDF.getNomeBrinquedo());
        holder.valor.setText(format.format(itemPDF.getPrecoBrinquedo()));
        qtdString = String.valueOf(itemPDF.getQtdBrinquedo());
        holder.qtd.setText(qtdString);
    }


    @Override
    public int getItemCount() {
        return this.listaBrinquedoPDF.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder{
        TextView nome;
        TextView valor;
        TextView qtd;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            nome = itemView.findViewById(R.id.textNomePDF);
            valor = itemView.findViewById(R.id.textValorPDF);
            qtd = itemView.findViewById(R.id.textQtdPDF);
        }
    }
}
