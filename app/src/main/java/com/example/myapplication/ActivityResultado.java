package com.example.myapplication;

import static com.example.myapplication.R.id.imcNome;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class ActivityResultado extends AppCompatActivity {
    public TextView txtResultado;
    public TextView txtResultado2;
    public TextView txtrecomendacao;
    public TextView txtNome;
    public ImageView img;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado);
        Bundle bundle = getIntent().getExtras();
        float valor = bundle.getFloat("resultado");
        String nome = bundle.getString("nome");
        float peso = bundle.getFloat("peso");
        float altura = bundle.getFloat("altura");
        txtResultado = findViewById(R.id.imcValorResultado);
        txtResultado2 = findViewById(R.id.imcResultado);
        img = findViewById(R.id.img);
        txtNome = findViewById(R.id.imcNome);
        txtrecomendacao = findViewById(R.id.recomendacao);
        DecimalFormat d = new DecimalFormat("#.#");
        String s = d.format(valor);
        txtResultado.setText(s);
        txtNome.setText(nome);
        Resultado(valor, peso, altura);
    }

    public void Resultado(float valor, float peso, float altura){
        float pesoMin = 20 * (altura * altura);
        float pesoMax = 25 * (altura * altura);

        if(valor < 20){
            float recomendacao = pesoMin - peso;
            txtrecomendacao.setText("Você precisa ganhar "+ String.format("%.1f",recomendacao)+"Kg");
        }else if(valor > 25){
            float recomendacao = peso - pesoMax ;
            txtrecomendacao.setText("Você precisa perder "+ String.format("%.1f",recomendacao)+"Kg");
        }

        if(valor<=18.5){
            img.setImageResource(R.drawable.abaixopeso);
            txtResultado2.setText("Abaixo do Peso");
        } else {
            if((valor>18.5)&&(valor<25)){
                img.setImageResource(R.drawable.normal);
                txtResultado2.setText("Peso Ideal");
            } else{
                if ((valor>=25)&&(valor<30)){
                    img.setImageResource(R.drawable.sobrepeso);
                    txtResultado2.setText("Sobrepeso");
                } else{
                    if((valor>=30)&&(valor<35)){
                        img.setImageResource(R.drawable.obesidade1);
                        txtResultado2.setText("Obesidade grau I");
                    } else{
                        if ((valor>=35)&&(valor<40)){
                            img.setImageResource(R.drawable.obesidade2);
                            txtResultado2.setText("Obesidade grau II");
                        } else{
                            if((valor>=40)){
                                img.setImageResource(R.drawable.obesidade3);
                                txtResultado2.setText("Obesidade morbida");
                            }
                        }
                    }
                }
            }
        }
    }
}


