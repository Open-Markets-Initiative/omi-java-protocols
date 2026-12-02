package omi.flyweights.nyse.amexequities.integratedfeed.xdp.v2_1_g.enums;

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
     * FINRA
     */
    FINRA('D'),

    /**
     * ISE
     */
    ISE('I'),

    /**
     * EDGA
     */
    EDGA('J'),

    /**
     * EDGX
     */
    EDGX('K'),

    /**
     * CHX
     */
    CHX('M'),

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
     * CTS
     */
    CTS('S'),

    /**
     * NASDAQ OMX
     */
    NASDAQ_OMX('T'),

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
     * BATS Y
     */
    BATS_Y('Y'),

    /**
     * BATS
     */
    BATS('Z'),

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
