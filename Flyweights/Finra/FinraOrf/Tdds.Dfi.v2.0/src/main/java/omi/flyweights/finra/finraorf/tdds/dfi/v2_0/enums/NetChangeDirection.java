package omi.flyweights.finra.finraorf.tdds.dfi.v2_0.enums;

/**
 * This field indicates the direction of net change field
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NetChangeDirection {

    /**
     * Positive or zero net change
     */
    POSITIVE_OR_ZERO_NET_CHANGE('+'),

    /**
     * Negative net change
     */
    NEGATIVE_NET_CHANGE('-'),

    /**
     * No Trade or Unaffected
     */
    NO_TRADE_OR_UNAFFECTED(' ');

    private static final NetChangeDirection[] BY_WIRE = new NetChangeDirection[256];

    static {
        for (NetChangeDirection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NetChangeDirection(char wire) {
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
    public static NetChangeDirection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
