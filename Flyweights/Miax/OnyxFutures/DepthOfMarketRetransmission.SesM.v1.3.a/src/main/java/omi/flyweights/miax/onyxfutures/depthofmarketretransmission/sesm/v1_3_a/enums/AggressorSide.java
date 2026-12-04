package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums;

/**
 * Side of the trade that was the Aggressor:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AggressorSide {

    /**
     * Buy Side
     */
    BUY_SIDE('B'),

    /**
     * Sell Side
     */
    SELL_SIDE('S'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N');

    private static final AggressorSide[] BY_WIRE = new AggressorSide[256];

    static {
        for (AggressorSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AggressorSide(char wire) {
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
    public static AggressorSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
