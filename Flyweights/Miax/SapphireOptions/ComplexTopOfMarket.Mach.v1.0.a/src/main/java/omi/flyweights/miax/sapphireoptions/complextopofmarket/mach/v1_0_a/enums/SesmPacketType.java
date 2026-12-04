package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums;

/**
 * SesM protocol packet type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SesmPacketType {

    /**
     * SesM sequenced data packet
     */
    SEQUENCED_DATA_PACKET('s'),

    /**
     * SesM unsequenced data packet
     */
    UNSEQUENCED_DATA_PACKET('U'),

    /**
     * SesM Login Request
     */
    LOGIN_REQUEST('l'),

    /**
     * SesM Login Response
     */
    LOGIN_RESPONSE('r'),

    /**
     * SesM Synchronization Complete
     */
    SYNCHRONIZATION_COMPLETE('c'),

    /**
     * SesM Retransmission Request
     */
    RETRANSMISSION_REQUEST('a'),

    /**
     * SesM Logout Request
     */
    LOGOUT_REQUEST('X'),

    /**
     * SesM Logout Request
     */
    GOODBYE_PACKET('G'),

    /**
     * SesM Trading Session Update
     */
    TRADING_SESSION_UPDATE('u'),

    /**
     * SesM Server Heartbeat
     */
    SERVER_HEARTBEAT('0'),

    /**
     * SesM Client Heartbeat
     */
    CLIENT_HEARTBEAT('1'),

    /**
     * SesM Test Packet
     */
    TEST_PACKET('T');

    private static final SesmPacketType[] BY_WIRE = new SesmPacketType[256];

    static {
        for (SesmPacketType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SesmPacketType(char wire) {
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
    public static SesmPacketType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
