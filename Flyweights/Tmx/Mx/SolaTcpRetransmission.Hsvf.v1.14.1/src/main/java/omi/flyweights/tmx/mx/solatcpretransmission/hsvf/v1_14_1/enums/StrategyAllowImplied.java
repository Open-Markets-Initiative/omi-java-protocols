package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.enums;

/**
 * Indicates if the Strategy supports Implied Pricing
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StrategyAllowImplied {

    /**
     * Yes
     */
    YES('Y'),

    /**
     * No
     */
    NO('N');

    private static final StrategyAllowImplied[] BY_WIRE = new StrategyAllowImplied[256];

    static {
        for (StrategyAllowImplied value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StrategyAllowImplied(char wire) {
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
    public static StrategyAllowImplied get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
