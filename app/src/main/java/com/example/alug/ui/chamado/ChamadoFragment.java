package com.example.alug.ui.chamado;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.alug.R;
import com.example.alug.adapter.ChamadoAdapter;
import com.example.alug.databinding.FragmentListaChamadoRecyclerBinding;
import com.example.alug.helper.ChamadoDAO;
import com.example.alug.helperBrinquedo.RecyclerItemClickListener;
import com.example.alug.helperItemChamado.ItemChamadoDAO;
import com.example.alug.model.Chamado;
import com.example.alug.model.ItemChamado;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;


public class ChamadoFragment extends Fragment {

    private FragmentListaChamadoRecyclerBinding binding;
    private List<Chamado> listaChamado = new ArrayList<>();
    private List<ItemChamado> listaItemChamado = new ArrayList<>();
    private ChamadoAdapter chamadoAdapter;

    private Chamado chamadoSelecionado;
    private ItemChamado itemChamadoSelecionado;

    public View onCreateView(@NonNull LayoutInflater inflater,
                            ViewGroup container, Bundle savedInstanceState) {

       binding = FragmentListaChamadoRecyclerBinding.inflate(inflater, container, false);
       View root = binding.getRoot();


        //Adicionar evento de click
        binding.recyclerViewChamado.addOnItemTouchListener(new RecyclerItemClickListener(getContext(), binding.recyclerViewChamado, new RecyclerItemClickListener.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            }

            @Override
            public void onItemClick(View view, int position) {
                chamadoSelecionado = listaChamado.get(position);

                //Enviar dados para a proxima tela
                Intent intent = new Intent(getContext(), GeraChamadoActivity.class);
                intent.putExtra("chamadoSelecionado", chamadoSelecionado);
                startActivity(intent);
            }

            @Override
            public void onLongItemClick(View view, int position) {
                //Apaga chamado
                chamadoSelecionado = listaChamado.get(position);
                int idchamado = Math.toIntExact(chamadoSelecionado.getId());


                AlertDialog.Builder dialog = new AlertDialog.Builder(getContext());

                //Config titulo da mensagem
                dialog.setTitle("Confirmar exclusão");
                dialog.setMessage("Deseja excluir:  " + chamadoSelecionado.getNomeCliente());

                dialog.setPositiveButton("Sim", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        ChamadoDAO chamadoDAO = new ChamadoDAO(getContext());
                        ItemChamadoDAO itemChamadoDAO = new ItemChamadoDAO(getContext());

                        if (chamadoDAO.deletar(chamadoSelecionado)){
                            itemChamadoDAO.deletar(idchamado);
                            carregarListaChamado();
                            Toast.makeText(getContext(), "Sucesso ao excluir o chamado", Toast.LENGTH_SHORT).show();
                        }else{
                            Toast.makeText(getContext(), "Erro ao excluir o chamado", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

                dialog.setNegativeButton("Não", null);

                //Exibir dialog
                dialog.create();
                dialog.show();
            }
        }));



       return root;
   }

   public void pesquisarChamado(String texto){
       List<Chamado>listapesquisachamado = new ArrayList<>();

       for (Chamado chamado : listaChamado){

           String nome = chamado.getNomeCliente();

           if (nome.contains(texto)){
               listapesquisachamado.add(chamado);
           }
       }

       chamadoAdapter = new ChamadoAdapter(listapesquisachamado);
       RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getContext());
       binding.recyclerViewChamado.setLayoutManager(layoutManager);
       binding.recyclerViewChamado.setHasFixedSize(true);
       binding.recyclerViewChamado.addItemDecoration(new DividerItemDecoration(getContext(), LinearLayout.HORIZONTAL));
       binding.recyclerViewChamado.setAdapter(chamadoAdapter);
       //chamadoAdapter.notifyDataSetChanged();
   }

    public void carregarListaChamado(){
        ChamadoDAO chamadoDAO = new ChamadoDAO(getContext());
        listaChamado = chamadoDAO.listar();

        chamadoAdapter= new ChamadoAdapter(listaChamado);

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getContext());
        binding.recyclerViewChamado.setLayoutManager(layoutManager);
        binding.recyclerViewChamado.setHasFixedSize(true);
        binding.recyclerViewChamado.addItemDecoration(new DividerItemDecoration(getContext(), LinearLayout.HORIZONTAL));
        binding.recyclerViewChamado.setAdapter(chamadoAdapter);
    }


    public void carregarListaItemChamado(){
        ItemChamadoDAO itemChamadoDAO = new ItemChamadoDAO(getContext());
        listaItemChamado = itemChamadoDAO.listarItemChamado();
    }

    @Override
    public void onStart() {
        carregarListaChamado();
        carregarListaItemChamado();
        super.onStart();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}