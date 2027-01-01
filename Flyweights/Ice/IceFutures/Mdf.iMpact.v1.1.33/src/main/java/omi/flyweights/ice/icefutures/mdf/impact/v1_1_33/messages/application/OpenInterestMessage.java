package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Message;

/**
 * Represents the OpenInterestMessage message from the Mdf protocol.
 *
 * <p>
 * Open Interest Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpenInterestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Open Interest Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 4;

    /**
     * Where {@link #openInterestChange()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_CHANGE_OFFSET = 8;

    /**
     * Where {@link #messageDateTime()} starts, from the message's start.
     */
    public static final int MESSAGE_DATE_TIME_OFFSET = 12;

    /**
     * Where {@link #openInterestDate()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_DATE_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpenInterestMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Open Interest
     *
     * @return the value
     */
    public int openInterest() {
        return Codec.getIntBE(buffer, offset + OPEN_INTEREST_OFFSET);
    }

    /**
     * Open Interest Change
     *
     * @return the value
     */
    public int openInterestChange() {
        return Codec.getIntBE(buffer, offset + OPEN_INTEREST_CHANGE_OFFSET);
    }

    /**
     * Date time the trade was investigated
     *
     * @return the value
     */
    public long messageDateTime() {
        return Codec.getLongBE(buffer, offset + MESSAGE_DATE_TIME_OFFSET);
    }

    /**
     * The date Open Interest is effective for
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long openInterestDate() {
        return Codec.getClock(buffer, offset + OPEN_INTEREST_DATE_OFFSET, 10, "yyyy-oo-dd");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", openInterest=").append(openInterest());
        builder.append(", openInterestChange=").append(openInterestChange());
        builder.append(", messageDateTime=").append(messageDateTime());
        builder.append(", openInterestDate=");
        Codec.appendText(builder, buffer, offset + OPEN_INTEREST_DATE_OFFSET, 10);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
