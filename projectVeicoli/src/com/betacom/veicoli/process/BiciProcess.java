package com.betacom.veicoli.process;

import java.util.Scanner;

import com.betacom.veicoli.exception.VeicoliException;
import com.betacom.veicoli.models.Bici;
import com.betacom.veicoli.services.implementations.VeicoliServices;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class BiciProcess implements VehicleProcess{
	
	private VeicoliServices service;
	private Scanner sc;
	
	public BiciProcess() {
		
	}
	public void init(VeicoliServices service, Scanner sc) {
		this.service=service;
		this.sc=sc;
	}
	@Override
	public void execute() throws VeicoliException {
		Bici bici = service.creaBici(sc);
		service.aggiungiVeicolo(bici);
		log.info("BICI AGGIUNTA");

	}
}
