package omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.enums;

/**
 * Indicates Which Side Initiated The Trade Correction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InitiatedBy {

    /**
     * Buy Side
     */
    BUY_SIDE('B'),

    /**
     * Sell Side
     */
    SELL_SIDE('S'),

    /**
     * Both Sides
     */
    BOTH_SIDES('C');

    private static final InitiatedBy[] BY_WIRE = new InitiatedBy[256];

    static {
        for (InitiatedBy value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InitiatedBy(char wire) {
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
    public static InitiatedBy get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
