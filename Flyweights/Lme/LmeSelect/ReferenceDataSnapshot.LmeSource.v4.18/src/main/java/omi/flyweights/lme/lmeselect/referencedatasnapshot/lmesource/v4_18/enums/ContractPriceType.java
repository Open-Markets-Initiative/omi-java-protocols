package omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums;

/**
 * Price for futures, premium or volatility for options. The specification names this field PriceType; it is qualified here because the Reference Price message gives a PriceType of its own carrying a different set of values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContractPriceType {

    /**
     * Premium
     */
    PREMIUM('P'),

    /**
     * Volatility
     */
    VOLATILITY('V'),

    /**
     * Futures
     */
    FUTURES(' ');

    private static final ContractPriceType[] BY_WIRE = new ContractPriceType[256];

    static {
        for (ContractPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContractPriceType(char wire) {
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
    public static ContractPriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
