package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

/**
 * Type of the trading member
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MemberType {

    /**
     * Trading Member Only
     */
    TRADING_MEMBER_ONLY((short) 1),

    /**
     * Trading And Clearing Member
     */
    TRADING_AND_CLEARING_MEMBER((short) 2),

    /**
     * Clearing Member Only
     */
    CLEARING_MEMBER_ONLY((short) 3),

    /**
     * Professional Clearing Member And Trading Member
     */
    PROFESSIONAL_CLEARING_MEMBER_AND_TRADING_MEMBER((short) 4);

    private static final MemberType[] VALUES = values();

    private final short wire;

    MemberType(short wire) {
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
    public static MemberType get(short wire) {
        for (MemberType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
