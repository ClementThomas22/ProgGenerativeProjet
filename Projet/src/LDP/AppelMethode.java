/**
 */
package LDP;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Appel Methode</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link LDP.AppelMethode#getNomMethode <em>Nom Methode</em>}</li>
 *   <li>{@link LDP.AppelMethode#getObjetCible <em>Objet Cible</em>}</li>
 *   <li>{@link LDP.AppelMethode#getParametres <em>Parametres</em>}</li>
 *   <li>{@link LDP.AppelMethode#getVariableRetour <em>Variable Retour</em>}</li>
 * </ul>
 *
 * @see LDP.LDPPackage#getAppelMethode()
 * @model
 * @generated
 */
public interface AppelMethode extends Action {
	/**
	 * Returns the value of the '<em><b>Nom Methode</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom Methode</em>' attribute.
	 * @see #setNomMethode(String)
	 * @see LDP.LDPPackage#getAppelMethode_NomMethode()
	 * @model
	 * @generated
	 */
	String getNomMethode();

	/**
	 * Sets the value of the '{@link LDP.AppelMethode#getNomMethode <em>Nom Methode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom Methode</em>' attribute.
	 * @see #getNomMethode()
	 * @generated
	 */
	void setNomMethode(String value);

	/**
	 * Returns the value of the '<em><b>Objet Cible</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Objet Cible</em>' reference.
	 * @see #setObjetCible(Variable)
	 * @see LDP.LDPPackage#getAppelMethode_ObjetCible()
	 * @model required="true"
	 * @generated
	 */
	Variable getObjetCible();

	/**
	 * Sets the value of the '{@link LDP.AppelMethode#getObjetCible <em>Objet Cible</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Objet Cible</em>' reference.
	 * @see #getObjetCible()
	 * @generated
	 */
	void setObjetCible(Variable value);

	/**
	 * Returns the value of the '<em><b>Parametres</b></em>' reference list.
	 * The list contents are of type {@link LDP.Variable}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Parametres</em>' reference list.
	 * @see LDP.LDPPackage#getAppelMethode_Parametres()
	 * @model
	 * @generated
	 */
	EList<Variable> getParametres();

	/**
	 * Returns the value of the '<em><b>Variable Retour</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Variable Retour</em>' reference.
	 * @see #setVariableRetour(Variable)
	 * @see LDP.LDPPackage#getAppelMethode_VariableRetour()
	 * @model
	 * @generated
	 */
	Variable getVariableRetour();

	/**
	 * Sets the value of the '{@link LDP.AppelMethode#getVariableRetour <em>Variable Retour</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Variable Retour</em>' reference.
	 * @see #getVariableRetour()
	 * @generated
	 */
	void setVariableRetour(Variable value);

} // AppelMethode
