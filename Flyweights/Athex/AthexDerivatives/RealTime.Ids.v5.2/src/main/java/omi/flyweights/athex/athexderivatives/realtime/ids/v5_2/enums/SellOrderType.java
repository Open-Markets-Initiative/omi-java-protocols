package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * The type of the sell side order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SellOrderType {

    /**
     * Strategy (Combo)
     */
    STRATEGY('B'),

    /**
     * Quote
     */
    QUOTE('Q'),

    /**
     * Normal
     */
    NORMAL('N');

    private static final SellOrderType[] BY_WIRE = new SellOrderType[256];

    static {
        for (SellOrderType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SellOrderType(char wire) {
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
    public static SellOrderType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
