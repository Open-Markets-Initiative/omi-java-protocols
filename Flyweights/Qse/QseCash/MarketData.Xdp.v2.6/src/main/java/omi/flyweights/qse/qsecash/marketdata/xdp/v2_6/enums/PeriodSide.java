package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * This indicator indicates the side phase for an instrument being in a Bid only situation or Offer only situation
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PeriodSide {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0'),

    /**
     * Bid Only Period
     */
    BID_ONLY_PERIOD('A'),

    /**
     * Offer Only Period
     */
    OFFER_ONLY_PERIOD('V');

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
