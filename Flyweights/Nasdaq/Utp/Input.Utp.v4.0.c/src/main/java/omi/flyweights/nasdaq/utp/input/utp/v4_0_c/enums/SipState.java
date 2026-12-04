package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.enums;

/**
 * Present SIP State (N=Before SOD, S=After SOD, E=After EOD)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SipState {

    /**
     * Before Start Of Day Sod
     */
    BEFORE_START_OF_DAY_SOD('N'),

    /**
     * After Start Of Day Sod Before End Of Day Eod
     */
    AFTER_START_OF_DAY_SOD_BEFORE_END_OF_DAY_EOD('S'),

    /**
     * After End Of Day Eod
     */
    AFTER_END_OF_DAY_EOD('E');

    private static final SipState[] BY_WIRE = new SipState[256];

    static {
        for (SipState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SipState(char wire) {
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
    public static SipState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
