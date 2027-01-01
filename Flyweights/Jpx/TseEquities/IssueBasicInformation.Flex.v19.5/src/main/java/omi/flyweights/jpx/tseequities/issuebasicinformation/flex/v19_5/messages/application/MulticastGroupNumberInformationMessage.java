package omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.issuebasicinformation.flex.v19_5.types.TextView;

/**
 * Represents the MulticastGroupNumberInformationMessage message from the IssueBasicInformation protocol.
 *
 * <p>
 * In this tag, Multicast Group Number with which the issue is output is set. This tag appears as part of an Issue Realtime Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MulticastGroupNumberInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Multicast Group Number Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #reserved2()} starts, from the message's start.
     */
    public static final int RESERVED_2_OFFSET = 0;

    /**
     * Where {@link #applicableBusinessDay()} starts, from the message's start.
     */
    public static final int APPLICABLE_BUSINESS_DAY_OFFSET = 2;

    /**
     * Where {@link #issueMulticastGroupNumber()} starts, from the message's start.
     */
    public static final int ISSUE_MULTICAST_GROUP_NUMBER_OFFSET = 10;

    /**
     * Where {@link #reserved1()} starts, from the message's start.
     */
    public static final int RESERVED_1_OFFSET = 13;

    private final TextView reserved2View = new TextView(2, (byte) ' ', true, true);

    private final TextView issueMulticastGroupNumberView = new TextView(3, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MulticastGroupNumberInformationMessage() {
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
    public TextView reserved2() {
        return reserved2View.wrap(buffer, offset + RESERVED_2_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reserved2Raw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_2_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the business day which the issue information applies.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long applicableBusinessDay() {
        return Codec.getClock(buffer, offset + APPLICABLE_BUSINESS_DAY_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Indicates the Multicast Group Number for issues.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueMulticastGroupNumber() {
        return issueMulticastGroupNumberView.wrap(buffer, offset + ISSUE_MULTICAST_GROUP_NUMBER_OFFSET);
    }

    /**
     * Indicates the Multicast Group Number for issues.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueMulticastGroupNumberRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ISSUE_MULTICAST_GROUP_NUMBER_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * @return the character
     */
    public char reserved1() {
        return (char) (buffer.getByte(offset + RESERVED_1_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved2=").append(reserved2());
        builder.append(", applicableBusinessDay=");
        Codec.appendText(builder, buffer, offset + APPLICABLE_BUSINESS_DAY_OFFSET, 8);
        builder.append(", issueMulticastGroupNumber=").append(issueMulticastGroupNumber());
        builder.append(", reserved1=").append(reserved1());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
