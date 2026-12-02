package omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.enums;

/**
 * Market Center identifier.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketCenter {

    /**
     * C 1
     */
    C1('B'),

    /**
     * C 2
     */
    C2('W'),

    /**
     * Edgx
     */
    EDGX('X'),

    /**
     * Bzx
     */
    BZX('Z');

    private static final MarketCenter[] BY_WIRE = new MarketCenter[256];

    static {
        for (MarketCenter value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketCenter(char wire) {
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
    public static MarketCenter get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
