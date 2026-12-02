package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums;

/**
 * riskControl
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum RiskControlOptional {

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
    ALL_BLOCKS_FOR_UNDERLYING((byte) 7),

    /**
     * riskControl
     */
    NO_VALUE((byte) -128);

    private static final RiskControlOptional[] BY_WIRE = new RiskControlOptional[256];

    static {
        for (RiskControlOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    RiskControlOptional(byte wire) {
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
    public static RiskControlOptional get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
