package omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Message;

/**
 * Represents the OpenInterestMesssage message from the MarketData protocol.
 *
 * <p>
 * o - Open Interest Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpenInterestMesssage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Open Interest Messsage";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 8;

    /**
     * Where {@link #previousTradingDate()} starts, from the message's start.
     */
    public static final int PREVIOUS_TRADING_DATE_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpenInterestMesssage() {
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
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Open interest.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long openInterest() {
        return Codec.getLongBE(buffer, offset + OPEN_INTEREST_OFFSET);
    }

    /**
     * Previous trading date (T-1).
     *
     * @return the value
     */
    public long previousTradingDate() {
        return Codec.getIntBE(buffer, offset + PREVIOUS_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", openInterest=").append(Long.toUnsignedString(openInterest()));
        builder.append(", previousTradingDate=").append(previousTradingDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
