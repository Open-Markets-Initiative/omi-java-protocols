package omi.lseg.turquoise.nativetradinggatewayrecovery.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Indicates whether the executed portion of a passive order is visible or hidden.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfTrade {

    /**
     * Visible
     */
    VISIBLE((byte) 0, "Visible"),

    /**
     * Hidden
     */
    HIDDEN((byte) 1, "Hidden"),

    /**
     * Not Specified
     */
    NOT_SPECIFIED((byte) 2, "Not Specified");

    private final byte wire;

    private final String description;

    TypeOfTrade(byte wire, String description) {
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
    public static Optional<TypeOfTrade> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(VISIBLE);
            case 1 -> Optional.of(HIDDEN);
            case 2 -> Optional.of(NOT_SPECIFIED);
            default -> Optional.empty();
        };
    }
}
