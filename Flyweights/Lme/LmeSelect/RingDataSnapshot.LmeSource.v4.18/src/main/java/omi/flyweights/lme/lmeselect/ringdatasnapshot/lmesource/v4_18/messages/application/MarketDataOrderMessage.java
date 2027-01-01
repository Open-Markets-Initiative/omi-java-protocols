package omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.enums.BuySell;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.groups.OrderLegsEntry;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.groups.OrderLegsList;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.ringdatasnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the MarketDataOrderMessage message from the RingDataSnapshot protocol.
 *
 * <p>
 * Generated each time there is a new order price and when Ring prices are withdrawn or deleted. Prices can be withdrawn if they are no longer being quoted by traders in the Ring, and deleted if incorrectly entered.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDataOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Data Order Message";

    /**
     * The least length of the message in bytes, with no Order Legs entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 45;

    /**
     * Where {@link #timeofEvent()} starts, from the message's start.
     */
    public static final int TIMEOF_EVENT_OFFSET = 0;

    /**
     * Where {@link #tradableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADABLE_INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #tradingVenue()} starts, from the message's start.
     */
    public static final int TRADING_VENUE_OFFSET = 16;

    /**
     * Where {@link #ringSession()} starts, from the message's start.
     */
    public static final int RING_SESSION_OFFSET = 18;

    /**
     * Where {@link #cancellationReason()} starts, from the message's start.
     */
    public static final int CANCELLATION_REASON_OFFSET = 20;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 22;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 24;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 33;

    /**
     * Where {@link #remainingRecords()} starts, from the message's start.
     */
    public static final int REMAINING_RECORDS_OFFSET = 37;

    /**
     * Where {@link #recordCount()} starts, from the message's start.
     */
    public static final int RECORD_COUNT_OFFSET = 39;

    /**
     * Where {@link #strategyLegCount()} starts, from the message's start.
     */
    public static final int STRATEGY_LEG_COUNT_OFFSET = 41;

    /**
     * Where {@link #orderLegs()} starts, from the message's start.
     */
    public static final int ORDER_LEGS_OFFSET = 45;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    private final TextView ringSessionView = new TextView(2, (byte) ' ', false, true);

    private final TextView cancellationReasonView = new TextView(2, (byte) ' ', false, true);

    private final TextView productCodeView = new TextView(2, (byte) ' ', false, true);

    private final OrderLegsList orderLegsList = new OrderLegsList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDataOrderMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Order Legs entries as {@link #recordCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = ORDER_LEGS_OFFSET + (long) recordCount() * OrderLegsEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Time of event. The specification spells this field TimeofEvent, where every other message spells it TimeOfEvent; the name is carried as the specification gives it.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timeofEvent() {
        return Codec.getLongLE(buffer, offset + TIMEOF_EVENT_OFFSET);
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
     * This identifies the ring trading session.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ringSession() {
        return ringSessionView.wrap(buffer, offset + RING_SESSION_OFFSET);
    }

    /**
     * This identifies the ring trading session.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ringSessionRaw() {
        return (Codec.getShortBE(buffer, offset + RING_SESSION_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates that the event relates to an order cancellation. Space if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cancellationReason() {
        return cancellationReasonView.wrap(buffer, offset + CANCELLATION_REASON_OFFSET);
    }

    /**
     * Indicates that the event relates to an order cancellation. Space if not applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cancellationReasonRaw() {
        return (Codec.getShortBE(buffer, offset + CANCELLATION_REASON_OFFSET) & 0xFFFFL);
    }

    /**
     * Product code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * Product code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productCodeRaw() {
        return (Codec.getShortBE(buffer, offset + PRODUCT_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Buy or Sell.
     *
     * @return the value, or null when the protocol declares none for {@link #buySellRaw()}
     */
    public BuySell buySell() {
        return BuySell.get(buySellRaw());
    }

    /**
     * Buy or Sell.
     *
     * @return the value as it was sent
     */
    public char buySellRaw() {
        return (char) (buffer.getByte(offset + BUY_SELL_OFFSET) & 0xFF);
    }

    /**
     * Price of the order, in implicit six decimal place format. Can be null for a strategy market data order originating from LMEsmart.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Order quantity. Can be null for a strategy market data order originating from LMEsmart.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of remaining records to be published. When the value of RemainingRecords equals RecordCount this is the last message.
     *
     * @return the value
     */
    public int remainingRecords() {
        return Codec.getShortLE(buffer, offset + REMAINING_RECORDS_OFFSET) & 0xFFFF;
    }

    /**
     * The number of records in this message.
     *
     * @return the value
     */
    public int recordCount() {
        return Codec.getShortLE(buffer, offset + RECORD_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of legs present.
     *
     * @return the value
     */
    public long strategyLegCount() {
        return Codec.getIntLE(buffer, offset + STRATEGY_LEG_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * One strategy leg record of a market data order, counted by RecordCount rather than by StrategyLegCount: the specification's length formula gives the repeat as the value of RecordCount, StrategyLegCount being the number of legs present in the strategy
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #recordCount()} counts
     */
    public OrderLegsList orderLegs() {
        return orderLegsList.wrap(buffer, offset + ORDER_LEGS_OFFSET, recordCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeofEvent=").append(timeofEvent());
        builder.append(", tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        builder.append(", tradingVenue=").append(tradingVenue());
        builder.append(", ringSession=").append(ringSession());
        builder.append(", cancellationReason=").append(cancellationReason());
        builder.append(", productCode=").append(productCode());
        BuySell buySell = buySell();
        if (buySell == null) {
            builder.append(", buySell=").append(buySellRaw());
        }
        else {
            builder.append(", buySell=").append(buySell.name());
        }
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        builder.append(", remainingRecords=").append(remainingRecords());
        builder.append(", recordCount=").append(recordCount());
        builder.append(", strategyLegCount=").append(strategyLegCount());
        builder.append(", orderLegs=[");
        OrderLegsList entries = orderLegs();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
