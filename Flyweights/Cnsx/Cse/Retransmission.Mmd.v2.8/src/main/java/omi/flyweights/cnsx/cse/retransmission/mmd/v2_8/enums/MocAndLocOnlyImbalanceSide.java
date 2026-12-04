package omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.enums;

/**
 * Marker to indicate which side has a Volume Imbalance for Market-on-Close (MOC).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MocAndLocOnlyImbalanceSide {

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

    private static final MocAndLocOnlyImbalanceSide[] BY_WIRE = new MocAndLocOnlyImbalanceSide[256];

    static {
        for (MocAndLocOnlyImbalanceSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MocAndLocOnlyImbalanceSide(char wire) {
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
    public static MocAndLocOnlyImbalanceSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
