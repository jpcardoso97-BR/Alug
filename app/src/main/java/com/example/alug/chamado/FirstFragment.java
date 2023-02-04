package com.example.alug.chamado;

import android.graphics.MaskFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.navigation.fragment.NavHostFragment;

import com.example.alug.R;
import com.example.alug.databinding.FragmentFirstBinding;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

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
                String textComplemento = binding.editTextComplemento.getText().toString();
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

                if (!textNomeCliente.isEmpty() && !textEndereco.isEmpty() && !textComplemento.isEmpty() && !textContato.isEmpty() && !textData.isEmpty() && !textHoraInicial.isEmpty()
                && !textHoraFinal.isEmpty() && !textDataVencimento.isEmpty() && !textNumeroMonitores.isEmpty() && !textValorTransporte.isEmpty()){
                    bundle.putString("nomeCliente", textNomeCliente);
                    bundle.putString("endereco", textEndereco);
                    bundle.putString("complemento", textComplemento);
                    bundle.putString("contato", textContato);
                    bundle.putString("data", textData);
                    bundle.putString("horaInicial", textHoraInicial);
                    bundle.putString("horaFinal", textHoraFinal);
                    bundle.putString("dataVencimento", textDataVencimento);
                    bundle.putString("numeroMonitores", textNumeroMonitores);
                    bundle.putString("valorTransporte", textValorTransporte);
                    bundle.putString("desconto", textDesconto);

                    NavHostFragment.findNavController(FirstFragment.this).navigate(R.id.action_FirstFragment_to_SecondFragment, bundle);

                }else{
                    Toast.makeText(getContext(), "Preencha todos os campos", Toast.LENGTH_LONG).show();
                }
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