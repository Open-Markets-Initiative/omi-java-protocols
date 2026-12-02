package omi.flyweights.cboe.cxjequities.binaryorderentry.boe3.v1_0_12.enums;

/**
 * Specifies if a margin order is a Negotiable or a Standardized
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarginTransactionType {

    /**
     * Negotiable
     */
    NEGOTIABLE('1'),

    /**
     * Standardized
     */
    STANDARDIZED('2'),

    /**
     * NULL (0x00), None
     */
    NONE('0');

    private static final MarginTransactionType[] BY_WIRE = new MarginTransactionType[256];

    static {
        for (MarginTransactionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarginTransactionType(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MarginTransactionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
