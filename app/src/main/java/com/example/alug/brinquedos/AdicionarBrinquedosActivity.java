package com.example.alug.brinquedos;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.alug.R;
import com.example.alug.helperBrinquedo.BrinquedoDAO;
import com.example.alug.model.Brinquedo;
import com.google.android.material.textfield.TextInputEditText;

public class AdicionarBrinquedosActivity extends AppCompatActivity {

    private Button buttonSalvar;
    private TextInputEditText textNome;
    private EditText textValor;
    private Brinquedo brinquedoAtual;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adicionar_brinquedos);

        textNome = findViewById(R.id.textInputNome);
        textValor = findViewById(R.id.editTextValor);
        buttonSalvar = findViewById(R.id.buttonSalvar);

        //Recuperar brinquedo para edição
        brinquedoAtual = (Brinquedo) getIntent().getSerializableExtra("brinquedoSelecionado");

        //Config caixa de texto
        if (brinquedoAtual != null){
            textNome.setText(brinquedoAtual.getNomeBrinquedo());
            textValor.setText(brinquedoAtual.getPrecoBrinquedo());
        }


        buttonSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                BrinquedoDAO brinquedoDAO = new BrinquedoDAO(getApplicationContext());

                String nomeBrinquedo = textNome.getText().toString();
                String precoBrinquedo = textValor.getText().toString();

                if (brinquedoAtual != null){//editar
                    if (!nomeBrinquedo.isEmpty() && !precoBrinquedo.isEmpty()){
                        Brinquedo brinquedo = new Brinquedo();
                        brinquedo.setNomeBrinquedo(nomeBrinquedo);
                        brinquedo.setPrecoBrinquedo(precoBrinquedo);
                        brinquedo.setId(brinquedoAtual.getId());

                        //Atualizar no banco
                        if (brinquedoDAO.atualizar(brinquedo)){
                            finish();
                            Toast.makeText(getApplicationContext(),"Sucesso ao atualizar brinquedo", Toast.LENGTH_SHORT).show();
                        }else{
                            Toast.makeText(getApplicationContext(),"Erro ao atualizar brinquedo", Toast.LENGTH_SHORT).show();
                        }
                    }

                }else{//Salvar
                    if (!nomeBrinquedo.isEmpty() && !precoBrinquedo.isEmpty()){
                        Brinquedo brinquedo = new Brinquedo();
                        brinquedo.setNomeBrinquedo(nomeBrinquedo);
                        brinquedo.setPrecoBrinquedo(precoBrinquedo);

                        if (brinquedoDAO.salvar(brinquedo)){
                            finish();
                            Toast.makeText(getApplicationContext(),"Sucesso ao salvar brinquedo", Toast.LENGTH_SHORT).show();
                        }else{
                            Toast.makeText(getApplicationContext(),"Erro ao salvar brinquedo", Toast.LENGTH_SHORT).show();
                        }
                    }else{
                        Toast.makeText(getApplicationContext(),"Preencha todos os campos", Toast.LENGTH_LONG).show();
                    }
                }
            }
        });
    }

}