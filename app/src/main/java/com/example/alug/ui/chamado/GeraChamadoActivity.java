package com.example.alug.ui.chamado;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;

import com.example.alug.R;
import com.example.alug.model.Chamado;

public class GeraChamadoActivity extends AppCompatActivity {



    private TextView nome;
    private TextView endereco;
    private TextView contato;
    private TextView dataEvento;
    private TextView horaInicial;
    private TextView horaFinal;
    private TextView dataVencimento;
    private TextView valorTotal;
    private Chamado chamadoAtual;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gera_chamado);

        nome = findViewById(R.id.textViewNomePDF);
        endereco = findViewById(R.id.textViewEnderecoCliente);
        contato = findViewById(R.id.textViewContatoCliente);
        dataEvento = findViewById(R.id.textViewDataEvento);
        horaInicial = findViewById(R.id.textViewHoraInicial);
        horaFinal = findViewById(R.id.textViewHoraFinal);
        dataVencimento = findViewById(R.id.textViewDataVencimento);
        valorTotal = findViewById(R.id.textViewValorTotal);

        chamadoAtual = (Chamado) getIntent().getSerializableExtra("chamadoSelecionado");

        if (chamadoAtual != null){
            nome.setText(chamadoAtual.getNomeCliente());
            endereco.setText(chamadoAtual.getEndereco());
            contato.setText(chamadoAtual.getTelefone());
            dataEvento.setText(chamadoAtual.getData());
            horaInicial.setText(chamadoAtual.getHoraInicio());
            horaFinal.setText(chamadoAtual.getHoraFim());
            dataVencimento.setText(chamadoAtual.getDataVencimento());
            valorTotal.setText(chamadoAtual.getValorTotal().toString());
        }
    }
}