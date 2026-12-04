package omi.gpw.bondspot.marketinformation.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Type of derivative instrument associated to the security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfDerivatives {

    /**
     * Inav Indicative Net Asset Value For Etf Exchange Traded Funds
     */
    INAV_INDICATIVE_NET_ASSET_VALUE_FOR_ETF_EXCHANGE_TRADED_FUNDS('1', "Inav Indicative Net Asset Value For Etf Exchange Traded Funds"),

    /**
     * Supports Short Terms Options
     */
    SUPPORTS_SHORT_TERMS_OPTIONS('4', "Supports Short Terms Options"),

    /**
     * Supports Long Term Options
     */
    SUPPORTS_LONG_TERM_OPTIONS('6', "Supports Long Term Options"),

    /**
     * No
     */
    NO('9', "No");

    private final char wire;

    private final String description;

    TypeOfDerivatives(char wire, String description) {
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
    public static Optional<TypeOfDerivatives> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(INAV_INDICATIVE_NET_ASSET_VALUE_FOR_ETF_EXCHANGE_TRADED_FUNDS);
            case '4' -> Optional.of(SUPPORTS_SHORT_TERMS_OPTIONS);
            case '6' -> Optional.of(SUPPORTS_LONG_TERM_OPTIONS);
            case '9' -> Optional.of(NO);
            default -> Optional.empty();
        };
    }
}
