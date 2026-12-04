package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_65.enums;

/**
 * protectionType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ProtectionTypeOptional {

    /**
     * Delta
     */
    DELTA((short) 1),

    /**
     * Volume
     */
    VOLUME((short) 2),

    /**
     * protectionType
     */
    NO_VALUE((short) 255);

    private static final ProtectionTypeOptional[] BY_WIRE = new ProtectionTypeOptional[256];

    static {
        for (ProtectionTypeOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ProtectionTypeOptional(short wire) {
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
    public static ProtectionTypeOptional get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
