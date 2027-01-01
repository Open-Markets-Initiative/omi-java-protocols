package omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_3.enums;

/**
 * 2nd character: Unique ID Level
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UniqueIdLevel {

    /**
     * Do Not Prevent Match
     */
    DO_NOT_PREVENT_MATCH('N'),

    /**
     * Prevent Match at Participant Level
     */
    PARTICIPANT('F'),

    /**
     * Prevent Match at Trading Firm Level
     */
    TRADING_FIRM('M'),

    /**
     * Prevent Match at Port Owner Level
     */
    PORT_OWNER('P');

    private static final UniqueIdLevel[] BY_WIRE = new UniqueIdLevel[256];

    static {
        for (UniqueIdLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UniqueIdLevel(char wire) {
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
    public static UniqueIdLevel get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
