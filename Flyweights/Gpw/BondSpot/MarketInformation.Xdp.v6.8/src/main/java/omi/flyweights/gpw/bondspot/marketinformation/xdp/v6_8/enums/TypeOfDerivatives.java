package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * Type of derivative instrument associated to the security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfDerivatives {

    /**
     * Inav Indicative Net Asset Value For Etf Exchange Traded Funds
     */
    INAV_INDICATIVE_NET_ASSET_VALUE_FOR_ETF_EXCHANGE_TRADED_FUNDS('1'),

    /**
     * Supports Short Terms Options
     */
    SUPPORTS_SHORT_TERMS_OPTIONS('4'),

    /**
     * Supports Long Term Options
     */
    SUPPORTS_LONG_TERM_OPTIONS('6'),

    /**
     * No
     */
    NO('9');

    private static final TypeOfDerivatives[] BY_WIRE = new TypeOfDerivatives[256];

    static {
        for (TypeOfDerivatives value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfDerivatives(char wire) {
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
    public static TypeOfDerivatives get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
