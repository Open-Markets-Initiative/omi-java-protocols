package omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums;

/**
 * Indicates the side for an instrument beginning or ending a Bid only or Offer only situation
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PeriodSide {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0'),

    /**
     * Bid Only
     */
    BID_ONLY('1'),

    /**
     * Offer Only
     */
    OFFER_ONLY('2');

    private static final PeriodSide[] BY_WIRE = new PeriodSide[256];

    static {
        for (PeriodSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PeriodSide(char wire) {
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
    public static PeriodSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
