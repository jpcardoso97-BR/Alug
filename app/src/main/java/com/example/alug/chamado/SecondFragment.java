package com.example.alug.chamado;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alug.R;
import com.example.alug.adapter.ListaBrinquedoChamadoAdapter;


import com.example.alug.databinding.FragmentSecondBinding;
import com.example.alug.helperBrinquedo.BrinquedoDAO;
import com.example.alug.model.Brinquedo;

import java.util.ArrayList;
import java.util.List;

public class SecondFragment extends Fragment {

    private FragmentSecondBinding binding;
    private List<Brinquedo> listaBrinquedo = new ArrayList<>();
    private ListaBrinquedoChamadoAdapter listaBrinquedoChamadoAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

      binding = FragmentSecondBinding.inflate(inflater, container, false);


      return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.buttonSecond.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                NavHostFragment.findNavController(SecondFragment.this)
                        .navigate(R.id.action_SecondFragment_to_FirstFragment);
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