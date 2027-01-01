package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_51.enums;

/**
 * strikeCurrencyIndicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum StrikeCurrencyIndicator {

    /**
     * Change_rate_not_applied_to_the_strike_price
     */
    CHANGE_RATE_NOT_APPLIED_TO_THE_STRIKE_PRICE((short) 0),

    /**
     * Change_rate_applied_to_the_strike_price
     */
    CHANGE_RATE_APPLIED_TO_THE_STRIKE_PRICE((short) 1),

    /**
     * strikeCurrencyIndicator
     */
    NO_VALUE((short) 255);

    private static final StrikeCurrencyIndicator[] BY_WIRE = new StrikeCurrencyIndicator[256];

    static {
        for (StrikeCurrencyIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    StrikeCurrencyIndicator(short wire) {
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
    public static StrikeCurrencyIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
