package omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.enums.BuySell;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.level3retransmission.lmesource.v4_18.types.TextView;

/**
 * Represents the OrderAddMessage message from the Level3Retransmission protocol.
 *
 * <p>
 * Generated when an order is placed in the order book. An incoming, aggressing order that matches against one or more resting orders is not published as an Order Add unless it has residual volume after matching. For orders submitted during Pre-Open and reloaded GTC and GTD orders the TimeOfEvent reflects the uncrossing event time at market open.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAddMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Add Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 68;

    /**
     * Where {@link #tradingVenue()} starts, from the message's start.
     */
    public static final int TRADING_VENUE_OFFSET = 0;

    /**
     * Where {@link #timeOfEvent()} starts, from the message's start.
     */
    public static final int TIME_OF_EVENT_OFFSET = 2;

    /**
     * Where {@link #t1()} starts, from the message's start.
     */
    public static final int T1_OFFSET = 10;

    /**
     * Where {@link #t2()} starts, from the message's start.
     */
    public static final int T2_OFFSET = 18;

    /**
     * Where {@link #t3()} starts, from the message's start.
     */
    public static final int T3_OFFSET = 26;

    /**
     * Where {@link #tradableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADABLE_INSTRUMENT_ID_OFFSET = 34;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 42;

    /**
     * Where {@link #buySell()} starts, from the message's start.
     */
    public static final int BUY_SELL_OFFSET = 50;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 51;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 55;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #orderBookPosition()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_POSITION_OFFSET = 63;

    /**
     * Where {@link #fillerString()} starts, from the message's start.
     */
    public static final int FILLER_STRING_OFFSET = 67;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAddMessage() {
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
     * The time of the order request from the LMEselect gateway. Null for reloaded GTC and GTD, stop loss and speedbump orders.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long t1() {
        return Codec.getLongLE(buffer, offset + T1_OFFSET);
    }

    /**
     * The time when LMEselect captured the order request. Null for reloaded GTC and GTD, stop loss and speedbump orders.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long t2() {
        return Codec.getLongLE(buffer, offset + T2_OFFSET);
    }

    /**
     * The time when LMEselect published this order request to LMEsource. Null for reloaded GTC and GTD, stop loss and speedbump orders. The specification types this field Unit64, a typo for Uint64; the stated length of eight bytes agrees.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long t3() {
        return Codec.getLongLE(buffer, offset + T3_OFFSET);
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
     * Order ID assigned by LMEselect.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Side of order. Null for a two sided quote.
     *
     * @return the value, or null when the protocol declares none for {@link #buySellRaw()}
     */
    public BuySell buySell() {
        return BuySell.get(buySellRaw());
    }

    /**
     * Side of order. Null for a two sided quote.
     *
     * @return the value as it was sent
     */
    public char buySellRaw() {
        return (char) (buffer.getByte(offset + BUY_SELL_OFFSET) & 0xFF);
    }

    /**
     * Amended delta quantity.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of order, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Relative order position within this side of the order book based upon price and time priority.
     *
     * @return the value
     */
    public long orderBookPosition() {
        return Codec.getIntLE(buffer, offset + ORDER_BOOK_POSITION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Filler.
     *
     * @return the character
     */
    public char fillerString() {
        return (char) (buffer.getByte(offset + FILLER_STRING_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingVenue=").append(tradingVenue());
        builder.append(", timeOfEvent=").append(timeOfEvent());
        builder.append(", t1=").append(t1());
        builder.append(", t2=").append(t2());
        builder.append(", t3=").append(t3());
        builder.append(", tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        BuySell buySell = buySell();
        if (buySell == null) {
            builder.append(", buySell=").append(buySellRaw());
        }
        else {
            builder.append(", buySell=").append(buySell.name());
        }
        builder.append(", volume=").append(volume());
        builder.append(", price=").append(price());
        builder.append(", orderBookPosition=").append(orderBookPosition());
        builder.append(", fillerString=").append(fillerString());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
