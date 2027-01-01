package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums;

/**
 * logOutReasonCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LogOutReasonCode {

    /**
     * Regular_Logout
     */
    REGULAR_LOGOUT((short) 0),

    /**
     * End_Of_Day
     */
    END_OF_DAY((short) 1),

    /**
     * Too_many_unknown_messages
     */
    TOO_MANY_UNKNOWN_MESSAGES((short) 2),

    /**
     * Excessive_Number_of_Messages
     */
    EXCESSIVE_NUMBER_OF_MESSAGES((short) 3),

    /**
     * Excessive_Amount_of_Data_in_Bytes
     */
    EXCESSIVE_AMOUNT_OF_DATA_IN_BYTES((short) 4),

    /**
     * Excessive_Number_of_Messages_Amount_of_Data_in_Bytes
     */
    EXCESSIVE_NUMBER_OF_MESSAGES_AMOUNT_OF_DATA_IN_BYTES((short) 5),

    /**
     * Logout_By_Market_Operations
     */
    LOGOUT_BY_MARKET_OPERATIONS((short) 6);

    private static final LogOutReasonCode[] BY_WIRE = new LogOutReasonCode[256];

    static {
        for (LogOutReasonCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    LogOutReasonCode(short wire) {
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
    public static LogOutReasonCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
