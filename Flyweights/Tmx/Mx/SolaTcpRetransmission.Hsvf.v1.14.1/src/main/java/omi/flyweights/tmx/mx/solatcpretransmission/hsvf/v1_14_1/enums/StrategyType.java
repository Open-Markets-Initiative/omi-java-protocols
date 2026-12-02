package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.enums;

/**
 * Defines the type of the strategy
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StrategyType {

    /**
     * Classic
     */
    CLASSIC('C'),

    /**
     * Strip
     */
    STRIP('S'),

    /**
     * Covered Regular
     */
    COVERED_REGULAR('V'),

    /**
     * Covered Reference Fixed
     */
    COVERED_REFERENCE_FIXED('R'),

    /**
     * Covered With Stock
     */
    COVERED_WITH_STOCK('U');

    private static final StrategyType[] BY_WIRE = new StrategyType[256];

    static {
        for (StrategyType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StrategyType(char wire) {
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
    public static StrategyType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
