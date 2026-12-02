package omi.flyweights.eurex.t7.eti.fbe.v14_0.enums;

/**
 * Defines the RiskLimitResult values.
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RiskLimitResult {

    /**
     * Margin Based Risk Limits not enabled for business unit
     */
    DISABLED_FOR_BU(10580),

    /**
     * Received Remaining Risk Allowance event ID is lower than lowest entry in Temporary Transaction List
     */
    LOW_RRA_EVENT_ID(10581),

    /**
     * Received Remaining Risk Allowance event ID exceeds last entry in Temporary Transaction List
     */
    HIGH_RRA_EVENT_ID(10582),

    /**
     * No Value
     */
    NO_VALUE(65535);

    private static final RiskLimitResult[] VALUES = values();

    private final int wire;

    RiskLimitResult(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static RiskLimitResult get(int wire) {
        for (RiskLimitResult value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
