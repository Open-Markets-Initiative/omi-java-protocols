package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums;

/**
 * Trading value publication marker
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradingValuePublication {

    /**
     * Value Is Provided
     */
    VALUE_IS_PROVIDED('Y'),

    /**
     * Value Is Not Provided
     */
    VALUE_IS_NOT_PROVIDED('N');

    private static final TradingValuePublication[] BY_WIRE = new TradingValuePublication[256];

    static {
        for (TradingValuePublication value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradingValuePublication(char wire) {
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
    public static TradingValuePublication get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
