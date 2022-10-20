package com.example.alug.ui.gallery;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alug.adapter.BrinquedoAdapter;
import com.example.alug.brinquedos.AdicionarBrinquedosActivity;
import com.example.alug.databinding.FragmentGalleryBinding;
import com.example.alug.helper.DbHelper;
import com.example.alug.helperBrinquedo.BrinquedoDAO;
import com.example.alug.helperBrinquedo.RecyclerItemClickListener;
import com.example.alug.model.Brinquedo;

import java.util.ArrayList;
import java.util.List;

public class GalleryFragment extends Fragment {

    private FragmentGalleryBinding binding;
    private List<Brinquedo> listaBrinquedo = new ArrayList<>();
    private BrinquedoAdapter brinquedoAdapter;
    private Brinquedo brinquedoSelecionado;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentGalleryBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        //Adicionar evento de click

        binding.recyclerViewBrinquedo.addOnItemTouchListener(new RecyclerItemClickListener(getContext(), binding.recyclerViewBrinquedo, new RecyclerItemClickListener.OnItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {
                //Recuperar brinquedo para edição
                Brinquedo brinquedoSelecionado = listaBrinquedo.get(position);

                //Enviar tarefa para a proxima tela
                Intent intent = new Intent(getContext(), AdicionarBrinquedosActivity.class);
                intent.putExtra("brinquedoSelecionado", brinquedoSelecionado);
                startActivity(intent);

            }

            @Override
            public void onLongItemClick(View view, int position) {
                //Recuperar brinquedo para deletar
                brinquedoSelecionado = listaBrinquedo.get(position);


                AlertDialog.Builder dialog = new AlertDialog.Builder(getContext());

                //Config titulo da mensagem
                dialog.setTitle("Confirmar exclusão");
                dialog.setMessage("Deseja excluir:  " + brinquedoSelecionado.getNomeBrinquedo());

                dialog.setPositiveButton("Sim", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        BrinquedoDAO brinquedoDAO = new BrinquedoDAO(getContext());
                        if (brinquedoDAO.deletar(brinquedoSelecionado)){
                            carregarListaBrinquedo();
                            Toast.makeText(getContext(), "Sucesso ao excluir o brinquedo", Toast.LENGTH_SHORT).show();
                        }else{
                            Toast.makeText(getContext(), "Erro ao excluir o brinquedo", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

                dialog.setNegativeButton("Não", null);

                //Exibir dialog
                dialog.create();
                dialog.show();
            }

            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

            }
        }));

        return root;
    }

    public void carregarListaBrinquedo(){
        BrinquedoDAO brinquedoDAO = new BrinquedoDAO(getContext());
        listaBrinquedo = brinquedoDAO.listarBrinquedo();

        brinquedoAdapter = new BrinquedoAdapter(listaBrinquedo);

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getContext());
        binding.recyclerViewBrinquedo.setLayoutManager(layoutManager);
        binding.recyclerViewBrinquedo.setHasFixedSize(true);
        binding.recyclerViewBrinquedo.addItemDecoration(new DividerItemDecoration(getContext(), LinearLayout.HORIZONTAL));
        binding.recyclerViewBrinquedo.setAdapter(brinquedoAdapter);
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