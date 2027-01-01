package omi.flyweights.eurex.t7.xti.fbe.v14_1.enums;

/**
 * Defines the RfqPublishIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RfqPublishIndicator {

    /**
     * Market Data(public)
     */
    MARKET_DATA((short) 1),

    /**
     * Designated Sponsor(private)
     */
    DESIGNATED_SPONSOR((short) 2),

    /**
     * Market Data(public) and Designated Sponsor(private)
     */
    MARKET_DATA_AND_DESIGNATED_SPONSOR((short) 3),

    /**
     * Market Maker(private) and Designated Sponsor(private)
     */
    MARKET_MAKER_AND_DESIGNATED_SPONSOR((short) 4),

    /**
     * Market Data(public) and Market Maker(private) and Designated Sponsor(private)
     */
    MARKET_DATA_AND_MARKET_MAKER_AND_DESIGNATED_SPONSOR((short) 5),

    /**
     * Specialist(private)
     */
    SPECIALIST((short) 6),

    /**
     * Issuer(private)
     */
    ISSUER((short) 7),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final RfqPublishIndicator[] BY_WIRE = new RfqPublishIndicator[256];

    static {
        for (RfqPublishIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RfqPublishIndicator(short wire) {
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
    public static RfqPublishIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
