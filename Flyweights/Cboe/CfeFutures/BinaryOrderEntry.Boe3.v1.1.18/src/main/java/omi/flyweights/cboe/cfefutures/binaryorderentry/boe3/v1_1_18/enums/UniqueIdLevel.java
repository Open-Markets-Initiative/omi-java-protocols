package omi.flyweights.cboe.cfefutures.binaryorderentry.boe3.v1_1_18.enums;

/**
 * Gtc Order Filter
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UniqueIdLevel {

    /**
     * Do not prevent match at any level
     */
    NONE('N'),

    /**
     * Tph
     */
    TPH('F'),

    /**
     * Prevent Match at EFID Level
     */
    EFID('M');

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
