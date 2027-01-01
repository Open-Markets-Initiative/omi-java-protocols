package omi.flyweights.eurex.t7.xti.fbe.v14_1.enums;

/**
 * Defines the TransactionCostCode values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCostCode {

    /**
     * No additional cost
     */
    NO_ADDITIONAL_COST((short) 0),

    /**
     * FC (Franco Courtage)
     */
    FRANCO_COURTAGE((short) 1),

    /**
     * FR (Franco Rechnung)
     */
    FRANCO_RECHNUNG((short) 2),

    /**
     * AC (Abweichendes Courtage)
     */
    ABWEICHENDES_COURTAGE((short) 3),

    /**
     * SP (Spesen)
     */
    SPESEN((short) 4),

    /**
     * PR (Provision)
     */
    PROVISION((short) 5),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final TransactionCostCode[] BY_WIRE = new TransactionCostCode[256];

    static {
        for (TransactionCostCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TransactionCostCode(short wire) {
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
    public static TransactionCostCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
