package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.enums;

/**
 * olSide
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OlSide {

    /**
     * Represents An Update For The Bid Side
     */
    REPRESENTS_AN_UPDATE_FOR_THE_BID_SIDE('B'),

    /**
     * Represents An Update For The Ask Side
     */
    REPRESENTS_AN_UPDATE_FOR_THE_ASK_SIDE('A');

    private static final OlSide[] BY_WIRE = new OlSide[256];

    static {
        for (OlSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OlSide(char wire) {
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
    public static OlSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
