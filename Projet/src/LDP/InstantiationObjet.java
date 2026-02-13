/**
 */
package LDP;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Instantiation Objet</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link LDP.InstantiationObjet#getVariable <em>Variable</em>}</li>
 *   <li>{@link LDP.InstantiationObjet#getNomClasse <em>Nom Classe</em>}</li>
 * </ul>
 *
 * @see LDP.LDPPackage#getInstantiationObjet()
 * @model
 * @generated
 */
public interface InstantiationObjet extends Action {
	/**
	 * Returns the value of the '<em><b>Variable</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Variable</em>' containment reference.
	 * @see #setVariable(Variable)
	 * @see LDP.LDPPackage#getInstantiationObjet_Variable()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Variable getVariable();

	/**
	 * Sets the value of the '{@link LDP.InstantiationObjet#getVariable <em>Variable</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Variable</em>' containment reference.
	 * @see #getVariable()
	 * @generated
	 */
	void setVariable(Variable value);

	/**
	 * Returns the value of the '<em><b>Nom Classe</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom Classe</em>' attribute.
	 * @see #setNomClasse(String)
	 * @see LDP.LDPPackage#getInstantiationObjet_NomClasse()
	 * @model
	 * @generated
	 */
	String getNomClasse();

	/**
	 * Sets the value of the '{@link LDP.InstantiationObjet#getNomClasse <em>Nom Classe</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom Classe</em>' attribute.
	 * @see #getNomClasse()
	 * @generated
	 */
	void setNomClasse(String value);

} // InstantiationObjet
