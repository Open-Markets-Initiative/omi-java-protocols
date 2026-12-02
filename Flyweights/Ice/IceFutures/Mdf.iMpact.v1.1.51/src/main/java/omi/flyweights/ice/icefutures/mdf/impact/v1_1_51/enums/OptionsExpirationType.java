package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums;

/**
 * Options expiration type: ‘M’ – Monthly ‘D’ – Daily
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionsExpirationType {

    /**
     * Monthly
     */
    MONTHLY('M'),

    /**
     * Daily
     */
    DAILY('D');

    private static final OptionsExpirationType[] BY_WIRE = new OptionsExpirationType[256];

    static {
        for (OptionsExpirationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionsExpirationType(char wire) {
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
    public static OptionsExpirationType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
