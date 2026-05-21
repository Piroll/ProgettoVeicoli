package com.betacom.veicoli.process;

import java.util.Scanner;
import com.betacom.veicoli.exception.VeicoliException;
import com.betacom.veicoli.services.implementations.VeicoliServices;

public interface VehicleProcess {

    void init(VeicoliServices service, Scanner sc);

    void execute() throws Exception;
}
