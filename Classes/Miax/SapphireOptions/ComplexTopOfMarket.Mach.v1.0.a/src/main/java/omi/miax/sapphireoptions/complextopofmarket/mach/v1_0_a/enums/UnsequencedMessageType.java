package omi.miax.sapphireoptions.complextopofmarket.mach.v1_0_a.enums;

import java.util.Optional;

/**
 * Request or response type of the refresh message the unsequenced data packet carries
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UnsequencedMessageType {

    /**
     * Sent by MIAX Sapphire over the cToM Retransmission Interface (SesM Unsequenced Data Packet) when the refresh response is complete.
     */
    END_OF_REFRESH_NOTIFICATION_MESSAGE('E', "Sent by MIAX Sapphire over the cToM Retransmission Interface (SesM Unsequenced Data Packet) when the refresh response is complete."),

    /**
     * Refresh request from the firm or refresh response from the exchange
     */
    REFRESH('R', "Refresh request from the firm or refresh response from the exchange");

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
            case 'E' -> Optional.of(END_OF_REFRESH_NOTIFICATION_MESSAGE);
            case 'R' -> Optional.of(REFRESH);
            default -> Optional.empty();
        };
    }
}
