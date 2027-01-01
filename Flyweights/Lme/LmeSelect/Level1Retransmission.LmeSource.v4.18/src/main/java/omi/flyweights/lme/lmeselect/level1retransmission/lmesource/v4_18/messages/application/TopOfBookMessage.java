package omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.TextView;

/**
 * Represents the TopOfBookMessage message from the Level1Retransmission protocol.
 *
 * <p>
 * Generated when the top price level has been modified. There are no New, Change or Delete actions for Top Of Book: whenever the price, quantity or number of orders at the top of book changes a new message is sent. When an order book is emptied as a result of market activity, a Top Of Book message is sent with the price fields null and the aggregate quantity and number of orders zero. The TimeOfEvent is the latest incoming event timestamp regardless of the event that caused the update; for orders submitted during Pre-Open and reloaded GTC and GTD orders it reflects the uncrossing event time at market open.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopOfBookMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Top Of Book Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 98;

    /**
     * Where {@link #tradingVenue()} starts, from the message's start.
     */
    public static final int TRADING_VENUE_OFFSET = 0;

    /**
     * Where {@link #timeOfEvent()} starts, from the message's start.
     */
    public static final int TIME_OF_EVENT_OFFSET = 2;

    /**
     * Where {@link #tradableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADABLE_INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #aggregateBidVolume()} starts, from the message's start.
     */
    public static final int AGGREGATE_BID_VOLUME_OFFSET = 18;

    /**
     * Where {@link #aggregateAskVolume()} starts, from the message's start.
     */
    public static final int AGGREGATE_ASK_VOLUME_OFFSET = 26;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 42;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 6;

    /**
     * Where {@link #numberBidExplicitOrders()} starts, from the message's start.
     */
    public static final int NUMBER_BID_EXPLICIT_ORDERS_OFFSET = 50;

    /**
     * Where {@link #bidQtyExplicitOrders()} starts, from the message's start.
     */
    public static final int BID_QTY_EXPLICIT_ORDERS_OFFSET = 54;

    /**
     * Where {@link #numberAskExplicitOrders()} starts, from the message's start.
     */
    public static final int NUMBER_ASK_EXPLICIT_ORDERS_OFFSET = 62;

    /**
     * Where {@link #askQtyExplicitOrders()} starts, from the message's start.
     */
    public static final int ASK_QTY_EXPLICIT_ORDERS_OFFSET = 66;

    /**
     * Where {@link #numberBidImpliedOrders()} starts, from the message's start.
     */
    public static final int NUMBER_BID_IMPLIED_ORDERS_OFFSET = 74;

    /**
     * Where {@link #bidQtyImpliedOrders()} starts, from the message's start.
     */
    public static final int BID_QTY_IMPLIED_ORDERS_OFFSET = 78;

    /**
     * Where {@link #numberAskImpliedOrders()} starts, from the message's start.
     */
    public static final int NUMBER_ASK_IMPLIED_ORDERS_OFFSET = 86;

    /**
     * Where {@link #askQtyImpliedOrders()} starts, from the message's start.
     */
    public static final int ASK_QTY_IMPLIED_ORDERS_OFFSET = 90;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopOfBookMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Trading venue.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingVenue() {
        return tradingVenueView.wrap(buffer, offset + TRADING_VENUE_OFFSET);
    }

    /**
     * Trading venue.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingVenueRaw() {
        return (Codec.getShortBE(buffer, offset + TRADING_VENUE_OFFSET) & 0xFFFFL);
    }

    /**
     * Time of event.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timeOfEvent() {
        return Codec.getLongLE(buffer, offset + TIME_OF_EVENT_OFFSET);
    }

    /**
     * Tradable Instrument ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Aggregated quantity available on the bid side.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long aggregateBidVolume() {
        return Codec.getLongLE(buffer, offset + AGGREGATE_BID_VOLUME_OFFSET);
    }

    /**
     * Aggregated quantity available on the ask side.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long aggregateAskVolume() {
        return Codec.getLongLE(buffer, offset + AGGREGATE_ASK_VOLUME_OFFSET);
    }

    /**
     * The bid price, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * The ask price, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public long askPrice() {
        return Codec.getLongLE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * The total number of bid orders in the best price level for explicit orders.
     *
     * @return the value
     */
    public long numberBidExplicitOrders() {
        return Codec.getIntLE(buffer, offset + NUMBER_BID_EXPLICIT_ORDERS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total quantity of bid orders in the best price level for explicit orders.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidQtyExplicitOrders() {
        return Codec.getLongLE(buffer, offset + BID_QTY_EXPLICIT_ORDERS_OFFSET);
    }

    /**
     * The total number of ask orders in the best price level for explicit orders.
     *
     * @return the value
     */
    public long numberAskExplicitOrders() {
        return Codec.getIntLE(buffer, offset + NUMBER_ASK_EXPLICIT_ORDERS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total quantity of ask orders in the best price level for explicit orders.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long askQtyExplicitOrders() {
        return Codec.getLongLE(buffer, offset + ASK_QTY_EXPLICIT_ORDERS_OFFSET);
    }

    /**
     * The total number of bid orders in the best price level for implied orders.
     *
     * @return the value
     */
    public long numberBidImpliedOrders() {
        return Codec.getIntLE(buffer, offset + NUMBER_BID_IMPLIED_ORDERS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total quantity of bid orders in the best price level for implied orders.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidQtyImpliedOrders() {
        return Codec.getLongLE(buffer, offset + BID_QTY_IMPLIED_ORDERS_OFFSET);
    }

    /**
     * The total number of ask orders in the best price level for implied orders.
     *
     * @return the value
     */
    public long numberAskImpliedOrders() {
        return Codec.getIntLE(buffer, offset + NUMBER_ASK_IMPLIED_ORDERS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total quantity of ask orders in the best price level for implied orders.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long askQtyImpliedOrders() {
        return Codec.getLongLE(buffer, offset + ASK_QTY_IMPLIED_ORDERS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingVenue=").append(tradingVenue());
        builder.append(", timeOfEvent=").append(timeOfEvent());
        builder.append(", tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        builder.append(", aggregateBidVolume=").append(Long.toUnsignedString(aggregateBidVolume()));
        builder.append(", aggregateAskVolume=").append(Long.toUnsignedString(aggregateAskVolume()));
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", numberBidExplicitOrders=").append(numberBidExplicitOrders());
        builder.append(", bidQtyExplicitOrders=").append(Long.toUnsignedString(bidQtyExplicitOrders()));
        builder.append(", numberAskExplicitOrders=").append(numberAskExplicitOrders());
        builder.append(", askQtyExplicitOrders=").append(Long.toUnsignedString(askQtyExplicitOrders()));
        builder.append(", numberBidImpliedOrders=").append(numberBidImpliedOrders());
        builder.append(", bidQtyImpliedOrders=").append(Long.toUnsignedString(bidQtyImpliedOrders()));
        builder.append(", numberAskImpliedOrders=").append(numberAskImpliedOrders());
        builder.append(", askQtyImpliedOrders=").append(Long.toUnsignedString(askQtyImpliedOrders()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
