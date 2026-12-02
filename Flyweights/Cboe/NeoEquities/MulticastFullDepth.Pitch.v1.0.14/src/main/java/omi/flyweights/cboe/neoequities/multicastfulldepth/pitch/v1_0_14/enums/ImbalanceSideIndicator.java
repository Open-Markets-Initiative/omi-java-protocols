package omi.flyweights.cboe.neoequities.multicastfulldepth.pitch.v1_0_14.enums;

/**
 * The side of the auction imbalance at the Reference Price (for the Closing Call). The side of the auction imbalance at the Indicative Price (for the Opening Call and reopening call).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ImbalanceSideIndicator {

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
    NO_IMBALANCE('N');

    private static final ImbalanceSideIndicator[] BY_WIRE = new ImbalanceSideIndicator[256];

    static {
        for (ImbalanceSideIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ImbalanceSideIndicator(char wire) {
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
    public static ImbalanceSideIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
