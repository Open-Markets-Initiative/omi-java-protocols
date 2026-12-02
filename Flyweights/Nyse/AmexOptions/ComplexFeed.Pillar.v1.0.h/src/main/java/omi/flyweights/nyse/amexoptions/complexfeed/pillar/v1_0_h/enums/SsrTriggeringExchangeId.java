package omi.flyweights.nyse.amexoptions.complexfeed.pillar.v1_0_h.enums;

/**
 * Only populated when securityStatus = A and this security is listed on this exchange. Otherwise defaulted to space (0x20).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SsrTriggeringExchangeId {

    /**
     * Nyse American
     */
    NYSE_AMERICAN('A'),

    /**
     * Nasdaq Omx Tx
     */
    NASDAQ_OMX_TX('B'),

    /**
     * Nyse National
     */
    NYSE_NATIONAL('C'),

    /**
     * Finra
     */
    FINRA('D'),

    /**
     * Txse
     */
    TXSE('F'),

    /**
     * 24 X
     */
    N2_4X('G'),

    /**
     * Miax Pearl
     */
    MIAX_PEARL('H'),

    /**
     * Nasdaq Ise
     */
    NASDAQ_ISE('I'),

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
    NASDAQ('Q'),

    /**
     * Cts
     */
    CTS('S'),

    /**
     * Nasdaq Omx
     */
    NASDAQ_OMX('T'),

    /**
     * Memx
     */
    MEMX('U'),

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
    CBOE_BZX('Z'),

    /**
     * Default (0x20) when the field is not populated
     */
    NO_VALUE(' ');

    private static final SsrTriggeringExchangeId[] BY_WIRE = new SsrTriggeringExchangeId[256];

    static {
        for (SsrTriggeringExchangeId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SsrTriggeringExchangeId(char wire) {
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
    public static SsrTriggeringExchangeId get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
