/**
 */
package LDP.impl;

import LDP.AppelMethode;
import LDP.LDPPackage;
import LDP.Variable;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Appel Methode</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link LDP.impl.AppelMethodeImpl#getNomMethode <em>Nom Methode</em>}</li>
 *   <li>{@link LDP.impl.AppelMethodeImpl#getObjetCible <em>Objet Cible</em>}</li>
 *   <li>{@link LDP.impl.AppelMethodeImpl#getParametres <em>Parametres</em>}</li>
 *   <li>{@link LDP.impl.AppelMethodeImpl#getVariableRetour <em>Variable Retour</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AppelMethodeImpl extends ActionImpl implements AppelMethode {
	/**
	 * The default value of the '{@link #getNomMethode() <em>Nom Methode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNomMethode()
	 * @generated
	 * @ordered
	 */
	protected static final String NOM_METHODE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getNomMethode() <em>Nom Methode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNomMethode()
	 * @generated
	 * @ordered
	 */
	protected String nomMethode = NOM_METHODE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getObjetCible() <em>Objet Cible</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getObjetCible()
	 * @generated
	 * @ordered
	 */
	protected Variable objetCible;

	/**
	 * The cached value of the '{@link #getParametres() <em>Parametres</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getParametres()
	 * @generated
	 * @ordered
	 */
	protected EList<Variable> parametres;

	/**
	 * The cached value of the '{@link #getVariableRetour() <em>Variable Retour</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVariableRetour()
	 * @generated
	 * @ordered
	 */
	protected Variable variableRetour;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AppelMethodeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return LDPPackage.Literals.APPEL_METHODE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getNomMethode() {
		return nomMethode;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNomMethode(String newNomMethode) {
		String oldNomMethode = nomMethode;
		nomMethode = newNomMethode;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, LDPPackage.APPEL_METHODE__NOM_METHODE, oldNomMethode, nomMethode));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Variable getObjetCible() {
		if (objetCible != null && objetCible.eIsProxy()) {
			InternalEObject oldObjetCible = (InternalEObject)objetCible;
			objetCible = (Variable)eResolveProxy(oldObjetCible);
			if (objetCible != oldObjetCible) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, LDPPackage.APPEL_METHODE__OBJET_CIBLE, oldObjetCible, objetCible));
			}
		}
		return objetCible;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Variable basicGetObjetCible() {
		return objetCible;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setObjetCible(Variable newObjetCible) {
		Variable oldObjetCible = objetCible;
		objetCible = newObjetCible;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, LDPPackage.APPEL_METHODE__OBJET_CIBLE, oldObjetCible, objetCible));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Variable> getParametres() {
		if (parametres == null) {
			parametres = new EObjectResolvingEList<Variable>(Variable.class, this, LDPPackage.APPEL_METHODE__PARAMETRES);
		}
		return parametres;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Variable getVariableRetour() {
		if (variableRetour != null && variableRetour.eIsProxy()) {
			InternalEObject oldVariableRetour = (InternalEObject)variableRetour;
			variableRetour = (Variable)eResolveProxy(oldVariableRetour);
			if (variableRetour != oldVariableRetour) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, LDPPackage.APPEL_METHODE__VARIABLE_RETOUR, oldVariableRetour, variableRetour));
			}
		}
		return variableRetour;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Variable basicGetVariableRetour() {
		return variableRetour;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVariableRetour(Variable newVariableRetour) {
		Variable oldVariableRetour = variableRetour;
		variableRetour = newVariableRetour;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, LDPPackage.APPEL_METHODE__VARIABLE_RETOUR, oldVariableRetour, variableRetour));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case LDPPackage.APPEL_METHODE__NOM_METHODE:
				return getNomMethode();
			case LDPPackage.APPEL_METHODE__OBJET_CIBLE:
				if (resolve) return getObjetCible();
				return basicGetObjetCible();
			case LDPPackage.APPEL_METHODE__PARAMETRES:
				return getParametres();
			case LDPPackage.APPEL_METHODE__VARIABLE_RETOUR:
				if (resolve) return getVariableRetour();
				return basicGetVariableRetour();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case LDPPackage.APPEL_METHODE__NOM_METHODE:
				setNomMethode((String)newValue);
				return;
			case LDPPackage.APPEL_METHODE__OBJET_CIBLE:
				setObjetCible((Variable)newValue);
				return;
			case LDPPackage.APPEL_METHODE__PARAMETRES:
				getParametres().clear();
				getParametres().addAll((Collection<? extends Variable>)newValue);
				return;
			case LDPPackage.APPEL_METHODE__VARIABLE_RETOUR:
				setVariableRetour((Variable)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case LDPPackage.APPEL_METHODE__NOM_METHODE:
				setNomMethode(NOM_METHODE_EDEFAULT);
				return;
			case LDPPackage.APPEL_METHODE__OBJET_CIBLE:
				setObjetCible((Variable)null);
				return;
			case LDPPackage.APPEL_METHODE__PARAMETRES:
				getParametres().clear();
				return;
			case LDPPackage.APPEL_METHODE__VARIABLE_RETOUR:
				setVariableRetour((Variable)null);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case LDPPackage.APPEL_METHODE__NOM_METHODE:
				return NOM_METHODE_EDEFAULT == null ? nomMethode != null : !NOM_METHODE_EDEFAULT.equals(nomMethode);
			case LDPPackage.APPEL_METHODE__OBJET_CIBLE:
				return objetCible != null;
			case LDPPackage.APPEL_METHODE__PARAMETRES:
				return parametres != null && !parametres.isEmpty();
			case LDPPackage.APPEL_METHODE__VARIABLE_RETOUR:
				return variableRetour != null;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (nomMethode: ");
		result.append(nomMethode);
		result.append(')');
		return result.toString();
	}

} //AppelMethodeImpl
