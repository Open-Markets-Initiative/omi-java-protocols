package omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.enums;

/**
 * Indicates to recipient whether trade is clearing at execution prices LastPx (tag 31) or alternate clearing price (prior day settlement price)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ClearingTradePriceType {

    /**
     * Indicates to recipient whether trade is clearing at execution prices LastPx (tag 31) or alternate clearing price (prior day settlement price)
     */
    NO_VALUE((short) 255),

    /**
     * Trade Clearing at Execution Price
     */
    TRADE_CLEARINGAT_EXECUTION_PRICE((short) 0),

    /**
     * Trade Clearing at Alternate Clearing Price
     */
    TRADE_CLEARINGAT_ALTERNATE_CLEARING_PRICE((short) 1);

    private static final ClearingTradePriceType[] BY_WIRE = new ClearingTradePriceType[256];

    static {
        for (ClearingTradePriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ClearingTradePriceType(short wire) {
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
    public static ClearingTradePriceType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
