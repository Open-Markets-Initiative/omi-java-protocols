package omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_3_a.enums;

/**
 * This field is only populated when securityStatus = A and this security is listed on this exchange. Otherwise it is defaulted to 0x20.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SsrTriggeringExchangeId {

    /**
     * NYSE American
     */
    NYSE_AMERICAN('A'),

    /**
     * NASDAQ OMX BX
     */
    NASDAQ_OMX_BX('B'),

    /**
     * NYSE National
     */
    NYSE_NATIONAL('C'),

    /**
     * Miami Pearl
     */
    MIAMI_PEARL('H'),

    /**
     * Nasdaq ISE
     */
    NASDAQ_ISE('I'),

    /**
     * CBOE EDGA
     */
    CBOE_EDGA('J'),

    /**
     * CBOE EDGX
     */
    CBOE_EDGX('K'),

    /**
     * LTSE
     */
    LTSE('L'),

    /**
     * NYSE Chicago
     */
    NYSE_CHICAGO('M'),

    /**
     * NYSE
     */
    NYSE('N'),

    /**
     * NYSE Arca
     */
    NYSE_ARCA('P'),

    /**
     * NASDAQ
     */
    NASDAQ('Q'),

    /**
     * NASDAQ OMX
     */
    NASDAQ_OMX('T'),

    /**
     * MEMX
     */
    MEMX('U'),

    /**
     * IEX
     */
    IEX('V'),

    /**
     * CBSX
     */
    CBSX('W'),

    /**
     * NASDAQ OMX PSX
     */
    NASDAQ_OMX_PSX('X'),

    /**
     * CBOE BYX
     */
    CBOE_BYX('Y'),

    /**
     * CBOE BZX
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
