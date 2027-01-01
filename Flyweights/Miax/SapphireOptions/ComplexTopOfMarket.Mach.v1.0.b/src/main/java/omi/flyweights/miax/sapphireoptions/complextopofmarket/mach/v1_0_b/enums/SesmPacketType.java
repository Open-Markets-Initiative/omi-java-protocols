package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums;

/**
 * SesM protocol packet type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SesmPacketType {

    /**
     * Sequenced data packet
     */
    SEQUENCED_DATA_PACKET('S'),

    /**
     * Unsequenced data packet
     */
    UNSEQUENCED_DATA_PACKET('U'),

    /**
     * Login request packet
     */
    LOGIN_REQUEST('L'),

    /**
     * Login response packet
     */
    LOGIN_RESPONSE('R'),

    /**
     * Synchronization complete packet
     */
    SYNCHRONIZATION_COMPLETE('C'),

    /**
     * Retransmission request packet
     */
    RETRANSMISSION_REQUEST('A'),

    /**
     * Logout request packet
     */
    LOGOUT_REQUEST('X'),

    /**
     * GoodBye packet
     */
    GOODBYE_PACKET('G'),

    /**
     * End of Session packet
     */
    END_OF_SESSION('E'),

    /**
     * Server Heartbeat packet
     */
    SERVER_HEARTBEAT('0'),

    /**
     * Client Heartbeat packet
     */
    CLIENT_HEARTBEAT('1'),

    /**
     * Test packet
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
