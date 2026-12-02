package omi.flyweights.nasdaq.nfxfutures.marketdata.geniumamd.v2_30_7.enums;

/**
 * Type of price published. Valid values: “P” = Preliminary Settlement Price “F” = Final Settlement Price “I” = Index Price “U” = Underlying Price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceType {

    /**
     * Preliminary Settlement Price
     */
    PRELIMINARY_SETTLEMENT_PRICE('P'),

    /**
     * Final Settlement Price
     */
    FINAL_SETTLEMENT_PRICE('F'),

    /**
     * Index Price
     */
    INDEX_PRICE('I'),

    /**
     * Underlying Price
     */
    UNDERLYING_PRICE('U');

    private static final PriceType[] BY_WIRE = new PriceType[256];

    static {
        for (PriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceType(char wire) {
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
    public static PriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
