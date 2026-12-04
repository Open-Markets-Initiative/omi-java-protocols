package omi.flyweights.bmv.bmvmarketdata.product27.intra.v1_1.enums;

/**
 * See Marketability Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Marketability {

    /**
     * High
     */
    HIGH('A'),

    /**
     * Medium
     */
    MEDIUM('M'),

    /**
     * Low
     */
    LOW('B'),

    /**
     * Minimum
     */
    MINIMUM('N'),

    /**
     * Recent Quotation
     */
    RECENT_QUOTATION('R'),

    /**
     * Null Or Inapplicable
     */
    NULL_OR_INAPPLICABLE(' ');

    private static final Marketability[] BY_WIRE = new Marketability[256];

    static {
        for (Marketability value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Marketability(char wire) {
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
    public static Marketability get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
