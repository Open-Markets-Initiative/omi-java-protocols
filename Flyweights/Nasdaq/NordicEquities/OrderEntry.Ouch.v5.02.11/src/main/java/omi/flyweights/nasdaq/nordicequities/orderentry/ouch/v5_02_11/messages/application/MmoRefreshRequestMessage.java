package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Codec;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Message;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.TextView;

/**
 * Represents the MmoRefreshRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * Requests a market maker order refresh
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MmoRefreshRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mmo Refresh Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #firmValue()} starts, from the message's start.
     */
    public static final int FIRM_VALUE_OFFSET = 8;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 12;

    /**
     * Where {@link #mmoRefreshReason()} starts, from the message's start.
     */
    public static final int MMO_REFRESH_REASON_OFFSET = 16;

    private final TextView firmValueView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MmoRefreshRequestMessage() {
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
     * The accepted firm for the order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmValue() {
        return firmValueView.wrap(buffer, offset + FIRM_VALUE_OFFSET);
    }

    /**
     * The accepted firm for the order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmValueRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_VALUE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Order book id
     *
     * @return the value
     */
    public long orderBook() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Protection that was triggered
     *
     * @return the character
     */
    public char mmoRefreshReason() {
        return (char) (buffer.getByte(offset + MMO_REFRESH_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", firmValue=").append(firmValue());
        builder.append(", orderBook=").append(orderBook());
        builder.append(", mmoRefreshReason=").append(mmoRefreshReason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
