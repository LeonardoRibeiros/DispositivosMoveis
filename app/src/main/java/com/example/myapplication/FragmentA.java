package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

public class FragmentA extends Fragment {

    private EditText editTextNome;
    private EditText editTextEmail;
    private OnDataPass dataPasser;
    private static final String TAG = "FragmentA";

    public interface OnDataPass {
        void onDataSent(String nome, String email);
    }

    public FragmentA() {
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnDataPass) {
            dataPasser = (OnDataPass) context;
            Log.d(TAG, "Interface OnDataPass anexada à Activity.");
        } else {
            throw new RuntimeException(context.toString()
                    + " deve implementar OnDataPass");
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_a, container, false);

        editTextNome = view.findViewById(R.id.editTextNome);
        editTextEmail = view.findViewById(R.id.editTextEmail);
        Button buttonSend = view.findViewById(R.id.buttonSend);

        buttonSend.setOnClickListener(v -> {
            String nome = editTextNome.getText().toString();
            String email = editTextEmail.getText().toString();

            if (!nome.isEmpty() && !email.isEmpty()) {
                dataPasser.onDataSent(nome, email);
                Log.d(TAG, "Dados enviados para a Activity.");
            } else {
                editTextNome.setError("Preencha todos os campos");
            }
        });

        return view;
    }
}