package omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.enums;

/**
 * Denotes whether or not this option is tradable at the exchange.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Tradable {

    /**
     * Instrument is tradable
     */
    INSTRUMENT_IS_TRADABLE('Y'),

    /**
     * Instrument is not tradable
     */
    INSTRUMENT_IS_NOT_TRADABLE('N');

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
