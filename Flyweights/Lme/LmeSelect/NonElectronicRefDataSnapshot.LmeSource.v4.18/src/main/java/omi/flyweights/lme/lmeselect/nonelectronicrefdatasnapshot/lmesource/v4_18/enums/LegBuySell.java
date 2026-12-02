package omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.enums;

/**
 * Leg direction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegBuySell {

    /**
     * Buy
     */
    BUY('B'),

    /**
     * Sell
     */
    SELL('S');

    private static final LegBuySell[] BY_WIRE = new LegBuySell[256];

    static {
        for (LegBuySell value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegBuySell(char wire) {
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
    public static LegBuySell get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
