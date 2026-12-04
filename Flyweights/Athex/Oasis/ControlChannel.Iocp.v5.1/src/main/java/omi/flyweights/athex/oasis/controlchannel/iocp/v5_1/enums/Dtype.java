package omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums;

/**
 * Data feed type to start or stop: all real time data feed for a time-sensitive account, Other feeds for a relaxed one
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Dtype {

    /**
     * All real time data feed (security and derivatives data feed)
     */
    ALL_REAL_TIME_DATA_FEED('A'),

    /**
     * Other feeds
     */
    OTHER_FEEDS('O');

    private static final Dtype[] BY_WIRE = new Dtype[256];

    static {
        for (Dtype value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Dtype(char wire) {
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
    public static Dtype get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
