package omi.flyweights.siac.opra.input.obi.v5_0_i.enums;

/**
 * Session Indicator value on messages from Participant to OPRA. 0x00 for regular trading session, 0x01 to 0x05 for Pre-Market trading session (Global Trading Hours).
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SessionIndicator {

    /**
     * Regular trading session (only used for Regular OPRA Session)
     */
    REGULAR((short) 0),

    /**
     * Pre-Market trading session (Global Trading Hours): trade day Monday
     */
    GTH_MONDAY((short) 1),

    /**
     * Pre-Market trading session (Global Trading Hours): trade day Tuesday
     */
    GTH_TUESDAY((short) 2),

    /**
     * Pre-Market trading session (Global Trading Hours): trade day Wednesday
     */
    GTH_WEDNESDAY((short) 3),

    /**
     * Pre-Market trading session (Global Trading Hours): trade day Thursday
     */
    GTH_THURSDAY((short) 4),

    /**
     * Pre-Market trading session (Global Trading Hours): trade day Friday
     */
    GTH_FRIDAY((short) 5);

    private static final SessionIndicator[] BY_WIRE = new SessionIndicator[256];

    static {
        for (SessionIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SessionIndicator(short wire) {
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
    public static SessionIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
