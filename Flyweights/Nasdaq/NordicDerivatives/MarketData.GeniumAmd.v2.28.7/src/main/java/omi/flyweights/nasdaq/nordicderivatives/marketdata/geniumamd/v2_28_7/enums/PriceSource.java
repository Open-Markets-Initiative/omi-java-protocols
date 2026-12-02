package omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums;

/**
 * “E” = Exchange “T” = Theoretical
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceSource {

    /**
     * Exchange
     */
    EXCHANGE('E'),

    /**
     * Theoretical
     */
    THEORETICAL('T');

    private static final PriceSource[] BY_WIRE = new PriceSource[256];

    static {
        for (PriceSource value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceSource(char wire) {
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
    public static PriceSource get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
