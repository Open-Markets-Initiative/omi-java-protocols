package omi.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

import java.util.Optional;

/**
 * Currency Codes 1: Korean Won(KRW) 2: US Dollar(USD) 3: Japanese Yen(JPY) 4: Euro(EUR) 5: Yuan Renminbi(CNY) 6: Pound Sterling(GBP) 7: Hong Kong Dollar(HKD) 8: Austrailian Dollar(AUD) 9: Singap
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CurrencyTypeCode {

    /**
     * Korean Won(KRW)
     */
    KOREAN_WON('1', "Korean Won(KRW)"),

    /**
     * US Dollar(USD)
     */
    US_DOLLAR('2', "US Dollar(USD)"),

    /**
     * Japanese Yen(JPY)
     */
    JAPANESE_YEN('3', "Japanese Yen(JPY)"),

    /**
     * Euro(EUR)
     */
    EURO('4', "Euro(EUR)"),

    /**
     * Yuan Renminbi(CNY)
     */
    YUAN_RENMINBI('5', "Yuan Renminbi(CNY)"),

    /**
     * Pound Sterling(GBP)
     */
    POUND_STERLING('6', "Pound Sterling(GBP)"),

    /**
     * Hong Kong Dollar(HKD)
     */
    HONG_KONG_DOLLAR('7', "Hong Kong Dollar(HKD)"),

    /**
     * Australian Dollar(AUD)
     */
    AUSTRALIAN_DOLLAR('8', "Australian Dollar(AUD)"),

    /**
     * Singapore Dollar(SGD)
     */
    SINGAPORE_DOLLAR('9', "Singapore Dollar(SGD)"),

    /**
     * Others
     */
    OTHERS('0', "Others");

    private final char wire;

    private final String description;

    CurrencyTypeCode(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<CurrencyTypeCode> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(KOREAN_WON);
            case '2' -> Optional.of(US_DOLLAR);
            case '3' -> Optional.of(JAPANESE_YEN);
            case '4' -> Optional.of(EURO);
            case '5' -> Optional.of(YUAN_RENMINBI);
            case '6' -> Optional.of(POUND_STERLING);
            case '7' -> Optional.of(HONG_KONG_DOLLAR);
            case '8' -> Optional.of(AUSTRALIAN_DOLLAR);
            case '9' -> Optional.of(SINGAPORE_DOLLAR);
            case '0' -> Optional.of(OTHERS);
            default -> Optional.empty();
        };
    }
}
