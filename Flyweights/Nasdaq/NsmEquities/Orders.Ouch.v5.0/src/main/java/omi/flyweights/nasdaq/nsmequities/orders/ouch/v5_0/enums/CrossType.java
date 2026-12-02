package omi.flyweights.nasdaq.nsmequities.orders.ouch.v5_0.enums;

/**
 * CrossType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * continuous market
     */
    CONTINUOUS_MARKET('N'),

    /**
     * opening cross (Nasdaq only)
     */
    OPENING_CROSS('O'),

    /**
     * closing cross (Nasdaq only)
     */
    CLOSING_CROSS('C'),

    /**
     * halt/IPO (Nasdaq only)
     */
    HALT_IPO('H'),

    /**
     * supplemental (Nasdaq only)
     */
    SUPPLEMENTAL('S'),

    /**
     * retail (BX only)
     */
    RETAIL('R'),

    /**
     * extended life (Nasdaq only)
     */
    EXTENDED_LIFE('E'),

    /**
     * after hours close (Nasdaq only)
     */
    AFTER_HOURS_CLOSE('A');

    private static final CrossType[] BY_WIRE = new CrossType[256];

    static {
        for (CrossType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CrossType(char wire) {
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
    public static CrossType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
