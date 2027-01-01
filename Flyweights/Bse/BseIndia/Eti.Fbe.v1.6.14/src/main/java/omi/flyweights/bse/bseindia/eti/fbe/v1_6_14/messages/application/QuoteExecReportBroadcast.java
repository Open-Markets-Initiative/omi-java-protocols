package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplId;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplResendFlag;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.LastFragment;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.StpcFlag;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.QuoteEventGrpCompEntry;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.QuoteEventGrpCompList;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the QuoteExecReportBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteExecReportBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Exec Report Broadcast";

    /**
     * The least length of the message in bytes, with no Quote Event Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 66;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 18;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 22;

    /**
     * Where {@link #applMsgId()} starts, from the message's start.
     */
    public static final int APPL_MSG_ID_OFFSET = 24;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 40;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 41;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 42;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 50;

    /**
     * Where {@link #noQuoteEvents()} starts, from the message's start.
     */
    public static final int NO_QUOTE_EVENTS_OFFSET = 58;

    /**
     * Where {@link #stpcFlag()} starts, from the message's start.
     */
    public static final int STPC_FLAG_OFFSET = 59;

    /**
     * Where {@link #quoteEventGrpComp()} starts, from the message's start.
     */
    public static final int QUOTE_EVENT_GRP_COMP_OFFSET = 66;

    private final UnsafeBuffer applMsgIdView = new UnsafeBuffer(new byte[0]);

    private final QuoteEventGrpCompList quoteEventGrpCompList = new QuoteEventGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteExecReportBroadcast() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Quote Event Grp Comp entries as {@link #noQuoteEvents()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = QUOTE_EVENT_GRP_COMP_OFFSET + (long) noQuoteEvents() * QuoteEventGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * No Quote Events
     *
     * @return the value
     */
    public short noQuoteEvents() {
        return (short) (buffer.getByte(offset + NO_QUOTE_EVENTS_OFFSET) & 0xFF);
    }

    /**
     * Stpc Flag
     *
     * @return the value, or null when the protocol declares none for {@link #stpcFlagRaw()}
     */
    public StpcFlag stpcFlag() {
        return StpcFlag.get(stpcFlagRaw());
    }

    /**
     * Stpc Flag
     *
     * @return the value as it was sent
     */
    public short stpcFlagRaw() {
        return (short) (buffer.getByte(offset + STPC_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Quote Event Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noQuoteEvents()} counts
     */
    public QuoteEventGrpCompList quoteEventGrpComp() {
        return quoteEventGrpCompList.wrap(buffer, offset + QUOTE_EVENT_GRP_COMP_OFFSET, (int) noQuoteEvents());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trdRegTsTimeOut=").append(trdRegTsTimeOut());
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
        builder.append(", noQuoteEvents=").append(noQuoteEvents());
        StpcFlag stpcFlag = stpcFlag();
        if (stpcFlag == null) {
            builder.append(", stpcFlag=").append(stpcFlagRaw());
        }
        else {
            builder.append(", stpcFlag=").append(stpcFlag.name());
        }
        builder.append(", quoteEventGrpComp=[");
        QuoteEventGrpCompList entries = quoteEventGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
