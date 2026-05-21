package com.betacom.veicoli.services.implementations;

import com.betacom.veicoli.singleton.Singleton;

public class LambdaServices {
	
		private Singleton singleton;
		
		public LambdaServices(Singleton singleton) {
			this.singleton=singleton;
		}
		
		 
	    /*
	     * LAMBDA ORDINA PER ANNO
	     */
	    
	    public void ordinaPerAnno() {

	        singleton.getAll().sort((v1, v2) ->
	                Integer.compare(v1.getAnnoProduzione(), v2.getAnnoProduzione())
	        );
	        singleton.getAll().forEach(v -> System.out.println(v));
	    }
	    
	    
	    
	    /*
	     * LAMBDA ORDINA PER ID
	     */
	    
	    public void ordinaPerId() {

	        singleton.getAll().sort((v1, v2) ->
	                Integer.compare(v1.getId(), v2.getId())
	        );
	        singleton.getAll().forEach(v -> System.out.println(v));
	    }
		
		
		

}
