package omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.enums;

/**
 * Type of message, selecting the payload that follows the message header
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MsgType {

    /**
     * Sent on each multicast channel at start of day, and intraday in case of a disaster recovery. The client must ignore the sequence number of the Sequence Reset message itself and set the next expected sequence number to NewSeqNo, clear all cached data for all instruments and subscribe to the refresh channels to receive the current state of the market.
     */
    SEQUENCE_RESET_MESSAGE(100),

    /**
     * Published for a new contract prior to its first trading date, to enable participants to configure risk management parameters before the contract becomes tradable.
     */
    CONTRACT_DEFINITION_MESSAGE(300),

    /**
     * Describes individual outright tradable instruments available from LMEsource.
     */
    OUTRIGHT_DEFINITION_MESSAGE(301),

    /**
     * Describes individual strategy tradable instruments available from LMEsource.
     */
    STRATEGY_DEFINITION_MESSAGE(302),

    /**
     * Describes the upper and lower price limits for an outright tradable instrument. Where Daily Price Limits are enabled for a contract they are published for electronic tradable instruments, and the same limits also apply to non-electronic tradable instruments.
     */
    PRICE_LIMITS_MESSAGE(305),

    /**
     * Generated when the market moves to the Post-Trade session for instruments that have traded. LMEsource publishes the LMEselect Opening and Closing Prices, LMEselect Trading High and LMEselect Trading Low for all contracts that have traded during the day. Off book trades resulting from Cross Order execution are not used in the calculation.
     */
    TRADE_STATISTICS_END_OF_DAY_MESSAGE(351),

    /**
     * Published to mark the end of a refresh cycle.
     */
    REFRESH_COMPLETE_MESSAGE(203);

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
