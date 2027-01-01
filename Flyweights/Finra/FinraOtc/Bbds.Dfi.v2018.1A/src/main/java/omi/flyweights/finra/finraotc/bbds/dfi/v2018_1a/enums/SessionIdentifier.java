package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * This field indicates the market session of the message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SessionIdentifier {

    /**
     * All Market Sessions or Session Independent
     */
    ALL_MARKET_SESSIONS_OR_SESSION_INDEPENDENT('A'),

    /**
     * US Market Session
     */
    US_MARKET_SESSION('U');

    private static final SessionIdentifier[] BY_WIRE = new SessionIdentifier[256];

    static {
        for (SessionIdentifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SessionIdentifier(char wire) {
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
    public static SessionIdentifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
