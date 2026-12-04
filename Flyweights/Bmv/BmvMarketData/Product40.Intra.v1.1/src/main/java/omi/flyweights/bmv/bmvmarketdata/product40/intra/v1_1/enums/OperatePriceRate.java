package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums;

/**
 * T - Rate P - Price " " - Default
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OperatePriceRate {

    /**
     * Rate
     */
    RATE('T'),

    /**
     * Price
     */
    PRICE('P'),

    /**
     * Default
     */
    DEFAULT(' ');

    private static final OperatePriceRate[] BY_WIRE = new OperatePriceRate[256];

    static {
        for (OperatePriceRate value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OperatePriceRate(char wire) {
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
    public static OperatePriceRate get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
