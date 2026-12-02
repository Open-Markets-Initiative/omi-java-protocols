package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums;

/**
 * Option put/call flag
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PutOrCall {

    /**
     * PUT
     */
    PUT('P'),

    /**
     * CALL
     */
    CALL('C'),

    /**
     * Not option (for futures)
     */
    NOT_OPTION('N');

    private static final PutOrCall[] BY_WIRE = new PutOrCall[256];

    static {
        for (PutOrCall value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PutOrCall(char wire) {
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
    public static PutOrCall get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
