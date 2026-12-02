package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.OpenCloseIndicator;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.StatisticType;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.SubBook;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.TextView;

/**
 * Represents the StatisticsMessage message from the RealTime protocol.
 *
 * <p>
 * Sent to disseminate the opening, closing and previous closing prices of an instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #statisticType()} starts, from the message's start.
     */
    public static final int STATISTIC_TYPE_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #openCloseIndicator()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_INDICATOR_OFFSET = 21;

    /**
     * Where {@link #subBook()} starts, from the message's start.
     */
    public static final int SUB_BOOK_OFFSET = 22;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatisticsMessage() {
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
     * Nanoseconds offset from the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument's symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Type of statistic.
     *
     * @return the value, or null when the protocol declares none for {@link #statisticTypeRaw()}
     */
    public StatisticType statisticType() {
        return StatisticType.get(statisticTypeRaw());
    }

    /**
     * Type of statistic.
     *
     * @return the value as it was sent
     */
    public char statisticTypeRaw() {
        return (char) (buffer.getByte(offset + STATISTIC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * How the price was determined.
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseIndicatorRaw()}
     */
    public OpenCloseIndicator openCloseIndicator() {
        return OpenCloseIndicator.get(openCloseIndicatorRaw());
    }

    /**
     * How the price was determined.
     *
     * @return the value as it was sent
     */
    public char openCloseIndicatorRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Order book the status relates to.
     *
     * @return the value, or null when the protocol declares none for {@link #subBookRaw()}
     */
    public SubBook subBook() {
        return SubBook.get(subBookRaw());
    }

    /**
     * Order book the status relates to.
     *
     * @return the value as it was sent
     */
    public short subBookRaw() {
        return (short) (buffer.getByte(offset + SUB_BOOK_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", symbol=").append(symbol());
        StatisticType statisticType = statisticType();
        if (statisticType == null) {
            builder.append(", statisticType=").append(statisticTypeRaw());
        }
        else {
            builder.append(", statisticType=").append(statisticType.name());
        }
        builder.append(", price=").append(price());
        OpenCloseIndicator openCloseIndicator = openCloseIndicator();
        if (openCloseIndicator == null) {
            builder.append(", openCloseIndicator=").append(openCloseIndicatorRaw());
        }
        else {
            builder.append(", openCloseIndicator=").append(openCloseIndicator.name());
        }
        SubBook subBook = subBook();
        if (subBook == null) {
            builder.append(", subBook=").append(subBookRaw());
        }
        else {
            builder.append(", subBook=").append(subBook.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
