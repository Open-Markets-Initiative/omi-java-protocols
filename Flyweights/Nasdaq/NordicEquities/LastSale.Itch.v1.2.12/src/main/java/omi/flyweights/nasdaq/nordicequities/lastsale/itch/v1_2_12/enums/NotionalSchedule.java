package omi.flyweights.nasdaq.nordicequities.lastsale.itch.v1_2_12.enums;

/**
 * How the notional amount changes over the term
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NotionalSchedule {

    /**
     * Constant
     */
    CONSTANT('C'),

    /**
     * Accreting
     */
    ACCRETING('A'),

    /**
     * Amortising
     */
    AMORTISING('M'),

    /**
     * Customised
     */
    CUSTOMISED('U');

    private static final NotionalSchedule[] BY_WIRE = new NotionalSchedule[256];

    static {
        for (NotionalSchedule value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NotionalSchedule(char wire) {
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
    public static NotionalSchedule get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
