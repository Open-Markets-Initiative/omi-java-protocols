package omi.flyweights.siac.cts.output.cta.v2_12_b.enums;

/**
 * Identifies the Primary Listing Market of the security symbol
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrimaryListingMarketParticipantId {

    /**
     * Primary Listing Market Participant Id Not Applicable
     */
    PRIMARY_LISTING_MARKET_PARTICIPANT_ID_NOT_APPLICABLE(' '),

    /**
     * Nyse American
     */
    NYSE_AMERICAN('A'),

    /**
     * Nasdaq Texas
     */
    NASDAQ_TEXAS('B'),

    /**
     * Nyse National
     */
    NYSE_NATIONAL('C'),

    /**
     * Finra Adf
     */
    FINRA_ADF('D'),

    /**
     * Texas Stock Exchange
     */
    TEXAS_STOCK_EXCHANGE('F'),

    /**
     * 24 X
     */
    N2_4X('G'),

    /**
     * Miax Pearl
     */
    MIAX_PEARL('H'),

    /**
     * Ise
     */
    ISE('I'),

    /**
     * Cboe Edga
     */
    CBOE_EDGA('J'),

    /**
     * Cboe Edgx
     */
    CBOE_EDGX('K'),

    /**
     * Ltse
     */
    LTSE('L'),

    /**
     * Nyse Texas
     */
    NYSE_TEXAS('M'),

    /**
     * Nyse
     */
    NYSE('N'),

    /**
     * Nyse Arca
     */
    NYSE_ARCA('P'),

    /**
     * Nasdaq
     */
    NASDAQ('T'),

    /**
     * Members Exchange
     */
    MEMBERS_EXCHANGE('U'),

    /**
     * Iex
     */
    IEX('V'),

    /**
     * Cbsx
     */
    CBSX('W'),

    /**
     * Nasdaq Omx Psx
     */
    NASDAQ_OMX_PSX('X'),

    /**
     * Cboe Byx
     */
    CBOE_BYX('Y'),

    /**
     * Cboe Bzx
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
