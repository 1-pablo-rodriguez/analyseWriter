package analyseWriter.OnLineVersions;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

import analyseWriter.MEPTL.commandes;

public class verificationNewVersion {

    private static final String PAGE_VERSIONS = "https://forge.chapril.org/pablo/analyseWriter/releases";
    private static final int DELAI_MAX_MS = 5000;
    private static final Pattern CODE_VERSION = Pattern.compile("V\\d+\\.\\d+\\.\\d+");

    public verificationNewVersion() {
        HttpURLConnection connexion = null;
        try {
            connexion = (HttpURLConnection) new URL(PAGE_VERSIONS).openConnection();
            connexion.setConnectTimeout(DELAI_MAX_MS);
            connexion.setReadTimeout(DELAI_MAX_MS);

            int statut = connexion.getResponseCode();
            if (statut != HttpURLConnection.HTTP_OK) {
                throw new IOException("HTTP " + statut);
            }

            StringBuilder contenu = new StringBuilder();
            try (BufferedReader lecteur = new BufferedReader(
                    new InputStreamReader(connexion.getInputStream(), StandardCharsets.UTF_8))) {
                String ligne;
                while ((ligne = lecteur.readLine()) != null) {
                    contenu.append(ligne);
                }
            }

            var versions = CODE_VERSION.matcher(contenu);
            while (versions.find()) {
                String version = versions.group();
                if (versionNombre(version.substring(1)) > 0) {
                    commandes.newVersion = true;
                    commandes.nameNewVersion = version;
                    System.out.println("Nouvelle version disponible : " + version);
                    return;
                }
            }
        } catch (IOException erreur) {
            System.err.println("Vérification des mises à jour indisponible : " + erreur.getMessage());
        } finally {
            if (connexion != null) {
                connexion.disconnect();
            }
        }
    }

    /** Renvoie zéro si la version proposée ne dépasse pas la version installée. */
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
