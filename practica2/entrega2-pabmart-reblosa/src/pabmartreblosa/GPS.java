package pabmartreblosa;
/**
 * Clase que representa coordenadas GPS con funcione para convertir entre tipo de coordenadas y 
 * calculo de distancias.
 * Todas las funciones estan implementadas para ambos tipos de coordenada.
 * 
 * @author pabmart2
 * @author reblosa
 */
public class GPS {
	private double latitudGD;
	private double longitudGD;
	
	/**
	 * Constructor principal con coordenadas en grados decimales.
	 * 
	 * @param latitud Latitud en grados decimales, debe  estar entre -90 y 90.
	 * @param longitud Longitud en grados decimales, debe estar entre -180 y 180.
	 * @throws IllegalArgumentException si la latitud o longitud esta fuera de rango.
	 */ 
	public GPS(double latitud, double longitud) {
		if (latitud < -90 || latitud > 90) {
            throw new IllegalArgumentException("Latitud debe estar entre -90 y 90 grados");
        }
        if (longitud < -180 || longitud > 180) {
            throw new IllegalArgumentException("Longitud debe estar entre -180 y 180 grados");
        }
		this.latitudGD = latitud;
		this.longitudGD = longitud;
	}
	
	/**
	 * Constructor por defecto que inicializa las coordenadas en (0.0, 0.0).
	 */
	public GPS() {
		this.latitudGD = 0.0;
		this.longitudGD = 0.0;
	}
	
	/**
	 * Constuctor con coordenadas en GMS.
	 * 
	 * @param gradosLatitud Grados latitud, entre 0 y 89.
	 * @param minutosLatitud Minutos latitud, entre 0 y 59.
	 * @param segundosLatitud Segundos latitud, entre 0 y 59.99....
	 * @param signoLatitud Hemisferio latitud = 'N' Norte o 'S' Sur.
	 * @param gradosLongitud Grados longitud, entre 0 y 89.
	 * @param minutosLongitud Minutos longitud, entre 0 y 59.
	 * @param segundosLongitud Segundos longitud, entre 0 y 59.99....
	 * @param signoLongitud Hemisferio longitud = 'E' Este o 'O' Oeste.
	 * @throws IllegalArgumentException si algun parametro esta fuera de rango o los hemisferios no son 
	 * los adecuados.
	 */
	public GPS(int gradosLatitud, int minutosLatitud, double segundosLatitud, char hemisferioLatitud, int gradosLongitud,
			int minutosLongitud, double segundosLongitud, char hemisferioLongitud) {
		if  (gradosLatitud < 0 || gradosLatitud >= 90) {
			throw new IllegalArgumentException("Los grados de latitud deben estar entre 0 y 90");
		}
		if (minutosLatitud < 0 || minutosLatitud >= 60) {
            throw new IllegalArgumentException("Minutos de latitud deben estar entre 0 y 59");
        }
        if (segundosLatitud < 0 || segundosLatitud >= 60) {
            throw new IllegalArgumentException("Segundos de latitud deben estar entre 0 y 59.999...");
        }
        if (hemisferioLatitud != 'N' && hemisferioLatitud != 'S') {
        	throw new IllegalArgumentException("El hemisferio de la Latitud debe ser N (Norte) o S (Sur)");
        }
        if  (gradosLongitud < 0 || gradosLongitud >= 180) {
			throw new IllegalArgumentException("Los grados de longitud deben estar entre 0 y 180");
        }
			if (minutosLongitud < 0 || minutosLongitud >= 60) {
            throw new IllegalArgumentException("Minutos de longitud deben estar entre 0 y 59");
        }
        if (segundosLongitud < 0 || segundosLongitud >= 60) {
            throw new IllegalArgumentException("Segundos de longitud deben estar entre 0 y 59.999...");
        }
        if (hemisferioLongitud != 'E' && hemisferioLongitud != 'O') {
        	throw new IllegalArgumentException("El hemisferio de la Longitud debe ser E (Este) u O (Oeste)");
        }
		this.latitudGD = convertirGMSaGD(gradosLatitud, minutosLatitud, segundosLatitud, hemisferioLatitud);
		this.longitudGD = convertirGMSaGD(gradosLongitud, minutosLongitud, segundosLongitud, hemisferioLongitud);
	}
	
	/**
	 * Convierte coordenadas GMS a GD.
	 * 
	 * @param grados Grados.
	 * @param minutos Minutos.
	 * @param segundos Segundos.
	 * @param hemisferio 'N' o 'S' para latitud y 'E' o 'O' para longitud, de esto depende del signo.
	 * @return Coordenadas convertida en grados decimales.
	 */
	private double convertirGMSaGD(int grados, int minutos, double segundos, char hemisferio) {
		double gd = grados + minutos/60.0 + segundos/3600.0;
		
		if (hemisferio == 'S' || hemisferio == 'O') {
			gd = -gd;
		}
		
		return gd;
	}
	
	/**
	 * Obtiene los grados de latitud en GMS.
	 * 
	 * @return Grados de latitud en GMS.
	 */
	public int getGradosLatitud() {
		double abs = Math.abs(latitudGD);
		return (int) abs;
	}
	
	/**
	 * Obtiene los minutos de latitud en GMS.
	 * 
	 * @return Minutos de latitud en GMS.
	 */
	public int getMinutosLatitud() {
		double abs = Math.abs(latitudGD);
		double parteDecimal = abs - getGradosLatitud();
		double minutosDecimal = parteDecimal * 60;
		return (int) minutosDecimal;
	}
	
	/**
	 * Obtiene los segundos de latitud en GMS.
	 * 
	 * @return Segundos de latitud en GMS.
	 */
	public double getSegundosLatitud() {
		double abs = Math.abs(latitudGD);
		double parteDecimal = abs - getGradosLatitud();
		double minutosDecimal = parteDecimal * 60;
		double segundos = (minutosDecimal - getMinutosLatitud())*60;
		return Math.round(segundos * 1000.0) / 1000.0;
	}
	
	/**
	 * Obtiene el hemisferio de latitud.
	 * 
	 * @return 'N' para norte y 'S' para sur.
	 */
	public char getHemisferioLatitud() {
		char hemisferio = 'N';
		if (latitudGD < 0) { hemisferio = 'S'; }
		return hemisferio;
	}
	
	/**
	 * Obtiene los grados de longitud en GMS.
	 * 
	 * @return Grados de longitud en GMS.
	 */
	public int getGradosLongitud() {
		double abs = Math.abs(longitudGD);
		return (int) abs;
	}
	
	/**
	 * Obtiene los minutos de longitud en GMS.
	 * 
	 * @return Minutos de longitud en GMS.
	 */
	public int getMinutosLongitud() {
		double abs = Math.abs(longitudGD);
		double parteDecimal = abs - getGradosLongitud();
		double minutosDecimal = parteDecimal * 60;
		return (int) minutosDecimal;
	}
	
	/**
	 * Obtiene los segundos de longitud en GMS.
	 * 
	 * @return Segundos de longitud en GMS.
	 */
	public double getSegundosLongitud() {
		double abs = Math.abs(longitudGD);
		double parteDecimal = abs - getGradosLongitud();
		double minutosDecimal = parteDecimal * 60;
		double segundos = (minutosDecimal - getMinutosLongitud())*60;
		return Math.round(segundos * 1000.0) / 1000.0;
	}
	
	/**
	 * Obtiene el hemisferio de longitud.
	 * 
	 * @return 'E' para este y 'O' para oeste.
	 */
	public char getHemisferioLongitud() {
		char hemisferio = 'E';
		if (longitudGD < 0) { hemisferio = 'O'; }
		return hemisferio;
	}
	
	/**
	 * Obtiene la latitud en GD.
	 * 
	 * @return Latitud en GD.
	 */
	public double getLatitudGD() {
		return this.latitudGD;
	}
	
	/**
	 * Obtiene la longitud en GD.
	 * 
	 * @return Longitud en GD.
	 */
	public double getLongitudGD() {
		return this.longitudGD;
	}
	
	/**
	 * Obtiene la latitud en formato GMS como texto.
	 * 
	 * @return String con la latitud: "gradosº minutos' segundos'' hemisferio".
	 */
	public String getLatitudGMS() {
		return getGradosLatitud() + "º " + getMinutosLatitud() + "' " + getSegundosLatitud() + "'' " + getHemisferioLatitud();
	}
	
	/**
	 * Obtiene la longitud en formato GMS como texto.
	 * 
	 * @return String con la longitud: "gradosº minutos' segundos'' hemisferio".
	 */
	public String getLongitudGMS() {
		return getGradosLongitud() + "º " + getMinutosLongitud() + "' " + getSegundosLongitud() + "'' " + getHemisferioLongitud();	
	}
	
	/**
	 * Calcula la distancia en metros entre este punto GPS y otro punto dado utilizando
	 *  la fórmula de Haversine
	 *  
	 * @param otro El otro punto GPS al que calcular la distancia.
	 * @return Distancia en metros entre los dos puntos.
	 */
	public double distanciaA(GPS otro) {
	    final double radioTierraKm = 6371.0;
	    final double radioTierraM = radioTierraKm * 1000; 
	    
	    double lat1 = Math.toRadians(this.latitudGD);
	    double lon1 = Math.toRadians(this.longitudGD);
	    double lat2 = Math.toRadians(otro.latitudGD);
	    double lon2 = Math.toRadians(otro.longitudGD);
	    
	    double dLat = lat2 - lat1;
	    double dLon = lon2 - lon1;
	    
	    double a = Math.sin(dLat/2) * Math.sin(dLat/2) +
	               Math.cos(lat1) * Math.cos(lat2) *
	               Math.sin(dLon/2) * Math.sin(dLon/2);
	    
	    double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
	    
	    return radioTierraM*c;
	}

	/**
	 * Calcula la distancia en kilómetros entre este punto GPS y otro punto dado.
	 * 
	 * @param otro El otro punto GPS al que calcular la distancia
	 * @return Distancia en kilómetros entre los dos puntos
	 */
	public double distanciaAKilometros(GPS otro) {
	    return distanciaA(otro) / 1000.0;
	}
	
	/**
	 * Compara gps con otro objeto
	 * @param obj objeto a comparar
	 * @return True si son iguales, False si no 
	 */
	@Override
    public boolean equals(Object obj) {
        if (this == obj) { return true; }
        
        if (obj == null || getClass() != obj.getClass()) { return false; }
        
        GPS other = (GPS) obj;
        
        return Double.compare(this.latitudGD, other.latitudGD) == 0 &&
               Double.compare(this.longitudGD, other.longitudGD) == 0;
    }
	
	/**
	 * Devuelve una representacion en forma de texto
	 * @return Cadena de texto con la informacion
	 */
	@Override
    public String toString() {
        return "GPS Latitud: " + latitudGD + " | " + getLatitudGMS() + ", " +
               "Longitud: " + longitudGD + " | " + getLongitudGMS();
    }
	
	/**
	 * Crea una copia de GPS y la devuelve
	 * @return Nueva copia
	 */
    @Override
    public GPS clone() {
        return new GPS(this.latitudGD, this.longitudGD);
    }
}
