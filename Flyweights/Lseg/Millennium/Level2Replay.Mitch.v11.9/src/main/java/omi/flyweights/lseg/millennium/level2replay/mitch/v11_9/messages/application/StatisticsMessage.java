package omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application;

import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.enums.OpenClosePriceIndicator;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.enums.StatisticType;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Codec;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Flyweight;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Message;

/**
 * Represents the StatisticsMessage message from the Level2Replay protocol.
 *
 * <p>
 * Used to disseminate official Opening and Closing prices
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
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #statisticType()} starts, from the message's start.
     */
    public static final int STATISTIC_TYPE_OFFSET = 10;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 11;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #openClosePriceIndicator()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_PRICE_INDICATOR_OFFSET = 19;

    /**
     * Where {@link #statisticsReserved()} starts, from the message's start.
     */
    public static final int STATISTICS_RESERVED_OFFSET = 20;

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
     * Nanoseconds since last message, accurate to the nearest microsecond.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument's symbol.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Statistic Type
     *
     * @return the value, or null when the protocol declares none for {@link #statisticTypeRaw()}
     */
    public StatisticType statisticType() {
        return StatisticType.get(statisticTypeRaw());
    }

    /**
     * Statistic Type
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
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Open Close Price Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #openClosePriceIndicatorRaw()}
     */
    public OpenClosePriceIndicator openClosePriceIndicator() {
        return OpenClosePriceIndicator.get(openClosePriceIndicatorRaw());
    }

    /**
     * Open Close Price Indicator
     *
     * @return the value as it was sent
     */
    public char openClosePriceIndicatorRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte statisticsReserved() {
        return buffer.getByte(offset + STATISTICS_RESERVED_OFFSET);
    }

    /**
     * Unused
     *
     * @return bits 0 through 7 of {@link #statisticsReserved()}
     */
    public int statisticsReservedUnused() {
        return (int) (statisticsReserved() & 0xFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", instrumentId=").append(instrumentId());
        StatisticType statisticType = statisticType();
        if (statisticType == null) {
            builder.append(", statisticType=").append(statisticTypeRaw());
        }
        else {
            builder.append(", statisticType=").append(statisticType.name());
        }
        builder.append(", price=").append(price());
        OpenClosePriceIndicator openClosePriceIndicator = openClosePriceIndicator();
        if (openClosePriceIndicator == null) {
            builder.append(", openClosePriceIndicator=").append(openClosePriceIndicatorRaw());
        }
        else {
            builder.append(", openClosePriceIndicator=").append(openClosePriceIndicator.name());
        }
        builder.append(", statisticsReserved=").append(statisticsReserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
