package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums;

/**
 * Sign of the index change against the previous day. '+' ascended, ' ' steadiness, '-' declined.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Sign {

    /**
     * Ascended
     */
    ASCENDED('+'),

    /**
     * Steadiness
     */
    STEADINESS(' '),

    /**
     * Declined
     */
    DECLINED('-');

    private static final Sign[] BY_WIRE = new Sign[256];

    static {
        for (Sign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Sign(char wire) {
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
    public static Sign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
