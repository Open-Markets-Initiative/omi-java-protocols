package omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums;

/**
 * Retransmission category
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Rcateg {

    /**
     * All instrument summaries
     */
    ALL_INSTRUMENT_SUMMARIES('G'),

    /**
     * All real time data feed (time-sensitive) or all relaxed data feed (relaxed)
     */
    ALL_DATA_FEED('A');

    private static final Rcateg[] BY_WIRE = new Rcateg[256];

    static {
        for (Rcateg value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Rcateg(char wire) {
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
    public static Rcateg get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
