package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

public class MainActivity extends AppCompatActivity {

    private SimplePaint drawingView;
    private Button colorButton;
    private int selectedColor = Color.BLACK;

    private final int[] colors = {Color.BLACK, Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW};
    private final String[] colorNames = {"Preto", "Vermelho", "Azul", "Verde", "Amarelo"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // A linha abaixo busca a View que estava dando erro. Se tudo acima estiver certo, deve funcionar.
        drawingView = findViewById(R.id.drawingView);
        colorButton = findViewById(R.id.colorButton);
        Spinner shapeSpinner = findViewById(R.id.shapeSpinner);
        Button clearButton = findViewById(R.id.clearButton);
        Button undoButton = findViewById(R.id.undoButton);

        // --- Configuração do Spinner de Formas ---
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.shape_options, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        shapeSpinner.setAdapter(adapter);

        shapeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Shape.ShapeType selectedType;
                switch (position) {
                    case 1: selectedType = Shape.ShapeType.RECTANGLE; break;
                    case 2: selectedType = Shape.ShapeType.CIRCLE; break;
                    case 0:
                    default: selectedType = Shape.ShapeType.FREE_DRAW; break;
                }
                drawingView.setCurrentShapeType(selectedType);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // --- Configuração do Color Picker ---
        colorButton.setOnClickListener(v -> showColorPickerDialog());
        colorButton.setBackgroundColor(selectedColor);

        // --- Configuração dos Botões de Ação ---
        clearButton.setOnClickListener(v -> drawingView.clearCanvas());
        undoButton.setOnClickListener(v -> drawingView.undoLastShape());

        // Cor inicial na SimplePaint
        drawingView.setCurrentColor(selectedColor);
    }

    private void showColorPickerDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Escolha uma Cor")
                .setItems(colorNames, (dialog, which) -> {
                    selectedColor = colors[which];
                    drawingView.setCurrentColor(selectedColor);
                    colorButton.setBackgroundColor(selectedColor);
                });
        builder.create().show();
    }
}