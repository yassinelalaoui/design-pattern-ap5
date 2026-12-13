package org.sid.neural.observer;

import org.sid.neural.state.NetworkStatus;

public final class Dashboard implements NetworkObserver {
    @Override
    public void onStateChanged(NetworkStatus previous, NetworkStatus current) {
        System.out.println("[Tableau de bord] État : " + previous + " → " + current);
    }
}
