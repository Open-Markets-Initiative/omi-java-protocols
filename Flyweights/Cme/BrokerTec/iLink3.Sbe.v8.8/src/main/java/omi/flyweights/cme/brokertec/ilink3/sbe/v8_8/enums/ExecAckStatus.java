package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums;

/**
 * Indicates the status of the execution acknowledgement
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ExecAckStatus {

    /**
     * Accepted
     */
    ACCEPTED((short) 1),

    /**
     * Rejected
     */
    REJECTED((short) 2);

    private static final ExecAckStatus[] BY_WIRE = new ExecAckStatus[256];

    static {
        for (ExecAckStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ExecAckStatus(short wire) {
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
    public static ExecAckStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
