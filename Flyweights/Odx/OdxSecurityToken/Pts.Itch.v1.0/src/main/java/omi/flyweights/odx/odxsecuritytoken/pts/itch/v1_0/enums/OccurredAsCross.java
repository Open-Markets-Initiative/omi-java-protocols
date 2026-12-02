package omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.enums;

/**
 * Y = trade occurred at the cross.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OccurredAsCross {

    /**
     * Trade Occurred At The Cross
     */
    TRADE_OCCURRED_AT_THE_CROSS('Y');

    private static final OccurredAsCross[] BY_WIRE = new OccurredAsCross[256];

    static {
        for (OccurredAsCross value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OccurredAsCross(char wire) {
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
    public static OccurredAsCross get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
