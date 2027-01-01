package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.SessionRejectReason;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.TextView;

/**
 * Represents the RejectMessage message from the FixApi protocol.
 *
 * <p>
 * RejectMessage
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
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 16;

    /**
     * Where {@link #refSeqNum()} starts, from the message's start.
     */
    public static final int REF_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #refTagId()} starts, from the message's start.
     */
    public static final int REF_TAG_ID_OFFSET = 4;

    /**
     * Where {@link #sessionRejectReason()} starts, from the message's start.
     */
    public static final int SESSION_REJECT_REASON_OFFSET = 8;

    /**
     * Where {@link #errorCodeOptional()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OPTIONAL_OFFSET = 9;

    /**
     * Where {@link #refMsgTypeRefMsgTypeLength()} starts, from the message's start.
     */
    public static final int REF_MSG_TYPE_REF_MSG_TYPE_LENGTH_OFFSET = 13;

    /**
     * Where {@link #refMsgTypeData()} starts, from the message's start.
     */
    public static final int REF_MSG_TYPE_DATA_OFFSET = 14;

    private final TextView refMsgTypeDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView textDataView = new TextView(0, (byte) ' ', false, false);

    private int refMsgTypeDataStart;

    private int refMsgTypeDataEnd;

    private int textDataStart;

    private int textDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RejectMessage() {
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

        at = REF_MSG_TYPE_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = refMsgTypeRefMsgTypeLength();
        if (count < 0) {
            throw new DecodeException("Reject Message states a Ref Msg Type Data of " + count + " bytes");
        }
        refMsgTypeDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        refMsgTypeDataEnd = (int) at;

        at = refMsgTypeDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = textTextLength();
        if (count < 0) {
            throw new DecodeException("Reject Message states a Text Data of " + count + " bytes");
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
     * RefSeqNum
     *
     * @return the value
     */
    public long refSeqNum() {
        return Codec.getIntLE(buffer, offset + REF_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * RefTagID
     *
     * @return the value
     */
    public long refTagId() {
        return Codec.getIntLE(buffer, offset + REF_TAG_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * SessionRejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #sessionRejectReasonRaw()}
     */
    public SessionRejectReason sessionRejectReason() {
        return SessionRejectReason.get(sessionRejectReasonRaw());
    }

    /**
     * SessionRejectReason
     *
     * @return the value as it was sent
     */
    public short sessionRejectReasonRaw() {
        return (short) (buffer.getByte(offset + SESSION_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * ErrorCode
     *
     * @return the value
     */
    public int errorCodeOptional() {
        return Codec.getIntLE(buffer, offset + ERROR_CODE_OPTIONAL_OFFSET);
    }

    /**
     * Ref Msg Type Length
     *
     * @return the value
     */
    public short refMsgTypeRefMsgTypeLength() {
        return (short) (buffer.getByte(offset + REF_MSG_TYPE_REF_MSG_TYPE_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Ref Msg Type Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView refMsgTypeData() {
        return refMsgTypeDataView.wrap(buffer, offset + REF_MSG_TYPE_DATA_OFFSET, refMsgTypeDataEnd - refMsgTypeDataStart);
    }

    /**
     * Text Length
     *
     * @return the value
     */
    public int textTextLength() {
        return Codec.getShortLE(buffer, offset + offsetOfTextTextLength()) & 0xFFFF;
    }

    private int offsetOfTextTextLength() {
        return refMsgTypeDataEnd;
    }

    /**
     * Text Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView textData() {
        return textDataView.wrap(buffer, offset + offsetOfTextData(), textDataEnd - textDataStart);
    }

    private int offsetOfTextData() {
        return refMsgTypeDataEnd + 2;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("refSeqNum=").append(refSeqNum());
        builder.append(", refTagId=").append(refTagId());
        SessionRejectReason sessionRejectReason = sessionRejectReason();
        if (sessionRejectReason == null) {
            builder.append(", sessionRejectReason=").append(sessionRejectReasonRaw());
        }
        else {
            builder.append(", sessionRejectReason=").append(sessionRejectReason.name());
        }
        builder.append(", errorCodeOptional=").append(errorCodeOptional());
        builder.append(", refMsgTypeRefMsgTypeLength=").append(refMsgTypeRefMsgTypeLength());
        builder.append(", refMsgTypeData=").append(refMsgTypeData());
        builder.append(", textTextLength=").append(textTextLength());
        builder.append(", textData=").append(textData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
