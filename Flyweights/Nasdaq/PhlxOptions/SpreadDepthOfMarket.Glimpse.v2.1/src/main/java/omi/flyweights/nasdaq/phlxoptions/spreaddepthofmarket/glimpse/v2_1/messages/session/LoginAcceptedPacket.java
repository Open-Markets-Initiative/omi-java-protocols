package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.glimpse.v2_1.messages.session;

import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.glimpse.v2_1.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.glimpse.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.glimpse.v2_1.types.Message;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.glimpse.v2_1.types.TextView;

/**
 * Represents the LoginAcceptedPacket message from the SpreadDepthOfMarket protocol.
 *
 * <p>
 * The SoupBinTCP server sends a Login Accepted Packet in response to receiving a valid Login Request from the client
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginAcceptedPacket extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Accepted Packet";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #acceptedSession()} starts, from the message's start.
     */
    public static final int ACCEPTED_SESSION_OFFSET = 0;

    /**
     * Where {@link #acceptedSequenceNumber()} starts, from the message's start.
     */
    public static final int ACCEPTED_SEQUENCE_NUMBER_OFFSET = 10;

    private final TextView acceptedSessionView = new TextView(10, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginAcceptedPacket() {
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
     * The session ID of the session that is now logged into. Left padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView acceptedSession() {
        return acceptedSessionView.wrap(buffer, offset + ACCEPTED_SESSION_OFFSET);
    }

    /**
     * The sequence number in ASCII of the next Sequenced Message to be sent. Left padded with spaces.
     *
     * @return the number the digits spell, or -1 when the characters are blank, not digits, or a number past {@code Long.MAX_VALUE}
     */
    public long acceptedSequenceNumber() {
        return Codec.getDigits(buffer, offset + ACCEPTED_SEQUENCE_NUMBER_OFFSET, 20);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("acceptedSession=").append(acceptedSession());
        builder.append(", acceptedSequenceNumber=");
        Codec.appendText(builder, buffer, offset + ACCEPTED_SEQUENCE_NUMBER_OFFSET, 20);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
