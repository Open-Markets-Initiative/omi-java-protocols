package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums;

/**
 * Buy or sell side of the Current Inside Imbalance Quantity.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrentInsideImbalanceSide {

    /**
     * imbalance is on buy side.
     */
    BUY_SIDE('B'),

    /**
     * imbalance is on sell side.
     */
    SELL_SIDE('S'),

    /**
     * no imbalance.
     */
    NO_IMBALANCE('N'),

    /**
     * no marketable orders.
     */
    NO_MARKETABLE_ORDERS('O');

    private static final CurrentInsideImbalanceSide[] BY_WIRE = new CurrentInsideImbalanceSide[256];

    static {
        for (CurrentInsideImbalanceSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CurrentInsideImbalanceSide(char wire) {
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
    public static CurrentInsideImbalanceSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
