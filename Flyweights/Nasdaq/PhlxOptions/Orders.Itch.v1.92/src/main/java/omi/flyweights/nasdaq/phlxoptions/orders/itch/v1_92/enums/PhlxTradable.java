package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_92.enums;

/**
 * Denotes whether or not this option is tradable at the PHLX exchange.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PhlxTradable {

    /**
     * Option is tradable
     */
    TRADABLE('Y'),

    /**
     * Option is not tradable
     */
    NOT_TRADABLE('N');

    private static final PhlxTradable[] BY_WIRE = new PhlxTradable[256];

    static {
        for (PhlxTradable value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PhlxTradable(char wire) {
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
    public static PhlxTradable get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
