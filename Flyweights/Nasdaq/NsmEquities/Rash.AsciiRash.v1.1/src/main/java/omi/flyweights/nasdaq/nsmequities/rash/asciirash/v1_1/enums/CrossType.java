package omi.flyweights.nasdaq.nsmequities.rash.asciirash.v1_1.enums;

/**
 * Cross type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CrossType {

    /**
     * Opening cross
     */
    OPENING_CROSS('O'),

    /**
     * Closing cross
     */
    CLOSING_CROSS('C'),

    /**
     * Intraday cross
     */
    INTRADAY_CROSS('I'),

    /**
     * Order is immediately live (don't wait for a cross)
     */
    IMMEDIATELY_LIVE('N'),

    /**
     * Retail Cross; RPI orders can only participate in the Retail Cross
     */
    RETAIL_CROSS('R'),

    /**
     * Extended Life
     */
    EXTENDED_LIFE('E'),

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
