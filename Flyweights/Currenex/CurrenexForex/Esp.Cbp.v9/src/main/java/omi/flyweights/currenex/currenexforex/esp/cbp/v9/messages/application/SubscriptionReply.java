package omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application;

import omi.flyweights.currenex.currenexforex.esp.cbp.v9.enums.ReplyType;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Codec;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Flyweight;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Message;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.TextView;

/**
 * Represents the SubscriptionReply message from the Esp protocol.
 *
 * <p>
 * Currenex responds to a SubscriptionRequest with a SubscriptionReply message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SubscriptionReply extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Subscription Reply";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 57;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 4;

    /**
     * Where {@link #replyType()} starts, from the message's start.
     */
    public static final int REPLY_TYPE_OFFSET = 6;

    /**
     * Where {@link #rejectReason()} starts, from the message's start.
     */
    public static final int REJECT_REASON_OFFSET = 7;

    private final TextView rejectReasonView = new TextView(50, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SubscriptionReply() {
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
     * Unique session id provided by Currenex
     *
     * @return the value
     */
    public int sessionId() {
        return Codec.getIntBE(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * Numeric identifier for currency pair identified by the instrument id
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    /**
     * Reply Type
     *
     * @return the value, or null when the protocol declares none for {@link #replyTypeRaw()}
     */
    public ReplyType replyType() {
        return ReplyType.get(replyTypeRaw());
    }

    /**
     * Reply Type
     *
     * @return the value as it was sent
     */
    public char replyTypeRaw() {
        return (char) (buffer.getByte(offset + REPLY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Free form reject reason text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rejectReason() {
        return rejectReasonView.wrap(buffer, offset + REJECT_REASON_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", instrumentIndex=").append(instrumentIndex());
        ReplyType replyType = replyType();
        if (replyType == null) {
            builder.append(", replyType=").append(replyTypeRaw());
        }
        else {
            builder.append(", replyType=").append(replyType.name());
        }
        builder.append(", rejectReason=").append(rejectReason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
