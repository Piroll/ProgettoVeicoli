package com.betacom.veicoli.models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
 @ToString (callSuper =true)
public class Bici extends Veicoli {

    private int numeroMarce;
    private String tipoFreno;
    private String tipoSospensione;
    private boolean pieghevole;

  
}