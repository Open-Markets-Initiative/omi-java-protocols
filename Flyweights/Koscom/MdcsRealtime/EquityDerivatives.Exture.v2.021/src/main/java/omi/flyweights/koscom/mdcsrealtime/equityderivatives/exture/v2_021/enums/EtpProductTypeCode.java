package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * ETP Product Type Code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EtpProductTypeCode {

    /**
     * Etf Investment Company Type
     */
    ETF_INVESTMENT_COMPANY_TYPE('1'),

    /**
     * Etf Beneficiary Fund Type
     */
    ETF_BENEFICIARY_FUND_TYPE('2'),

    /**
     * Etn
     */
    ETN('3'),

    /**
     * Loss Protection Etn
     */
    LOSS_PROTECTION_ETN('4'),

    /**
     * Pof Listed Class
     */
    POF_LISTED_CLASS('5'),

    /**
     * Single Stock Etf
     */
    SINGLE_STOCK_ETF('8'),

    /**
     * Single Stock Etn
     */
    SINGLE_STOCK_ETN('9');

    private static final EtpProductTypeCode[] BY_WIRE = new EtpProductTypeCode[256];

    static {
        for (EtpProductTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EtpProductTypeCode(char wire) {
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
    public static EtpProductTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
