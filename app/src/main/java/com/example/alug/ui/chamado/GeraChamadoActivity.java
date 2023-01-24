package com.example.alug.ui.chamado;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.pdf.PdfDocument;
import android.media.Image;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.alug.R;
import com.example.alug.adapter.BrinquedoPDFAdapter;
import com.example.alug.helperItemChamado.ItemChamadoDAO;
import com.example.alug.model.Chamado;
import com.example.alug.model.ItemChamado;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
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
    private TextView numeroMonitores;
    private TextView valorTransporte;
    private TextView desconto;
    private Button buttonGeraOrcamento;
    private Button buttonGeraContrato;
    private Chamado chamadoAtual;
    private ItemChamado brinquedoAtual;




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
        numeroMonitores = findViewById(R.id.textViewNumeroMonitores);
        valorTransporte = findViewById(R.id.textViewValorTransporte);
        desconto = findViewById(R.id.textViewDesconto);
        valorTotal = findViewById(R.id.textViewValorTotal);
        buttonGeraOrcamento = findViewById(R.id.btnGeraOrcamento);
        buttonGeraContrato = findViewById(R.id.btnGeraContrato);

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
            numeroMonitores.setText(chamadoAtual.getNumeroMonitores());
            valorTransporte.setText(chamadoAtual.getValorTransporte().toString());
            desconto.setText(chamadoAtual.getDesconto().toString());
            valorTotal.setText(chamadoAtual.getValorTotal().toString());
            carregarBrinquedoPDF();
        }

        //Permissão para ler e escrever na memoria
        String permissoes[] = new String[]{
                Manifest.permission.WRITE_EXTERNAL_STORAGE,
                Manifest.permission.READ_EXTERNAL_STORAGE,
        };

        Util.validate(this,17, permissoes);


        buttonGeraOrcamento.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                geraOrcamento();
            }
        });

        buttonGeraContrato.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                geraContrato();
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

    public void geraOrcamento(){
        //Criar documento para gerar PDF
        PdfDocument pdfDocument = new PdfDocument();

        //Especifica detalhes da pagina
        PdfDocument.PageInfo detalhesDaPagina = new PdfDocument.PageInfo.Builder(595, 842, 1).create();

        //Cria a pagina
        PdfDocument.Page novaPagina = pdfDocument.startPage(detalhesDaPagina);

        //Formatações
        Paint titulo1 = new Paint();
        titulo1.setTextAlign(Paint.Align.CENTER);
        titulo1.setTextSize(13);

        Paint corPreto = new Paint();
        corPreto.setColor(Color.BLACK);

        Paint titulo2 = new Paint();
        titulo2.setStyle(Paint.Style.FILL_AND_STROKE);
        titulo2.setTextSize(15);
        titulo2.setTextAlign(Paint.Align.CENTER);

        Paint tituloEvento = new Paint();
        tituloEvento.setTextSize(13);
        tituloEvento.setStyle(Paint.Style.FILL_AND_STROKE);

        Paint tituloEventoVermelho = new Paint();
        tituloEventoVermelho.setTextSize(13);
        tituloEventoVermelho.setStyle(Paint.Style.FILL_AND_STROKE);
        tituloEventoVermelho.setColor(Color.RED);

        Paint dadosBrink = new Paint();
        dadosBrink.setTextSize(10);

        //Bordas
        Canvas canvas = novaPagina.getCanvas();
        canvas.drawLine(20, 20, 575, 20, corPreto);
        canvas.drawLine(20, 20, 20, 822, corPreto);
        canvas.drawLine(20, 822, 575, 822, corPreto);
        canvas.drawLine(575, 20, 575, 822, corPreto);

        //Imagem


        //Titulos Iniciais
        canvas.drawText("ORÇAMENTO DE LOCAÇÃO DE BRINQUEDOS", 297, 35, titulo1);
        canvas.drawText("BRINK Pai D´égua - Locação de brinquedos para festa e eventos", 297, 70, titulo2);

        //Dados empresa
        canvas.drawText("End.:Rua do Una n.246 - Telegrafo", 25, 100, dadosBrink);
        canvas.drawText("CNPJ:25.331.843/0001-00", 25, 120, dadosBrink);
        canvas.drawText("Fone: 91-98132-8797", 25, 140, dadosBrink);
        canvas.drawText("E-mail: brinkpaidegua@gmail.com", 25, 160, dadosBrink);
        canvas.drawText("Instagram: @brinkapaidegua",25, 180, dadosBrink);
        canvas.drawText("Site: www.brinkpaidegua.com", 25, 200, dadosBrink);
        canvas.drawText("Fanpage: BRINK PaiD´égua", 25, 220, dadosBrink);
        canvas.drawLine(20, 225, 575, 225, corPreto);

        //Dados evento
        canvas.drawText("PEDIDO", 50, 247, tituloEvento);
        canvas.drawText(chamadoAtual.getId().toString(), 65, 275, corPreto);
        canvas.drawLine(125, 225, 125, 285, corPreto);

        canvas.drawText("DATA DO EVENTO", 155, 247, tituloEvento);
        canvas.drawText(chamadoAtual.getData(), 175, 275, corPreto);
        canvas.drawLine(290, 225, 290, 285, corPreto);

        canvas.drawText("INÍCIO", 345, 247, tituloEvento);
        canvas.drawText(chamadoAtual.getHoraInicio() + "h", 345, 275, corPreto);
        canvas.drawLine(435, 225, 435, 285, corPreto);

        canvas.drawText("TERMINO", 480, 247, tituloEvento);
        canvas.drawText(chamadoAtual.getHoraFim() + "h", 490, 275, corPreto);
        canvas.drawLine(20, 255, 575, 255, corPreto);

        canvas.drawText("NOME: " + chamadoAtual.getNomeCliente(), 25, 305, tituloEvento);
        canvas.drawLine(20, 315, 575, 315, corPreto);

        canvas.drawText("CONTATO: " + chamadoAtual.getTelefone(), 25, 335, tituloEvento);
        canvas.drawLine(20, 345, 575, 345, corPreto);

        canvas.drawLine(290,315, 290, 345, corPreto );
        canvas.drawText("VENCIMENTO DA PROPOSTA: " + chamadoAtual.getDataVencimento(), 295, 335, tituloEventoVermelho);

        canvas.drawText("ENDEREÇO: " + chamadoAtual.getEndereco(), 25, 365, tituloEvento);
        canvas.drawLine(20, 375, 575, 375, corPreto);

        canvas.drawText("DESCRIÇÃO", 100, 397, tituloEvento);
        canvas.drawLine(250, 375, 250, 413, corPreto);
        canvas.drawText("QTD", 270, 397, tituloEvento);
        canvas.drawLine(320, 375, 320, 413, corPreto);
        canvas.drawText("VALOR R$", 350, 397, tituloEvento);
        canvas.drawLine(445, 375, 445, 413, corPreto);
        canvas.drawText("V.TOTAL R$", 475, 397, tituloEvento);
        canvas.drawLine(20, 413, 575, 413, corPreto);

        //Lista de brinquedos
        int n = 0;
        int y = 430;
        double resultado;
        double somaTotal = 0;

        while (listaBrinquedoPDF.size() > n){
            brinquedoAtual = listaBrinquedoPDF.get(n);
            canvas.drawText(String.valueOf(brinquedoAtual.getNomeBrinquedo()), 55, y, corPreto);
            canvas.drawText(String.valueOf(brinquedoAtual.getQtdBrinquedo()), 280, y, corPreto);
            canvas.drawText(String.valueOf(brinquedoAtual.getPrecoBrinquedo()), 360, y, corPreto);
            resultado = (brinquedoAtual.getPrecoBrinquedo() * brinquedoAtual.getQtdBrinquedo());
            canvas.drawText(String.valueOf(resultado), 485, y, corPreto);
            somaTotal = somaTotal + (brinquedoAtual.getPrecoBrinquedo() * brinquedoAtual.getQtdBrinquedo());
            y = y + 5;
            canvas.drawLine(20, y, 575, y, corPreto);
            y = y + 15;
            n = n + 1;
        }

        //(linha horizontal)
        canvas.drawLine(20, 575, 575, 575, corPreto);

        //TRANSPORTE
        canvas.drawText("TRANSPORTE", 30, 595, tituloEvento);

        //(linha vertical) TRANSPORTE |
        canvas.drawLine(125, 575, 125, 605, corPreto);

        //TRANSPORTE | R$ 0.00
        canvas.drawText("R$ " + chamadoAtual.getValorTransporte(), 140, 595, tituloEventoVermelho);

        //(linha vertical) TRANSPORTE | R$ 0.00 |
        canvas.drawLine(205, 575, 205, 605, corPreto);

        //TRANSPORTE | R$ 0.00 | DESCONTO
        canvas.drawText("DESCONTO", 215, 595, tituloEvento);

        //(linha vertical) TRANSPORTE | R$ 0.00 | DESCONTO |
        canvas.drawLine(290, 575, 290, 605, corPreto);

        //TRANSPORTE | R$ 0.00 | DESCONTO | R$ 0.00
        canvas.drawText("R$ " + chamadoAtual.getDesconto(), 310, 595, tituloEventoVermelho);

        //(linha vertical) TRANSPORTE | R$ 0.00 | DESCONTO |      |
        canvas.drawLine(375, 575, 375, 605, corPreto);

        //TRANSPORTE | R$ 0.00 | DESCONTO |      | VALOR TOTAL
        canvas.drawText("VALOR TOTAL", 390, 595, tituloEvento);

        //(linha vertical) TRANSPORTE | R$ 0.00 | DESCONTO |      | VALOR TOTAL |
        canvas.drawLine(485, 575, 485, 605, corPreto);

        //TRANSPORTE | R$ 0.00 | DESCONTO |      | VALOR TOTAL | R$ 0.00
        canvas.drawText("R$ " + somaTotal, 505, 595, tituloEventoVermelho);

        //(linha horizontal)
        canvas.drawLine(20, 605, 575, 605, corPreto);

        //Dados de locação
        canvas.drawText("1- O pagamento do serviço de locação de brinquedos é efetuado com entrada de 50% para confir-", 25, 620, tituloEvento);
        canvas.drawText("mação da data do seu evento, e o saldo restante no ato da montagem dos brinquedos.", 25, 635, tituloEvento);
        canvas.drawText("2- Após a aprovação do orçamento, entraremos em contato para a assinatura do contrato.", 25, 650, tituloEvento);
        canvas.drawText("3- O serviço de locação tem a duração de 4 horas de evento, a instalação poderá ser realizada", 25, 665, tituloEvento);
        canvas.drawText("(1 hora antes do evento)", 25, 680, tituloEvento);
        canvas.drawText("4- TRANSPORTE GRÁTIS para bairros de Belém acima de 3 brinquedos, endereços localizados", 25, 695, tituloEvento);
        canvas.drawText("fora da grande Belém taxa de transporte consultar a localidade", 25, 710, tituloEvento);
        canvas.drawText("Dados do depósito:  Nome: Michel Washington Monteiro Rabelo", 25, 730, tituloEventoVermelho);
        canvas.drawText("Pix:  Cel: (91)98132-8797 / Pix:  CNPJ: 25.331.843/0001-00", 25, 745, tituloEventoVermelho);

        //Rodapé
        //(linha horizontal)
        canvas.drawLine(20, 765, 575, 765, corPreto);

        //MONITOR
        canvas.drawText("MONITOR", 50,780, tituloEvento);

        //(linha vertical) MONITOR |
        canvas.drawLine(140, 765, 140, 790, corPreto);

        //MONITOR |  0
        canvas.drawText(chamadoAtual.getNumeroMonitores(), 210, 780, tituloEventoVermelho);

        //(linha vertical) MONITOR |   0   |
        canvas.drawLine(280, 765, 280, 790, corPreto);

        // MONITOR |   0   |   VALOR LOCAÇÃO
        canvas.drawText("VALOR LOCAÇÃO", 320, 780, tituloEvento);

        //(linha vertical) MONITOR |   0   |  VALOR LOCAÇÃO  |
        canvas.drawLine(450, 765, 450, 790, corPreto);

        //MONITOR |   1   |  VALOR LOCAÇÃO  |  R$0.00
        double transporte = 0;
        double valorTotal = 0;
        double desconto = 0;
        double valorLocação = 0;

        transporte = chamadoAtual.getValorTransporte();
        valorTotal = chamadoAtual.getValorTotal();
        desconto = chamadoAtual.getDesconto();
        valorLocação = (transporte + somaTotal) - desconto;

        canvas.drawText("R$ " + valorLocação, 490, 780, tituloEventoVermelho);

        //(linha horizontal)
        canvas.drawLine(20, 790, 575, 790, corPreto);

        canvas.drawText("Assinatura:", 140, 810, corPreto);
        canvas.drawLine(205, 810, 350, 810, corPreto);

        canvas.drawText("Locador(a):", 470, 805, corPreto);
        canvas.drawText("Michel Rabelo", 460, 818, corPreto);

        //Borda Final
        canvas.drawLine(20, 285, 575, 285, corPreto);


        //Finaliza pagina
        pdfDocument.finishPage(novaPagina);

        //Selecionar diretorio para o PDF
        @SuppressLint("SdCardPath") String targetPDF = "/sdcard/Download/" + chamadoAtual.getNomeCliente() + "- Orçamento.pdf";
        File filePath = new File(targetPDF);


        try{
            pdfDocument.writeTo(new FileOutputStream(filePath));
            Toast.makeText(this,"PDF gerado com sucesso!", Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this,"Falha ao gerar o PDF", Toast.LENGTH_LONG).show();
        }

        pdfDocument.close();
    }

    public void geraContrato(){

        //Criar documento para gerar PDF
        PdfDocument pdfDocument = new PdfDocument();

        //Especifica detalhes da pagina
        PdfDocument.PageInfo detalhesDaPagina = new PdfDocument.PageInfo.Builder(595, 842, 1).create();

        //Cria a pagina
        PdfDocument.Page novaPagina = pdfDocument.startPage(detalhesDaPagina);

        //Formatações
        Paint titulo1 = new Paint();
        titulo1.setTextSize(10);
        titulo1.setStyle(Paint.Style.FILL_AND_STROKE);

        Paint corPreto = new Paint();
        corPreto.setColor(Color.BLACK);

        Paint titulo2 = new Paint();
        titulo2.setStyle(Paint.Style.FILL_AND_STROKE);
        titulo2.setTextSize(15);

        Paint tituloEvento = new Paint();
        tituloEvento.setTextSize(13);
        tituloEvento.setStyle(Paint.Style.FILL_AND_STROKE);

        Paint tituloEventoVermelho = new Paint();
        tituloEventoVermelho.setTextSize(13);
        tituloEventoVermelho.setStyle(Paint.Style.FILL_AND_STROKE);
        tituloEventoVermelho.setColor(Color.RED);

        Paint dadosBrink = new Paint();
        dadosBrink.setTextSize(10);

        Paint dadosBrinkVermelho = new Paint();
        dadosBrinkVermelho.setTextSize(10);
        dadosBrinkVermelho.setColor(Color.RED);



        Canvas canvas = novaPagina.getCanvas();

        //Título
        canvas.drawText("Contrato de Locação de Brinquedos", 250, 35, titulo2);

        //Dados brink
        canvas.drawText("CNPJ: 25.331.843/0001-00", 250, 55, dadosBrink);
        canvas.drawText("localizado no endereço: Rua do Una n°246 – Telegrafo Sem fio", 250, 75, dadosBrink);
        canvas.drawText("E-mail: brinkpaidegua@gmail.com / Site: www.brinkpaidegua.com", 250, 95, dadosBrink);
        canvas.drawText("Instagram: @brinkpaidegua / Fanpage: BRINK PaiD'égua", 250, 115, dadosBrink);

        //Dados cliente
        canvas.drawText("Locatário: ", 250, 140, tituloEvento);
        canvas.drawText(chamadoAtual.getNomeCliente(), 310, 140, corPreto);

        canvas.drawText("Telefone Contato: ", 250, 160, tituloEvento);
        canvas.drawText(chamadoAtual.getTelefone(), 355, 160, corPreto);

        canvas.drawText("Endereço: ", 250, 180, tituloEvento);
        canvas.drawText(chamadoAtual.getEndereco(), 310, 180, corPreto);
        canvas.drawLine(20, 225, 575, 225, corPreto);


        canvas.drawLine(20, 225, 20, 285, corPreto);
        canvas.drawText("PEDIDO", 50, 247, tituloEvento);
        canvas.drawText(chamadoAtual.getId().toString(), 65, 275, corPreto);
        canvas.drawLine(125, 225, 125, 285, corPreto);

        canvas.drawText("DATA DO EVENTO", 155, 247, tituloEvento);
        canvas.drawText(chamadoAtual.getData(), 175, 275, corPreto);
        canvas.drawLine(290, 225, 290, 285, corPreto);

        canvas.drawText("INÍCIO", 345, 247, tituloEvento);
        canvas.drawText(chamadoAtual.getHoraInicio() + "h", 345, 275, corPreto);
        canvas.drawLine(435, 225, 435, 285, corPreto);

        canvas.drawText("TERMINO", 480, 247, tituloEvento);
        canvas.drawText(chamadoAtual.getHoraFim() + "h", 490, 275, corPreto);
        canvas.drawLine(20, 255, 575, 255, corPreto);
        canvas.drawLine(575, 225, 575, 285, corPreto);
        canvas.drawLine(20, 285, 575, 285, corPreto);

        //Dados brinquedos
        canvas.drawText("OBJETIVO DO CONTRATO:", 20, 310, tituloEvento);
        canvas.drawLine(20, 320, 575, 320, corPreto);

        //Lista de brinquedos
        int n = 0;
        int y = 335;
        int y2 = 335;
        int bordaY = 320;

        while (listaBrinquedoPDF.size() > n){
            brinquedoAtual = listaBrinquedoPDF.get(n);

            if (n <= 3){
                canvas.drawText(String.valueOf(brinquedoAtual.getNomeBrinquedo()), 75, y, corPreto);
                canvas.drawText(String.valueOf(brinquedoAtual.getQtdBrinquedo()) + " - ", 55, y, corPreto);
                y = y + 5;
                bordaY = bordaY + 5;
                //borda esquerda
                canvas.drawLine(20, 320, 20, y, corPreto);
                //borda direita
                canvas.drawLine(575, 320, 575, y, corPreto);
                //borda de baixo
                canvas.drawLine(20, y, 575, y, corPreto);
                y = y + 15;
                bordaY = bordaY + 15;
                n = n + 1;
            }

            if (n > 3){
                brinquedoAtual = listaBrinquedoPDF.get(n);
                canvas.drawText(String.valueOf(brinquedoAtual.getNomeBrinquedo()), 350, y2, corPreto);
                canvas.drawText(String.valueOf(brinquedoAtual.getQtdBrinquedo()) + " - ", 330, y2, corPreto);
                y2 = y2 + 20;
                n = n + 1;
            }
        }

        //borda de baixo
        //canvas.drawLine(20, 400, 575, 400, corPreto);

        canvas.drawText("DO USO", 20, 430, tituloEvento);
        canvas.drawText("O presente contrato tem como OBJETIVO a locação dos itens(s) descritos acima, de propriedade do LOCADOR. Cláusula1ª.", 20, 445, dadosBrink);
        canvas.drawText("Os Brinquedos, objeto deste contrato, ser o utilizados para um evento que o LOCATÁRIO está organizando, não podendo", 20, 455, dadosBrink);
        canvas.drawText("ser sub locado.", 20, 465, dadosBrink);
        canvas.drawText("Parágrafo único: durante o evento os brinquedos deverão ser acompanhados de monitores contratados pelo locador,", 20, 475, dadosBrink);
        canvas.drawText("com o objetivo de informar as crianças o uso adquado dos brinquedos", 20, 485, dadosBrink);
        canvas.drawText("Caso seja locado sem monitor para o brinquedo específico o locatário fica responsável por qualquer dano ocorrido ao(s)", 20, 495, dadosBrink);
        canvas.drawText("brinquedo(s) locado(s) bem como danos físicos a quaisquer usuários do(s) mesmo(s). (verCláusula 9ª)", 20, 505, dadosBrink);

        canvas.drawText("VALOR DO ALUGUEL:", 20, 525, tituloEvento);
        canvas.drawText("Cláusula2ª. O LOCATÁRIO pagará pelo aluguel do objeto o Valor Total R$ 700,00", 20, 540, dadosBrink);
        canvas.drawText("Cláusula3ª.O aluguel deverá ser pago 50% no ato do contrato. Valor da 1° entrada R$ 400,00, foi realizado com transferência,", 20, 550, dadosBrink);
        canvas.drawText("PIX ou cartão no dia 5/1/2023", 20, 560, dadosBrink);
        canvas.drawText("e o saldo restante no momento da instalação dos brinquedos (R$ 300) no local onde será", 155, 560, dadosBrinkVermelho);
        canvas.drawText("realizado o evento.", 20, 570, dadosBrinkVermelho);

        canvas.drawText("Nome: Michel W Monteiro Rabel", 20, 590, titulo1);
        canvas.drawText("PIX:", 20, 605, titulo1);
        canvas.drawText("- 31988202272 (CPF)", 20, 620, titulo1);
        canvas.drawText("- 25.331.843/0001-00 ( CNPJ)", 20, 635, titulo1);
        canvas.drawText("- (91)98132-8797 (CEL)", 20, 650, titulo1);
        canvas.drawText("- michelwmr@hotmail.com (EMAIL)", 20, 665, titulo1);

        canvas.drawText("Nome: Michel W.Monteiro Rabelo", 20, 690, titulo1);
        canvas.drawText("Banco: 290- PagSeguto Internet S.A", 20, 705, titulo1);
        canvas.drawText("Conta: 07647759-5", 20, 720, titulo1);
        canvas.drawText("Agencia:0001", 20, 735, titulo1);

        canvas.drawText("Nome: Michel W.Monteiro Rabelo", 20, 760, titulo1);
        canvas.drawText("Banco: 655 Banc9 Votorantim", 20, 775, titulo1);
        canvas.drawText("Conta: 11748604-3", 20, 790, titulo1);
        canvas.drawText("Agencia: 0655", 20, 805, titulo1);



        //Finaliza pagina
        pdfDocument.finishPage(novaPagina);


        //Cria a pagina 2
        PdfDocument.Page novaPagina2 = pdfDocument.startPage(detalhesDaPagina);



        pdfDocument.finishPage(novaPagina2);

        //Selecionar diretorio para o PDF
       @SuppressLint("SdCardPath") String targetPDF = "/sdcard/Download/" + chamadoAtual.getNomeCliente() + "- Contrato.pdf";
        File filePath = new File(targetPDF);

        try{
            pdfDocument.writeTo(new FileOutputStream(filePath));
            Toast.makeText(this,"PDF gerado com sucesso!", Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this,"Falha ao gerar o PDF", Toast.LENGTH_LONG).show();
        }

        pdfDocument.close();

    }
}