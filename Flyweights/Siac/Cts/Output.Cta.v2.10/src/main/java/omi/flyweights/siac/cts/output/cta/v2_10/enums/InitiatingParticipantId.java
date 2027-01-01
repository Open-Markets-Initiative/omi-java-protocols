package omi.flyweights.siac.cts.output.cta.v2_10.enums;

/**
 * Participant or Processor that generated the message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InitiatingParticipantId {

    /**
     * NYSE American
     */
    NYSE_AMERICAN('A'),

    /**
     * Nasdaq Bx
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
     * Consolidated Tape System
     */
    CTS('S'),

    /**
     * NASDAQ Stock Market
     */
    NASDAQ('T'),

    /**
     * MEMX
     */
    MEMBERS_EXCHANGE('U'),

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

    private static final InitiatingParticipantId[] BY_WIRE = new InitiatingParticipantId[256];

    static {
        for (InitiatingParticipantId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InitiatingParticipantId(char wire) {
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
    public static InitiatingParticipantId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
