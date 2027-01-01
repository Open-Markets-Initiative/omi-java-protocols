package omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.messages.application;

import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Codec;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.Message;
import omi.flyweights.nasdaq.nordicequities.orderentry.ouch.v5_02_11.types.TextView;

/**
 * Represents the ResponseToMmiNotificationMessage message from the OrderEntry protocol.
 *
 * <p>
 * Response to a market making instruction notification
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ResponseToMmiNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Response To Mmi Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 8;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 12;

    /**
     * Where {@link #instruction()} starts, from the message's start.
     */
    public static final int INSTRUCTION_OFFSET = 16;

    /**
     * Where {@link #addOrRemove()} starts, from the message's start.
     */
    public static final int ADD_OR_REMOVE_OFFSET = 17;

    /**
     * Where {@link #firmValue()} starts, from the message's start.
     */
    public static final int FIRM_VALUE_OFFSET = 18;

    /**
     * Where {@link #user()} starts, from the message's start.
     */
    public static final int USER_OFFSET = 22;

    /**
     * Where {@link #instructionStatus()} starts, from the message's start.
     */
    public static final int INSTRUCTION_STATUS_OFFSET = 28;

    private final TextView firmValueView = new TextView(4, (byte) ' ', false, true);

    private final TextView userView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ResponseToMmiNotificationMessage() {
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
     * Order book id
     *
     * @return the value
     */
    public long orderBook() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Notification reason
     *
     * @return the character
     */
    public char instruction() {
        return (char) (buffer.getByte(offset + INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Whether the instruction is added or removed
     *
     * @return the character
     */
    public char addOrRemove() {
        return (char) (buffer.getByte(offset + ADD_OR_REMOVE_OFFSET) & 0xFF);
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
     * Name of responsible trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView user() {
        return userView.wrap(buffer, offset + USER_OFFSET);
    }

    /**
     * Name of responsible trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long userRaw() {
        return Codec.getUnsigned6BE(buffer, offset + USER_OFFSET);
    }

    /**
     * Whether the instruction was accepted or rejected
     *
     * @return the character
     */
    public char instructionStatus() {
        return (char) (buffer.getByte(offset + INSTRUCTION_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", userRefNum=").append(userRefNum());
        builder.append(", orderBook=").append(orderBook());
        builder.append(", instruction=").append(instruction());
        builder.append(", addOrRemove=").append(addOrRemove());
        builder.append(", firmValue=").append(firmValue());
        builder.append(", user=").append(user());
        builder.append(", instructionStatus=").append(instructionStatus());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
