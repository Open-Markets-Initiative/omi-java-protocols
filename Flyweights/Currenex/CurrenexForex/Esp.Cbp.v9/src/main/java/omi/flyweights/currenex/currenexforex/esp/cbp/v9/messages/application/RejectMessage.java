package omi.flyweights.currenex.currenexforex.esp.cbp.v9.messages.application;

import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Codec;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Flyweight;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.Message;
import omi.flyweights.currenex.currenexforex.esp.cbp.v9.types.TextView;

/**
 * Represents the RejectMessage message from the Esp protocol.
 *
 * <p>
 * Included in the InstrumentInfo message is the InstrumentType, a free form instrument definition, and the InstrumentIndex used to request quotes and manage price updates
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 55;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #rejectMsgType()} starts, from the message's start.
     */
    public static final int REJECT_MSG_TYPE_OFFSET = 4;

    /**
     * Where {@link #rejectReason()} starts, from the message's start.
     */
    public static final int REJECT_REASON_OFFSET = 5;

    private final TextView rejectReasonView = new TextView(50, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RejectMessage() {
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
     * Rejected message type
     *
     * @return the character
     */
    public char rejectMsgType() {
        return (char) (buffer.getByte(offset + REJECT_MSG_TYPE_OFFSET) & 0xFF);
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
        builder.append(", rejectMsgType=").append(rejectMsgType());
        builder.append(", rejectReason=").append(rejectReason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
