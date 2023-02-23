package com.example.alug.chamado;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.example.alug.MainActivity;
import com.example.alug.R;
import com.example.alug.helper.ChamadoDAO;
import com.example.alug.model.Chamado;
import com.example.alug.ui.chamado.GeraChamadoActivity;
import com.google.android.material.textfield.TextInputEditText;

import java.text.DecimalFormat;

public class EditarChamadoActivity extends AppCompatActivity {

    private Button buttonSalvar;
    private TextInputEditText textNome;
    private TextInputEditText textEndereco;
    private TextInputEditText textTelefone;
    private TextInputEditText textComplemento;
    private EditText textDataEvento;
    private EditText textHoraInicio;
    private EditText textHoraFim;
    private EditText textDataVencimento;
    private EditText textMonitores;
    private EditText textValorTransporte;
    private EditText textDesconto;

    private Chamado chamadoAtual;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_chamado);

        DecimalFormat format = new DecimalFormat("0.#");

        buttonSalvar = findViewById(R.id.btnSalvarChamado);
        textNome = findViewById(R.id.editTextNomeClienteE);
        textEndereco = findViewById(R.id.editTextEnderecoE);
        textTelefone = findViewById(R.id.editTextContatoE);
        textComplemento = findViewById(R.id.editTextComplementoE);
        textDataEvento = findViewById(R.id.editTextDataE);
        textHoraInicio = findViewById(R.id.editTextHoraInicioE);
        textHoraFim = findViewById(R.id.editTextHoraFinalE);
        textDataVencimento = findViewById(R.id.editTextDataVencimentoE);
        textMonitores = findViewById(R.id.editTextMonitoresE);
        textValorTransporte = findViewById(R.id.editTextValorTransporteE);
        textDesconto = findViewById(R.id.editTextDescontoE);

        chamadoAtual = (Chamado) getIntent().getSerializableExtra("chamadoAtual");

        if (chamadoAtual != null){
            textNome.setText(chamadoAtual.getNomeCliente());
            textEndereco.setText(chamadoAtual.getEndereco());
            textTelefone.setText(chamadoAtual.getTelefone());
            textComplemento.setText(chamadoAtual.getComplemento());
            textDataEvento.setText(chamadoAtual.getData());
            textHoraInicio.setText(chamadoAtual.getHoraInicio());
            textHoraFim.setText(chamadoAtual.getHoraFim());
            textDataVencimento.setText(chamadoAtual.getDataVencimento());
            textMonitores.setText(chamadoAtual.getNumeroMonitores());
            textValorTransporte.setText(format.format(chamadoAtual.getValorTransporte()));
            textDesconto.setText(format.format(chamadoAtual.getDesconto()));
        }

        buttonSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ChamadoDAO chamadoDAO = new ChamadoDAO(getApplicationContext());

                String nomeCliente = textNome.getText().toString();
                String enderecoCliente = textEndereco.getText().toString();
                String telefoneCliente = textTelefone.getText().toString();
                String complementoCliente = textComplemento.getText().toString();
                String dataEventoCliente = textDataEvento.getText().toString();
                String horaInicialCliente = textHoraInicio.getText().toString();
                String horaFinalCliente = textHoraFim.getText().toString();
                String dataVencimentoCliente = textDataVencimento.getText().toString();
                String monitoresCliente = textMonitores.getText().toString();
                String valorTransporteCliente = textValorTransporte.getText().toString();
                String descontoCliente = textDesconto.getText().toString();
                String valorTotal = chamadoAtual.getValorTotal().toString();
                if (descontoCliente.isEmpty()){
                    descontoCliente = "0";
                }

                if (chamadoAtual != null) {
                    if (!nomeCliente.isEmpty() && !enderecoCliente.isEmpty() && !telefoneCliente.isEmpty() && !complementoCliente.isEmpty() &&
                            !dataEventoCliente.isEmpty() && !horaInicialCliente.isEmpty() && !horaFinalCliente.isEmpty() && !dataVencimentoCliente.isEmpty() &&
                            !monitoresCliente.isEmpty() && !valorTransporteCliente.isEmpty()) {

                        Chamado chamado = new Chamado();
                        chamado.setNomeCliente(nomeCliente);
                        chamado.setEndereco(enderecoCliente);
                        chamado.setTelefone(telefoneCliente);
                        chamado.setComplemento(complementoCliente);
                        chamado.setData(dataEventoCliente);
                        chamado.setHoraInicio(horaInicialCliente);
                        chamado.setHoraFim(horaFinalCliente);
                        chamado.setDataVencimento(dataVencimentoCliente);
                        chamado.setNumeroMonitores(monitoresCliente);
                        chamado.setValorTransporte(Double.valueOf(valorTransporteCliente));
                        chamado.setValorTotal(Double.valueOf(valorTotal));
                        chamado.setDesconto(Double.valueOf(descontoCliente));
                        chamado.setId(chamadoAtual.getId());


                        if (chamadoDAO.atualizar(chamado)) {
                            finish();
                            Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                            startActivity(intent);

                            Toast.makeText(getApplicationContext(), "Sucesso ao atualizar chamado", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(getApplicationContext(), "Erro ao atualizar chamado", Toast.LENGTH_SHORT).show();
                        }
                    }else{
                        Toast.makeText(EditarChamadoActivity.this, "Preencha todos os campos obrigatórios ", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

    }
}