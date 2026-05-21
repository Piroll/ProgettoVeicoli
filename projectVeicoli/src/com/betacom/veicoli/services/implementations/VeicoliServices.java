package com.betacom.veicoli.services.implementations;

import java.io.BufferedReader;

import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.List;
import java.util.Scanner;

import com.betacom.veicoli.exception.VeicoliException;
import com.betacom.veicoli.models.*;
import com.betacom.veicoli.singleton.Singleton;

import lombok.extern.slf4j.Slf4j;
@Slf4j

public class VeicoliServices {

    private Singleton singleton;
    

    public VeicoliServices(Singleton singleton) {
        this.singleton = singleton;
    }

    // CREIAMO OGGETTI

    public Macchina creaAuto(Scanner sc) {

    	log.info("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        log.info("Tipo veicolo: ");
        String tipoVeicolo = sc.nextLine();

        log.info("Numero ruote: ");
        int ruote = sc.nextInt();
        sc.nextLine();

        log.info("Alimentazione: ");
        String alimentazione = sc.nextLine();

        log.info("Categoria: ");
        String categoria = sc.nextLine();

        log.info("Colore: ");
        String colore = sc.nextLine();

        System.out.print("Marca: ");
        String marca = sc.nextLine();

        log.info("Anno: ");
        int anno = sc.nextInt();
        sc.nextLine();

        log.info("Modello: ");
        String modello = sc.nextLine();

        log.info("Targa: ");
        String targa = sc.nextLine();

        log.info("Cilindrata: ");
        int cilindrata = sc.nextInt();

        log.info("Numero porte: ");
        int porte = sc.nextInt();

        return Macchina.builder()
        		.id(id)
        		.tipoVeicolo(tipoVeicolo)
        		.numeroRuote(ruote)
        		.alimentazione(alimentazione)
        		.categoria(categoria)
        		.colore(colore)
        		.marca(marca)
        		.annoProduzione(anno)
        		.modello(modello)
        		.targa(targa)
        		.cilindrata(cilindrata)
        		.numeroPorte(porte)
        		.build();
    }

    public Moto creaMoto(Scanner sc) {

    	log.info("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        log.info("Tipo veicolo: ");
        String tipoVeicolo = sc.nextLine();

        log.info("Numero ruote: ");
        int ruote = sc.nextInt();
        sc.nextLine();

        log.info("Alimentazione: ");
        String alimentazione = sc.nextLine();

        log.info("Categoria: ");
        String categoria = sc.nextLine();

        log.info("Colore: ");
        String colore = sc.nextLine();

        log.info("Marca: ");
        String marca = sc.nextLine();

        log.info("Anno: ");
        int anno = sc.nextInt();
        sc.nextLine();

        log.info("Modello: ");
        String modello = sc.nextLine();

        log.info("Targa: ");
        String targa = sc.nextLine();

        log.info("Cilindrata: ");
        int cilindrata = sc.nextInt();

        
        return Moto.builder()
        		.id(id)
        		.tipoVeicolo(tipoVeicolo)
        		.numeroRuote(ruote)
        		.alimentazione(alimentazione)
        		.categoria(categoria)
        		.colore(colore)
        		.marca(marca)
        		.annoProduzione(anno)
        		.modello(modello)
        		.targa(targa)
        		.cilindrata(cilindrata)
        		.build();
    }

    public Bici creaBici(Scanner sc) {

    	log.info("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        log.info("Tipo veicolo: ");
        String tipoVeicolo = sc.nextLine();

        log.info("Numero ruote: ");
        int ruote = sc.nextInt();
        sc.nextLine();

        log.info("Colore: ");
        String colore = sc.nextLine();

        log.info("Marca: ");
        String marca = sc.nextLine();

        log.info("Anno: ");
        int anno = sc.nextInt();
        sc.nextLine();

        log.info("Modello: ");
        String modello = sc.nextLine();

        log.info("Marce: ");
        int marce = sc.nextInt();
        sc.nextLine();

        log.info("Freno: ");
        String freno = sc.nextLine();

        log.info("Sospensione: ");
        String sospensione = sc.nextLine();

        log.info("Pieghevole (true/false): ");     //MODIFICATO PER NON FAR ROMPERE IL PROGRAMMA
        boolean pieghevole = Boolean.parseBoolean(sc.nextLine());

        return Bici.builder()
        		.id(id)
        		.tipoVeicolo(tipoVeicolo)
        		.numeroRuote(ruote)
        		.colore(colore)
        		.marca(marca)
        		.annoProduzione(anno)
        		.modello(modello)
        		.numeroMarce(marce)
        		.tipoFreno(freno)
        		.tipoSospensione(sospensione)
        		.pieghevole(pieghevole)
        		.build();
    }

    //  OPERAZIONI

    public void aggiungiVeicolo(Veicoli v) throws VeicoliException {
        singleton.aggiungi(v);
    }

    public void eliminaVeicolo(int id) {
        singleton.rimuovi(id);
        log.info("VEICOLO ELIMINATO");
    }

    public void stampaTutti() {
        for (Veicoli v : singleton.getAll()) {
        	log.info("{}",v);
        }
    }
    //  FILE txt

    public void caricaDaFile(String path) {

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");
                String tipo = data[0];

                if (tipo.equals("AUTO")) {

                    singleton.aggiungi(
                        Macchina.builder()
                                .id(Integer.parseInt(data[1]))
                                .tipoVeicolo(data[2])
                                .numeroRuote(Integer.parseInt(data[3]))
                                .alimentazione(data[4])
                                .categoria(data[5])
                                .colore(data[6])
                                .marca(data[7])
                                .annoProduzione(Integer.parseInt(data[8]))
                                .modello(data[9])
                                .targa(data[10])
                                .cilindrata(Integer.parseInt(data[11]))
                                .numeroPorte(Integer.parseInt(data[12]))
                                .build()
                    );
                }
             
           
                if (tipo.equals("MOTO")) {

                    singleton.aggiungi(
                        Moto.builder()
                                .id(Integer.parseInt(data[1]))
                                .tipoVeicolo(data[2])
                                .numeroRuote(Integer.parseInt(data[3]))
                                .alimentazione(data[4])
                                .categoria(data[5])
                                .colore(data[6])
                                .marca(data[7])
                                .annoProduzione(Integer.parseInt(data[8]))
                                .modello(data[9])
                                .targa(data[10])
                                .cilindrata(Integer.parseInt(data[11]))
                                .build()
                    );
                }
            

                if (tipo.equals("BICI")) {
                	singleton.aggiungi(
                		    Bici.builder()
                		        .id(Integer.parseInt(data[1]))
                		        .tipoVeicolo(data[2])
                		        .numeroRuote(Integer.parseInt(data[3]))
                		        .colore(data[4])
                		        .marca(data[5])
                		        .annoProduzione(Integer.parseInt(data[6]))
                		        .modello(data[7])
                		        .numeroMarce(Integer.parseInt(data[8]))
                		        .tipoFreno(data[9])
                		        .tipoSospensione(data[10])
                		        .pieghevole(Boolean.parseBoolean(data[11]))
                		        .build()
                		);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
   

    public void salvaSuFile(String path) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {

            for (Veicoli v : singleton.getAll()) {

                if (v instanceof Macchina m) {
                    writer.write("AUTO," + m.getId() + "," + m.getTipoVeicolo()
                            + "," + m.getNumeroRuote() + "," + m.getAlimentazione()
                            + "," + m.getCategoria() + "," + m.getColore()
                            + "," + m.getMarca() + "," + m.getAnnoProduzione()
                            + "," + m.getModello() + "," + m.getTarga()
                            + "," + m.getCilindrata() + "," + m.getNumeroPorte());
                    writer.newLine();
                }

                if (v instanceof Moto m) {
                    writer.write("MOTO," + m.getId() + "," + m.getTipoVeicolo()
                            + "," + m.getNumeroRuote() + "," + m.getAlimentazione()
                            + "," + m.getCategoria() + "," + m.getColore()
                            + "," + m.getMarca() + "," + m.getAnnoProduzione()
                            + "," + m.getModello() + "," + m.getTarga()
                            + "," + m.getCilindrata());
                    writer.newLine();
                }

                if (v instanceof Bici b) {
                    writer.write("BICI," + b.getId() + "," + b.getTipoVeicolo()
                            + "," + b.getNumeroRuote() + "," + b.getColore()
                            + "," + b.getMarca() + "," + b.getAnnoProduzione()
                            + "," + b.getModello() + "," + b.getNumeroMarce()
                            + "," + b.getTipoFreno() + "," + b.getTipoSospensione()
                            + "," + b.isPieghevole());
                    writer.newLine();
                }
            }
            

        } catch (Exception e) {
            e.printStackTrace();
        }log.info("VEICOLI NEL SISTEMA: " + singleton.getAll().size());
    }
    
    
}