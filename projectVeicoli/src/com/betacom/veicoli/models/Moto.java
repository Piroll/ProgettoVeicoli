package com.betacom.veicoli.models;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@ToString (callSuper =true)
public class Moto extends Veicoli {

    
    private int cilindrata;

}