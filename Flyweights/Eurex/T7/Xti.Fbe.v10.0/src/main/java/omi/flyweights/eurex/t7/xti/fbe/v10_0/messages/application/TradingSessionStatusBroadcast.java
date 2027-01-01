package omi.flyweights.eurex.t7.xti.fbe.v10_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v10_0.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v10_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.xti.fbe.v10_0.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v10_0.enums.TradSesEvent;
import omi.flyweights.eurex.t7.xti.fbe.v10_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v10_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v10_0.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the TradingSessionStatusBroadcast message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingSessionStatusBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Session Status Broadcast";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 90;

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
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 58;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 62;

    /**
     * Where {@link #tradSesEvent()} starts, from the message's start.
     */
    public static final int TRAD_SES_EVENT_OFFSET = 66;

    /**
     * Where {@link #refApplLastMsgId()} starts, from the message's start.
     */
    public static final int REF_APPL_LAST_MSG_ID_OFFSET = 67;

    private final UnsafeBuffer applMsgIdView = new UnsafeBuffer(new byte[0]);

    private final UnsafeBuffer refApplLastMsgIdView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingSessionStatusBroadcast() {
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
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Trade Date
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trad Ses Event
     *
     * @return the value, or null when the protocol declares none for {@link #tradSesEventRaw()}
     */
    public TradSesEvent tradSesEvent() {
        return TradSesEvent.get(tradSesEventRaw());
    }

    /**
     * Trad Ses Event
     *
     * @return the value as it was sent
     */
    public short tradSesEventRaw() {
        return (short) (buffer.getByte(offset + TRAD_SES_EVENT_OFFSET) & 0xFF);
    }

    /**
     * Ref Appl Last Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer refApplLastMsgId() {
        refApplLastMsgIdView.wrap(buffer, offset + REF_APPL_LAST_MSG_ID_OFFSET, 16);
        return refApplLastMsgIdView;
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
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", tradeDate=").append(tradeDate());
        TradSesEvent tradSesEvent = tradSesEvent();
        if (tradSesEvent == null) {
            builder.append(", tradSesEvent=").append(tradSesEventRaw());
        }
        else {
            builder.append(", tradSesEvent=").append(tradSesEvent.name());
        }
        builder.append(", refApplLastMsgId=");
        Codec.appendHex(builder, buffer, offset + REF_APPL_LAST_MSG_ID_OFFSET, 16);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
