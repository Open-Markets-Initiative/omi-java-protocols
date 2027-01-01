package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.enums;

/**
 * This is the Minimum Price Variation for Order acceptance as per Sapphire rules
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderAcceptanceIncrementIndicator {

    /**
     * Price &lt;= $3: Penny (0.01); Price &gt; $3: Penny (0.01)
     */
    PENNY_PENNY('P'),

    /**
     * Price &lt;= $3: Penny (0.01); Price &gt; $3: Nickel (0.05)
     */
    PENNY_NICKEL('N'),

    /**
     * Price &lt;= $3: Nickel (0.05); Price &gt; $3: Dime (0.10)
     */
    NICKEL_DIME('D');

    private static final OrderAcceptanceIncrementIndicator[] BY_WIRE = new OrderAcceptanceIncrementIndicator[256];

    static {
        for (OrderAcceptanceIncrementIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderAcceptanceIncrementIndicator(char wire) {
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
    public static OrderAcceptanceIncrementIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
