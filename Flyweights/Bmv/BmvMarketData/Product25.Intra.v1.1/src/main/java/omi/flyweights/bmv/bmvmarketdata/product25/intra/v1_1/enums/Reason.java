package omi.flyweights.bmv.bmvmarketdata.product25.intra.v1_1.enums;

/**
 * Reason for the change of status. See Catalogue of reasons. on the Connections and Appendix document
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Reason {

    /**
     * Normal Operation
     */
    NORMAL_OPERATION('N'),

    /**
     * Volatility Bidding Session
     */
    VOLATILITY_BIDDING_SESSION('H'),

    /**
     * Startup Of The Volatility Bidding Session
     */
    STARTUP_OF_THE_VOLATILITY_BIDDING_SESSION('A'),

    /**
     * End Of The Volatility Bidding Session
     */
    END_OF_THE_VOLATILITY_BIDDING_SESSION('B'),

    /**
     * Awaiting News
     */
    AWAITING_NEWS('Q'),

    /**
     * Static Price Band Breach
     */
    STATIC_PRICE_BAND_BREACH('S'),

    /**
     * Suspension Due To Markets Surveillance
     */
    SUSPENSION_DUE_TO_MARKETS_SURVEILLANCE('M'),

    /**
     * Suspension From The Market Of Origin
     */
    SUSPENSION_FROM_THE_MARKET_OF_ORIGIN('O'),

    /**
     * Without Compliance
     */
    WITHOUT_COMPLIANCE('C'),

    /**
     * Startup Of The Interest Notice
     */
    STARTUP_OF_THE_INTEREST_NOTICE('I');

    private static final Reason[] BY_WIRE = new Reason[256];

    static {
        for (Reason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Reason(char wire) {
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
    public static Reason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
