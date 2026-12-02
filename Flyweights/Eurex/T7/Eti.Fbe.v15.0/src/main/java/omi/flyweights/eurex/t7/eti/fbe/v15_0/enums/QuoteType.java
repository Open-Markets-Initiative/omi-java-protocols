package omi.flyweights.eurex.t7.eti.fbe.v15_0.enums;

/**
 * Defines the QuoteType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteType {

    /**
     * Indicative (for Continuous Auction Issuer trading model and Eurex/Xetra EnLight only)
     */
    INDICATIVE((short) 0),

    /**
     * Tradeable
     */
    TRADEABLE((short) 1),

    /**
     * Tradeable(BOC)
     */
    TRADEABLE_BOC((short) 100),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final QuoteType[] BY_WIRE = new QuoteType[256];

    static {
        for (QuoteType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteType(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
