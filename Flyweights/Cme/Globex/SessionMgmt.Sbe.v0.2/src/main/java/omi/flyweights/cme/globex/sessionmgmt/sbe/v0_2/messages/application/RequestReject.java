package omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.messages.application;

import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.enums.MdReqRejReason;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Codec;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Flyweight;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Message;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.TextView;

/**
 * Represents the RequestReject message from the SessionMgmt protocol.
 *
 * <p>
 * RequestReject
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RequestReject extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Request Reject";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 105;

    /**
     * Where {@link #mdReqIdOptional()} starts, from the message's start.
     */
    public static final int MD_REQ_ID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #mdReqRejReason()} starts, from the message's start.
     */
    public static final int MD_REQ_REJ_REASON_OFFSET = 4;

    /**
     * Where {@link #sessionText()} starts, from the message's start.
     */
    public static final int SESSION_TEXT_OFFSET = 5;

    private final TextView sessionTextView = new TextView(100, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RequestReject() {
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
     * Unique identifier for Market Data Request
     *
     * @return the value
     */
    public long mdReqIdOptional() {
        return Codec.getIntLE(buffer, offset + MD_REQ_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market Data Request Reject reason code
     *
     * @return the value, or null when the protocol declares none for {@link #mdReqRejReasonRaw()}
     */
    public MdReqRejReason mdReqRejReason() {
        return MdReqRejReason.get(mdReqRejReasonRaw());
    }

    /**
     * Market Data Request Reject reason code
     *
     * @return the value as it was sent
     */
    public short mdReqRejReasonRaw() {
        return (short) (buffer.getByte(offset + MD_REQ_REJ_REASON_OFFSET) & 0xFF);
    }

    /**
     * Reject reason details
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionText() {
        return sessionTextView.wrap(buffer, offset + SESSION_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdReqIdOptional=").append(mdReqIdOptional());
        MdReqRejReason mdReqRejReason = mdReqRejReason();
        if (mdReqRejReason == null) {
            builder.append(", mdReqRejReason=").append(mdReqRejReasonRaw());
        }
        else {
            builder.append(", mdReqRejReason=").append(mdReqRejReason.name());
        }
        builder.append(", sessionText=").append(sessionText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
