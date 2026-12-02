package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * riskControl
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RiskControl {

    /**
     * TransactionBased
     */
    TRANSACTION_BASED((byte) 1),

    /**
     * VolumeBased
     */
    VOLUME_BASED((byte) 2),

    /**
     * PercentageBased
     */
    PERCENTAGE_BASED((byte) 3),

    /**
     * GRMP
     */
    GRMP((byte) 4),

    /**
     * PurgeLockoutReset
     */
    PURGE_LOCKOUT_RESET((byte) 5),

    /**
     * IntrinsicValueAndArbitrage
     */
    INTRINSIC_VALUE_AND_ARBITRAGE((byte) 6),

    /**
     * AllBlocksForUnderlying
     */
    ALL_BLOCKS_FOR_UNDERLYING((byte) 7);

    private static final RiskControl[] BY_WIRE = new RiskControl[256];

    static {
        for (RiskControl value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RiskControl(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RiskControl get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
