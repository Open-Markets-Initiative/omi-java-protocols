package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums;

/**
 * Whether the order resulted from algorithmic trading
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AlgoIndicator {

    /**
     * No Algo
     */
    NO_ALGO('-'),

    /**
     * Algo
     */
    ALGO('H');

    private static final AlgoIndicator[] BY_WIRE = new AlgoIndicator[256];

    static {
        for (AlgoIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AlgoIndicator(char wire) {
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
    public static AlgoIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
