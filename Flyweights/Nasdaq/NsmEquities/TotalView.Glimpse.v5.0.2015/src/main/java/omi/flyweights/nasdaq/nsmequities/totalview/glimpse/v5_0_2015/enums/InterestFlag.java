package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v5_0_2015.enums;

/**
 * Identifies the retail interest indication for the issue.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InterestFlag {

    /**
     * RPI orders available on the buy side
     */
    RPI_BUY('B'),

    /**
     * RPI orders available on the sell side
     */
    RPI_SELL('S'),

    /**
     * RPI orders available on both sides (buy and sell)
     */
    RPI_BOTH('A'),

    /**
     * No RPI orders available
     */
    NO_RPI('N');

    private static final InterestFlag[] BY_WIRE = new InterestFlag[256];

    static {
        for (InterestFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InterestFlag(char wire) {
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
    public static InterestFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
