package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums;

/**
 * Urgency of the announcement
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Urgency {

    /**
     * Regular
     */
    REGULAR('0'),

    /**
     * High Priority
     */
    HIGH_PRIORITY('1'),

    /**
     * Low Priority
     */
    LOW_PRIORITY('2');

    private static final Urgency[] BY_WIRE = new Urgency[256];

    static {
        for (Urgency value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Urgency(char wire) {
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
    public static Urgency get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
