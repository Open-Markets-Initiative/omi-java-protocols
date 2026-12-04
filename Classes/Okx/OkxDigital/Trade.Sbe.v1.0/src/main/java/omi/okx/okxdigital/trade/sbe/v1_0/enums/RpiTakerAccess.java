package omi.okx.okxdigital.trade.sbe.v1_0.enums;

import java.util.Optional;

/**
 * rpiTakerAccess
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RpiTakerAccess {

    /**
     * FALSE
     */
    FALSE((byte) 0, "FALSE"),

    /**
     * TRUE
     */
    TRUE((byte) 1, "TRUE"),

    /**
     * rpiTakerAccess
     */
    NO_VALUE((byte) -128, "rpiTakerAccess");

    private final byte wire;

    private final String description;

    RpiTakerAccess(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<RpiTakerAccess> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(FALSE);
            case 1 -> Optional.of(TRUE);
            case -128 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
