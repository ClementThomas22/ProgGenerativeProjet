/**
 */
package LDP.impl;

import LDP.Activite;
import LDP.Fourche;
import LDP.LDPPackage;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Fourche</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link LDP.impl.FourcheImpl#getActiviteEntrante <em>Activite Entrante</em>}</li>
 *   <li>{@link LDP.impl.FourcheImpl#getActivitesSortantes <em>Activites Sortantes</em>}</li>
 * </ul>
 *
 * @generated
 */
public class FourcheImpl extends MinimalEObjectImpl.Container implements Fourche {
	/**
	 * The cached value of the '{@link #getActiviteEntrante() <em>Activite Entrante</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getActiviteEntrante()
	 * @generated
	 * @ordered
	 */
	protected Activite activiteEntrante;

	/**
	 * The cached value of the '{@link #getActivitesSortantes() <em>Activites Sortantes</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getActivitesSortantes()
	 * @generated
	 * @ordered
	 */
	protected EList<Activite> activitesSortantes;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected FourcheImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return LDPPackage.Literals.FOURCHE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Activite getActiviteEntrante() {
		if (activiteEntrante != null && activiteEntrante.eIsProxy()) {
			InternalEObject oldActiviteEntrante = (InternalEObject)activiteEntrante;
			activiteEntrante = (Activite)eResolveProxy(oldActiviteEntrante);
			if (activiteEntrante != oldActiviteEntrante) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, LDPPackage.FOURCHE__ACTIVITE_ENTRANTE, oldActiviteEntrante, activiteEntrante));
			}
		}
		return activiteEntrante;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Activite basicGetActiviteEntrante() {
		return activiteEntrante;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setActiviteEntrante(Activite newActiviteEntrante) {
		Activite oldActiviteEntrante = activiteEntrante;
		activiteEntrante = newActiviteEntrante;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, LDPPackage.FOURCHE__ACTIVITE_ENTRANTE, oldActiviteEntrante, activiteEntrante));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Activite> getActivitesSortantes() {
		if (activitesSortantes == null) {
			activitesSortantes = new EObjectResolvingEList<Activite>(Activite.class, this, LDPPackage.FOURCHE__ACTIVITES_SORTANTES);
		}
		return activitesSortantes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case LDPPackage.FOURCHE__ACTIVITE_ENTRANTE:
				if (resolve) return getActiviteEntrante();
				return basicGetActiviteEntrante();
			case LDPPackage.FOURCHE__ACTIVITES_SORTANTES:
				return getActivitesSortantes();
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
			case LDPPackage.FOURCHE__ACTIVITE_ENTRANTE:
				setActiviteEntrante((Activite)newValue);
				return;
			case LDPPackage.FOURCHE__ACTIVITES_SORTANTES:
				getActivitesSortantes().clear();
				getActivitesSortantes().addAll((Collection<? extends Activite>)newValue);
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
			case LDPPackage.FOURCHE__ACTIVITE_ENTRANTE:
				setActiviteEntrante((Activite)null);
				return;
			case LDPPackage.FOURCHE__ACTIVITES_SORTANTES:
				getActivitesSortantes().clear();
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
			case LDPPackage.FOURCHE__ACTIVITE_ENTRANTE:
				return activiteEntrante != null;
			case LDPPackage.FOURCHE__ACTIVITES_SORTANTES:
				return activitesSortantes != null && !activitesSortantes.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //FourcheImpl
