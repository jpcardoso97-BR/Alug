package com.example.alug.ui.gallery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alug.adapter.BrinquedoAdapter;
import com.example.alug.databinding.FragmentGalleryBinding;
import com.example.alug.helper.DbHelper;
import com.example.alug.helperBrinquedo.BrinquedoDAO;
import com.example.alug.model.Brinquedo;

import java.util.ArrayList;
import java.util.List;

public class GalleryFragment extends Fragment {

    private FragmentGalleryBinding binding;
    private List<Brinquedo> listaBrinquedo = new ArrayList<>();
    private BrinquedoAdapter brinquedoAdapter;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentGalleryBinding.inflate(inflater, container, false);
        View root = binding.getRoot();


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