package omi.flyweights.nyse.nationalequities.integratedfeedretransmission.pillar.v2_5_g.enums;

/**
 * The side of the TotalImbalanceQty
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ImbalanceSide {

    /**
     * Buy Side
     */
    BUY_SIDE('B'),

    /**
     * Sell Side
     */
    SELL_SIDE('S'),

    /**
     * No Imbalance
     */
    NO_IMBALANCE(' ');

    private static final ImbalanceSide[] BY_WIRE = new ImbalanceSide[256];

    static {
        for (ImbalanceSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ImbalanceSide(char wire) {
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
    public static ImbalanceSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
