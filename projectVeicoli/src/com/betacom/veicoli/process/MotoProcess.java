package com.betacom.veicoli.process;

import java.util.Scanner;

import com.betacom.veicoli.exception.VeicoliException;
import com.betacom.veicoli.models.Moto;
import com.betacom.veicoli.services.implementations.VeicoliServices;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MotoProcess implements VehicleProcess{
	
	private VeicoliServices service;
	private Scanner sc;
	
	public MotoProcess() {
		
	}
	public void init(VeicoliServices service, Scanner sc) {
		this.service=service;
		this.sc=sc;
	}
	
	
	
	@Override
	public void execute() throws VeicoliException {
		Moto moto = service.creaMoto(sc);
		service.aggiungiVeicolo(moto);
		log.info("BICI AGGIUNTA");
		
		
	}

}