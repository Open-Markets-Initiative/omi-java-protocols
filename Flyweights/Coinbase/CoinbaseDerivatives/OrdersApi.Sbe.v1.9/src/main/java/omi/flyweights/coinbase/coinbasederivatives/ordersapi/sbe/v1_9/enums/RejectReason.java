package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.enums;

/**
 * reason
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RejectReason {

    /**
     * INVALID_SCHEMA_ID
     */
    INVALID_SCHEMA_ID(1),

    /**
     * INVALID_TEMPLATE_ID
     */
    INVALID_TEMPLATE_ID(2),

    /**
     * INVALID_BLOCK_LENGTH
     */
    INVALID_BLOCK_LENGTH(3),

    /**
     * INVALID_FIELD_VALUE
     */
    INVALID_FIELD_VALUE(4);

    private static final RejectReason[] VALUES = values();

    private final int wire;

    RejectReason(int wire) {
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
    public static RejectReason get(int wire) {
        for (RejectReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
