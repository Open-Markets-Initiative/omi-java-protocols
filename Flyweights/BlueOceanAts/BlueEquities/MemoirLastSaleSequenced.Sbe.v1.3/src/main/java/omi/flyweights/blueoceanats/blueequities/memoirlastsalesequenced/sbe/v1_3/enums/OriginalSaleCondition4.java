package omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums;

/**
 * The original sale condition code level 4, Sro Trade Detail Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OriginalSaleCondition4 {

    /**
     * PriceVariation
     */
    PRICE_VARIATION('H'),

    /**
     * OddLot
     */
    ODD_LOT('I'),

    /**
     * Cross
     */
    CROSS('X'),

    /**
     * NotApplicable
     */
    NOT_APPLICABLE(' ');

    private static final OriginalSaleCondition4[] BY_WIRE = new OriginalSaleCondition4[256];

    static {
        for (OriginalSaleCondition4 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OriginalSaleCondition4(char wire) {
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
    public static OriginalSaleCondition4 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
