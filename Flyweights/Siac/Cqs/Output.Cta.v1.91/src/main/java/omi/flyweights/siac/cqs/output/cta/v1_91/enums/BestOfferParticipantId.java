package omi.flyweights.siac.cqs.output.cta.v1_91.enums;

/**
 * Identifies the Participant that submitted the Best Bid on a consolidated basis.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BestOfferParticipantId {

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
     * Long-Term Stock Exchange
     */
    LTSE('L'),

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
     * Consolidated Quotation System
     */
    CQS('S'),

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
