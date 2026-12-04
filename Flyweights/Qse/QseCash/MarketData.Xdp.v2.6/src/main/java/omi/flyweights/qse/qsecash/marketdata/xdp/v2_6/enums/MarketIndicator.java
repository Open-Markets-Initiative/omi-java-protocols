package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Indicates the market regulations governing the market on which the security is traded
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MarketIndicator {

    /**
     * Not Used
     */
    NOT_USED((short) 0),

    /**
     * Cash
     */
    CASH((short) 1),

    /**
     * Not Defined
     */
    NOT_DEFINED((short) 9);

    private static final MarketIndicator[] BY_WIRE = new MarketIndicator[256];

    static {
        for (MarketIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MarketIndicator(short wire) {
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
    public static MarketIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
