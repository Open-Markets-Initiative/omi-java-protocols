package omi.flyweights.finra.trace.btds144a.dfi.v3_1.enums;

/**
 * Indicates if there are any special conditions or modifiers applicable to the trade transaction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleCondition3 {

    /**
     * No Special Sale Condition
     */
    NO_SPECIAL_SALE_CONDITION(' '),

    /**
     * Trade Reported Late Out Of Sequence
     */
    TRADE_REPORTED_LATE_OUT_OF_SEQUENCE('Z'),

    /**
     * Trade Reported After Market Hours
     */
    TRADE_REPORTED_AFTER_MARKET_HOURS('T'),

    /**
     * Trade Reported Late After Market Hours
     */
    TRADE_REPORTED_LATE_AFTER_MARKET_HOURS('U');

    private static final SaleCondition3[] BY_WIRE = new SaleCondition3[256];

    static {
        for (SaleCondition3 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleCondition3(char wire) {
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
    public static SaleCondition3 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
