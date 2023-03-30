package com.example.alug.chamado;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.alug.MainActivity;
import com.example.alug.R;
import com.example.alug.adapter.BrinquedoAdapter;
import com.example.alug.adapter.ListaBrinquedoChamadoAdapter;
import com.example.alug.helper.ChamadoDAO;
import com.example.alug.helperBrinquedo.BrinquedoDAO;
import com.example.alug.helperBrinquedo.RecyclerItemClickListener;
import com.example.alug.helperItemChamado.ItemChamadoDAO;
import com.example.alug.model.Brinquedo;
import com.example.alug.model.Chamado;
import com.example.alug.model.ItemChamado;

import java.util.ArrayList;
import java.util.List;

public class AddBrinquedosChamadoActivity extends AppCompatActivity {

    private List<Brinquedo> listaBrinquedo = new ArrayList<>();

    private List<ItemChamado> listaItemChamado = new ArrayList<>();
    private ListaBrinquedoChamadoAdapter listaBrinquedoChamadoAdapter;
    private RecyclerView recyclerViewAddBrinquedo;
    private String numeroBrinquedo;

    private String idChamado;
    private int qtdBrinquedo;
    Double valorTotal = 0.0;

    private Button btnSalvarBrinquedos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_brinquedos_chamado);

        recyclerViewAddBrinquedo = findViewById(R.id.recyclerViewAddBrinquedos);

        btnSalvarBrinquedos = findViewById(R.id.btnAddBrinquedoChamado);

        numeroBrinquedo = (String) getIntent().getSerializableExtra("ListaBrinquedo");

        idChamado = (String) getIntent().getSerializableExtra("idChamado");

        valorTotal = (double) getIntent().getSerializableExtra("valorTotal");

        qtdBrinquedo = Integer.parseInt(numeroBrinquedo);

        carregarListaBrinquedo();

        recyclerViewAddBrinquedo.addOnItemTouchListener(new RecyclerItemClickListener(getApplicationContext(), recyclerViewAddBrinquedo, new RecyclerItemClickListener.OnItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {
                //recupera o item da lista
                AlertDialog.Builder builder = new AlertDialog.Builder(AddBrinquedosChamadoActivity.this);
                builder.setTitle("Quantidade");
                builder.setMessage("Digite a quantidade");

                EditText editquantidade = new EditText(getApplicationContext());
                editquantidade.setInputType(InputType.TYPE_CLASS_NUMBER);
                editquantidade.setText("1");

                builder.setView(editquantidade);

                builder.setPositiveButton("Confirmar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        int quantidade = Integer.parseInt((editquantidade.getText().toString()));

                        Brinquedo itemBrinquedo = listaBrinquedo.get(position);
                        ItemChamado itemChamado = new ItemChamado();
                        itemChamado.setNomeBrinquedo(itemBrinquedo.getNomeBrinquedo());
                        itemChamado.setIdBrinquedo(itemBrinquedo.getId());
                        itemChamado.setPrecoBrinquedo(Double.parseDouble(itemBrinquedo.getPrecoBrinquedo()));
                        itemChamado.setQtdBrinquedo(quantidade);
                        qtdBrinquedo = qtdBrinquedo + 1;

                        if (qtdBrinquedo <= 7) {
                            listaItemChamado.add(itemChamado);
                            valorTotal = valorTotal + (itemChamado.getPrecoBrinquedo() * quantidade);
                            Toast.makeText(getApplicationContext(), itemBrinquedo.getNomeBrinquedo() + " selecionado", Toast.LENGTH_SHORT).show();

                        }else{
                            Toast.makeText(getApplicationContext(), "Limite máximo de brinquedos alcançado", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

                builder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                    }
                });

                AlertDialog dialog = builder.create();
                builder.show();
            }

            @Override
            public void onLongItemClick(View view, int position) {

            }

            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

            }
        }));

        btnSalvarBrinquedos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ItemChamadoDAO itemChamadoDAO = new ItemChamadoDAO(getApplicationContext());
                ChamadoDAO chamadoDAO = new ChamadoDAO(getApplicationContext());


                if (!listaItemChamado.isEmpty()){
                    int idChamadoFinal = Integer.parseInt(idChamado);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                        listaItemChamado.forEach(itemChamado -> {
                            itemChamado.setIdChamado(idChamadoFinal);
                            itemChamadoDAO.salvar(itemChamado);

                            Chamado chamado = new Chamado();
                            chamado.setValorTotal(valorTotal);
                            chamado.setId((long) idChamadoFinal);
                            chamadoDAO.atualizarValorTotal(chamado);
                    });
                    }
                }else{
                    Toast.makeText(getApplicationContext(), "Adicione um brinquedo", Toast.LENGTH_LONG).show();
                }
                Intent intent = new Intent(AddBrinquedosChamadoActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

    }

    public void carregarListaBrinquedo(){
        BrinquedoDAO brinquedoDAO = new BrinquedoDAO(getApplicationContext());
        listaBrinquedo = brinquedoDAO.listarBrinquedo();

        listaBrinquedoChamadoAdapter = new ListaBrinquedoChamadoAdapter(listaBrinquedo);

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        recyclerViewAddBrinquedo.setLayoutManager(layoutManager);
        recyclerViewAddBrinquedo.setHasFixedSize(true);
        recyclerViewAddBrinquedo.addItemDecoration(new DividerItemDecoration(getApplicationContext(), LinearLayout.HORIZONTAL));
        recyclerViewAddBrinquedo.setAdapter(listaBrinquedoChamadoAdapter);
    }
}