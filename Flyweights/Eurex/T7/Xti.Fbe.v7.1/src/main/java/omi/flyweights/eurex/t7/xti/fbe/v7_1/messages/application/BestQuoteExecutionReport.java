package omi.flyweights.eurex.t7.xti.fbe.v7_1.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v7_1.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v7_1.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.xti.fbe.v7_1.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v7_1.enums.QuoteEventSide;
import omi.flyweights.eurex.t7.xti.fbe.v7_1.enums.QuoteEventType;
import omi.flyweights.eurex.t7.xti.fbe.v7_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v7_1.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v7_1.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the BestQuoteExecutionReport message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestQuoteExecutionReport extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Quote Execution Report";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 122;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 2;

    /**
     * Where {@link #notificationIn()} starts, from the message's start.
     */
    public static final int NOTIFICATION_IN_OFFSET = 10;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 18;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 26;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 30;

    /**
     * Where {@link #applMsgId()} starts, from the message's start.
     */
    public static final int APPL_MSG_ID_OFFSET = 32;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 48;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 49;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 50;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 58;

    /**
     * Where {@link #quoteMsgId()} starts, from the message's start.
     */
    public static final int QUOTE_MSG_ID_OFFSET = 66;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 74;

    /**
     * Where {@link #quoteEventPx()} starts, from the message's start.
     */
    public static final int QUOTE_EVENT_PX_OFFSET = 82;

    /**
     * The decimal places of {@link #quoteEventPx()}: its raw integer is the value times ten to this power.
     */
    public static final int QUOTE_EVENT_PX_DECIMALS = 8;

    /**
     * Where {@link #quoteEventQty()} starts, from the message's start.
     */
    public static final int QUOTE_EVENT_QTY_OFFSET = 90;

    /**
     * The decimal places of {@link #quoteEventQty()}: its raw integer is the value times ten to this power.
     */
    public static final int QUOTE_EVENT_QTY_DECIMALS = 4;

    /**
     * Where {@link #reservedSize()} starts, from the message's start.
     */
    public static final int RESERVED_SIZE_OFFSET = 98;

    /**
     * The decimal places of {@link #reservedSize()}: its raw integer is the value times ten to this power.
     */
    public static final int RESERVED_SIZE_DECIMALS = 4;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 106;

    /**
     * Where {@link #quoteEventMatchId()} starts, from the message's start.
     */
    public static final int QUOTE_EVENT_MATCH_ID_OFFSET = 110;

    /**
     * Where {@link #quoteEventExecId()} starts, from the message's start.
     */
    public static final int QUOTE_EVENT_EXEC_ID_OFFSET = 114;

    /**
     * Where {@link #quoteEventType()} starts, from the message's start.
     */
    public static final int QUOTE_EVENT_TYPE_OFFSET = 118;

    /**
     * Where {@link #quoteEventSide()} starts, from the message's start.
     */
    public static final int QUOTE_EVENT_SIDE_OFFSET = 119;

    private final UnsafeBuffer applMsgIdView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestQuoteExecutionReport() {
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
     * Trd Reg Ts Time Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeOut() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_OUT_OFFSET);
    }

    /**
     * Notification In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long notificationIn() {
        return Codec.getLongLE(buffer, offset + NOTIFICATION_IN_OFFSET);
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Appl Sub Id
     *
     * @return the value
     */
    public long applSubId() {
        return Codec.getIntLE(buffer, offset + APPL_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Partition Id
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Appl Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer applMsgId() {
        applMsgIdView.wrap(buffer, offset + APPL_MSG_ID_OFFSET, 16);
        return applMsgIdView;
    }

    /**
     * Appl Id
     *
     * @return the value, or null when the protocol declares none for {@link #applIdRaw()}
     */
    public ApplId applId() {
        return ApplId.get(applIdRaw());
    }

    /**
     * Appl Id
     *
     * @return the value as it was sent
     */
    public short applIdRaw() {
        return (short) (buffer.getByte(offset + APPL_ID_OFFSET) & 0xFF);
    }

    /**
     * Appl Resend Flag
     *
     * @return the value, or null when the protocol declares none for {@link #applResendFlagRaw()}
     */
    public ApplResendFlag applResendFlag() {
        return ApplResendFlag.get(applResendFlagRaw());
    }

    /**
     * Appl Resend Flag
     *
     * @return the value as it was sent
     */
    public short applResendFlagRaw() {
        return (short) (buffer.getByte(offset + APPL_RESEND_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Exec Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Quote Msg Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteMsgId() {
        return Codec.getLongLE(buffer, offset + QUOTE_MSG_ID_OFFSET);
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Quote Event Px
     *
     * @return the raw integer, the value times ten to the power of QUOTE_EVENT_PX_DECIMALS
     */
    public long quoteEventPx() {
        return Codec.getLongLE(buffer, offset + QUOTE_EVENT_PX_OFFSET);
    }

    /**
     * Quote Event Qty
     *
     * @return the raw integer, the value times ten to the power of QUOTE_EVENT_QTY_DECIMALS
     */
    public long quoteEventQty() {
        return Codec.getLongLE(buffer, offset + QUOTE_EVENT_QTY_OFFSET);
    }

    /**
     * Reserved Size
     *
     * @return the raw integer, the value times ten to the power of RESERVED_SIZE_DECIMALS
     */
    public long reservedSize() {
        return Codec.getLongLE(buffer, offset + RESERVED_SIZE_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Quote Event Match Id
     *
     * @return the value
     */
    public long quoteEventMatchId() {
        return Codec.getIntLE(buffer, offset + QUOTE_EVENT_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quote Event Exec Id
     *
     * @return the value
     */
    public int quoteEventExecId() {
        return Codec.getIntLE(buffer, offset + QUOTE_EVENT_EXEC_ID_OFFSET);
    }

    /**
     * Quote Event Type
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEventTypeRaw()}
     */
    public QuoteEventType quoteEventType() {
        return QuoteEventType.get(quoteEventTypeRaw());
    }

    /**
     * Quote Event Type
     *
     * @return the value as it was sent
     */
    public short quoteEventTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTE_EVENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Quote Event Side
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEventSideRaw()}
     */
    public QuoteEventSide quoteEventSide() {
        return QuoteEventSide.get(quoteEventSideRaw());
    }

    /**
     * Quote Event Side
     *
     * @return the value as it was sent
     */
    public short quoteEventSideRaw() {
        return (short) (buffer.getByte(offset + QUOTE_EVENT_SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trdRegTsTimeOut=").append(trdRegTsTimeOut());
        builder.append(", notificationIn=").append(notificationIn());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", applSubId=").append(applSubId());
        builder.append(", partitionId=").append(partitionId());
        builder.append(", applMsgId=");
        Codec.appendHex(builder, buffer, offset + APPL_MSG_ID_OFFSET, 16);
        ApplId applId = applId();
        if (applId == null) {
            builder.append(", applId=").append(applIdRaw());
        }
        else {
            builder.append(", applId=").append(applId.name());
        }
        ApplResendFlag applResendFlag = applResendFlag();
        if (applResendFlag == null) {
            builder.append(", applResendFlag=").append(applResendFlagRaw());
        }
        else {
            builder.append(", applResendFlag=").append(applResendFlag.name());
        }
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", execId=").append(execId());
        builder.append(", quoteMsgId=").append(Long.toUnsignedString(quoteMsgId()));
        builder.append(", securityId=").append(securityId());
        builder.append(", quoteEventPx=").append(quoteEventPx());
        builder.append(", quoteEventQty=").append(quoteEventQty());
        builder.append(", reservedSize=").append(reservedSize());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", quoteEventMatchId=").append(quoteEventMatchId());
        builder.append(", quoteEventExecId=").append(quoteEventExecId());
        QuoteEventType quoteEventType = quoteEventType();
        if (quoteEventType == null) {
            builder.append(", quoteEventType=").append(quoteEventTypeRaw());
        }
        else {
            builder.append(", quoteEventType=").append(quoteEventType.name());
        }
        QuoteEventSide quoteEventSide = quoteEventSide();
        if (quoteEventSide == null) {
            builder.append(", quoteEventSide=").append(quoteEventSideRaw());
        }
        else {
            builder.append(", quoteEventSide=").append(quoteEventSide.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
