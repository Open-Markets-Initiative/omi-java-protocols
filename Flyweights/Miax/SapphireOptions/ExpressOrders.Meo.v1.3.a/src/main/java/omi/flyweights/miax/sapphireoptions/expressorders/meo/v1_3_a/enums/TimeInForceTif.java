package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_3_a.enums;

/**
 * Time in force. Replaceable: N
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForceTif {

    /**
     * Day
     */
    DAY('D'),

    /**
     * Ioc
     */
    IOC('I');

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
