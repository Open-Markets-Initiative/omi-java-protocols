package omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums;

import java.util.Optional;

/**
 * SesM protocol packet type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SesmPacketType {

    /**
     * Sequenced data packet
     */
    SEQUENCED_DATA_PACKET('S', "Sequenced data packet"),

    /**
     * Unsequenced data packet
     */
    UNSEQUENCED_DATA_PACKET('U', "Unsequenced data packet"),

    /**
     * Login request packet
     */
    LOGIN_REQUEST('L', "Login request packet"),

    /**
     * Login response packet
     */
    LOGIN_RESPONSE('R', "Login response packet"),

    /**
     * Synchronization complete packet
     */
    SYNCHRONIZATION_COMPLETE('C', "Synchronization complete packet"),

    /**
     * Retransmission request packet
     */
    RETRANSMISSION_REQUEST('A', "Retransmission request packet"),

    /**
     * Logout request packet
     */
    LOGOUT_REQUEST('X', "Logout request packet"),

    /**
     * GoodBye packet
     */
    GOODBYE_PACKET('G', "GoodBye packet"),

    /**
     * End of Session packet
     */
    END_OF_SESSION('E', "End of Session packet"),

    /**
     * Server Heartbeat packet
     */
    SERVER_HEARTBEAT('0', "Server Heartbeat packet"),

    /**
     * Client Heartbeat packet
     */
    CLIENT_HEARTBEAT('1', "Client Heartbeat packet"),

    /**
     * Test packet
     */
    TEST_PACKET('T', "Test packet");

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
            case 'S' -> Optional.of(SEQUENCED_DATA_PACKET);
            case 'U' -> Optional.of(UNSEQUENCED_DATA_PACKET);
            case 'L' -> Optional.of(LOGIN_REQUEST);
            case 'R' -> Optional.of(LOGIN_RESPONSE);
            case 'C' -> Optional.of(SYNCHRONIZATION_COMPLETE);
            case 'A' -> Optional.of(RETRANSMISSION_REQUEST);
            case 'X' -> Optional.of(LOGOUT_REQUEST);
            case 'G' -> Optional.of(GOODBYE_PACKET);
            case 'E' -> Optional.of(END_OF_SESSION);
            case '0' -> Optional.of(SERVER_HEARTBEAT);
            case '1' -> Optional.of(CLIENT_HEARTBEAT);
            case 'T' -> Optional.of(TEST_PACKET);
            default -> Optional.empty();
        };
    }
}
