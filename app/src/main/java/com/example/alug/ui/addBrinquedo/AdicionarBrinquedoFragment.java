package com.example.alug.ui.addBrinquedo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;


import com.example.alug.R;
import com.example.alug.databinding.FragmentAdicionarBrinquedoBinding;
import com.example.alug.helperBrinquedo.BrinquedoDAO;
import com.example.alug.model.Brinquedo;

public class AdicionarBrinquedoFragment extends Fragment {

    private FragmentAdicionarBrinquedoBinding binding;
    private Brinquedo brinquedoAtual;


    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentAdicionarBrinquedoBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        //Recuperar brinquedo para edição
        brinquedoAtual = (Brinquedo) getActivity().getIntent().getSerializableExtra("brinquedoSelecionado");


        //Config caixa de texto
        if (brinquedoAtual != null){
            binding.textInputNome.setText(brinquedoAtual.getNomeBrinquedo());
            binding.editTextValor2.setText(brinquedoAtual.getPrecoBrinquedo());
        }


        binding.buttonSalvar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                BrinquedoDAO brinquedoDAO = new BrinquedoDAO(getContext());

                String nomeBrinquedo = binding.textInputNome.getText().toString();
                String precoBrinquedo = binding.editTextValor2.getText().toString();

                if (brinquedoAtual != null){//editar
                    if (!nomeBrinquedo.isEmpty() && !precoBrinquedo.isEmpty()){
                        Brinquedo brinquedo = new Brinquedo();
                        brinquedo.setNomeBrinquedo(nomeBrinquedo);
                        brinquedo.setPrecoBrinquedo(precoBrinquedo);
                        brinquedo.setId(brinquedoAtual.getId());

                        //Atualizar no banco
                        if (brinquedoDAO.atualizar(brinquedo)){
                            Toast.makeText(getContext(),"Sucesso ao atualizar brinquedo", Toast.LENGTH_SHORT).show();
                        }else{
                            Toast.makeText(getContext(),"Erro ao atualizar brinquedo", Toast.LENGTH_SHORT).show();
                        }
                    }

                }else{//Salvar
                    if (!nomeBrinquedo.isEmpty() && !precoBrinquedo.isEmpty()){
                        Brinquedo brinquedo = new Brinquedo();
                        brinquedo.setNomeBrinquedo(nomeBrinquedo);
                        brinquedo.setPrecoBrinquedo(precoBrinquedo);

                        if (brinquedoDAO.salvar(brinquedo)){
                            binding.textInputNome.setText("");
                            binding.editTextValor2.setText("");

                            Toast.makeText(getContext(),"Sucesso ao salvar brinquedo", Toast.LENGTH_SHORT).show();
                        }else{
                            Toast.makeText(getContext(),"Erro ao salvar brinquedo", Toast.LENGTH_SHORT).show();
                        }
                    }else{
                        Toast.makeText(getContext(),"Preencha todos os campos", Toast.LENGTH_LONG).show();
                    }
                }
            }
        });


        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}