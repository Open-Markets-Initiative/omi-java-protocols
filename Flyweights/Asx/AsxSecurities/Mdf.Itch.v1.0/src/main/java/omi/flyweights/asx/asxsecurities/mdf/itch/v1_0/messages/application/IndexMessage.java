package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums.TrendIndicator;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;

/**
 * Represents the IndexMessage message from the Mdf protocol.
 *
 * <p>
 * Used for sending index price information.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 4;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 16;

    /**
     * Where {@link #changePrevious()} starts, from the message's start.
     */
    public static final int CHANGE_PREVIOUS_OFFSET = 24;

    /**
     * Where {@link #changeYesterday()} starts, from the message's start.
     */
    public static final int CHANGE_YESTERDAY_OFFSET = 28;

    /**
     * Where {@link #trendIndicator()} starts, from the message's start.
     */
    public static final int TREND_INDICATOR_OFFSET = 32;

    /**
     * Where {@link #pointOfMovement()} starts, from the message's start.
     */
    public static final int POINT_OF_MOVEMENT_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Traded price
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * The time (in UTC) when the Price was updated (if available).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Change since previous
     *
     * @return the value
     */
    public long changePrevious() {
        return Codec.getIntBE(buffer, offset + CHANGE_PREVIOUS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Change since yesterday
     *
     * @return the value
     */
    public long changeYesterday() {
        return Codec.getIntBE(buffer, offset + CHANGE_YESTERDAY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trend indicator
     *
     * @return the value, or null when the protocol declares none for {@link #trendIndicatorRaw()}
     */
    public TrendIndicator trendIndicator() {
        return TrendIndicator.get(trendIndicatorRaw());
    }

    /**
     * Trend indicator
     *
     * @return the value as it was sent
     */
    public char trendIndicatorRaw() {
        return (char) (buffer.getByte(offset + TREND_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of points of movement.
     *
     * @return the value
     */
    public long pointOfMovement() {
        return Codec.getIntBE(buffer, offset + POINT_OF_MOVEMENT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", lastPrice=").append(lastPrice());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", changePrevious=").append(changePrevious());
        builder.append(", changeYesterday=").append(changeYesterday());
        TrendIndicator trendIndicator = trendIndicator();
        if (trendIndicator == null) {
            builder.append(", trendIndicator=").append(trendIndicatorRaw());
        }
        else {
            builder.append(", trendIndicator=").append(trendIndicator.name());
        }
        builder.append(", pointOfMovement=").append(pointOfMovement());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
