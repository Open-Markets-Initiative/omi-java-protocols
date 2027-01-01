package omi.flyweights.finra.trace.spds144a.dfi.v2_1.enums;

/**
 * Indicates special conditions or modifiers applicable to the trade transaction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleCondition4 {

    /**
     * Regular Trade
     */
    REGULAR_TRADE(' '),

    /**
     * Specified Pool Transaction
     */
    SPECIFIED_POOL_TRANSACTION('O'),

    /**
     * Stipulation Transaction
     */
    STIPULATION_TRANSACTION('N'),

    /**
     * Dollar Roll Wo Stipulation
     */
    DOLLAR_ROLL_WO_STIPULATION('D'),

    /**
     * Stipulated Dollar Roll
     */
    STIPULATED_DOLLAR_ROLL('L'),

    /**
     * Weighted Average Price
     */
    WEIGHTED_AVERAGE_PRICE('W');

    private static final SaleCondition4[] BY_WIRE = new SaleCondition4[256];

    static {
        for (SaleCondition4 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleCondition4(char wire) {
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
    public static SaleCondition4 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
