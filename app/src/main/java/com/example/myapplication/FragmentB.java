package com.example.myapplication;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class FragmentB extends Fragment {

    public static final String ARG_NOME = "param_nome";
    public static final String ARG_EMAIL = "param_email";

    private String nome;
    private String email;
    private static final String TAG = "FragmentB";

    public FragmentB() {
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            nome = getArguments().getString(ARG_NOME);
            email = getArguments().getString(ARG_EMAIL);
            Log.d(TAG, "Dados recebidos no onCreate: Nome=" + nome + ", Email=" + email);
        } else {
            Log.w(TAG, "Nenhum argumento recebido.");
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_b, container, false);

        TextView textViewNome = view.findViewById(R.id.textViewNome);
        TextView textViewEmail = view.findViewById(R.id.textViewEmail);

        // 2. Exibe os dados nos TextViews
        if (nome != null && email != null) {
            textViewNome.setText("Nome: " + nome);
            textViewEmail.setText("Email: " + email);
        } else {
            textViewNome.setText("Nome: [Não informado]");
            textViewEmail.setText("Email: [Não informado]");
        }

        return view;
    }
}