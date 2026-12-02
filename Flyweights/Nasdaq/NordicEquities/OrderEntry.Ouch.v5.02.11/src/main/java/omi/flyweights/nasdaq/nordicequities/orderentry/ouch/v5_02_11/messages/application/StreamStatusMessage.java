package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.enums.Status;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Codec;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Message;

/**
 * Represents the StreamStatusMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent whenever an indication of interest changes its streaming
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StreamStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stream Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 8;

    /**
     * Where {@link #cumRate()} starts, from the message's start.
     */
    public static final int CUM_RATE_OFFSET = 12;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StreamStatusMessage() {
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
     * Nanoseconds past midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Sequence number, unique and strictly increasing for the day
     *
     * @return the value
     */
    public long userRefNum() {
        return Codec.getIntBE(buffer, offset + USER_REF_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current cumulative streaming Ltr the order is achieving
     *
     * @return the value
     */
    public int cumRate() {
        return Codec.getShortBE(buffer, offset + CUM_RATE_OFFSET) & 0xFFFF;
    }

    /**
     * Whether the stream is on or off
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Whether the stream is on or off
     *
     * @return the value as it was sent
     */
    public char statusRaw() {
        return (char) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", userRefNum=").append(userRefNum());
        builder.append(", cumRate=").append(cumRate());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
