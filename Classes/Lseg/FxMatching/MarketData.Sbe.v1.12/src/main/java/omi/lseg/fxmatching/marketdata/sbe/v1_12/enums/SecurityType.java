package omi.lseg.fxmatching.marketdata.sbe.v1_12.enums;

import java.util.Optional;

/**
 * Indicates type of security
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityType {

    /**
     * SPOT
     */
    FXSPOT((byte) 0, "SPOT"),

    /**
     * NDF
     */
    FXNDF((byte) 1, "NDF"),

    /**
     * OPTION
     */
    FXFWD((byte) 2, "OPTION"),

    /**
     * INVALID
     */
    FXSWAP((byte) 3, "INVALID"),

    /**
     * INVALID
     */
    FXNDS((byte) 4, "INVALID"),

    /**
     * INVALID
     */
    INVALID((byte) 127, "INVALID");

    private final byte wire;

    private final String description;

    SecurityType(byte wire, String description) {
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
    public static Optional<SecurityType> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(FXSPOT);
            case 1 -> Optional.of(FXNDF);
            case 2 -> Optional.of(FXFWD);
            case 3 -> Optional.of(FXSWAP);
            case 4 -> Optional.of(FXNDS);
            case 127 -> Optional.of(INVALID);
            default -> Optional.empty();
        };
    }
}
