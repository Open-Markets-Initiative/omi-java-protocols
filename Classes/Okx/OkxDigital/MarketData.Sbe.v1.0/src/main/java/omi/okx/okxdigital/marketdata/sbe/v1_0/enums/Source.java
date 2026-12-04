package omi.okx.okxdigital.marketdata.sbe.v1_0.enums;

import java.util.Optional;

/**
 * source
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum Source {

    /**
     * NORMAL
     */
    NORMAL((byte) 0, "NORMAL"),

    /**
     * ELP
     */
    ELP((byte) 1, "ELP");

    private final byte wire;

    private final String description;

    Source(byte wire, String description) {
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
    public static Optional<Source> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(NORMAL);
            case 1 -> Optional.of(ELP);
            default -> Optional.empty();
        };
    }
}
