package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums;

/**
 * Identifies side of the RFQ
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RfqSide {

    /**
     * Two Sided Quote
     */
    TWO_SIDED_QUOTE('T'),

    /**
     * Bid Quote
     */
    BID_QUOTE('B'),

    /**
     * Ask Quote
     */
    ASK_QUOTE('S'),

    /**
     * Crossing
     */
    CROSSING('X');

    private static final RfqSide[] BY_WIRE = new RfqSide[256];

    static {
        for (RfqSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RfqSide(char wire) {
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
    public static RfqSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
