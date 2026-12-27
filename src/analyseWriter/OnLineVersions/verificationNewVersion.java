package analyseWriter.OnLineVersions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import analyseWriter.MEPTL.commandes;



public class verificationNewVersion {
	
	
	
	 public verificationNewVersion() {
		 	   
		 
	        String host = "forge.chapril.org";
	        int timeout = 2000; // 5 seconds

	        // Vérifier la connectivité avec un ping
	        try {
	            InetAddress address = InetAddress.getByName(host);
	            if (!address.isReachable(timeout)) {
	                System.err.println("Host is not reachable: " + host);
	                return; // Sortir de la procédure si le ping échoue
	            }
	        } catch (UnknownHostException e) {
	            System.err.println("Unknown host: " + host);
	            return; // Sortir de la procédure si l'hôte est inconnu
	        } catch (IOException e) {
	            System.err.println("IOException during ping: " + e.getMessage());
	            return; // Sortir de la procédure en cas d'IOException
	        }
		 
	 		HttpURLConnection conn = null ;
		    try {
		    	
		    	URL url = new URL("https://forge.chapril.org/pablo/analyseWriter/releases");
	            conn = (HttpURLConnection) url.openConnection();
	            conn.setRequestMethod("GET");
	            conn.setConnectTimeout(5000); // 5 seconds timeout for connection
	            conn.setReadTimeout(5000); // 5 seconds timeout for reading

	            int status = conn.getResponseCode();
	            if (status != HttpURLConnection.HTTP_OK) {
	                throw new IOException("HTTP error code: " + status);
	            }


		        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
		        
		        String line;
		        StringBuilder content = new StringBuilder();

		        while ((line = reader.readLine()) != null) {
		            content.append(line);
		        }
		        reader.close();
		        conn.disconnect();
		        
		     // Motif de la sous-chaîne recherchée Vx.x.x
		        String pattern = "V\\d+\\.\\d+\\.\\d+";

		        // Création du motif de recherche
		        Pattern regex = Pattern.compile(pattern);

		        // Création du matcher pour l'entrée donnée
		        Matcher matcher = regex.matcher(content);

		        //Version max
		        int versionMax = 0;
		        
		        // Parcours des correspondances
		        while (matcher.find()) {
		            // Récupération de la sous-chaîne correspondante
		            String match = matcher.group();

		            // Conversion en nombre entier
		            String numericString = match.replaceAll("[^\\d.]", "");

		            
		            versionMax = versionNombre(numericString);
		            
		            if(versionMax>0) {
		            	 System.out.println("La nouvelle version est disponible !");
		            	 System.out.println(match);
		            	 commandes.newVersion = true;
		            	 commandes.nameNewVersion = match;
		            	 return;
		            }
		        }
		    } catch (IOException e) {
		    	if(conn!=null) conn.disconnect();
		        e.printStackTrace();
		    }
	
	 }
	 
	 
	 /**
	     * Retour un entier qui correspond à la version.<br>
	     * La première valeur est multipliée par 1 000 000.<br>
	     * La seconde valeur est multipliée par 1 000.<br>
	     * La troisième valeur n'est pas multipliée.<vr>
	     * 
	     * @param versionForge
	     * @return
	     */
	    public static Integer versionNombre(String versionForge) {
	    	String[] VersionApplicationSplit = commandes.version.replaceAll("V", "").split("\\.");
	   	 	String[] VersionForgeSplit = versionForge.split("\\.");
	    	
	        boolean newVersion = false;
	        
	        if( Integer.valueOf(VersionApplicationSplit[0]) < Integer.valueOf(VersionForgeSplit[0]) ) {
	        	newVersion=true;
	        }else if ((Integer.valueOf(VersionApplicationSplit[0])==Integer.valueOf(VersionForgeSplit[0]))
				&& (Integer.valueOf(VersionApplicationSplit[1]) < Integer.valueOf(VersionForgeSplit[1]))) {
	        	newVersion=true;
	        }else if ((Integer.valueOf(VersionApplicationSplit[0])==Integer.valueOf(VersionForgeSplit[0]))
	    			&& (Integer.valueOf(VersionApplicationSplit[1]) == Integer.valueOf(VersionForgeSplit[1]))
	    			&& (Integer.valueOf(VersionApplicationSplit[2])<Integer.valueOf(VersionForgeSplit[2])) ){
	        	newVersion=true;
			}
	        
	        if(newVersion) {
	        	return Integer.valueOf(VersionForgeSplit[0])*1000000 + Integer.valueOf(VersionForgeSplit[1])*1000 + Integer.valueOf(VersionForgeSplit[2]);
	        }
	        
	        return 0;
	    }
	    
		
	 
	 
}


