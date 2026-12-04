package omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v1_47.enums.Session;
import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.premiumretrans.omd.v1_47.types.Message;

/**
 * Represents the SeriesStatisticsMessage message from the PremiumRetrans protocol.
 *
 * <p>
 * Provides series information including high, low and open prices
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SeriesStatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Series Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #session()} starts, from the message's start.
     */
    public static final int SESSION_OFFSET = 4;

    /**
     * Where {@link #open()} starts, from the message's start.
     */
    public static final int OPEN_OFFSET = 8;

    /**
     * Where {@link #high()} starts, from the message's start.
     */
    public static final int HIGH_OFFSET = 12;

    /**
     * Where {@link #low()} starts, from the message's start.
     */
    public static final int LOW_OFFSET = 16;

    /**
     * Where {@link #tradeReportVolume()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_VOLUME_OFFSET = 20;

    /**
     * Where {@link #dealCount()} starts, from the message's start.
     */
    public static final int DEAL_COUNT_OFFSET = 28;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 32;

    /**
     * Where {@link #turnover()} starts, from the message's start.
     */
    public static final int TURNOVER_OFFSET = 36;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SeriesStatisticsMessage() {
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
     * Last Traded Price
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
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
        Session session = session();
        if (session == null) {
            builder.append(", session=").append(sessionRaw());
        }
        else {
            builder.append(", session=").append(session.name());
        }
        builder.append(", open=").append(open());
        builder.append(", high=").append(high());
        builder.append(", low=").append(low());
        builder.append(", tradeReportVolume=").append(Long.toUnsignedString(tradeReportVolume()));
        builder.append(", dealCount=").append(dealCount());
        builder.append(", price=").append(price());
        builder.append(", turnover=").append(Long.toUnsignedString(turnover()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
