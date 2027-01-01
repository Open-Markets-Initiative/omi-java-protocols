package omi.flyweights.memx.memxequities.memo.sbe.v1_11.messages.application;

import omi.flyweights.memx.memxequities.memo.sbe.v1_11.enums.CxlRejReason;
import omi.flyweights.memx.memxequities.memo.sbe.v1_11.enums.CxlRejResponseTo;
import omi.flyweights.memx.memxequities.memo.sbe.v1_11.types.Codec;
import omi.flyweights.memx.memxequities.memo.sbe.v1_11.types.Flyweight;
import omi.flyweights.memx.memxequities.memo.sbe.v1_11.types.Message;
import omi.flyweights.memx.memxequities.memo.sbe.v1_11.types.TextView;

/**
 * Represents the OrderCancelRejectMessage message from the Memo protocol.
 *
 * <p>
 * OrderCancelRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 8;

    /**
     * Where {@link #cxlRejResponseTo()} starts, from the message's start.
     */
    public static final int CXL_REJ_RESPONSE_TO_OFFSET = 24;

    /**
     * Where {@link #cxlRejReason()} starts, from the message's start.
     */
    public static final int CXL_REJ_REASON_OFFSET = 25;

    /**
     * Where {@link #linkIdOptional()} starts, from the message's start.
     */
    public static final int LINK_ID_OPTIONAL_OFFSET = 26;

    private final TextView clordidView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView linkIdOptionalView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelRejectMessage() {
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
     * The time the ExecutionReport was sent. UTC timestamp since unix epoch with nanosecond precision.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * ClOrdID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Type of request that this cancel reject is responding to.
     *
     * @return the value, or null when the protocol declares none for {@link #cxlRejResponseToRaw()}
     */
    public CxlRejResponseTo cxlRejResponseTo() {
        return CxlRejResponseTo.get(cxlRejResponseToRaw());
    }

    /**
     * Type of request that this cancel reject is responding to.
     *
     * @return the value as it was sent
     */
    public char cxlRejResponseToRaw() {
        return (char) (buffer.getByte(offset + CXL_REJ_RESPONSE_TO_OFFSET) & 0xFF);
    }

    /**
     * Code to identify reason for cancel rejection.
     *
     * @return the value, or null when the protocol declares none for {@link #cxlRejReasonRaw()}
     */
    public CxlRejReason cxlRejReason() {
        return CxlRejReason.get(cxlRejReasonRaw());
    }

    /**
     * Code to identify reason for cancel rejection.
     *
     * @return the value as it was sent
     */
    public short cxlRejReasonRaw() {
        return (short) (buffer.getByte(offset + CXL_REJ_REASON_OFFSET) & 0xFF);
    }

    /**
     * LnkId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView linkIdOptional() {
        return linkIdOptionalView.wrap(buffer, offset + LINK_ID_OPTIONAL_OFFSET);
    }

    /**
     * LnkId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long linkIdOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + LINK_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", clordid=").append(clordid());
        CxlRejResponseTo cxlRejResponseTo = cxlRejResponseTo();
        if (cxlRejResponseTo == null) {
            builder.append(", cxlRejResponseTo=").append(cxlRejResponseToRaw());
        }
        else {
            builder.append(", cxlRejResponseTo=").append(cxlRejResponseTo.name());
        }
        CxlRejReason cxlRejReason = cxlRejReason();
        if (cxlRejReason == null) {
            builder.append(", cxlRejReason=").append(cxlRejReasonRaw());
        }
        else {
            builder.append(", cxlRejReason=").append(cxlRejReason.name());
        }
        builder.append(", linkIdOptional=").append(linkIdOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
