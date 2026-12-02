package omi.flyweights.nasdaq.mrxoptions.otto.ouch.v3_0_0.enums;

/**
 * Sessions where the order is executable: R=Regular Session, A=All/Any session, E=Extended close (9:30 to 4:15). Extended trading hours edition (Options_ETH_OTTO.pdf); the regular edition (Options_OTTO.pdf) marks this byte as part of a 9 byte reserved field.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SessionEligibility {

    /**
     * Regular Session
     */
    REGULAR_SESSION('R'),

    /**
     * All/Any session
     */
    ALL_SESSIONS('A'),

    /**
     * Extended close (9:30 to 4:15)
     */
    EXTENDED_CLOSE('E');

    private static final SessionEligibility[] BY_WIRE = new SessionEligibility[256];

    static {
        for (SessionEligibility value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SessionEligibility(char wire) {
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
    public static SessionEligibility get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
