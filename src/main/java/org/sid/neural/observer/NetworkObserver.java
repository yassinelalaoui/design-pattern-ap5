package org.sid.neural.observer;

import org.sid.neural.state.NetworkStatus;

public interface NetworkObserver {
    void onStateChanged(NetworkStatus previous, NetworkStatus current);
}
