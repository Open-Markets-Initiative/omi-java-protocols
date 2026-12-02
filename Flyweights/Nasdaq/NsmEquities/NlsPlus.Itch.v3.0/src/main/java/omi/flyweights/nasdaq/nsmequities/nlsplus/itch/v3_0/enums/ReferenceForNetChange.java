package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums;

/**
 * Indicates the basis of the reference price for net change calculations
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ReferenceForNetChange {

    /**
     * First Trade Price
     */
    FIRST_TRADE_PRICE('F'),

    /**
     * Underwriter Price
     */
    UNDERWRITER_PRICE('W');

    private static final ReferenceForNetChange[] BY_WIRE = new ReferenceForNetChange[256];

    static {
        for (ReferenceForNetChange value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ReferenceForNetChange(char wire) {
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
    public static ReferenceForNetChange get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
