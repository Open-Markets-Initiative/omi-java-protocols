package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_49.messages.application;

import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_49.enums.Session;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_49.types.Codec;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_49.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_49.types.Message;

/**
 * Represents the TradeStatisticsMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * Trade information for completed deals
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeStatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 4;

    /**
     * Where {@link #dealSource()} starts, from the message's start.
     */
    public static final int DEAL_SOURCE_OFFSET = 8;

    /**
     * Where {@link #session()} starts, from the message's start.
     */
    public static final int SESSION_OFFSET = 9;

    /**
     * Where {@link #statisticsAggregateQuantity()} starts, from the message's start.
     */
    public static final int STATISTICS_AGGREGATE_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #open()} starts, from the message's start.
     */
    public static final int OPEN_OFFSET = 20;

    /**
     * Where {@link #high()} starts, from the message's start.
     */
    public static final int HIGH_OFFSET = 24;

    /**
     * Where {@link #low()} starts, from the message's start.
     */
    public static final int LOW_OFFSET = 28;

    /**
     * Where {@link #tradeReportVolume()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_VOLUME_OFFSET = 36;

    /**
     * Where {@link #dealCount()} starts, from the message's start.
     */
    public static final int DEAL_COUNT_OFFSET = 44;

    /**
     * Where {@link #turnover()} starts, from the message's start.
     */
    public static final int TURNOVER_OFFSET = 48;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeStatisticsMessage() {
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
     * Uniquely identifies a series
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Deal Source of the last trade
     *
     * @return the value
     */
    public short dealSource() {
        return (short) (buffer.getByte(offset + DEAL_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * Session
     *
     * @return the value, or null when the protocol declares none for {@link #sessionRaw()}
     */
    public Session session() {
        return Session.get(sessionRaw());
    }

    /**
     * Session
     *
     * @return the value as it was sent
     */
    public short sessionRaw() {
        return (short) (buffer.getByte(offset + SESSION_OFFSET) & 0xFF);
    }

    /**
     * Volume – total within the latest
     *
     * @return the value
     */
    public long statisticsAggregateQuantity() {
        return Codec.getLongLE(buffer, offset + STATISTICS_AGGREGATE_QUANTITY_OFFSET);
    }

    /**
     * Price of the first committed
     *
     * @return the value
     */
    public int open() {
        return Codec.getIntLE(buffer, offset + OPEN_OFFSET);
    }

    /**
     * Highest price paid for the series calculated after all trades
     *
     * @return the value
     */
    public int high() {
        return Codec.getIntLE(buffer, offset + HIGH_OFFSET);
    }

    /**
     * Lowest price paid for the series trades, trades cancellations
     *
     * @return the value
     */
    public int low() {
        return Codec.getIntLE(buffer, offset + LOW_OFFSET);
    }

    /**
     * Total volume of reported trades
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeReportVolume() {
        return Codec.getLongLE(buffer, offset + TRADE_REPORT_VOLUME_OFFSET);
    }

    /**
     * Deal Count of the current business
     *
     * @return the value
     */
    public long dealCount() {
        return Codec.getIntLE(buffer, offset + DEAL_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Turnover of the current business day up to the close of the session
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long turnover() {
        return Codec.getLongLE(buffer, offset + TURNOVER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", price=").append(price());
        builder.append(", dealSource=").append(dealSource());
        Session session = session();
        if (session == null) {
            builder.append(", session=").append(sessionRaw());
        }
        else {
            builder.append(", session=").append(session.name());
        }
        builder.append(", statisticsAggregateQuantity=").append(statisticsAggregateQuantity());
        builder.append(", open=").append(open());
        builder.append(", high=").append(high());
        builder.append(", low=").append(low());
        builder.append(", tradeReportVolume=").append(Long.toUnsignedString(tradeReportVolume()));
        builder.append(", dealCount=").append(dealCount());
        builder.append(", turnover=").append(Long.toUnsignedString(turnover()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
