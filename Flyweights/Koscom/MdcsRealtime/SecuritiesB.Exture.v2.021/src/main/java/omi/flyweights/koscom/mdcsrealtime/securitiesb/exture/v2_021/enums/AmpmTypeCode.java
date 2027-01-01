package omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.enums;

/**
 * A: A.M. P: P.M.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AmpmTypeCode {

    /**
     * Am
     */
    AM('A'),

    /**
     * Pm
     */
    PM('P');

    private static final AmpmTypeCode[] BY_WIRE = new AmpmTypeCode[256];

    static {
        for (AmpmTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AmpmTypeCode(char wire) {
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
    public static AmpmTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
