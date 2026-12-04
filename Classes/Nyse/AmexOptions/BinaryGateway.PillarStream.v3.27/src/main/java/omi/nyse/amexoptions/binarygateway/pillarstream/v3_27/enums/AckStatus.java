package omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums;

import java.util.Optional;

/**
 * Status of the session configuration acknowledgement
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AckStatus {

    /**
     * Start-of-day or unsolicited acknowledgement
     */
    UNSOLICITED((short) 0, "Start-of-day or unsolicited acknowledgement"),

    /**
     * User request accepted
     */
    USER_REQUEST_VALID((short) 1, "User request accepted"),

    /**
     * User request rejected
     */
    USER_REQUEST_INVALID((short) 2, "User request rejected");

    private final short wire;

    private final String description;

    AckStatus(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<AckStatus> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(UNSOLICITED);
            case 1 -> Optional.of(USER_REQUEST_VALID);
            case 2 -> Optional.of(USER_REQUEST_INVALID);
            default -> Optional.empty();
        };
    }
}
