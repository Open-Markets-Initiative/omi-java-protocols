package omi.flyweights.nasdaq.nomoptions.itto.itch.v3_2.enums;

/**
 * Minimum Price Variation for this option. See Notes below for further explanation:
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Mpv {

    /**
     * All prices are in penny increments
     */
    PENNY_EVERYWHERE('E'),

    /**
     * Prices below $3.00 are in increments of $0.05, prices above $3.00 are in increments of $0.10
     */
    SCALED('S'),

    /**
     * Prices below $3.00 are in increments of $0.01, prices above $3.00 are in increments of $0.05
     */
    PENNY_PILOT('P');

    private static final Mpv[] BY_WIRE = new Mpv[256];

    static {
        for (Mpv value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Mpv(char wire) {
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
    public static Mpv get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
