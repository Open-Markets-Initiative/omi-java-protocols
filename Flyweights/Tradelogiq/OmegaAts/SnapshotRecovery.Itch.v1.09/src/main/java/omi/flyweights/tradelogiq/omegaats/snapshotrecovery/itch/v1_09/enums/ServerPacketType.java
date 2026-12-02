package omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.enums;

/**
 * Code identifying the packet the server sends
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ServerPacketType {

    /**
     * Login Accepted Packet
     */
    LOGIN_ACCEPTED_PACKET('A'),

    /**
     * Login Rejected Packet
     */
    LOGIN_REJECTED_PACKET('J'),

    /**
     * Sequenced Data Packet
     */
    SEQUENCED_DATA_PACKET('S'),

    /**
     * Server Heartbeat Packet
     */
    SERVER_HEARTBEAT_PACKET('H');

    private static final ServerPacketType[] BY_WIRE = new ServerPacketType[256];

    static {
        for (ServerPacketType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ServerPacketType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static ServerPacketType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
