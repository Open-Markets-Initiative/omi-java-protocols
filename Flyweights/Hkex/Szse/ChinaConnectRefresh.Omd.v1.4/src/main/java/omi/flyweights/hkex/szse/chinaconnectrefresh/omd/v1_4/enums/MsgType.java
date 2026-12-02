package omi.flyweights.hkex.szse.chinaconnectrefresh.omd.v1_4.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * The Market Definition message is generated at the start of the business day for each market (SSE or SZSE). Market Definition messages for different markets are sent via different channels.
     */
    MARKET_DEFINITION_MESSAGE(610),

    /**
     * This message is published to mark the end of a refresh.
     */
    REFRESH_COMPLETE_MESSAGE(203),

    /**
     * The Security Definition message contains all the reference data for a security. Security Definition messages for different markets (SSE and SZSE) are sent via different channels.
     */
    SECURITY_DEFINITION_MESSAGE(611),

    /**
     * The Security Status message is generated at the start of the business day if the security is halted, and whenever a security state or trading phase changes. Security Status messages for different markets (SSE and SZSE) are sent via different channels.
     */
    SECURITY_STATUS_MESSAGE(621),

    /**
     * The Statistics message provides statistics including turnover. Statistics messages for different markets (SSE and SZSE) are sent via different channels.
     */
    STATISTICS_MESSAGE(660),

    /**
     * The Top Of Book (TOB) message is generated when the top price level has been modified. TOB messages for different markets (SSE and SZSE) are sent via different channels.
     */
    TOP_OF_BOOK_MESSAGE(655);

    private static final MsgType[] VALUES = values();

    private final int wire;

    MsgType(int wire) {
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
    public static MsgType get(int wire) {
        for (MsgType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
