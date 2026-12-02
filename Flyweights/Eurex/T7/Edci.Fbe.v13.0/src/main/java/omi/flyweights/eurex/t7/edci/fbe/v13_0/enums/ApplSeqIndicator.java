package omi.flyweights.eurex.t7.edci.fbe.v13_0.enums;

/**
 * Defines the ApplSeqIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ApplSeqIndicator {

    /**
     * No Recovery Required
     */
    NO_RECOVERY_REQUIRED((short) 0),

    /**
     * Recovery Required
     */
    RECOVERY_REQUIRED((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final ApplSeqIndicator[] BY_WIRE = new ApplSeqIndicator[256];

    static {
        for (ApplSeqIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ApplSeqIndicator(short wire) {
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
    public static ApplSeqIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
