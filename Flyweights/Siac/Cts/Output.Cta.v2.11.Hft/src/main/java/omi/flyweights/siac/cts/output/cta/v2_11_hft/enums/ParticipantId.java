package omi.flyweights.siac.cts.output.cta.v2_11_hft.enums;

/**
 * Identifies the Participant or Processor that initiated the message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ParticipantId {

    /**
     * Nyse American Llc Nyse American
     */
    NYSE_AMERICAN_LLC_NYSE_AMERICAN('A'),

    /**
     * Nasdaq Omx Bx Inc Nasdaq Omx Bx
     */
    NASDAQ_OMX_BX_INC_NASDAQ_OMX_BX('B'),

    /**
     * Nyse National Inc Nyse National
     */
    NYSE_NATIONAL_INC_NYSE_NATIONAL('C'),

    /**
     * Finra Alternative Display Facility Adf
     */
    FINRA_ALTERNATIVE_DISPLAY_FACILITY_ADF('D'),

    /**
     * Texas Stock Exchange Llc Txse
     */
    TEXAS_STOCK_EXCHANGE_LLC_TXSE('F'),

    /**
     * 24 X National Exchange Llc 24 X
     */
    N2_4X_NATIONAL_EXCHANGE_LLC_24X('G'),

    /**
     * Miax Pearl Exchange Llc Miax
     */
    MIAX_PEARL_EXCHANGE_LLC_MIAX('H'),

    /**
     * International Securities Exchange Llc Ise
     */
    INTERNATIONAL_SECURITIES_EXCHANGE_LLC_ISE('I'),

    /**
     * Cboe Edga Exchange Inc Cboe Edga
     */
    CBOE_EDGA_EXCHANGE_INC_CBOE_EDGA('J'),

    /**
     * Cboe Edgx Exchange Inc Cboe Edgx
     */
    CBOE_EDGX_EXCHANGE_INC_CBOE_EDGX('K'),

    /**
     * Long Term Stock Exchange Inc Ltse
     */
    LONG_TERM_STOCK_EXCHANGE_INC_LTSE('L'),

    /**
     * Nyse Texas Inc Nyse Texas
     */
    NYSE_TEXAS_INC_NYSE_TEXAS('M'),

    /**
     * New York Stock Exchange Llc Nyse
     */
    NEW_YORK_STOCK_EXCHANGE_LLC_NYSE('N'),

    /**
     * Nyse Arca Inc Nyse Arca
     */
    NYSE_ARCA_INC_NYSE_ARCA('P'),

    /**
     * Consolidated Tape System Cts
     */
    CONSOLIDATED_TAPE_SYSTEM_CTS('S'),

    /**
     * Nasdaq Stock Market Llc Nasdaq
     */
    NASDAQ_STOCK_MARKET_LLC_NASDAQ('T'),

    /**
     * Members Exchange Llc Memx
     */
    MEMBERS_EXCHANGE_LLC_MEMX('U'),

    /**
     * Investors Exchange Llc Iex
     */
    INVESTORS_EXCHANGE_LLC_IEX('V'),

    /**
     * Cboe Stock Exchange Inc Cbsx
     */
    CBOE_STOCK_EXCHANGE_INC_CBSX('W'),

    /**
     * Nasdaq Omx Psx Inc Nasdaq Omx Psx
     */
    NASDAQ_OMX_PSX_INC_NASDAQ_OMX_PSX('X'),

    /**
     * Cboe Byx Exchange Inc Cboe Byx
     */
    CBOE_BYX_EXCHANGE_INC_CBOE_BYX('Y'),

    /**
     * Cboe Bzx Exchange Inc Cboe Bzx
     */
    CBOE_BZX_EXCHANGE_INC_CBOE_BZX('Z');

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
