package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_020.enums;

/**
 * Sign of the index change against the previous day. '+' ascended, ' ' unchanged, '-' declined.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IndexChangeSignAgainstThePreviousDay {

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

    private static final IndexChangeSignAgainstThePreviousDay[] BY_WIRE = new IndexChangeSignAgainstThePreviousDay[256];

    static {
        for (IndexChangeSignAgainstThePreviousDay value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IndexChangeSignAgainstThePreviousDay(char wire) {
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
    public static IndexChangeSignAgainstThePreviousDay get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
