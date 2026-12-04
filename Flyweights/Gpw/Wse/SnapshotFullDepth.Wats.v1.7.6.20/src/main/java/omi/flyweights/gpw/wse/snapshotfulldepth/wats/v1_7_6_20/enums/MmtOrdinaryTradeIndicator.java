package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Ordinary Trade Indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtOrdinaryTradeIndicator {

    /**
     * P = Plain-Vanilla Trade
     */
    PLAIN_VANILLA_TRADE((short) 1),

    /**
     * T = Non-Price Forming Trade (formerly defined as a Technical Trade)
     */
    NON_PRICE_FORMING_TRADE((short) 2),

    /**
     * J = Trade not contributing to the price discovery process (formerly defined as a Technical Trade)
     */
    TRADE_NOT_CONTRIBUTING_TO_PRICE_DISCOVERY((short) 3),

    /**
     * N = Price is currently not available but pending
     */
    PRICE_PENDING((short) 4);

    private static final MmtOrdinaryTradeIndicator[] BY_WIRE = new MmtOrdinaryTradeIndicator[256];

    static {
        for (MmtOrdinaryTradeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtOrdinaryTradeIndicator(short wire) {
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
    public static MmtOrdinaryTradeIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
