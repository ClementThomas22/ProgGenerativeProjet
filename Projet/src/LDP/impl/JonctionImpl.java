/**
 */
package LDP.impl;

import LDP.Activite;
import LDP.Jonction;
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
 * An implementation of the model object '<em><b>Jonction</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link LDP.impl.JonctionImpl#getActivitesEntrantes <em>Activites Entrantes</em>}</li>
 *   <li>{@link LDP.impl.JonctionImpl#getActiviteSortante <em>Activite Sortante</em>}</li>
 * </ul>
 *
 * @generated
 */
public class JonctionImpl extends MinimalEObjectImpl.Container implements Jonction {
	/**
	 * The cached value of the '{@link #getActivitesEntrantes() <em>Activites Entrantes</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getActivitesEntrantes()
	 * @generated
	 * @ordered
	 */
	protected EList<Activite> activitesEntrantes;

	/**
	 * The cached value of the '{@link #getActiviteSortante() <em>Activite Sortante</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getActiviteSortante()
	 * @generated
	 * @ordered
	 */
	protected Activite activiteSortante;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected JonctionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return LDPPackage.Literals.JONCTION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Activite> getActivitesEntrantes() {
		if (activitesEntrantes == null) {
			activitesEntrantes = new EObjectResolvingEList<Activite>(Activite.class, this, LDPPackage.JONCTION__ACTIVITES_ENTRANTES);
		}
		return activitesEntrantes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Activite getActiviteSortante() {
		if (activiteSortante != null && activiteSortante.eIsProxy()) {
			InternalEObject oldActiviteSortante = (InternalEObject)activiteSortante;
			activiteSortante = (Activite)eResolveProxy(oldActiviteSortante);
			if (activiteSortante != oldActiviteSortante) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, LDPPackage.JONCTION__ACTIVITE_SORTANTE, oldActiviteSortante, activiteSortante));
			}
		}
		return activiteSortante;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Activite basicGetActiviteSortante() {
		return activiteSortante;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setActiviteSortante(Activite newActiviteSortante) {
		Activite oldActiviteSortante = activiteSortante;
		activiteSortante = newActiviteSortante;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, LDPPackage.JONCTION__ACTIVITE_SORTANTE, oldActiviteSortante, activiteSortante));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case LDPPackage.JONCTION__ACTIVITES_ENTRANTES:
				return getActivitesEntrantes();
			case LDPPackage.JONCTION__ACTIVITE_SORTANTE:
				if (resolve) return getActiviteSortante();
				return basicGetActiviteSortante();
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
			case LDPPackage.JONCTION__ACTIVITES_ENTRANTES:
				getActivitesEntrantes().clear();
				getActivitesEntrantes().addAll((Collection<? extends Activite>)newValue);
				return;
			case LDPPackage.JONCTION__ACTIVITE_SORTANTE:
				setActiviteSortante((Activite)newValue);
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
			case LDPPackage.JONCTION__ACTIVITES_ENTRANTES:
				getActivitesEntrantes().clear();
				return;
			case LDPPackage.JONCTION__ACTIVITE_SORTANTE:
				setActiviteSortante((Activite)null);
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
			case LDPPackage.JONCTION__ACTIVITES_ENTRANTES:
				return activitesEntrantes != null && !activitesEntrantes.isEmpty();
			case LDPPackage.JONCTION__ACTIVITE_SORTANTE:
				return activiteSortante != null;
		}
		return super.eIsSet(featureID);
	}

} //JonctionImpl
