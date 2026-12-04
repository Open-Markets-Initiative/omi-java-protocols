package omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_a.enums;

/**
 * Specifies how long the order remains in effect.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForceTif {

    /**
     * Auction or Cancel
     */
    AOC('A'),

    /**
     * Good Till Canceled
     */
    GTC('G'),

    /**
     * Opening transaction only or Cancel
     */
    OPG('O'),

    /**
     * DAY
     */
    DAY('D'),

    /**
     * Settlement Auction Only - future use
     */
    SAO('S');

    private static final TimeInForceTif[] BY_WIRE = new TimeInForceTif[256];

    static {
        for (TimeInForceTif value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TimeInForceTif(char wire) {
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
    public static TimeInForceTif get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
