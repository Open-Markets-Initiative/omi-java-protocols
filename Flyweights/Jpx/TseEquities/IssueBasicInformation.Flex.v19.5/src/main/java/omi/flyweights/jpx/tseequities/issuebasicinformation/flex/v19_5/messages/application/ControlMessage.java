package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.StartEndFlag;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.enums.TestModeFlag;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.TextView;

/**
 * Represents the ControlMessage message from the IssueBasicInformation protocol.
 *
 * <p>
 * In this tag, the Test Mode Flag and the Start/End Flag that are used in a Control Message will be set. This tag appears as part of a Control Message (Communication Control, Health Check Control, Stock Base Price Information Control, CB Base Price Information Control, Issue Information Control and Multicast Group Number Information Control).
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
     * Where {@link #startEndFlag()} starts, from the message's start.
     */
    public static final int START_END_FLAG_OFFSET = 3;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 4;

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
     * Indicates the flag for identifying the distinction between Real and Test Operation.
     *
     * @return the value, or null when the protocol declares none for {@link #testModeFlagRaw()}
     */
    public TestModeFlag testModeFlag() {
        return TestModeFlag.get(testModeFlagRaw());
    }

    /**
     * Indicates the flag for identifying the distinction between Real and Test Operation.
     *
     * @return the value as it was sent
     */
    public char testModeFlagRaw() {
        return (char) (buffer.getByte(offset + TEST_MODE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the flag for identifying the distinction between Start and End.
     *
     * @return the value, or null when the protocol declares none for {@link #startEndFlagRaw()}
     */
    public StartEndFlag startEndFlag() {
        return StartEndFlag.get(startEndFlagRaw());
    }

    /**
     * Indicates the flag for identifying the distinction between Start and End.
     *
     * @return the value as it was sent
     */
    public char startEndFlagRaw() {
        return (char) (buffer.getByte(offset + START_END_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the time.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 6, "hhii");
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
        StartEndFlag startEndFlag = startEndFlag();
        if (startEndFlag == null) {
            builder.append(", startEndFlag=").append(startEndFlagRaw());
        }
        else {
            builder.append(", startEndFlag=").append(startEndFlag.name());
        }
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
