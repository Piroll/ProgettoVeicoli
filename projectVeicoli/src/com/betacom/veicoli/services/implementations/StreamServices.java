package com.betacom.veicoli.services.implementations;

import com.betacom.veicoli.models.Bici;
import com.betacom.veicoli.models.Macchina;
import com.betacom.veicoli.models.Moto;
import com.betacom.veicoli.singleton.Singleton;

public class StreamServices {
	private Singleton singleton;
	
	public StreamServices(Singleton singleton) {
		this.singleton=singleton;
	}

    // 
    // OPERAZIONI DI STREAM 
    // 
    
 // FILTRO AUTO
    
    public void stampaAuto() {
        singleton.getAll().stream()
                .filter(v -> v instanceof Macchina)
                .forEach(im -> System.out.println(im));
        
    }
    public long contaAuto() {
        return singleton.getAll().stream()
                .filter(v -> v instanceof Macchina)
                .count();
    }
    
    // FILTRO AUTO + CONDIZIONE CILINDRATA
    public void stampaPotenti() {
        singleton.getAll().stream()
                .filter(v -> v instanceof Macchina)
                .map(v -> (Macchina) v)
                .filter(m -> m.getCilindrata() > 2000)
                .forEach(im -> System.out.println(im));
    }

    // FILTRO MOTO
    public long contaMoto() {
        return singleton.getAll().stream()
                .filter(v -> v instanceof Moto)
                .count();
    }
    public long contamoto() {
        return singleton.getAll().stream()  // lo inserisco per far uscire anche il numero di moto trovate
                .filter(v -> v instanceof Moto)
                .count();
    }
    
    
    
    // FILTRO CONTA BICI
    public long contaBici() {
        return singleton.getAll().stream()
                .filter(v -> v instanceof Bici)
                .count();
    }
    
    public long contabici() {
        return singleton.getAll().stream()
                .filter(v -> v instanceof Bici)
                .count();
    }

    // FILTRO BICI PIEGHEVOLE
    public boolean esisteBiciPieghevole() {
        return singleton.getAll().stream()
                .filter(v -> v instanceof Bici)
                .map(v -> (Bici) v)
                .anyMatch(Bici::isPieghevole);
    }

    // MAP
    public void stampaMarcheModelli() {
        singleton.getAll().stream()
                .map(v -> v.getMarca() + " - " + v.getModello())
                .forEach(im -> System.out.println(im));
        
    }

}
