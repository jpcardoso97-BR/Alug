package com.example.alug.ui.chamado;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.alug.adapter.BrinquedoAdapter;
import com.example.alug.adapter.ChamadoAdapter;
import com.example.alug.databinding.ContentMainBinding;
import com.example.alug.databinding.FragmentListaChamadoRecyclerBinding;
import com.example.alug.helper.ChamadoDAO;
import com.example.alug.helperBrinquedo.BrinquedoDAO;
import com.example.alug.helperBrinquedo.RecyclerItemClickListener;
import com.example.alug.model.Chamado;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;


public class ChamadoFragment extends Fragment {

    private FragmentListaChamadoRecyclerBinding binding;
    private List<Chamado> listaChamado = new ArrayList<>();
    private ChamadoAdapter chamadoAdapter;
    private Chamado chamadoSelecionado;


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

            }
        }));

       return root;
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

    @Override
    public void onStart() {
        carregarListaChamado();
        super.onStart();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}