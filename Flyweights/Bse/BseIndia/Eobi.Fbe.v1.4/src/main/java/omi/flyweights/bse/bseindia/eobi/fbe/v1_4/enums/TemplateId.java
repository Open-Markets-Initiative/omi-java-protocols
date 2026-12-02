package omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums;

/**
 * Unique identifier for a Bse Eobi message layout
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TemplateId {

    /**
     * Published regularly when there is no activity on the snapshot or the incremental channel.
     */
    HEARTBEAT_MESSAGE(13001),

    /**
     * Published once each snapshot cycle, carrying attributes that are equal for all instruments in the product.
     */
    PRODUCT_SUMMARY_MESSAGE(13600),

    /**
     * Represents each individual order or quote in a snapshot cycle on the snapshot channel.
     */
    SNAPSHOT_ORDER_MESSAGE(13602),

    /**
     * Published for each instrument in one snapshot cycle, carrying instrument state information and trade statistics.
     */
    INSTRUMENT_SUMMARY_MESSAGE(13601),

    /**
     * Carries the best bid and offer of a non crossed order book during an auction call phase.
     */
    AUCTION_BEST_BID_OFFER_MESSAGE(13500),

    /**
     * Published for a crossed order book in an auction, indicating the potential auction price.
     */
    AUCTION_CLEARING_PRICE_MESSAGE(13501),

    /**
     * Carries the best bid and offer of an order book outside continuous trading.
     */
    TOP_OF_BOOK_MESSAGE(13504),

    /**
     * Published for each new order that was entered in the order book.
     */
    ORDER_ADD_MESSAGE(13100),

    /**
     * Published if an existing order in the book is modified, whereby the new parameters might cause a change in time priority.
     */
    ORDER_MODIFY_MESSAGE(13101),

    /**
     * Published if the time priority of an existing order is not changed.
     */
    ORDER_MODIFY_SAME_PRIORITY_MESSAGE(13106),

    /**
     * Published whenever an existing order is deleted from the order book.
     */
    ORDER_DELETE_MESSAGE(13102),

    /**
     * Published when the order book is expected to be emptied.
     */
    ORDER_MASS_DELETE_MESSAGE(13103),

    /**
     * Published whenever a visible order is partially executed at its displayed price.
     */
    PARTIAL_ORDER_EXECUTION_MESSAGE(13105),

    /**
     * Published whenever a visible order is fully executed at its displayed price.
     */
    FULL_ORDER_EXECUTION_MESSAGE(13104),

    /**
     * Published when a trade is reversed.
     */
    TRADE_REVERSAL_MESSAGE(13200),

    /**
     * Published whenever an incoming order is executed, carrying information on the execution of that incoming order.
     */
    EXECUTION_SUMMARY_MESSAGE(13202),

    /**
     * Published whenever there is a change in the daily price range of the instrument.
     */
    INSTRUMENT_INFO_MESSAGE(13203),

    /**
     * Published whenever there is a change in the limit price protection range of the instrument.
     */
    LPP_RANGE_MESSAGE(13204),

    /**
     * Provides updates on the trading state for all instruments in a particular product.
     */
    PRODUCT_STATE_CHANGE_MESSAGE(13300),

    /**
     * Provides state information for a single instrument.
     */
    INSTRUMENT_STATE_CHANGE_MESSAGE(13301),

    /**
     * Published whenever a new complex instrument is created intraday or an existing complex instrument is modified.
     */
    ADD_COMPLEX_INSTRUMENT_MESSAGE(13400),

    /**
     * MarketDataReport, MsgType = U20
     */
    PACKET_HEADER(13002);

    private static final TemplateId[] VALUES = values();

    private final int wire;

    TemplateId(int wire) {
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
    public static TemplateId get(int wire) {
        for (TemplateId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
