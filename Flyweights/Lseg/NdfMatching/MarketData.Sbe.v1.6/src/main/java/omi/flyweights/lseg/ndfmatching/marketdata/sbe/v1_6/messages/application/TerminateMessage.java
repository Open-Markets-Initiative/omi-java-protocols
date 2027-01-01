package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.MessageType;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.TerminationCode;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Codec;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.DecodeException;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.TextView;

/**
 * Represents the TerminateMessage message from the MarketData protocol.
 *
 * <p>
 * TerminateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TerminateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Terminate Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 24;

    /**
     * Where {@link #messageType()} starts, from the message's start.
     */
    public static final int MESSAGE_TYPE_OFFSET = 0;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 1;

    /**
     * Where {@link #terminationCode()} starts, from the message's start.
     */
    public static final int TERMINATION_CODE_OFFSET = 21;

    /**
     * Where {@link #reasonReasonLength()} starts, from the message's start.
     */
    public static final int REASON_REASON_LENGTH_OFFSET = 22;

    /**
     * Where {@link #reasonData()} starts, from the message's start.
     */
    public static final int REASON_DATA_OFFSET = 24;

    private final TextView sessionIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView reasonDataView = new TextView(0, (byte) ' ', false, false);

    private int reasonDataStart;

    private int reasonDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TerminateMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = REASON_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = reasonReasonLength();
        if (count < 0) {
            throw new DecodeException("Terminate Message states a Reason Data of " + count + " bytes");
        }
        reasonDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        reasonDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * MessageType
     *
     * @return the value, or null when the protocol declares none for {@link #messageTypeRaw()}
     */
    public MessageType messageType() {
        return MessageType.get(messageTypeRaw());
    }

    /**
     * MessageType
     *
     * @return the value as it was sent
     */
    public char messageTypeRaw() {
        return (char) (buffer.getByte(offset + MESSAGE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * SessionID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionId() {
        return sessionIdView.wrap(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * TerminationCode
     *
     * @return the value, or null when the protocol declares none for {@link #terminationCodeRaw()}
     */
    public TerminationCode terminationCode() {
        return TerminationCode.get(terminationCodeRaw());
    }

    /**
     * TerminationCode
     *
     * @return the value as it was sent
     */
    public char terminationCodeRaw() {
        return (char) (buffer.getByte(offset + TERMINATION_CODE_OFFSET) & 0xFF);
    }

    /**
     * Reason Length
     *
     * @return the value
     */
    public int reasonReasonLength() {
        return Codec.getShortBE(buffer, offset + REASON_REASON_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Reason Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView reasonData() {
        return reasonDataView.wrap(buffer, offset + REASON_DATA_OFFSET, reasonDataEnd - reasonDataStart);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MessageType messageType = messageType();
        if (messageType == null) {
            builder.append("messageType=").append(messageTypeRaw());
        }
        else {
            builder.append("messageType=").append(messageType.name());
        }
        builder.append(", sessionId=").append(sessionId());
        TerminationCode terminationCode = terminationCode();
        if (terminationCode == null) {
            builder.append(", terminationCode=").append(terminationCodeRaw());
        }
        else {
            builder.append(", terminationCode=").append(terminationCode.name());
        }
        builder.append(", reasonReasonLength=").append(reasonReasonLength());
        builder.append(", reasonData=").append(reasonData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
