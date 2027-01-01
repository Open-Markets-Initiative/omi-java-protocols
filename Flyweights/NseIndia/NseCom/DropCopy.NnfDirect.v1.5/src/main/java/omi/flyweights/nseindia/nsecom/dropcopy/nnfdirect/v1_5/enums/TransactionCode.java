package omi.flyweights.nseindia.nsecom.dropcopy.nnfdirect.v1_5.enums;

/**
 * Type of message sent or received
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TransactionCode {

    /**
     * Logs the user on to the drop copy feed
     */
    SIGNON_IN_MESSAGE((short) 2300),

    /**
     * Confirms the logon. Alpha Char carries the number of streams the drop copy feed is sent from, one download request being needed per stream. On an error the same transaction code carries the Error Response layout instead, distinguished only by a non zero Error Code
     */
    SIGN_ON_OUT_MESSAGE((short) 2301),

    /**
     * Keeps the connection alive during periods of inactivity. Carries the Message Header alone
     */
    HEARTBEAT_MESSAGE((short) 23506),

    /**
     * Requests the trade download for one stream, named in the first byte of Alpha Char, from the time given in Sequence Number
     */
    DC_DOWNLOAD_REQUEST_MESSAGE((short) 8000),

    /**
     * Confirms a trade
     */
    TRADE_CONFIRMATION_MESSAGE((short) 2222),

    /**
     * Confirms the cancellation of a trade
     */
    TRADE_CANCEL_CONFIRM_MESSAGE((short) 2282),

    /**
     * Rejects a trade cancellation
     */
    TRADE_CANCEL_REJECT_MESSAGE((short) 2286),

    /**
     * Confirms the modification of a trade
     */
    TRADE_MODIFY_CONFIRM_MESSAGE((short) 2287),

    /**
     * Rejects a trade modification
     */
    TRADE_MODIFY_REJECT_MESSAGE((short) 2288),

    /**
     * Approves a give up
     */
    GIVEUP_APP_CONFIRM_TM_MESSAGE((short) 4506),

    /**
     * Rejects a give up
     */
    GIVEUP_REJ_CONFIRM_TM_MESSAGE((short) 4507);

    private static final TransactionCode[] VALUES = values();

    private final short wire;

    TransactionCode(short wire) {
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
    public static TransactionCode get(short wire) {
        for (TransactionCode value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
