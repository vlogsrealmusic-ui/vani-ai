package com.vaniai.core

object SimNetworkGuard {
    fun evaluateState(
        simReady: Boolean,
        networkConnected: Boolean,
        roaming: Boolean
    ): String {
        if (!simReady) return "WARN: SIM_NOT_READY"
        if (!networkConnected) return "OFFLINE: LOCAL_ONLY_MODE"
        if (roaming) return "ALERT: ROAMING_ACTIVE"
        return "OK: CONNECTED"
    }
}
