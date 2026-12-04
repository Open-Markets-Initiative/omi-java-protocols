package omi.iex.iexoptions.marketdata.sbe.v1_03.enums;

import java.util.Optional;

/**
 * feed
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Feed {

    /**
     * DEEP
     */
    DEEP((byte) 0, "DEEP"),

    /**
     * TOPS
     */
    TOPS((byte) 1, "TOPS");

    private final byte wire;

    private final String description;

    Feed(byte wire, String description) {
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
    public static Optional<Feed> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(DEEP);
            case 1 -> Optional.of(TOPS);
            default -> Optional.empty();
        };
    }
}
