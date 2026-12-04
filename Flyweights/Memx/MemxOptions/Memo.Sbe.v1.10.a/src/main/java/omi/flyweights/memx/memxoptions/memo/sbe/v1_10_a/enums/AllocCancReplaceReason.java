package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums;

/**
 * AllocCancReplaceReason
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum AllocCancReplaceReason {

    /**
     * ChangeInUnderlyingOrderDetails
     */
    CHANGE_IN_UNDERLYING_ORDER_DETAILS(2),

    /**
     * NullValue
     */
    NULL_VALUE(65535),

    /**
     * AllocCancReplaceReason
     */
    NO_VALUE(65535);

    private static final AllocCancReplaceReason[] VALUES = values();

    private final int wire;

    AllocCancReplaceReason(int wire) {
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
    public static AllocCancReplaceReason get(int wire) {
        for (AllocCancReplaceReason value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
