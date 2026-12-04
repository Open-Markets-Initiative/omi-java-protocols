package omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.enums;

/**
 * Source Id of the Business message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SourceId {

    /**
     * “0” for non-source-related.
     */
    NON_SOURCE_RELATED('0'),

    /**
     * Q for TSX
     */
    TSX('Q'),

    /**
     * V for TSX Venture
     */
    TSX_VENTURE('V'),

    /**
     * A for Alpha
     */
    ALPHA('A');

    private static final SourceId[] BY_WIRE = new SourceId[256];

    static {
        for (SourceId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SourceId(char wire) {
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
    public static SourceId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
