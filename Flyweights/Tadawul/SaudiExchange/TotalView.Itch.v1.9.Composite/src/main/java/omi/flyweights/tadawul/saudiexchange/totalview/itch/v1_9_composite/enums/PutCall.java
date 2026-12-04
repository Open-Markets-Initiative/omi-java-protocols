package omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.enums;

/**
 * 'P' for put, 'C' for call options. '&lt;space&gt;' for no put or call.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PutCall {

    /**
     * Put
     */
    PUT('P'),

    /**
     * Call
     */
    CALL('C'),

    /**
     * No Put Or Call
     */
    NO_PUT_OR_CALL(' ');

    private static final PutCall[] BY_WIRE = new PutCall[256];

    static {
        for (PutCall value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PutCall(char wire) {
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
    public static PutCall get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
