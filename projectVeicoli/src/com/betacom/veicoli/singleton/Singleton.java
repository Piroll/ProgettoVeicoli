package com.betacom.veicoli.singleton;

import java.util.ArrayList;
import java.util.List;

import com.betacom.veicoli.exception.VeicoliException;
import com.betacom.veicoli.models.Veicoli;

public class Singleton {

    private static Singleton instance;

    private List<Veicoli> lista = new ArrayList<>();

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public void aggiungi(Veicoli v) throws VeicoliException {

        for (Veicoli x : lista) {
        	String targaX = x.getTarga();
        	String targaV = v.getTarga();
        	if(targaX != null && targaV != null && targaX.equalsIgnoreCase(targaV)) {

                throw new VeicoliException("Targa già esistente: " + v.getTarga());
            }
        }

        lista.add(v);
    }

    public void rimuovi(int id) {
        lista.removeIf(v -> v.getId() == id);
    }

    public List<Veicoli> getAll() {
        return lista;
    }
}