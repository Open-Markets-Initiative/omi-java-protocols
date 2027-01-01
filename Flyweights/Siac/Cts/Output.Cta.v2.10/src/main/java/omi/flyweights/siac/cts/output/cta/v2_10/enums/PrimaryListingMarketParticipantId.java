package omi.flyweights.siac.cts.output.cta.v2_10.enums;

/**
 * Identifies the Primary Listing Market of the security symbol
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrimaryListingMarketParticipantId {

    /**
     * NYSE American
     */
    NYSE_AMERICAN('A'),

    /**
     * NASDAQ BX
     */
    NASDAQ_BX('B'),

    /**
     * NYSE National
     */
    NYSE_NATIONAL('C'),

    /**
     * FINRA Alternative Display Facility
     */
    FINRA_ADF('D'),

    /**
     * International Securities Exchange
     */
    ISE('I'),

    /**
     * Cboe EDGA Exchange
     */
    CBOE_EDGA('J'),

    /**
     * Cboe EDGX Exchange
     */
    CBOE_EDGX('K'),

    /**
     * NYSE Chicago
     */
    NYSE_CHICAGO('M'),

    /**
     * New York Stock Exchange
     */
    NYSE('N'),

    /**
     * NYSE Arca
     */
    NYSE_ARCA('P'),

    /**
     * NASDAQ Stock Market
     */
    NASDAQ('T'),

    /**
     * Investors Exchange
     */
    IEX('V'),

    /**
     * CBOE Stock Exchange
     */
    CBSX('W'),

    /**
     * NASDAQ OMX PSX
     */
    NASDAQ_PSX('X'),

    /**
     * Cboe BYX Exchange
     */
    CBOE_BYX('Y'),

    /**
     * Cboe BZX Exchange
     */
    CBOE_BZX('Z');

    private static final PrimaryListingMarketParticipantId[] BY_WIRE = new PrimaryListingMarketParticipantId[256];

    static {
        for (PrimaryListingMarketParticipantId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PrimaryListingMarketParticipantId(char wire) {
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
    public static PrimaryListingMarketParticipantId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
