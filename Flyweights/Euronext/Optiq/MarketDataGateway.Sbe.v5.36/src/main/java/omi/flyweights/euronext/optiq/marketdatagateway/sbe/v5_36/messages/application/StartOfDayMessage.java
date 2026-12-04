package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_36.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_36.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_36.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_36.types.Message;

/**
 * Represents the StartOfDayMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * StartOfDayMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StartOfDayMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Start Of Day Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #mdSeqNum()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #sessionTradingDay()} starts, from the message's start.
     */
    public static final int SESSION_TRADING_DAY_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StartOfDayMessage() {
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
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNum() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OFFSET);
    }

    /**
     * sessionTradingDay
     *
     * @return the value
     */
    public int sessionTradingDay() {
        return Codec.getShortLE(buffer, offset + SESSION_TRADING_DAY_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNum=").append(Long.toUnsignedString(mdSeqNum()));
        builder.append(", sessionTradingDay=").append(sessionTradingDay());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
