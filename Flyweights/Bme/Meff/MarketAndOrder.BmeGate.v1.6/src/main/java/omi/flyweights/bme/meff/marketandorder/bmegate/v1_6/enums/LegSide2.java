package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums;

/**
 * Side in strategy or time spread
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegSide2 {

    /**
     * Buy
     */
    BUY('1'),

    /**
     * Sell
     */
    SELL('2');

    private static final LegSide2[] BY_WIRE = new LegSide2[256];

    static {
        for (LegSide2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegSide2(char wire) {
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
    public static LegSide2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
