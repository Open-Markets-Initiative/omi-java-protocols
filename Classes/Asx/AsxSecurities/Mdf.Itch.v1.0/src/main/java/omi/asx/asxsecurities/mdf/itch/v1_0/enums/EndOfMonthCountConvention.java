package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * End of month count convention.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum EndOfMonthCountConvention {

    /**
     * Blank
     */
    BLANK(0x0L, "Blank"),

    /**
     * SAME
     */
    SAME(0x1L, "SAME"),

    /**
     * LAST360
     */
    LAST_360(0x2L, "LAST360"),

    /**
     * LAST
     */
    LAST(0x3L, "LAST");

    private final long wire;

    private final String description;

    EndOfMonthCountConvention(long wire, String description) {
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
    public static Optional<EndOfMonthCountConvention> fromWire(long wire) {
        if (wire == 0L) {
            return Optional.of(BLANK);
        }
        if (wire == 1L) {
            return Optional.of(SAME);
        }
        if (wire == 2L) {
            return Optional.of(LAST_360);
        }
        if (wire == 3L) {
            return Optional.of(LAST);
        }
        return Optional.empty();
    }
}
