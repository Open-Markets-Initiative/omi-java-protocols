package omi.miax.pearloptions.liquidityfeed.mach.v1_2_a.enums;

import java.util.Optional;

/**
 * Market-data Refresh request/response discriminator carried over the SesM unsequenced channel (Request Type R, Response Type r, End of Refresh E)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsequencedMessageType {

    /**
     * Sent by the firm over the PLF Retransmission Interface (SesM Unsequenced Data Packet) to request a Last Value Refresh of a particular data set identified by Refresh Message Type.
     */
    REFRESH_REQUEST_MESSAGE('R', "Sent by the firm over the PLF Retransmission Interface (SesM Unsequenced Data Packet) to request a Last Value Refresh of a particular data set identified by Refresh Message Type."),

    /**
     * Sent by MIAX Pearl Options over the PLF Retransmission Interface (SesM Unsequenced Data Packet) carrying one Application Message that satisfies a previous Refresh Request. Note: Pearl Options PDF assigns Response Type "R" (uppercase) to this message, colliding with the Request Type "R" byte; lowercase "r" is used here to match the Pearl convention for case-distinct discrimination.
     */
    REFRESH_RESPONSE_MESSAGE('r', "Sent by MIAX Pearl Options over the PLF Retransmission Interface (SesM Unsequenced Data Packet) carrying one Application Message that satisfies a previous Refresh Request. Note: Pearl Options PDF assigns Response Type \"R\" (uppercase) to this message, colliding with the Request Type \"R\" byte; lowercase \"r\" is used here to match the Pearl convention for case-distinct discrimination."),

    /**
     * Sent by MIAX Pearl Options over the PLF Retransmission Interface (SesM Unsequenced Data Packet) when the refresh response is complete.
     */
    END_OF_REFRESH_NOTIFICATION_MESSAGE('E', "Sent by MIAX Pearl Options over the PLF Retransmission Interface (SesM Unsequenced Data Packet) when the refresh response is complete.");

    private final char wire;

    private final String description;

    UnsequencedMessageType(char wire, String description) {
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
    public static Optional<UnsequencedMessageType> fromWire(char wire) {
        return switch (wire) {
            case 'R' -> Optional.of(REFRESH_REQUEST_MESSAGE);
            case 'r' -> Optional.of(REFRESH_RESPONSE_MESSAGE);
            case 'E' -> Optional.of(END_OF_REFRESH_NOTIFICATION_MESSAGE);
            default -> Optional.empty();
        };
    }
}
