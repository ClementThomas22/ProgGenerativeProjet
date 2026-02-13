/**
 */
package LDP;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Fourche</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link LDP.Fourche#getActiviteEntrante <em>Activite Entrante</em>}</li>
 *   <li>{@link LDP.Fourche#getActivitesSortantes <em>Activites Sortantes</em>}</li>
 * </ul>
 *
 * @see LDP.LDPPackage#getFourche()
 * @model
 * @generated
 */
public interface Fourche extends EObject {
	/**
	 * Returns the value of the '<em><b>Activite Entrante</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Activite Entrante</em>' reference.
	 * @see #setActiviteEntrante(Activite)
	 * @see LDP.LDPPackage#getFourche_ActiviteEntrante()
	 * @model required="true"
	 * @generated
	 */
	Activite getActiviteEntrante();

	/**
	 * Sets the value of the '{@link LDP.Fourche#getActiviteEntrante <em>Activite Entrante</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Activite Entrante</em>' reference.
	 * @see #getActiviteEntrante()
	 * @generated
	 */
	void setActiviteEntrante(Activite value);

	/**
	 * Returns the value of the '<em><b>Activites Sortantes</b></em>' reference list.
	 * The list contents are of type {@link LDP.Activite}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Activites Sortantes</em>' reference list.
	 * @see LDP.LDPPackage#getFourche_ActivitesSortantes()
	 * @model lower="2"
	 * @generated
	 */
	EList<Activite> getActivitesSortantes();

} // Fourche
