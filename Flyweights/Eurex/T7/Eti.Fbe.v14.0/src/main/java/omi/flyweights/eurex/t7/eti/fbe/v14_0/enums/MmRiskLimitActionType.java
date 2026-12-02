package omi.flyweights.eurex.t7.eti.fbe.v14_0.enums;

/**
 * Defines the MmRiskLimitActionType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmRiskLimitActionType {

    /**
     * Quote inactivate
     */
    QUOTE_INACTIVATE((short) 1),

    /**
     * Quote inactivate and delete
     */
    QUOTE_INACTIVATE_AND_DELETE((short) 2),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final MmRiskLimitActionType[] BY_WIRE = new MmRiskLimitActionType[256];

    static {
        for (MmRiskLimitActionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmRiskLimitActionType(short wire) {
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
    public static MmRiskLimitActionType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
