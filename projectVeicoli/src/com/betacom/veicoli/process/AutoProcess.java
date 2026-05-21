package com.betacom.veicoli.process;

import java.util.Scanner;
import com.betacom.veicoli.exception.VeicoliException;
import com.betacom.veicoli.models.Macchina;
import com.betacom.veicoli.services.implementations.VeicoliServices;
import lombok.extern.slf4j.Slf4j;
@Slf4j
public class AutoProcess implements VehicleProcess{
//QUI CREIAMO LA MACCHINA, LEGGIAMO INPUT, AGGIUNGIAMO ESEGUIAMO OPERAZIONI
	
	private VeicoliServices service;
	private Scanner sc;
	
	public AutoProcess() {
		
	}
	
	public void init(VeicoliServices service, Scanner sc) {
		this.service=service;
		this.sc=sc;
	}
	
	@Override
	public void execute() throws VeicoliException {
	Macchina auto= service.creaAuto(sc);
	service.aggiungiVeicolo(auto);
	log.info("AUTO AGGIUNTA");
		
	}

}
