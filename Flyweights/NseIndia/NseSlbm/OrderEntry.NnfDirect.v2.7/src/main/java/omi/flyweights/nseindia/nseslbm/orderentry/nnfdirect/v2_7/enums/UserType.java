package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

/**
 * Type of user; set to zero while sending to the host
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UserType {

    /**
     * Dealer
     */
    DEALER((short) 0),

    /**
     * Corporate manager
     */
    CORPORATE_MANAGER((short) 4),

    /**
     * Branch manager
     */
    BRANCH_MANAGER((short) 5);

    private static final UserType[] VALUES = values();

    private final short wire;

    UserType(short wire) {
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
    public static UserType get(short wire) {
        for (UserType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
