package omi.flyweights.imperative.intelligentcross.rerequest.aspen.v1_08.messages.session;

import omi.flyweights.imperative.intelligentcross.rerequest.aspen.v1_08.types.Codec;
import omi.flyweights.imperative.intelligentcross.rerequest.aspen.v1_08.types.Flyweight;
import omi.flyweights.imperative.intelligentcross.rerequest.aspen.v1_08.types.Message;

/**
 * Represents the RerequestPacket message from the Rerequest protocol.
 *
 * <p>
 * Udp rerequest for missed IQX messages
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RerequestPacket extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rerequest Packet";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #marketDayIdentifier()} starts, from the message's start.
     */
    public static final int MARKET_DAY_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #feedIdentifier()} starts, from the message's start.
     */
    public static final int FEED_IDENTIFIER_OFFSET = 9;

    /**
     * Where {@link #sequence()} starts, from the message's start.
     */
    public static final int SEQUENCE_OFFSET = 10;

    /**
     * Where {@link #count()} starts, from the message's start.
     */
    public static final int COUNT_OFFSET = 18;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RerequestPacket() {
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
     * Must match current Market Day Identifier
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long marketDayIdentifier() {
        return Codec.getDigits(buffer, offset + MARKET_DAY_IDENTIFIER_OFFSET, 9);
    }

    /**
     * Must match Feed Identifier of rerequest server
     *
     * @return the character
     */
    public char feedIdentifier() {
        return (char) (buffer.getByte(offset + FEED_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Sequence number for the first requested message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sequence() {
        return Codec.getLongLE(buffer, offset + SEQUENCE_OFFSET);
    }

    /**
     * Number of messages requested
     *
     * @return the value
     */
    public int count() {
        return Codec.getShortLE(buffer, offset + COUNT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketDayIdentifier=");
        Codec.appendText(builder, buffer, offset + MARKET_DAY_IDENTIFIER_OFFSET, 9);
        builder.append(", feedIdentifier=").append(feedIdentifier());
        builder.append(", sequence=").append(Long.toUnsignedString(sequence()));
        builder.append(", count=").append(count());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
