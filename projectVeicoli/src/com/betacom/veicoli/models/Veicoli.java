package com.betacom.veicoli.models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import lombok.extern.slf4j.Slf4j;

@Getter
@Setter
@ToString
@SuperBuilder
@Slf4j
public abstract class Veicoli {

    protected int id;
    protected String tipoVeicolo;
    protected int numeroRuote;
    protected String alimentazione;
    protected String categoria;
    protected String colore;
    protected String marca;
    protected int annoProduzione;
    protected String modello;
    protected String targa;

    public Veicoli(int id, String tipoVeicolo, int numeroRuote,
                   String alimentazione, String categoria,
                   String colore, String marca,
                   int annoProduzione, String modello, String targa) {

        this.id = id;
        this.tipoVeicolo = tipoVeicolo;
        this.numeroRuote = numeroRuote;
        this.alimentazione = alimentazione;
        this.categoria = categoria;
        this.colore = colore;
        this.marca = marca;
        this.annoProduzione = annoProduzione;
        this.modello = modello;
        this.targa=targa;
    
    }
    
}