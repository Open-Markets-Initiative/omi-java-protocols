package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * Currency Codes 1: Korean Won(KRW) 2: US Dollar(USD) 3: Japanese Yen(JPY) 4: Euro(EUR) 5: Yuan Renminbi(CNY) 6: Pound Sterling(GBP) 7: Hong Kong Dollar(HKD) 8: Austrailian Dollar(AUD) 9: Singap
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrencyTypeCode {

    /**
     * Korean Won(KRW)
     */
    KOREAN_WON('1'),

    /**
     * US Dollar(USD)
     */
    US_DOLLAR('2'),

    /**
     * Japanese Yen(JPY)
     */
    JAPANESE_YEN('3'),

    /**
     * Euro(EUR)
     */
    EURO('4'),

    /**
     * Yuan Renminbi(CNY)
     */
    YUAN_RENMINBI('5'),

    /**
     * Pound Sterling(GBP)
     */
    POUND_STERLING('6'),

    /**
     * Hong Kong Dollar(HKD)
     */
    HONG_KONG_DOLLAR('7'),

    /**
     * Australian Dollar(AUD)
     */
    AUSTRALIAN_DOLLAR('8'),

    /**
     * Singapore Dollar(SGD)
     */
    SINGAPORE_DOLLAR('9'),

    /**
     * Others
     */
    OTHERS('0');

    private static final CurrencyTypeCode[] BY_WIRE = new CurrencyTypeCode[256];

    static {
        for (CurrencyTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CurrencyTypeCode(char wire) {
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
    public static CurrencyTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
