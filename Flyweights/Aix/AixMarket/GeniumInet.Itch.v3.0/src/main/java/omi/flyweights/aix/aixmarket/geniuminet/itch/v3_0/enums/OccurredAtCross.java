package omi.flyweights.aix.aixmarket.geniuminet.itch.v3_0.enums;

/**
 * Indicates whether the trade occurred at the cross.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OccurredAtCross {

    /**
     * Trade Occurred At The Cross
     */
    TRADE_OCCURRED_AT_THE_CROSS('Y'),

    /**
     * Trade Occurred At Continuous Market
     */
    TRADE_OCCURRED_AT_CONTINUOUS_MARKET('N');

    private static final OccurredAtCross[] BY_WIRE = new OccurredAtCross[256];

    static {
        for (OccurredAtCross value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OccurredAtCross(char wire) {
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
    public static OccurredAtCross get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
