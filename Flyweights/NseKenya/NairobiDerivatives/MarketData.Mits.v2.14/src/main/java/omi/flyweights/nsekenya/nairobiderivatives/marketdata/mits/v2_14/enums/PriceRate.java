package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * 'P' for Price or 'R' for Rate.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceRate {

    /**
     * Price
     */
    PRICE('P'),

    /**
     * Rate
     */
    RATE('R');

    private static final PriceRate[] BY_WIRE = new PriceRate[256];

    static {
        for (PriceRate value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceRate(char wire) {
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
    public static PriceRate get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
