package omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.enums;

import java.util.Optional;

/**
 * SesM protocol packet type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SesmPacketType {

    /**
     * SesM sequenced data packet
     */
    SEQUENCED_DATA_PACKET('s', "SesM sequenced data packet"),

    /**
     * SesM unsequenced data packet
     */
    UNSEQUENCED_DATA_PACKET('U', "SesM unsequenced data packet"),

    /**
     * SesM Login Request
     */
    LOGIN_REQUEST('l', "SesM Login Request"),

    /**
     * SesM Login Response
     */
    LOGIN_RESPONSE('r', "SesM Login Response"),

    /**
     * SesM Synchronization Complete
     */
    SYNCHRONIZATION_COMPLETE('c', "SesM Synchronization Complete"),

    /**
     * SesM Retransmission Request
     */
    RETRANSMISSION_REQUEST('a', "SesM Retransmission Request"),

    /**
     * SesM Logout Request
     */
    LOGOUT_REQUEST('X', "SesM Logout Request"),

    /**
     * SesM Logout Request
     */
    GOODBYE_PACKET('G', "SesM Logout Request"),

    /**
     * SesM Trading Session Update
     */
    TRADING_SESSION_UPDATE('u', "SesM Trading Session Update"),

    /**
     * SesM Server Heartbeat
     */
    SERVER_HEARTBEAT('0', "SesM Server Heartbeat"),

    /**
     * SesM Client Heartbeat
     */
    CLIENT_HEARTBEAT('1', "SesM Client Heartbeat"),

    /**
     * SesM Test Packet
     */
    TEST_PACKET('T', "SesM Test Packet");

    private final char wire;

    private final String description;

    SesmPacketType(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<SesmPacketType> fromWire(char wire) {
        return switch (wire) {
            case 's' -> Optional.of(SEQUENCED_DATA_PACKET);
            case 'U' -> Optional.of(UNSEQUENCED_DATA_PACKET);
            case 'l' -> Optional.of(LOGIN_REQUEST);
            case 'r' -> Optional.of(LOGIN_RESPONSE);
            case 'c' -> Optional.of(SYNCHRONIZATION_COMPLETE);
            case 'a' -> Optional.of(RETRANSMISSION_REQUEST);
            case 'X' -> Optional.of(LOGOUT_REQUEST);
            case 'G' -> Optional.of(GOODBYE_PACKET);
            case 'u' -> Optional.of(TRADING_SESSION_UPDATE);
            case '0' -> Optional.of(SERVER_HEARTBEAT);
            case '1' -> Optional.of(CLIENT_HEARTBEAT);
            case 'T' -> Optional.of(TEST_PACKET);
            default -> Optional.empty();
        };
    }
}
