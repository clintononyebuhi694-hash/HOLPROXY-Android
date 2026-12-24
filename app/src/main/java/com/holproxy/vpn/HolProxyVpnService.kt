
package com.holproxy.vpn

import android.net.VpnService
import android.content.Intent
import android.os.IBinder

class HolProxyVpnService : VpnService() {

    override fun onBind(intent: Intent?): IBinder? {
        return super.onBind(intent)
    }

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {
        // VPN tunnel implementation will be added next.
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}
