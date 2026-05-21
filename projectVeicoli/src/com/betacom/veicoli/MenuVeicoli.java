package com.betacom.veicoli;

import java.util.Scanner;

import com.betacom.veicoli.models.Bici;
import com.betacom.veicoli.models.Macchina;
import com.betacom.veicoli.models.Moto;
import com.betacom.veicoli.process.VehicleProcess;
import com.betacom.veicoli.services.implementations.JsonServices;
import com.betacom.veicoli.services.implementations.LambdaServices;
import com.betacom.veicoli.services.implementations.StreamServices;
import com.betacom.veicoli.services.implementations.VeicoliServices;

import lombok.extern.slf4j.Slf4j;

import com.betacom.veicoli.*;
@Slf4j
public class MenuVeicoli {

    private Scanner sc;
    private VeicoliServices service;
    private String filePathOut;
    private JsonServices json;
    private LambdaServices lambda;
    private StreamServices stream;
    
    public MenuVeicoli(VeicoliServices service, String filePathOut,JsonServices json) {
        this.service = service;
        this.filePathOut = filePathOut;
        this.sc = new Scanner(System.in);
        this.json=json;
        this.lambda = lambda;
        this.stream=stream;
        
    }
    public void start() {

        int scelta;

        do {

            log.info("""
                    ===== MENU =====
                    1 - Aggiungi Auto
                    2 - Aggiungi Moto
                    3 - Aggiungi Bici
                    4 - Mostra tutti i veicoli
                    5 - Elimina per ID
                    6 - FILTRO AUTO
                    7 - FILTRO AUTO POTENTI
                    8 - FILTRO MOTO
                    9 - FILTRO BICI
                    10 - FILTRO BICI PIEGHEVOLI
                    11 - FILTRO MARCHE MODELLI
                    12 - ORDINA PER ANNO
                    13 - ORDINA PER ID
                    0 - Esci
                    """);

            scelta = sc.nextInt();
            sc.nextLine();

            try {

                switch (scelta) {

                case 1, 2, 3 -> {

                    String tipo = switch (scelta) {
                        case 1 -> "Auto";
                        case 2 -> "Moto";
                        case 3 -> "Bici";
                        default -> "";
                    };

                    String className = "com.betacom.veicoli.process." + tipo + "Process";

                    Class<?> cl = Class.forName(className);

                    VehicleProcess vp =
                            (VehicleProcess) cl.getDeclaredConstructor().newInstance();

                    vp.init(service, sc);

                    vp.execute();

                    pausa();
                }
                    case 4 -> {
                        service.stampaTutti();
                        pausa();
                    }

                    case 5 -> {
                    	log.info("ID da eliminare: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        service.eliminaVeicolo(id);
                        pausa();
                    }

                    case 6 -> {
                    	log.info("FILTRO AUTO:");
                        stream.stampaAuto();
                        log.info("Numero auto: " + stream.contaAuto());
                        pausa();
                    }

                    case 7 -> {
                    	log.info("AUTO POTENTI:");
                        stream.stampaPotenti();
                        pausa();
                    }

                    case 8 -> {
                    	log.info("MOTO:");
                    	log.info("Numero moto: " + stream.contaMoto());
                        pausa();
                    }

                    case 9 -> {
                    	log.info("BICI:");
                    	log.info("Numero bici: " + stream.contaBici());
                        pausa();
                    }

                    case 10 -> {
                    	log.info("BICI PIEGHEVOLI:");
                    	log.info("{}",stream.esisteBiciPieghevole());
                        pausa();
                    }

                    case 11 -> {
                        stream.stampaMarcheModelli();
                        pausa();
                    }

                    case 12 -> {
                        lambda.ordinaPerAnno();
                        pausa();
                    }

                    case 13 -> {
                        lambda.ordinaPerId();
                        pausa();
                    }

                    case 0 -> {
                        json.salvaSuFileJson(filePathOut);
                        log.info("USCITA");
                        return;
                    }

                    default -> log.info("Scelta non valida");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        } while (scelta != 0);

    }

    private void pausa() {
        log.info("Premi INVIO per continuare...");
        sc.nextLine();
    }
}