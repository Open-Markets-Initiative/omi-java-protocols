package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_018.enums;

/**
 * Sign of the average spread. '+' ascended, ' ' unchanged, '-' declined.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AverageSpreadSign {

    /**
     * Ascended
     */
    ASCENDED('+'),

    /**
     * Unchanged
     */
    UNCHANGED(' '),

    /**
     * Declined
     */
    DECLINED('-');

    private static final AverageSpreadSign[] BY_WIRE = new AverageSpreadSign[256];

    static {
        for (AverageSpreadSign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AverageSpreadSign(char wire) {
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
    public static AverageSpreadSign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
