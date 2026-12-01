package omi.b3.b3derivatives.binaryumdf.sbe.v1_7.enums;

import java.util.Optional;

/**
 * securityValidityTimestamp
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum SecurityValidityTimestamp {

    /**
     * securityValidityTimestamp
     */
    NO_VALUE(0x8000000000000000L, "securityValidityTimestamp"),

    /**
     * 9999-12-31 23:59:59
     */
    NO_END_DATE(253402300799L, "9999-12-31 23:59:59");

    private final long wire;

    private final String description;

    SecurityValidityTimestamp(long wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public long wire() {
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
    public static Optional<SecurityValidityTimestamp> fromWire(long wire) {
        if (wire == -9223372036854775808L) {
            return Optional.of(NO_VALUE);
        }
        if (wire == 253402300799L) {
            return Optional.of(NO_END_DATE);
        }
        return Optional.empty();
    }
}
