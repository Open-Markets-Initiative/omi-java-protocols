package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * PegPriceType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PegPriceType {

    /**
     * MarketPeg
     */
    MARKET_PEG('4'),

    /**
     * PrimaryPeg
     */
    PRIMARY_PEG('5'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~'),

    /**
     * PegPriceType
     */
    NO_VALUE('0');

    private static final PegPriceType[] BY_WIRE = new PegPriceType[256];

    static {
        for (PegPriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PegPriceType(char wire) {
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
    public static PegPriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
