package omi.flyweights.siac.opra.output.obi.v6_3_hft.enums;

/**
 * Identifies the participant that entered the Best Bid.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BestOfferParticipantId {

    /**
     * NYSE American
     */
    NYSE_AMERICAN('A'),

    /**
     * Boston Options Exchange
     */
    BOSTON_OPTIONS_EXCHANGE('B'),

    /**
     * Cboe Options Exchange
     */
    CBOE_OPTIONS_EXCHANGE('C'),

    /**
     * MIAX EMERALD
     */
    MIAX_EMERALD('D'),

    /**
     * Cboe EDGX Options
     */
    CBOE_EDGX_OPTIONS('E'),

    /**
     * MX2 Options
     */
    MX_2_OPTIONS('G'),

    /**
     * Nasdaq GEMX
     */
    NASDAQ_GEMX('H'),

    /**
     * Nasdaq Ise
     */
    NASDAQ_ISE('I'),

    /**
     * Nasdaq MRX
     */
    NASDAQ_MRX('J'),

    /**
     * Miami International Securities Exchange
     */
    MIAMI_INTERNATIONAL_SECURITIES_EXCHANGE('M'),

    /**
     * NYSE ARCA
     */
    NYSE_ARCA('N'),

    /**
     * Options Price Reporting Authority
     */
    OPTIONS_PRICE_REPORTING_AUTHORITY('O'),

    /**
     * MIAX PEARL
     */
    MIAX_PEARL('P'),

    /**
     * NASDAQ Options Market
     */
    NASDAQ_OPTIONS_MARKET('Q'),

    /**
     * MIAX Sapphire
     */
    SPHR('S'),

    /**
     * NASDAQ BX Options
     */
    NASDAQ_BX_OPTIONS('T'),

    /**
     * Members Options Exchange
     */
    MEMX('U'),

    /**
     * IEX Options LLC
     */
    IEX_OPTIONS_LLC('V'),

    /**
     * Cboe C2 Options
     */
    CBOE_C2_OPTIONS('W'),

    /**
     * NASDAQ PHLX
     */
    NASDAQ_PHLX('X'),

    /**
     * Cboe BZX Options Exchange
     */
    CBOE_BZX_OPTIONS_EXCHANGE('Z');

    private static final BestOfferParticipantId[] BY_WIRE = new BestOfferParticipantId[256];

    static {
        for (BestOfferParticipantId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BestOfferParticipantId(char wire) {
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
    public static BestOfferParticipantId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
