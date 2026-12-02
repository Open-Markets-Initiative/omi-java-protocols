package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.enums;

/**
 * Defines the CrossType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * No cross (continuous market)
     */
    NO_CROSS('N'),

    /**
     * Opening cross
     */
    OPENING('O'),

    /**
     * Closing cross
     */
    CLOSING('C'),

    /**
     * Halt/IPO cross (Must be market price, refer to Prices in Data Types)
     */
    HALT_IPO_CROSS('H'),

    /**
     * Supplemental Order
     */
    SUPPLEMENTAL('S'),

    /**
     * Extended Life
     */
    EXTENDED('E'),

    /**
     * Extended Trading Close
     */
    EXTENDED_TRADING_CLOSE('A');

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
