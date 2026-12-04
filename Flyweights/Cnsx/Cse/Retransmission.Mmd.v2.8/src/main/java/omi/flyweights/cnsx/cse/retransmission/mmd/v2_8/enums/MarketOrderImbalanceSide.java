package omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.enums;

/**
 * The buy or sell side of the Market Order Only Imbalance Volume.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketOrderImbalanceSide {

    /**
     * Buy
     */
    BUY('B'),

    /**
     * Sell
     */
    SELL('S'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' ');

    private static final MarketOrderImbalanceSide[] BY_WIRE = new MarketOrderImbalanceSide[256];

    static {
        for (MarketOrderImbalanceSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketOrderImbalanceSide(char wire) {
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
    public static MarketOrderImbalanceSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
