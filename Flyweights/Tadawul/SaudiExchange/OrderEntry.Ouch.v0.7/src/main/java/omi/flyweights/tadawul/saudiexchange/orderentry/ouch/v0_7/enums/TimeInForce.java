package omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.enums;

/**
 * 0 = immediate, 99997 = at the opening (session order), 99998 = market hours (i.e. day). Any other values are not supported and the order will be rejected
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum TimeInForce {

    /**
     * Immediate
     */
    IMMEDIATE(0x0L),

    /**
     * At The Opening Session Order
     */
    AT_THE_OPENING_SESSION_ORDER(0x1869DL),

    /**
     * Market Hours Ie Day
     */
    MARKET_HOURS_IE_DAY(0x1869EL);

    private static final TimeInForce[] VALUES = values();

    private final long wire;

    TimeInForce(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static TimeInForce get(long wire) {
        for (TimeInForce value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
