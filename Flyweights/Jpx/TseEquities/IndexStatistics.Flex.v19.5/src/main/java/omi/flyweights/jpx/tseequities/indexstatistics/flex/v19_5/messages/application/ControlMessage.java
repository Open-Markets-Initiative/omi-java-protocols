package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.StartendFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.TestModeFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.TextView;

/**
 * Represents the ControlMessage message from the IndexStatistics protocol.
 *
 * <p>
 * In this tag, the test mode flag and the start/end flag that are used in a control message will be set. This tag will be edited into a control message (communication control and health check control) for output.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ControlMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Control Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #testModeFlag()} starts, from the message's start.
     */
    public static final int TEST_MODE_FLAG_OFFSET = 2;

    /**
     * Where {@link #startendFlag()} starts, from the message's start.
     */
    public static final int STARTEND_FLAG_OFFSET = 3;

    /**
     * Where {@link #timeC6Hhmm()} starts, from the message's start.
     */
    public static final int TIME_C6_HHMM_OFFSET = 4;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ControlMessage() {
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
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the flag for identifying the distinction between real and test operation.
     *
     * @return the value, or null when the protocol declares none for {@link #testModeFlagRaw()}
     */
    public TestModeFlag testModeFlag() {
        return TestModeFlag.get(testModeFlagRaw());
    }

    /**
     * Indicates the flag for identifying the distinction between real and test operation.
     *
     * @return the value as it was sent
     */
    public char testModeFlagRaw() {
        return (char) (buffer.getByte(offset + TEST_MODE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the flag for identifying the distinction between start and end.
     *
     * @return the value, or null when the protocol declares none for {@link #startendFlagRaw()}
     */
    public StartendFlag startendFlag() {
        return StartendFlag.get(startendFlagRaw());
    }

    /**
     * Indicates the flag for identifying the distinction between start and end.
     *
     * @return the value as it was sent
     */
    public char startendFlagRaw() {
        return (char) (buffer.getByte(offset + STARTEND_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the time of computation.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timeC6Hhmm() {
        return Codec.getClock(buffer, offset + TIME_C6_HHMM_OFFSET, 6, "hhii");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        TestModeFlag testModeFlag = testModeFlag();
        if (testModeFlag == null) {
            builder.append(", testModeFlag=").append(testModeFlagRaw());
        }
        else {
            builder.append(", testModeFlag=").append(testModeFlag.name());
        }
        StartendFlag startendFlag = startendFlag();
        if (startendFlag == null) {
            builder.append(", startendFlag=").append(startendFlagRaw());
        }
        else {
            builder.append(", startendFlag=").append(startendFlag.name());
        }
        builder.append(", timeC6Hhmm=");
        Codec.appendText(builder, buffer, offset + TIME_C6_HHMM_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
