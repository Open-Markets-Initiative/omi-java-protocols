package omi.flyweights.blueoceanats.blueequities.memoirlastsalesequenced.sbe.v1_3.enums;

/**
 * The original sale condition code level 2, Trade Through Exemption Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OriginalSaleCondition2 {

    /**
     * IntermarketSweep
     */
    INTERMARKET_SWEEP('F'),

    /**
     * NotApplicable
     */
    NOT_APPLICABLE(' ');

    private static final OriginalSaleCondition2[] BY_WIRE = new OriginalSaleCondition2[256];

    static {
        for (OriginalSaleCondition2 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OriginalSaleCondition2(char wire) {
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
    public static OriginalSaleCondition2 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
