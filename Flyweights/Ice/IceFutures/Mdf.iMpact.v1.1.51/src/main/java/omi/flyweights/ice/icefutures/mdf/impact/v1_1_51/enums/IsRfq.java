package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums;

/**
 * Indicate whether it is just an RFQ or not. Client should filter the order if it doesn’t care about RFQ.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IsRfq {

    /**
     * Rfq
     */
    YES('Y'),

    /**
     * Not Rfq
     */
    NO('N');

    private static final IsRfq[] BY_WIRE = new IsRfq[256];

    static {
        for (IsRfq value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IsRfq(char wire) {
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
    public static IsRfq get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
