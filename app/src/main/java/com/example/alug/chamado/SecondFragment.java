package com.example.alug.chamado;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alug.MainActivity;
import com.example.alug.adapter.ListaBrinquedoChamadoAdapter;


import com.example.alug.databinding.FragmentSecondBinding;
import com.example.alug.helper.ChamadoDAO;
import com.example.alug.helperBrinquedo.BrinquedoDAO;
import com.example.alug.helperBrinquedo.RecyclerItemClickListener;
import com.example.alug.helperItemChamado.ItemChamadoDAO;
import com.example.alug.model.Brinquedo;
import com.example.alug.model.Chamado;
import com.example.alug.model.ItemChamado;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class SecondFragment extends Fragment {

    private FragmentSecondBinding binding;
    private List<Brinquedo> listaBrinquedo = new ArrayList<>();
    private List<ItemChamado> listaItemChamado = new ArrayList<>();
    private ListaBrinquedoChamadoAdapter listaBrinquedoChamadoAdapter;
    String textNomeCliente;
    String textEndereco;
    String textComplemento;
    String textContato;
    String textData;
    String textHoraInicial;
    String textHoraFinal;
    String textDataVencimento;
    String textNumeroMonitores;
    String textValorTransporte;
    String textDesconto;
    Double valorTotal = 0.0;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

      binding = FragmentSecondBinding.inflate(inflater, container, false);
      //Recuperação dos dados do bundle
      Bundle bundle = new Bundle();
      bundle = getArguments();
      textNomeCliente = bundle.getString("nomeCliente");
      textEndereco = bundle.getString("endereco");
      textComplemento = bundle.getString("complemento");
      textContato = bundle.getString("contato");
      textData = bundle.getString("data");
      textHoraInicial = bundle.getString("horaInicial");
      textHoraFinal = bundle.getString("horaFinal");
      textDataVencimento = bundle.getString("dataVencimento");
      textNumeroMonitores = bundle.getString("numeroMonitores");
      textValorTransporte = bundle.getString("valorTransporte");
      textDesconto = bundle.getString("desconto");


      binding.recyclerListaBrinquedoChamado.addOnItemTouchListener(new RecyclerItemClickListener(getContext(), binding.recyclerListaBrinquedoChamado, new RecyclerItemClickListener.OnItemClickListener() {
          @Override
          public void onItemClick(View view, int position) {
              //recupera o item da lista
              AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
              builder.setTitle("Quantidade");
              builder.setMessage("Digite a quantidade");

              EditText editquantidade = new EditText(getContext());
              editquantidade.setInputType(InputType.TYPE_CLASS_NUMBER);
              editquantidade.setText("1");

              builder.setView(editquantidade);


              builder.setPositiveButton("Confirmar", new DialogInterface.OnClickListener() {
                  @Override
                  public void onClick(DialogInterface dialog, int which) {
                      int quantidade = Integer.parseInt((editquantidade.getText().toString()));

                      Brinquedo itemBrinquedo = listaBrinquedo.get(position);
                        ItemChamado itemChamado = new ItemChamado();
                        itemChamado.setNomeBrinquedo(itemBrinquedo.getNomeBrinquedo());
                        itemChamado.setIdBrinquedo(itemBrinquedo.getId());
                        itemChamado.setPrecoBrinquedo(Double.parseDouble(itemBrinquedo.getPrecoBrinquedo()));
                        itemChamado.setQtdBrinquedo(quantidade);


                        listaItemChamado.add(itemChamado);
                        
                        valorTotal = valorTotal + (itemChamado.getPrecoBrinquedo() * quantidade);
                       /* valorTotal = Double.valueOf(valorTotal + textValorTransporte);
                        if (textDesconto != null){
                            valorTotal = Double.valueOf(valorTotal + textDesconto);
                        }*/

                      Toast.makeText(getContext(), itemBrinquedo.getNomeBrinquedo() + " selecionado", Toast.LENGTH_SHORT).show();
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
          public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

          }
      }));

      return binding.getRoot();
    }


    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.buttonSecond.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View view) {
                ChamadoDAO chamadoDAO = new ChamadoDAO(getContext());
                ItemChamadoDAO itemChamadoDAO = new ItemChamadoDAO(getContext());


                if(!textNomeCliente.isEmpty() && !textContato.isEmpty() && !textEndereco.isEmpty() && !textComplemento.isEmpty() && !textData.isEmpty()
               && !textHoraInicial.isEmpty() && !textHoraFinal.isEmpty() && !textDataVencimento.isEmpty() && !textNumeroMonitores.isEmpty() && !textValorTransporte.isEmpty()){
                   Chamado chamado = new Chamado();
                   chamado.setNomeCliente(textNomeCliente);
                   chamado.setTelefone(textContato);
                   chamado.setEndereco(textEndereco);
                   chamado.setComplemento(textComplemento);
                   chamado.setData(textData);
                   chamado.setHoraInicio(textHoraInicial);
                   chamado.setHoraFim(textHoraFinal);
                   chamado.setDataVencimento(textDataVencimento);
                   chamado.setValorTotal(valorTotal);
                   chamado.setNumeroMonitores(textNumeroMonitores);
                   chamado.setValorTransporte(Double.valueOf(textValorTransporte));
                   chamado.setDesconto(Double.valueOf(textDesconto));

                   if (!listaItemChamado.isEmpty()) {

                       if (chamadoDAO.salvar(chamado)) {
                           Toast.makeText(getContext(), "Sucesso ao salvar chamado", Toast.LENGTH_SHORT).show();
                           FragmentActivity act = getActivity();
                           startActivity(new Intent(act, MainActivity.class));
                       }

                       int idChamado = chamadoDAO.getIDChamado();
                       listaItemChamado.forEach(itemChamado -> {
                           itemChamado.setIdChamado(idChamado);
                           itemChamadoDAO.salvar(itemChamado);
                       });

                   }else{
                       Toast.makeText(getContext(), "Adicione um brinquedo", Toast.LENGTH_LONG).show();
                   }
               }
            }
        });
    }


    public void carregarListaBrinquedo(){
        BrinquedoDAO brinquedoDAO = new BrinquedoDAO(getContext());
        listaBrinquedo = brinquedoDAO.listarBrinquedo();

        listaBrinquedoChamadoAdapter = new ListaBrinquedoChamadoAdapter(listaBrinquedo);

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getContext());
        binding.recyclerListaBrinquedoChamado.setLayoutManager(layoutManager);
        binding.recyclerListaBrinquedoChamado.setHasFixedSize(true);
        binding.recyclerListaBrinquedoChamado.addItemDecoration(new DividerItemDecoration(getContext(), LinearLayout.HORIZONTAL));
        binding.recyclerListaBrinquedoChamado.setAdapter(listaBrinquedoChamadoAdapter);
    }


    @Override
    public void onStart() {
        carregarListaBrinquedo();
        super.onStart();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}