package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_b.enums;

/**
 * ESesM protocol packet type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EsesmPacketType {

    /**
     * ESesM sequenced data packet
     */
    SEQUENCED_DATA_PACKET('s'),

    /**
     * ESesM unsequenced data packet
     */
    UNSEQUENCED_DATA_PACKET('U'),

    /**
     * ESesM Login Request
     */
    LOGIN_REQUEST('l'),

    /**
     * ESesM Login Response
     */
    LOGIN_RESPONSE('r'),

    /**
     * ESesM Synchronization Complete
     */
    SYNCHRONIZATION_COMPLETE('c'),

    /**
     * ESesM Retransmission Request
     */
    RETRANSMISSION_REQUEST('a'),

    /**
     * ESesM Logout Request
     */
    LOGOUT_REQUEST('X'),

    /**
     * ESesM GoodBye Packet
     */
    GOODBYE_PACKET('G'),

    /**
     * ESesM Trading Session Update
     */
    TRADING_SESSION_UPDATE('u'),

    /**
     * ESesM Server Heartbeat
     */
    SERVER_HEARTBEAT('0'),

    /**
     * ESesM Client Heartbeat
     */
    CLIENT_HEARTBEAT('1'),

    /**
     * ESesM Test Packet
     */
    TEST_PACKET('T');

    private static final EsesmPacketType[] BY_WIRE = new EsesmPacketType[256];

    static {
        for (EsesmPacketType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EsesmPacketType(char wire) {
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
    public static EsesmPacketType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
