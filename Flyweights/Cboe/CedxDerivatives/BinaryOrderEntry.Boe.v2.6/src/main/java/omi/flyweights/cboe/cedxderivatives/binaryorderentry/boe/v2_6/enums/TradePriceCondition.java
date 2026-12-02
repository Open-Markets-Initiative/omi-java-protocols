package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_6.enums;

/**
 * Defines the TradePriceCondition values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradePriceCondition {

    /**
     * Cum Dividend (deprecated)
     */
    CUM_DIVIDEND((short) 0),

    /**
     * Ex Dividend (deprecated) 13 = Special Dividend (SDIV)
     */
    EX_DIVIDEND((short) 2),

    /**
     * Special Dividend (SDIV)
     */
    SPECIAL_DIVIDEND((short) 13);

    private static final TradePriceCondition[] BY_WIRE = new TradePriceCondition[256];

    static {
        for (TradePriceCondition value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradePriceCondition(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TradePriceCondition get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
