package omi.flyweights.siac.cqs.output.cta.v2_11_b.enums;

/**
 * Identifies the Participant or Processor that generated the message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ParticipantId {

    /**
     * NYSE American, LLC (NYSE American)
     */
    NYSE_AMERICAN('A'),

    /**
     * NASDAQ OMX BX, Inc. (NASDAQ OMX BX)
     */
    NASDAQ_OMX_BX('B'),

    /**
     * NYSE National, Inc. (NYSE National)
     */
    NYSE_NATIONAL('C'),

    /**
     * FINRA Alternative Display Facility (ADF)
     */
    FINRA_ADF('D'),

    /**
     * Texas Stock Exchange LLC (TXSE)
     */
    TEXAS_STOCK_EXCHANGE('F'),

    /**
     * 24X National Exchange LLC (24X)
     */
    N2_4X('G'),

    /**
     * MIAX Pearl Exchange, LLC (MIAX)
     */
    MIAX('H'),

    /**
     * International Securities Exchange, LLC (ISE)
     */
    ISE('I'),

    /**
     * Cboe EDGA Exchange, Inc. (Cboe EDGA)
     */
    CBOE_EDGA('J'),

    /**
     * Cboe EDGX Exchange, Inc. (Cboe EDGX)
     */
    CBOE_EDGX('K'),

    /**
     * Long-Term Stock Exchange, Inc. (LTSE)
     */
    LTSE('L'),

    /**
     * NYSE Texas, Inc. (NYSE Texas)
     */
    NYSE_TEXAS('M'),

    /**
     * New York Stock Exchange, LLC (NYSE)
     */
    NYSE('N'),

    /**
     * NYSE Arca, Inc. (NYSE Arca)
     */
    NYSE_ARCA('P'),

    /**
     * Consolidated Quotation System
     */
    CQS('S'),

    /**
     * NASDAQ Stock Market, LLC (NASDAQ)
     */
    NASDAQ('T'),

    /**
     * Members Exchange, LLC (MEMX)
     */
    MEMX('U'),

    /**
     * Investors' Exchange, LLC. (IEX)
     */
    IEX('V'),

    /**
     * CBOE Stock Exchange, Inc. (CBSX)
     */
    CBSX('W'),

    /**
     * NASDAQ OMX PSX, Inc. (NASDAQ OMX PSX)
     */
    NASDAQ_OMX_PSX('X'),

    /**
     * Cboe BYX Exchange, Inc. (Cboe BYX)
     */
    CBOE_BYX('Y'),

    /**
     * Cboe BZX Exchange, Inc. (Cboe BZX)
     */
    CBOE_BZX('Z');

    private static final ParticipantId[] BY_WIRE = new ParticipantId[256];

    static {
        for (ParticipantId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ParticipantId(char wire) {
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
    public static ParticipantId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
