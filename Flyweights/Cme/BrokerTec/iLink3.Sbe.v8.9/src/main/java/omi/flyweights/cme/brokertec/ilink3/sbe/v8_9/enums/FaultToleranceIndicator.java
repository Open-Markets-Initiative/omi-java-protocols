package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums;

/**
 * Indicates whether the connection is primary or backup
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum FaultToleranceIndicator {

    /**
     * Indicates whether the connection is primary or backup
     */
    NO_VALUE((short) 255),

    /**
     * Backup
     */
    BACKUP((short) 0),

    /**
     * Primary
     */
    PRIMARY((short) 1);

    private static final FaultToleranceIndicator[] BY_WIRE = new FaultToleranceIndicator[256];

    static {
        for (FaultToleranceIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    FaultToleranceIndicator(short wire) {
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
    public static FaultToleranceIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
