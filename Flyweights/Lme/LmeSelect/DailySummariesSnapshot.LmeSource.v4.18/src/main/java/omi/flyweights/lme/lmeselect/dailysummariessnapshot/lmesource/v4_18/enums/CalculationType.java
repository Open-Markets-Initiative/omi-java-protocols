package omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.enums;

/**
 * Trading volume calculation type.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CalculationType {

    /**
     * Daily
     */
    DAILY('D'),

    /**
     * Intraday
     */
    INTRADAY('I');

    private static final CalculationType[] BY_WIRE = new CalculationType[256];

    static {
        for (CalculationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CalculationType(char wire) {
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
    public static CalculationType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
