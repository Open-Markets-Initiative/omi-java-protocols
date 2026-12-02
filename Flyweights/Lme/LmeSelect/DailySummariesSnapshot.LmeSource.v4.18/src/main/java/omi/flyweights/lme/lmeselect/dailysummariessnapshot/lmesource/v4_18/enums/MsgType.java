package omi.flyweights.lme.lmeselect.dailysummariessnapshot.lmesource.v4_18.enums;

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
     * Reports Exchange and Market Open Interest for open positions in futures and options contracts. Exchange open interest volumes are provided per currency, by contract code, and not aggregated across currencies, whereas market open interest volumes are aggregated across currencies and reported against USD denominated instruments.
     */
    OPEN_INTEREST_MESSAGE(420),

    /**
     * Reports open interest for all futures trades by product between given dates. Open interest volumes are provided per currency, by contract code, and not aggregated across currencies.
     */
    OPEN_INTEREST_BAND_MESSAGE(421),

    /**
     * Reports the number of market participants holding futures positions as a percentage of Market Open Interest.
     */
    POSITION_BAND_MESSAGE(422),

    /**
     * Reports the number of market participants holding a significant percentage of warrants and positions along the front of the curve, being Tom, Cash and Cash plus one day.
     */
    WARRANT_BAND_MESSAGE(423),

    /**
     * Provides the traded volume in lots for matched trades in futures and options instruments. All trades resulting from Cross Order execution, whether off-book or not, are included in the trading volume calculation.
     */
    TRADING_VOLUME_MESSAGE(424),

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
