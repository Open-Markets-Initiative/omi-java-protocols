package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_70.enums;

/**
 * Price Determination
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceDetermination {

    /**
     * Normal
     */
    NORMAL('0'),

    /**
     * Manual
     */
    MANUAL('1');

    private static final PriceDetermination[] BY_WIRE = new PriceDetermination[256];

    static {
        for (PriceDetermination value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceDetermination(char wire) {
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
    public static PriceDetermination get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
