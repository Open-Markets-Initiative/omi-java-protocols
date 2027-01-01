package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums.RefMsgType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.TextView;

/**
 * Represents the BusinessMessageRejectMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * BusinessMessageRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BusinessMessageRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Business Message Reject Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 38;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 8;

    /**
     * Where {@link #eventIndicator()} starts, from the message's start.
     */
    public static final int EVENT_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #marketSegmentIdOptional()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OPTIONAL_OFFSET = 17;

    /**
     * Where {@link #refMsgType()} starts, from the message's start.
     */
    public static final int REF_MSG_TYPE_OFFSET = 18;

    /**
     * Where {@link #refSeqNum()} starts, from the message's start.
     */
    public static final int REF_SEQ_NUM_OFFSET = 20;

    /**
     * Where {@link #businessRejectRefId()} starts, from the message's start.
     */
    public static final int BUSINESS_REJECT_REF_ID_OFFSET = 24;

    /**
     * Where {@link #businessRejectReason()} starts, from the message's start.
     */
    public static final int BUSINESS_REJECT_REASON_OFFSET = 32;

    /**
     * Where {@link #memoMemoLength()} starts, from the message's start.
     */
    public static final int MEMO_MEMO_LENGTH_OFFSET = 36;

    /**
     * Where {@link #memoData()} starts, from the message's start.
     */
    public static final int MEMO_DATA_OFFSET = 37;

    private final TextView memoDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView textDataView = new TextView(0, (byte) ' ', false, false);

    private int memoDataStart;

    private int memoDataEnd;

    private int textDataStart;

    private int textDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BusinessMessageRejectMessage() {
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

        at = MEMO_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = memoMemoLength();
        if (count < 0) {
            throw new DecodeException("Business Message Reject Message states a Memo Data of " + count + " bytes");
        }
        memoDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        memoDataEnd = (int) at;

        at = memoDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = textTextLength();
        if (count < 0) {
            throw new DecodeException("Business Message Reject Message states a Text Data of " + count + " bytes");
        }
        textDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        textDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * sessionID
     *
     * @return the value
     */
    public long sessionId() {
        return Codec.getIntLE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * EventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte eventIndicator() {
        return buffer.getByte(offset + EVENT_INDICATOR_OFFSET);
    }

    /**
     * PossResend
     *
     * @return bit 0 of {@link #eventIndicator()}
     */
    public boolean eventIndicatorPossResend() {
        return (eventIndicator() & 1L) != 0L;
    }

    /**
     * LowPriority
     *
     * @return bit 1 of {@link #eventIndicator()}
     */
    public boolean eventIndicatorLowPriority() {
        return ((eventIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 2 through 7 of {@link #eventIndicator()}
     */
    public int eventIndicatorReserved3To() {
        return (int) ((eventIndicator() >>> 2) & 0x3FL);
    }

    /**
     * marketSegmentID
     *
     * @return the value
     */
    public short marketSegmentIdOptional() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * refMsgType
     *
     * @return the value, or null when the protocol declares none for {@link #refMsgTypeRaw()}
     */
    public RefMsgType refMsgType() {
        return RefMsgType.get(refMsgTypeRaw());
    }

    /**
     * refMsgType
     *
     * @return the value as it was sent
     */
    public short refMsgTypeRaw() {
        return (short) (buffer.getByte(offset + REF_MSG_TYPE_OFFSET) & 0xFF);
    }

    /**
     * refSeqNum
     *
     * @return the value
     */
    public long refSeqNum() {
        return Codec.getIntLE(buffer, offset + REF_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * businessRejectRefID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long businessRejectRefId() {
        return Codec.getLongLE(buffer, offset + BUSINESS_REJECT_REF_ID_OFFSET);
    }

    /**
     * businessRejectReason
     *
     * @return the value
     */
    public long businessRejectReason() {
        return Codec.getIntLE(buffer, offset + BUSINESS_REJECT_REASON_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Length of free format text field defined by client.
     *
     * @return the value
     */
    public short memoMemoLength() {
        return (short) (buffer.getByte(offset + MEMO_MEMO_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Free ASCII format text field defined by client.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView memoData() {
        return memoDataView.wrap(buffer, offset + MEMO_DATA_OFFSET, memoDataEnd - memoDataStart);
    }

    /**
     * Length of free format text string generated by exchange.
     *
     * @return the value
     */
    public short textTextLength() {
        return (short) (buffer.getByte(offset + offsetOfTextTextLength()) & 0xFF);
    }

    private int offsetOfTextTextLength() {
        return memoDataEnd;
    }

    /**
     * Free ASCII format text string generated by exchange.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView textData() {
        return textDataView.wrap(buffer, offset + offsetOfTextData(), textDataEnd - textDataStart);
    }

    private int offsetOfTextData() {
        return memoDataEnd + 1;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", eventIndicator=").append(eventIndicator());
        builder.append(", marketSegmentIdOptional=").append(marketSegmentIdOptional());
        RefMsgType refMsgType = refMsgType();
        if (refMsgType == null) {
            builder.append(", refMsgType=").append(refMsgTypeRaw());
        }
        else {
            builder.append(", refMsgType=").append(refMsgType.name());
        }
        builder.append(", refSeqNum=").append(refSeqNum());
        builder.append(", businessRejectRefId=").append(Long.toUnsignedString(businessRejectRefId()));
        builder.append(", businessRejectReason=").append(businessRejectReason());
        builder.append(", memoMemoLength=").append(memoMemoLength());
        builder.append(", memoData=").append(memoData());
        builder.append(", textTextLength=").append(textTextLength());
        builder.append(", textData=").append(textData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
