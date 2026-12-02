package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums;

/**
 * Recovery event type.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RecoveryType {

    /**
     * "S" scheduling of start of recovery event.
     */
    SCHEDULING_START((short) 83),

    /**
     * "B" Recovery begins.
     */
    RECOVERY_BEGINS((short) 66);

    private static final RecoveryType[] BY_WIRE = new RecoveryType[256];

    static {
        for (RecoveryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    RecoveryType(short wire) {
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
    public static RecoveryType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
