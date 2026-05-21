package com.betacom.veicoli;

import com.betacom.veicoli.services.implementations.JsonServices;
import com.betacom.veicoli.services.implementations.VeicoliServices;
import com.betacom.veicoli.singleton.Singleton;

public class MainVeicoli {

    public static void main(String[] args) {

        Singleton singleton = Singleton.getInstance();

        VeicoliServices service = new VeicoliServices(singleton);
        
        JsonServices json = new JsonServices(singleton);

       String filePath = "C:\\Users\\piero\\Desktop\\ACCADEMY JAVA\\Veicoli.txt";
       String filePathOut = "C:\\Users\\piero\\Desktop\\ACCADEMY JAVA\\Veicoliout.txt";
       //String filePathJson = "C:\\Users\\piero\\Desktop\\ACCADEMY JAVA\\Veicoli.json";

        service.caricaDaFile(filePath);

        MenuVeicoli menu = new MenuVeicoli(service, filePathOut,json);
        menu.start();
        
        //service.caricaDaFileJson(filePathJson);

        //MenuVeicoli menu1 = new MenuVeicoli(service, filePathJson);
        //menu1.start();
    }  
}