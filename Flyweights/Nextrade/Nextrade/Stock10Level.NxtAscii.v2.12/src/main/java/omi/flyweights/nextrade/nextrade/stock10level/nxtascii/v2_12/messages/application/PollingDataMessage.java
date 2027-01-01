package omi.flyweights.nextrade.nextrade.stock10level.nxtascii.v2_12.messages.application;

import omi.flyweights.nextrade.nextrade.stock10level.nxtascii.v2_12.types.Codec;
import omi.flyweights.nextrade.nextrade.stock10level.nxtascii.v2_12.types.Flyweight;
import omi.flyweights.nextrade.nextrade.stock10level.nxtascii.v2_12.types.Message;
import omi.flyweights.nextrade.nextrade.stock10level.nxtascii.v2_12.types.TextView;

/**
 * Represents the PollingDataMessage message from the Stock10Level protocol.
 *
 * <p>
 * The data is provided periodically in order to check multicast group status.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PollingDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Polling Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #currentTime1MinuteInterval()} starts, from the message's start.
     */
    public static final int CURRENT_TIME_1_MINUTE_INTERVAL_OFFSET = 0;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 4;

    private final TextView currentTime1MinuteIntervalView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PollingDataMessage() {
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
     * Current Time (1-minute interval).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currentTime1MinuteInterval() {
        return currentTime1MinuteIntervalView.wrap(buffer, offset + CURRENT_TIME_1_MINUTE_INTERVAL_OFFSET);
    }

    /**
     * Current Time (1-minute interval).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currentTime1MinuteIntervalRaw() {
        return (Codec.getIntBE(buffer, offset + CURRENT_TIME_1_MINUTE_INTERVAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     *
     * @return the character
     */
    public char endKeyword() {
        return (char) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("currentTime1MinuteInterval=").append(currentTime1MinuteInterval());
        builder.append(", endKeyword=").append(endKeyword());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
