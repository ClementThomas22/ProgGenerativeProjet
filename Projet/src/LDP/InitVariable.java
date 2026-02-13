/**
 */
package LDP;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Init Variable</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link LDP.InitVariable#getVariable <em>Variable</em>}</li>
 *   <li>{@link LDP.InitVariable#getType <em>Type</em>}</li>
 *   <li>{@link LDP.InitVariable#getValeurInitiale <em>Valeur Initiale</em>}</li>
 * </ul>
 *
 * @see LDP.LDPPackage#getInitVariable()
 * @model
 * @generated
 */
public interface InitVariable extends Action {
	/**
	 * Returns the value of the '<em><b>Variable</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Variable</em>' containment reference.
	 * @see #setVariable(Variable)
	 * @see LDP.LDPPackage#getInitVariable_Variable()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Variable getVariable();

	/**
	 * Sets the value of the '{@link LDP.InitVariable#getVariable <em>Variable</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Variable</em>' containment reference.
	 * @see #getVariable()
	 * @generated
	 */
	void setVariable(Variable value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see #setType(String)
	 * @see LDP.LDPPackage#getInitVariable_Type()
	 * @model
	 * @generated
	 */
	String getType();

	/**
	 * Sets the value of the '{@link LDP.InitVariable#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see #getType()
	 * @generated
	 */
	void setType(String value);

	/**
	 * Returns the value of the '<em><b>Valeur Initiale</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Valeur Initiale</em>' attribute.
	 * @see #setValeurInitiale(String)
	 * @see LDP.LDPPackage#getInitVariable_ValeurInitiale()
	 * @model
	 * @generated
	 */
	String getValeurInitiale();

	/**
	 * Sets the value of the '{@link LDP.InitVariable#getValeurInitiale <em>Valeur Initiale</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Valeur Initiale</em>' attribute.
	 * @see #getValeurInitiale()
	 * @generated
	 */
	void setValeurInitiale(String value);

} // InitVariable
