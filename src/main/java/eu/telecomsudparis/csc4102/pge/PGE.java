package eu.telecomsudparis.csc4102.pge;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

import eu.telecomsudparis.csc4102.util.OperationImpossible;

/**
 * Cette classe est le point d'entrée du système, c'est-à-dire la façade.
 * 
 * @author Denis Conan
 */
public class PGE {
	/**
	 * le nombre de points maximum par enfant. C'est le même pour tous et c'est un
	 * paramètre de configuration de l'application.
	 */
	private static int nBPointsMaxParEnfant;
	/**
	 * la collection des familles. Les enfants sont organisés par famille.
	 */
	private Map<String, Famille> familles;
	private Map<String, Cadeau> cadeaux;
	private Set<Reservation> reservations;

	/**
	 * construit la facade.
	 * 
	 * @param nbPtsMaxParEnfant le nombre de points maximum par enfant.
	 */
	public PGE(final int nbPtsMaxParEnfant) {
		cadeaux = new HashMap<>();
		reservations = new HashSet<>();
		
		if (nbPtsMaxParEnfant <= 0) {
			throw new IllegalArgumentException("nombre points max par enfant ne peut pas être négatif ou 0");
		}
		setNBPointsMaxParEnfant(nbPtsMaxParEnfant);
		familles = new HashMap<>();
	}

	/**
	 * l'invariant de la classe.
	 * 
	 * @return vrai lorsqu'il est vérifié.
	 */
	public boolean invariant() {
	    return nBPointsMaxParEnfant > 0
	            && familles != null
	            && cadeaux != null
	            && reservations != null;
	}

	/**
	 * obtient le nombre de points maximum par enfant.
	 * 
	 * @return la valeur entière.
	 */
	public static int getNBPointsMaxParEnfant() {
		return nBPointsMaxParEnfant;
	}

	/**
	 * fixe le nombre de points maximum par enfant.
	 * 
	 * @param nbPtsMaxParEnfant la nouvelle valeur.
	 */
	private static void setNBPointsMaxParEnfant(final int nbPtsMaxParEnfant) {
		nBPointsMaxParEnfant = nbPtsMaxParEnfant;
	}

	/**
	 * ajoute une famille.
	 * 
	 * @param idFamille         l'identifiant de la famille.
	 * @param description       la description de la famille.
	 * @throws OperationImpossible problème détecté par la logique métier.
	 */
	public void ajouterUneFamille(final String idFamille, final String description) throws OperationImpossible {
		if (idFamille == null || idFamille.isBlank()) {
			throw new OperationImpossible("id famille ne peut pas être null ou vide");
		}
		if (description == null || description.isBlank()) {
			throw new OperationImpossible("description ne peut pas être null ou vide");
		}
		if (familles.get(idFamille) != null) {
			throw new OperationImpossible("famille déjà existante avec id=" + idFamille);
		}
		var famille = new Famille(idFamille, description);
		familles.put(idFamille, famille);
	}

	/**
	 * liste les familles du système.
	 * 
	 * @return une collection de chaînes de caractères, une par famille.
	 */
	public List<String> listerLesFamilles() {
		return familles.values().stream().map(Famille::toString).toList();
	}
	
	/**
	 * Ajouter un enfant a une famille.
	 * 
	 */
	public void ajouterUnEnfantAFamille(String idFamille, String prenom, String nom) throws OperationImpossible {
	        if (prenom == null || prenom.isBlank() || nom == null || nom.isBlank()) {
	            throw new OperationImpossible("prenom et/ou nom null ou vide"); //
	        }
	        
	        Famille f = familles.get(idFamille);
	        if (f == null) {
	            throw new OperationImpossible("Famille introuvable : " + idFamille);
	        }

	        if (f.chercherEnfant(prenom, nom) != null) {
	            throw new OperationImpossible("L'enfant existe déjà dans cette famille");
	        }

	        try {
	            f.ajouterEnfant(prenom, nom);
	        } catch (IllegalArgumentException e) {
	            throw new OperationImpossible(e.getMessage());
	        }
	    }
	
	public void ajouterUnCadeau(final String id, final String description, final int stockMax, final int points)
	        throws OperationImpossible {
	    if (id == null || id.isBlank()) {
	        throw new OperationImpossible("id cadeau ne peut pas être null ou vide");
	    }
	    if (description == null || description.isBlank()) {
	        throw new OperationImpossible("description ne peut pas être null ou vide");
	    }
	    if (stockMax <= 0) {
	        throw new OperationImpossible("stockMax doit être > 0");
	    }
	    if (points <= 0) {
	        throw new OperationImpossible("points doit être > 0");
	    }
	    if (cadeaux.get(id) != null) {
	        throw new OperationImpossible("cadeau déjà existant avec id=" + id);
	    }
	    Cadeau c = new Cadeau(id, description, stockMax, points);
	    cadeaux.put(id, c);
	}
	
	public void ajouterUneReservation(final String idCadeau, final String idFamille, final String prenom, final String nom, final int quantite) throws OperationImpossible {
			if (idCadeau == null || idCadeau.isBlank()) {
				throw new OperationImpossible("id cadeau null ou vide");
				}
				if (idFamille == null || idFamille.isBlank()) {
				throw new OperationImpossible("id famille null ou vide");
				}
				if (prenom == null || prenom.isBlank() || nom == null || nom.isBlank()) {
				throw new OperationImpossible("prenom/nom null ou vide");
				}
				if (quantite <= 0) {
				throw new OperationImpossible("quantite doit être > 0");
				}
				
				Cadeau cadeau = cadeaux.get(idCadeau);
				if (cadeau == null) {
				throw new OperationImpossible("cadeau introuvable: " + idCadeau);
				}
				
				Famille famille = familles.get(idFamille);
				if (famille == null) {
				throw new OperationImpossible("famille introuvable: " + idFamille);
				}
				
				Enfant enfant = famille.chercherEnfant(prenom, nom);
				if (enfant == null) {
				throw new OperationImpossible("enfant introuvable dans la famille");
				}
				
				// pas de réservation existante pour (enfant, cadeau)
				Reservation candidate = new Reservation(enfant, cadeau, quantite);
				if (reservations.contains(candidate)) {
				throw new OperationImpossible("réservation déjà existante pour cet enfant et ce cadeau");
				}
				
				// points suffisants
				int coutTotal = cadeau.getNombrePoints() * quantite;
				try {
				enfant.debiterPoints(coutTotal);
				cadeau.reserver(quantite);
				} catch (IllegalArgumentException e) {
				throw new OperationImpossible(e.getMessage());
				}
				
				reservations.add(candidate);
				}
	
}
