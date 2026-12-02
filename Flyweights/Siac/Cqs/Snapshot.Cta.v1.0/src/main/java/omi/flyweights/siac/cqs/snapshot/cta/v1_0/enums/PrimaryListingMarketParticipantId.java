package omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums;

/**
 * Identifies the Primary Listing Market for a security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrimaryListingMarketParticipantId {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Nyse American
     */
    NYSE_AMERICAN('A'),

    /**
     * NASDAQ OMX BX
     */
    NASDAQ_BX('B'),

    /**
     * Nyse National
     */
    NYSE_NATIONAL('C'),

    /**
     * FINRA Alternative Display Facility
     */
    ADF('D'),

    /**
     * MIAX Pearl Exchange
     */
    MIAX('H'),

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
     * Long-Term Stock Exchange
     */
    LTSE('L'),

    /**
     * Nyse Chicago
     */
    NYSE_CHICAGO('M'),

    /**
     * New York Stock Exchange
     */
    NYSE('N'),

    /**
     * Nyse Arca
     */
    NYSE_ARCA('P'),

    /**
     * NASDAQ Stock Market
     */
    NASDAQ('T'),

    /**
     * Members Exchange
     */
    MEMX('U'),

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
