package com.ruby.offlineupi.service;

import com.ruby.offlineupi.model.MeshPacket;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * A simulated phone in the mesh. Holds packets it has seen.
 *
 * In the real system, this state would be on a physical Android device,
 * with packets exchanged via BLE GATT characteristics.
 */
public class VirtualDevice {

    private final String deviceId;
    private final boolean hasInternet;
    private final String signalStrength;
    private final Map<String, MeshPacket> heldPackets = new ConcurrentHashMap<>();

    public VirtualDevice(String deviceId, boolean hasInternet , String signalStrength) {
        this.deviceId = deviceId;
        this.hasInternet = hasInternet;
        this.signalStrength = signalStrength;
    }

    public String getDeviceId() { return deviceId; }
    public boolean hasInternet() { return hasInternet; }
    public String getSignalStrength() {
        return signalStrength;
    }
    public void hold(MeshPacket packet) {
        heldPackets.putIfAbsent(packet.getPacketId(), packet);
    }

    public Collection<MeshPacket> getHeldPackets() {
        return heldPackets.values();
    }

    public boolean holds(String packetId) {
        return heldPackets.containsKey(packetId);
    }

    public int packetCount() {
        return heldPackets.size();
    }

    public void clear() {
        heldPackets.clear();
    }
}
