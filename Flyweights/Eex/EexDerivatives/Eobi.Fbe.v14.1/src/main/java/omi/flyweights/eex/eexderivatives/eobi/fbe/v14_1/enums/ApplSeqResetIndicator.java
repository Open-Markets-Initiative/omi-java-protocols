package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums;

/**
 * Indicates whether Application Sequence Number was reset for this Market Segment
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ApplSeqResetIndicator {

    /**
     * No Reset
     */
    NO_RESET((short) 0),

    /**
     * Reset
     */
    RESET((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final ApplSeqResetIndicator[] BY_WIRE = new ApplSeqResetIndicator[256];

    static {
        for (ApplSeqResetIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ApplSeqResetIndicator(short wire) {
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
    public static ApplSeqResetIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
