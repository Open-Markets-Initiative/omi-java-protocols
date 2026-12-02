package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * severityLevel
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SeverityLevel {

    /**
     * Info
     */
    INFO((short) 1),

    /**
     * Warning
     */
    WARNING((short) 2),

    /**
     * Error
     */
    ERROR((short) 3),

    /**
     * Fatal
     */
    FATAL((short) 4),

    /**
     * severityLevel
     */
    NO_VALUE((short) 255);

    private static final SeverityLevel[] BY_WIRE = new SeverityLevel[256];

    static {
        for (SeverityLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SeverityLevel(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SeverityLevel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
