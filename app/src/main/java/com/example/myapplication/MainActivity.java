package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.os.Bundle;
import android.util.Log;

public class MainActivity extends AppCompatActivity implements FragmentA.OnDataPass {

    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            FragmentA fragmentA = new FragmentA();
            FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
            fragmentTransaction.add(R.id.fragment_container, fragmentA, "FragmentA_TAG");
            fragmentTransaction.commit();
            Log.d(TAG, "FragmentA adicionado.");
        }
    }

    @Override
    public void onDataSent(String nome, String email) {
        Log.d(TAG, "Dados recebidos na Activity: Nome=" + nome + ", Email=" + email);

        Bundle args = new Bundle();
        args.putString(FragmentB.ARG_NOME, nome);
        args.putString(FragmentB.ARG_EMAIL, email);

        FragmentB fragmentB = new FragmentB();
        fragmentB.setArguments(args);

        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        fragmentTransaction.replace(R.id.fragment_container, fragmentB, "FragmentB_TAG");
        fragmentTransaction.addToBackStack(null);
        fragmentTransaction.commit();
        Log.d(TAG, "Transição para FragmentB realizada com sucesso.");
    }
}