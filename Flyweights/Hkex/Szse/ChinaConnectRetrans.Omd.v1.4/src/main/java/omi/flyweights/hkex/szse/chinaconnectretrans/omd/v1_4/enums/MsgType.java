package omi.flyweights.hkex.szse.chinaconnectretrans.omd.v1_4.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * The Sequence Reset message is sent on each multicast channel at start of day. The client must ignore the sequence number of the Sequence Reset message itself, and set the next expected sequence number to NewSeqNo. On receipt clients must clear all cached data for all eligible instruments traded in SSE and SZSE and then subscribe to the refresh channels.
     */
    SEQUENCE_RESET_MESSAGE(100),

    /**
     * The Disaster Recovery (DR) Signal message is sent on a dedicated multicast channel whenever site failover is triggered.
     */
    DISASTER_RECOVERY_SIGNAL_MESSAGE(105),

    /**
     * The Market Definition message is generated at the start of the business day for each market (SSE or SZSE). Market Definition messages for different markets are sent via different channels.
     */
    MARKET_DEFINITION_MESSAGE(610),

    /**
     * The Logon message enables client authentication. Not required for multicast channels; only used for retransmission requests. Client sends Logon containing username to OMD-CC which responds with Logon Response.
     */
    LOGON_MESSAGE(101),

    /**
     * Response to a Logon request indicating session status.
     */
    LOGON_RESPONSE_MESSAGE(102),

    /**
     * Client-initiated request to retransmit a range of messages from a specific multicast channel.
     */
    RETRANSMISSION_REQUEST_MESSAGE(201),

    /**
     * Server response to a Retransmission Request indicating whether the range can be resent.
     */
    RETRANSMISSION_RESPONSE_MESSAGE(202),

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
