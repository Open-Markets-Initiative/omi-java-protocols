package omi.athex.athexderivatives.realtime.ids.v5_2.enums;

import java.util.Optional;

/**
 * The Category's type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MessageType {

    /**
     * First message transmitted to the Data Vendors, signalling the start of the trading day and that the Ids is ready to process information packets sent by the trading platform
     */
    START_OF_DAY_CONTROL_MESSAGE('A', "First message transmitted to the Data Vendors, signalling the start of the trading day and that the Ids is ready to process information packets sent by the trading platform"),

    /**
     * General information that may be of value to the investors, disseminated whenever the exchange decides
     */
    ADMINISTRATIVE_MESSAGE('F', "General information that may be of value to the investors, disseminated whenever the exchange decides"),

    /**
     * Last message transmitted to the Data Vendors, signalling the end of the trading day and that the Ids has concluded its operation
     */
    END_OF_DAY_CONTROL_MESSAGE('H', "Last message transmitted to the Data Vendors, signalling the end of the trading day and that the Ids has concluded its operation"),

    /**
     * Transmitted on a minute basis while the data dissemination line remains idle, verifying to the Data Vendors that the Ids continues uninterrupted. It does not increment the Sequence Number and is excluded from retransmission
     */
    LINE_VERIFICATION_CONTROL_MESSAGE('T', "Transmitted on a minute basis while the data dissemination line remains idle, verifying to the Data Vendors that the Ids continues uninterrupted. It does not increment the Sequence Number and is excluded from retransmission");

    private final char wire;

    private final String description;

    MessageType(char wire, String description) {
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
    public static Optional<MessageType> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(START_OF_DAY_CONTROL_MESSAGE);
            case 'F' -> Optional.of(ADMINISTRATIVE_MESSAGE);
            case 'H' -> Optional.of(END_OF_DAY_CONTROL_MESSAGE);
            case 'T' -> Optional.of(LINE_VERIFICATION_CONTROL_MESSAGE);
            default -> Optional.empty();
        };
    }
}
