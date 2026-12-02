package omi.flyweights.cboe.neoequities.gaprequestproxy.pitch.v1_0_13.messages.application;

import omi.flyweights.cboe.neoequities.gaprequestproxy.pitch.v1_0_13.enums.GapResponseStatus;
import omi.flyweights.cboe.neoequities.gaprequestproxy.pitch.v1_0_13.types.Codec;
import omi.flyweights.cboe.neoequities.gaprequestproxy.pitch.v1_0_13.types.Flyweight;
import omi.flyweights.cboe.neoequities.gaprequestproxy.pitch.v1_0_13.types.Message;

/**
 * Represents the GapResponseMessage message from the GapRequestProxy protocol.
 *
 * <p>
 * Sent by the GRP in response to a Gap Request message. The Unit and Sequence fields will match the values supplied in the Gap Request message. A Gap Response message, with a Status of Accepted or reason for failure, will be sent for each Gap Request message received by the GRP.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GapResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Gap Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #gapUnit()} starts, from the message's start.
     */
    public static final int GAP_UNIT_OFFSET = 0;

    /**
     * Where {@link #gapSequence()} starts, from the message's start.
     */
    public static final int GAP_SEQUENCE_OFFSET = 1;

    /**
     * Where {@link #count()} starts, from the message's start.
     */
    public static final int COUNT_OFFSET = 5;

    /**
     * Where {@link #gapResponseStatus()} starts, from the message's start.
     */
    public static final int GAP_RESPONSE_STATUS_OFFSET = 7;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GapResponseMessage() {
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
     * Unit that the gap is requested for.
     *
     * @return the value
     */
    public short gapUnit() {
        return (short) (buffer.getByte(offset + GAP_UNIT_OFFSET) & 0xFF);
    }

    /**
     * Sequence of first message (lowest sequence in range).
     *
     * @return the value
     */
    public long gapSequence() {
        return Codec.getIntLE(buffer, offset + GAP_SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Count of messages requested.
     *
     * @return the value
     */
    public int count() {
        return Codec.getShortLE(buffer, offset + COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * Accepted or reason for reject. All non-A status codes should be interpreted as a reject.
     *
     * @return the value, or null when the protocol declares none for {@link #gapResponseStatusRaw()}
     */
    public GapResponseStatus gapResponseStatus() {
        return GapResponseStatus.get(gapResponseStatusRaw());
    }

    /**
     * Accepted or reason for reject. All non-A status codes should be interpreted as a reject.
     *
     * @return the value as it was sent
     */
    public char gapResponseStatusRaw() {
        return (char) (buffer.getByte(offset + GAP_RESPONSE_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("gapUnit=").append(gapUnit());
        builder.append(", gapSequence=").append(gapSequence());
        builder.append(", count=").append(count());
        GapResponseStatus gapResponseStatus = gapResponseStatus();
        if (gapResponseStatus == null) {
            builder.append(", gapResponseStatus=").append(gapResponseStatusRaw());
        }
        else {
            builder.append(", gapResponseStatus=").append(gapResponseStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
