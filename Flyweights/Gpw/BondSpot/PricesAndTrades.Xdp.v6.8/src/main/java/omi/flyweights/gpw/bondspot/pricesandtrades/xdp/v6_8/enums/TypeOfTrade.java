package omi.flyweights.gpw.bondspot.pricesandtrades.xdp.v6_8.enums;

/**
 * Trade related conditions
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfTrade {

    /**
     * Trade Does Not Stem From A Cross Order
     */
    TRADE_DOES_NOT_STEM_FROM_A_CROSS_ORDER('0'),

    /**
     * Trade Stems From A Cross Order
     */
    TRADE_STEMS_FROM_A_CROSS_ORDER('1'),

    /**
     * Valuation Trade
     */
    VALUATION_TRADE('4'),

    /**
     * Internalized Trade
     */
    INTERNALIZED_TRADE('5'),

    /**
     * Internalized Cross Trade
     */
    INTERNALIZED_CROSS_TRADE('6');

    private static final TypeOfTrade[] BY_WIRE = new TypeOfTrade[256];

    static {
        for (TypeOfTrade value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfTrade(char wire) {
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
    public static TypeOfTrade get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
