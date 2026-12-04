package omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.enums;

/**
 * See the Public Offerings Catalog on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OfferType {

    /**
     * Public Offering
     */
    PUBLIC_OFFERING('P'),

    /**
     * Registration Operation
     */
    REGISTRATION_OPERATION('R'),

    /**
     * Buy Public Offering
     */
    BUY_PUBLIC_OFFERING('C'),

    /**
     * Overallocation
     */
    OVERALLOCATION('A'),

    /**
     * Reciprocal Subscription
     */
    RECIPROCAL_SUBSCRIPTION('S');

    private static final OfferType[] BY_WIRE = new OfferType[256];

    static {
        for (OfferType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OfferType(char wire) {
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
    public static OfferType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
