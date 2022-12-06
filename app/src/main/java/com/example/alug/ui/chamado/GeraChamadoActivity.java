package com.example.alug.ui.chamado;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.pdf.PdfDocument;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.alug.R;
import com.example.alug.adapter.BrinquedoPDFAdapter;
import com.example.alug.helperItemChamado.ItemChamadoDAO;
import com.example.alug.model.Chamado;
import com.example.alug.model.ItemChamado;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GeraChamadoActivity extends AppCompatActivity {

    private List<ItemChamado> listaBrinquedoPDF = new ArrayList<>();
    private BrinquedoPDFAdapter brinquedoPDFAdapter;

    private RecyclerView recyclerView;
    private int idChamado;
    private TextView nome;
    private TextView endereco;
    private TextView contato;
    private TextView dataEvento;
    private TextView horaInicial;
    private TextView horaFinal;
    private TextView dataVencimento;
    private TextView valorTotal;
    private Button buttonGeraPDF;
    private Chamado chamadoAtual;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gera_chamado);

        recyclerView = findViewById(R.id.recyclerViewPDF);

        nome = findViewById(R.id.textViewNomePDF);
        endereco = findViewById(R.id.textViewEnderecoCliente);
        contato = findViewById(R.id.textViewContatoCliente);
        dataEvento = findViewById(R.id.textViewDataEvento);
        horaInicial = findViewById(R.id.textViewHoraInicial);
        horaFinal = findViewById(R.id.textViewHoraFinal);
        dataVencimento = findViewById(R.id.textViewDataVencimento);
        valorTotal = findViewById(R.id.textViewValorTotal);
        buttonGeraPDF = findViewById(R.id.btnGeraPDF);

        chamadoAtual = (Chamado) getIntent().getSerializableExtra("chamadoSelecionado");

        if (chamadoAtual != null){
            idChamado = Math.toIntExact(chamadoAtual.getId());
            nome.setText(chamadoAtual.getNomeCliente());
            endereco.setText(chamadoAtual.getEndereco());
            contato.setText(chamadoAtual.getTelefone());
            dataEvento.setText(chamadoAtual.getData());
            horaInicial.setText(chamadoAtual.getHoraInicio());
            horaFinal.setText(chamadoAtual.getHoraFim());
            dataVencimento.setText(chamadoAtual.getDataVencimento());
            valorTotal.setText(chamadoAtual.getValorTotal().toString());
            carregarBrinquedoPDF();
        }

        buttonGeraPDF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                geraPDF();
            }
        });
    }

    public void carregarBrinquedoPDF(){
        ItemChamadoDAO itemChamadoDAO = new ItemChamadoDAO(getApplicationContext());

        listaBrinquedoPDF = itemChamadoDAO.listarBrinquedoPDF(idChamado);

        brinquedoPDFAdapter = new BrinquedoPDFAdapter(listaBrinquedoPDF);

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new DividerItemDecoration(getApplicationContext(), LinearLayoutManager.HORIZONTAL));
        recyclerView.setAdapter(brinquedoPDFAdapter);
    }

    public void geraPDF(){
        //Criar documento para gerar PDF
        PdfDocument pdfDocument = new PdfDocument();

        //Especifica detalhes da pagina
        PdfDocument.PageInfo detalhesDaPagina = new PdfDocument.PageInfo.Builder(500, 600, 1).create();

        //Cria a pagina
        PdfDocument.Page novaPagina = pdfDocument.startPage(detalhesDaPagina);

        Canvas canvas = novaPagina.getCanvas();

        Paint corDoTexto = new Paint();
        corDoTexto.setColor(Color.BLACK);

        canvas.drawText(nome.getText().toString(), 105, 100, corDoTexto);

        //Finaliza pagina
        pdfDocument.finishPage(novaPagina);

        //Selecionar diretorio para o PDF
        String targetPDF = "/sdcard/downloads/pdfAlugMais";
        File filePath = new File(targetPDF);
    }

}