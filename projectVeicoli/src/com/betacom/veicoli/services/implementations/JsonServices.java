package com.betacom.veicoli.services.implementations;

import java.io.FileWriter;

import com.betacom.veicoli.singleton.Singleton;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import lombok.extern.slf4j.Slf4j;
@Slf4j
public class JsonServices {

    private Singleton singleton;

    private Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    public JsonServices(Singleton singleton) {
        this.singleton = singleton;
    }

    public void salvaSuFileJson(String path) {

        try (FileWriter writer = new FileWriter(path)) {

            String json = gson.toJson(singleton.getAll());
            writer.write(json);

        } catch (Exception e) {
            e.printStackTrace();
        }

        log.info("VEICOLI NEL SISTEMA: " + singleton.getAll().size());
    }
}




	
	// public void caricaDaFileJson(String path) {
	//
	    //    try (BufferedReader reader = new BufferedReader(new FileReader(path))) {

	    //        StringBuilder json = new StringBuilder();
	     //       String line;

	     //       while ((line = reader.readLine()) != null) {
	      //          json.append(line);
	      //      }

	       //     java.lang.reflect.Type listType =
	       //             new TypeToken<java.util.List<Veicoli>>() {}.getType();

	       //     List<Veicoli> lista = gson.fromJson(json.toString(), listType);

	        //    for (Veicoli v : lista) {
	       //         singleton.aggiungi(v);
	      //      }
	//
	     ///   } catch (Exception e) {
	     //       e.printStackTrace();
	      //  }
	    //}
	

