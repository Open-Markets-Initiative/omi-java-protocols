package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Extended Hours / Sequence Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Category3 {

    /**
     * Not Extended Hours Or Sold Out Of Sequence
     */
    NOT_EXTENDED_HOURS_OR_SOLD_OUT_OF_SEQUENCE(' '),

    /**
     * Sold Last Late Reporting
     */
    SOLD_LAST_LATE_REPORTING('L'),

    /**
     * Extended Hours Trade
     */
    EXTENDED_HOURS_TRADE('T'),

    /**
     * Extended Hours Sold Out Of Sequence
     */
    EXTENDED_HOURS_SOLD_OUT_OF_SEQUENCE('U'),

    /**
     * Sold Out Of Sequence
     */
    SOLD_OUT_OF_SEQUENCE('Z');

    private static final Category3[] BY_WIRE = new Category3[256];

    static {
        for (Category3 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Category3(char wire) {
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
    public static Category3 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
