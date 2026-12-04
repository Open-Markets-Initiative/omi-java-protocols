package omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.session;

import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Codec;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Flyweight;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Message;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.TextView;

/**
 * Represents the RequestPacket message from the MulticastLevel2 protocol.
 *
 * <p>
 * Sent to a Re-request server to request the retransmission of a particular message or group of messages
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RequestPacket extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Request Packet";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #requestSession()} starts, from the message's start.
     */
    public static final int REQUEST_SESSION_OFFSET = 0;

    /**
     * Where {@link #requestSequenceNumber()} starts, from the message's start.
     */
    public static final int REQUEST_SEQUENCE_NUMBER_OFFSET = 10;

    /**
     * Where {@link #requestedMessageCount()} starts, from the message's start.
     */
    public static final int REQUESTED_MESSAGE_COUNT_OFFSET = 18;

    private final TextView requestSessionView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RequestPacket() {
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
     * Indicates the session to which this belongs
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView requestSession() {
        return requestSessionView.wrap(buffer, offset + REQUEST_SESSION_OFFSET);
    }

    /**
     * First requested sequence number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long requestSequenceNumber() {
        return Codec.getLongBE(buffer, offset + REQUEST_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * The number of messages requested for retransmission
     *
     * @return the value
     */
    public int requestedMessageCount() {
        return Codec.getShortBE(buffer, offset + REQUESTED_MESSAGE_COUNT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestSession=").append(requestSession());
        builder.append(", requestSequenceNumber=").append(Long.toUnsignedString(requestSequenceNumber()));
        builder.append(", requestedMessageCount=").append(requestedMessageCount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
