package omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.enums;

/**
 * Denotes whether or not this option is tradable at the exchange. The allowable values are:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Tradable {

    /**
     * Option is tradable
     */
    OPTION_IS_TRADABLE('Y'),

    /**
     * Option is not tradable. Sent intra-day when an option is removed from the system; quotes sent for it will be rejected and existing quotes purged.
     */
    OPTION_IS_NOT_TRADABLE('N');

    private static final Tradable[] BY_WIRE = new Tradable[256];

    static {
        for (Tradable value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Tradable(char wire) {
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
    public static Tradable get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
