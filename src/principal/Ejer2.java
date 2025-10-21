package principal;
public class Ejer2 {
public static void main(String[] args) {
// TODO Auto-generated method stub
     //declaracion de variables
	char opcion;
 	String dniprop; int numMascotas=0; int numChip; String tipoAnimal; int numTotal=0; int clasificacion=0;
 	String razaPerro, razaGato, pitbull, rottweiler, tosaInu, labrador, goldenRetriever, 
 	egipcio, balines, europeo;
  	int  	contadorPPPpropietarios=0,
 			contadorEgipcio=0, contadorBalines=0, contadorEuropeo=0, 
 			contadorPitbull=0, contadorRottweiler=0, contadortosaInu=0,
 			contadorLabrador=0, contadorGoldenRetriever=0, contadorPpp=0;
 	boolean estePropietarioTienePP;
 	
	do{
		do { //bucle por persona
			System.out.println("Introduce el numero del dni del propietario."); 
			dniprop=Util.introducirCadena();
		
			System.out.println("Cuantas mascotas tienes? (introduce un numero)");
			numMascotas=Util.leerInt();
			
		}while(numMascotas <= 0); //si el numero de mascotas es menor que 0 (-num) vuelve a pedir el dni del propietario.
		
		estePropietarioTienePP=false; // por omision el propietario NO tiene PPP (false)
		for(int i=1; i<=numMascotas; i++) 
		{
		 
			System.out. println("Cual es el numero del chip?");
			numChip=Util.leerInt();
			
			System.out.println("Que tipo de animal es? (perro/gato)");
			tipoAnimal=Util.introducirCadena();
			
			if (tipoAnimal.equals("perro")) 
			{
				System.out.println("Que raza es?");
		        razaPerro = Util.introducirCadena().toLowerCase();
		         
	            if (razaPerro.equals("pitbull")) {
	                contadorPitbull++;
	                contadorPpp++;
	                estePropietarioTienePP=true; //el "true" indica que este propietario tiene ppp
	                
	            } else if (razaPerro.equals("rottweiler")) {
	                contadorRottweiler++;
	                contadorPpp++;
	                estePropietarioTienePP=true;
	              
	            } else if (razaPerro.equals("tosainu")) {
	                contadortosaInu++;
	                contadorPpp++;
	                estePropietarioTienePP=true;
	                
	            } else if (razaPerro.equals("labrador")) {
	                contadorLabrador++;
	            } else if (razaPerro.equals("goldenretriever")) {
	                contadorGoldenRetriever++;
	            }
	
	            
		   } else if (tipoAnimal.equals("gato")) 
		   {
	            System.out.println("Que raza es?");
	            razaGato = Util.introducirCadena().toLowerCase();
	            
	            if (razaGato.equals("egipcio")) {
	                contadorEgipcio++;
	            } else if (razaGato.equals("balines")) {
	                contadorBalines++;
	            } else if (razaGato.equals("europeo")) {
	                contadorEuropeo++;
	            }
		    }// gato
		 }//for
	
		 if (estePropietarioTienePP) { // si el propietario tiene perro ppp el contadorPPPpropietarios suma 1
		    	contadorPPPpropietarios++;
		 }
	
	  	 System.out.println("quieres registrar mas usuarios dale S para si N para no");
	  	opcion = Character.toUpperCase(Util.leerChar()); // sirve tanto si pones S en mayuscula y minuscula, ademas de recoger la respuesta
	 }while(opcion=='S');
	 System.out.println("Has terminado de registrar propietarios.");
		
	 
	 System.out.println("\nTotal perros potencialmente peligrosos (PPP): " + contadorPpp);
	 System.out.println("Total propietarios con perros potencialmente peligrosos (PPP): " + contadorPPPpropietarios);
	 System.out.println("\nClasificación de mascotas por razas:");
	 System.out.println("Pitbull: " + contadorPitbull);
	 System.out.println("Rottweiler: " + contadorRottweiler);
	 System.out.println("TosaInu: " + contadortosaInu);
	 System.out.println("Labrador: " + contadorLabrador);
	 System.out.println("Golden Retriever: " + contadorGoldenRetriever);
	 System.out.println("Egipcio: " + contadorEgipcio);
	 System.out.println("Balines: " + contadorBalines);
	 System.out.println("Europeo: " + contadorEuropeo);
	 //sale por pantalla la clasificacion y los totales(contadorPpp y contadorPPPpropietarios)
 }
 
 }




 
 
 


 
 
 

