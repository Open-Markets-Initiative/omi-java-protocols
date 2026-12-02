package omi.flyweights.tradelogiq.omegaats.snapshotrecovery.itch.v1_09.enums;

/**
 * Dividend frequency of the security
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Frequency {

    /**
     * Annual
     */
    ANNUAL('A'),

    /**
     * Semi-Annual
     */
    SEMI_ANNUAL('S'),

    /**
     * Quarterly
     */
    QUARTERLY('Q'),

    /**
     * Monthly
     */
    MONTHLY('M');

    private static final Frequency[] BY_WIRE = new Frequency[256];

    static {
        for (Frequency value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Frequency(char wire) {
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
    public static Frequency get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
