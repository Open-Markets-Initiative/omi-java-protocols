package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * Defines the status of the instrument at the end of the stock exchange session
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StatusIndicator {

    /**
     * Suspended
     */
    SUSPENDED('Z'),

    /**
     * Active
     */
    ACTIVE(' ');

    private static final StatusIndicator[] BY_WIRE = new StatusIndicator[256];

    static {
        for (StatusIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StatusIndicator(char wire) {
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
    public static StatusIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
