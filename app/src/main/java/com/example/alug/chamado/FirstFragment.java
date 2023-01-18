package com.example.alug.chamado;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.navigation.fragment.NavHostFragment;

import com.example.alug.R;
import com.example.alug.databinding.FragmentFirstBinding;

public class FirstFragment extends Fragment {

private FragmentFirstBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
      binding = FragmentFirstBinding.inflate(inflater, container, false);

        binding.buttonFirst.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Bundle bundle = new Bundle();
                String textNomeCliente = binding.editTextNomeCliente.getText().toString();
                String textEndereco = binding.editTextEndereco.getText().toString();
                String textContato = binding.editTextContato.getText().toString();
                String textData = binding.editTextData.getText().toString();
                String textHoraInicial = binding.editTextHoraInicio.getText().toString();
                String textHoraFinal = binding.editTextHoraFinal.getText().toString();
                String textDataVencimento = binding.editTextDataVencimento.getText().toString();
                String textNumeroMonitores = binding.editTextMonitores.getText().toString();
                String textValorTransporte = binding.editTextValorTransporte.getText().toString();
                String textDesconto = binding.editTextDesconto.getText().toString();
                if (textDesconto.isEmpty()){
                    textDesconto = "0";
                }

                bundle.putString("nomeCliente", textNomeCliente);
                bundle.putString("endereco", textEndereco);
                bundle.putString("contato", textContato);
                bundle.putString("data", textData);
                bundle.putString("horaInicial", textHoraInicial);
                bundle.putString("horaFinal", textHoraFinal);
                bundle.putString("dataVencimento", textDataVencimento);
                bundle.putString("numeroMonitores", textNumeroMonitores);
                bundle.putString("valorTransporte", textValorTransporte);
                bundle.putString("desconto", textDesconto);

                NavHostFragment.findNavController(FirstFragment.this).navigate(R.id.action_FirstFragment_to_SecondFragment, bundle);
            }
        });


      return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);



    }

@Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}