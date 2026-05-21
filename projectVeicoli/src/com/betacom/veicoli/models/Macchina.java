package com.betacom.veicoli.models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@ToString (callSuper =true)
@SuperBuilder 
public class Macchina extends Veicoli {

    
    private int cilindrata;
    private int numeroPorte;

    
}