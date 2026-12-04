package omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums;

/**
 * Trade report business sub type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TrdSubType {

    /**
     * Unrestricted Share Transfer Or Not Applicable
     */
    UNRESTRICTED_SHARE_TRANSFER_OR_NOT_APPLICABLE(0),

    /**
     * Restricted Share Transfer
     */
    RESTRICTED_SHARE_TRANSFER(1),

    /**
     * Rollover Keeping Counterparty
     */
    ROLLOVER_KEEPING_COUNTERPARTY(10),

    /**
     * Rollover Changing Counterparty
     */
    ROLLOVER_CHANGING_COUNTERPARTY(11);

    private static final TrdSubType[] VALUES = values();

    private final int wire;

    TrdSubType(int wire) {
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
    public static TrdSubType get(int wire) {
        for (TrdSubType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
