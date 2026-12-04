package omi.lseg.lse24.mifid2posttraderecovery.gtp.v1_0.enums;

import java.util.Optional;

/**
 * Indicates whether the trade report is duplicative.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DuplicativeIndicator {

    /**
     * Unique Trade Report
     */
    UNIQUE_TRADE_REPORT('-', "Unique Trade Report");

    private final char wire;

    private final String description;

    DuplicativeIndicator(char wire, String description) {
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
    public static Optional<DuplicativeIndicator> fromWire(char wire) {
        return wire == '-' ? Optional.of(UNIQUE_TRADE_REPORT) : Optional.empty();
    }
}
