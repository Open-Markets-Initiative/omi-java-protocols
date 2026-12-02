package omi.flyweights.hkex.hkexsecurities.fulltickretrans.omd.v1_44.enums;

/**
 * Code identifying this message type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * The Add Order message is generated when a new order is inserted into the order book. The OrderId is unique per security but will not increment consecutively. Note for Securities instruments the OrderBookPosition is always set to zero.
     */
    ADD_ORDER_MESSAGE(30),

    /**
     * The Sequence Reset message is sent on each multicast channel at start of day. It may also be sent when there is a need for the rectification of stock reference data before market open.
     */
    SEQUENCE_RESET_MESSAGE(100),

    /**
     * The Disaster Recovery (DR) Signal message is sent on a dedicated multicast channel whenever a site failover scenario is triggered.
     */
    DISASTER_RECOVERY_SIGNAL_MESSAGE(105),

    /**
     * The Delete Order message is generated when an existing order identified by the OrderId is deleted.
     */
    DELETE_ORDER_MESSAGE(32),

    /**
     * The Indicative Equilibrium Price (IEP) message is generated whenever there is change of the IEP or Indicative Equilibrium Volume (IEV) during Pre-Opening Session (POS) or Closing Auction Session (CAS). The IEP is 0 when IEP does not exist.
     */
    INDICATIVE_EQUILIBRIUM_PRICE_MESSAGE(41),

    /**
     * The Modify Order message is generated when an existing order identified by the OrderId is modified. The only attribute that can be modified is the quantity. Note for Securities instruments the OrderBookPosition is always set to zero.
     */
    MODIFY_ORDER_MESSAGE(31),

    /**
     * The Order Imbalance message provides order imbalance information at the Indicative Equilibrium Price (IEP) during the Pre-Opening Session (POS) and Closing Auction Session (CAS).
     */
    ORDER_IMBALANCE_MESSAGE(56),

    /**
     * The Market Definition message is generated at the start of the business day for each market segment.
     */
    MARKET_DEFINITION_MESSAGE(10),

    /**
     * The Security Definition message contains all the reference data for a security. Security Definition messages may be received intraday (for example the FreeText field may be updated during the day).
     */
    SECURITY_DEFINITION_MESSAGE(11),

    /**
     * The Liquidity Provider message is generated at the start of the business day for securities that have at least one liquidity provider.
     */
    LIQUIDITY_PROVIDER_MESSAGE(13),

    /**
     * The Currency Rate message provides the foreign exchange conversion rates between various foreign currencies and the Hong Kong dollar.
     */
    CURRENCY_RATE_MESSAGE(14),

    /**
     * Reference price, lower and upper price limits for order input during an applicable auction session (POS or CAS). Sent again when there is any change.
     */
    REFERENCE_PRICE_MESSAGE(43),

    /**
     * This message is published to mark the end of a refresh.
     */
    REFRESH_COMPLETE_MESSAGE(203),

    /**
     * The Logon message enables client authentication. Not required for multicast channels; only used for retransmission requests.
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
     * The Trading Session Status provides information on the status of a market segment. It is sent whenever there is change of trading session. This message may be sent on a separate multicast channel from order and trade data and therefore may not be synchronized.
     */
    TRADING_SESSION_STATUS_MESSAGE(20),

    /**
     * The Security Status message is generated at the start of the business day if the security is not available for trading, and whenever a security state changes.
     */
    SECURITY_STATUS_MESSAGE(21),

    /**
     * The Trade message is generated each time a trade has been performed.
     */
    TRADE_MESSAGE(50),

    /**
     * The Trade Cancel message is generated when a trade has been cancelled.
     */
    TRADE_CANCEL_MESSAGE(51),

    /**
     * The VCM Trigger message is generated whenever a cooling off period is triggered by Volatility Control Mechanism (VCM).
     */
    VCM_TRIGGER_MESSAGE(23);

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
