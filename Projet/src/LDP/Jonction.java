/**
 */
package LDP;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Jonction</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link LDP.Jonction#getActivitesEntrantes <em>Activites Entrantes</em>}</li>
 *   <li>{@link LDP.Jonction#getActiviteSortante <em>Activite Sortante</em>}</li>
 * </ul>
 *
 * @see LDP.LDPPackage#getJonction()
 * @model
 * @generated
 */
public interface Jonction extends EObject {
	/**
	 * Returns the value of the '<em><b>Activites Entrantes</b></em>' reference list.
	 * The list contents are of type {@link LDP.Activite}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Activites Entrantes</em>' reference list.
	 * @see LDP.LDPPackage#getJonction_ActivitesEntrantes()
	 * @model lower="2"
	 * @generated
	 */
	EList<Activite> getActivitesEntrantes();

	/**
	 * Returns the value of the '<em><b>Activite Sortante</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Activite Sortante</em>' reference.
	 * @see #setActiviteSortante(Activite)
	 * @see LDP.LDPPackage#getJonction_ActiviteSortante()
	 * @model required="true"
	 * @generated
	 */
	Activite getActiviteSortante();

	/**
	 * Sets the value of the '{@link LDP.Jonction#getActiviteSortante <em>Activite Sortante</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Activite Sortante</em>' reference.
	 * @see #getActiviteSortante()
	 * @generated
	 */
	void setActiviteSortante(Activite value);

} // Jonction
