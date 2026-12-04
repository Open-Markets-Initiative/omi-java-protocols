package omi.flyweights.eurex.t7.xti.fbe.v13_1.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.ApplSeqStatus;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.MatchingEngineStatus;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.T7EntryServiceRtmStatus;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.T7EntryServiceStatus;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.TradeManagerStatus;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.Message;

/**
 * Represents the ServiceAvailabilityBroadcast message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ServiceAvailabilityBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Service Availability Broadcast";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 10;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 14;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 15;

    /**
     * Where {@link #matchingEngineTradeDate()} starts, from the message's start.
     */
    public static final int MATCHING_ENGINE_TRADE_DATE_OFFSET = 18;

    /**
     * Where {@link #tradeManagerTradeDate()} starts, from the message's start.
     */
    public static final int TRADE_MANAGER_TRADE_DATE_OFFSET = 22;

    /**
     * Where {@link #applSeqTradeDate()} starts, from the message's start.
     */
    public static final int APPL_SEQ_TRADE_DATE_OFFSET = 26;

    /**
     * Where {@link #t7EntryServiceTradeDate()} starts, from the message's start.
     */
    public static final int T7_ENTRY_SERVICE_TRADE_DATE_OFFSET = 30;

    /**
     * Where {@link #t7EntryServiceRtmTradeDate()} starts, from the message's start.
     */
    public static final int T7_ENTRY_SERVICE_RTM_TRADE_DATE_OFFSET = 34;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 38;

    /**
     * Where {@link #matchingEngineStatus()} starts, from the message's start.
     */
    public static final int MATCHING_ENGINE_STATUS_OFFSET = 40;

    /**
     * Where {@link #tradeManagerStatus()} starts, from the message's start.
     */
    public static final int TRADE_MANAGER_STATUS_OFFSET = 41;

    /**
     * Where {@link #applSeqStatus()} starts, from the message's start.
     */
    public static final int APPL_SEQ_STATUS_OFFSET = 42;

    /**
     * Where {@link #t7EntryServiceStatus()} starts, from the message's start.
     */
    public static final int T7_ENTRY_SERVICE_STATUS_OFFSET = 43;

    /**
     * Where {@link #t7EntryServiceRtmStatus()} starts, from the message's start.
     */
    public static final int T7_ENTRY_SERVICE_RTM_STATUS_OFFSET = 44;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ServiceAvailabilityBroadcast() {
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
     * Matching Engine Trade Date
     *
     * @return the value
     */
    public long matchingEngineTradeDate() {
        return Codec.getIntLE(buffer, offset + MATCHING_ENGINE_TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Manager Trade Date
     *
     * @return the value
     */
    public long tradeManagerTradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_MANAGER_TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appl Seq Trade Date
     *
     * @return the value
     */
    public long applSeqTradeDate() {
        return Codec.getIntLE(buffer, offset + APPL_SEQ_TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * T 7 Entry Service Trade Date
     *
     * @return the value
     */
    public long t7EntryServiceTradeDate() {
        return Codec.getIntLE(buffer, offset + T7_ENTRY_SERVICE_TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * T 7 Entry Service Rtm Trade Date
     *
     * @return the value
     */
    public long t7EntryServiceRtmTradeDate() {
        return Codec.getIntLE(buffer, offset + T7_ENTRY_SERVICE_RTM_TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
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
     * Matching Engine Status
     *
     * @return the value, or null when the protocol declares none for {@link #matchingEngineStatusRaw()}
     */
    public MatchingEngineStatus matchingEngineStatus() {
        return MatchingEngineStatus.get(matchingEngineStatusRaw());
    }

    /**
     * Matching Engine Status
     *
     * @return the value as it was sent
     */
    public short matchingEngineStatusRaw() {
        return (short) (buffer.getByte(offset + MATCHING_ENGINE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Trade Manager Status
     *
     * @return the value, or null when the protocol declares none for {@link #tradeManagerStatusRaw()}
     */
    public TradeManagerStatus tradeManagerStatus() {
        return TradeManagerStatus.get(tradeManagerStatusRaw());
    }

    /**
     * Trade Manager Status
     *
     * @return the value as it was sent
     */
    public short tradeManagerStatusRaw() {
        return (short) (buffer.getByte(offset + TRADE_MANAGER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Appl Seq Status
     *
     * @return the value, or null when the protocol declares none for {@link #applSeqStatusRaw()}
     */
    public ApplSeqStatus applSeqStatus() {
        return ApplSeqStatus.get(applSeqStatusRaw());
    }

    /**
     * Appl Seq Status
     *
     * @return the value as it was sent
     */
    public short applSeqStatusRaw() {
        return (short) (buffer.getByte(offset + APPL_SEQ_STATUS_OFFSET) & 0xFF);
    }

    /**
     * T 7 Entry Service Status
     *
     * @return the value, or null when the protocol declares none for {@link #t7EntryServiceStatusRaw()}
     */
    public T7EntryServiceStatus t7EntryServiceStatus() {
        return T7EntryServiceStatus.get(t7EntryServiceStatusRaw());
    }

    /**
     * T 7 Entry Service Status
     *
     * @return the value as it was sent
     */
    public short t7EntryServiceStatusRaw() {
        return (short) (buffer.getByte(offset + T7_ENTRY_SERVICE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * T 7 Entry Service Rtm Status
     *
     * @return the value, or null when the protocol declares none for {@link #t7EntryServiceRtmStatusRaw()}
     */
    public T7EntryServiceRtmStatus t7EntryServiceRtmStatus() {
        return T7EntryServiceRtmStatus.get(t7EntryServiceRtmStatusRaw());
    }

    /**
     * T 7 Entry Service Rtm Status
     *
     * @return the value as it was sent
     */
    public short t7EntryServiceRtmStatusRaw() {
        return (short) (buffer.getByte(offset + T7_ENTRY_SERVICE_RTM_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", applSubId=").append(applSubId());
        ApplId applId = applId();
        if (applId == null) {
            builder.append(", applId=").append(applIdRaw());
        }
        else {
            builder.append(", applId=").append(applId.name());
        }
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", matchingEngineTradeDate=").append(matchingEngineTradeDate());
        builder.append(", tradeManagerTradeDate=").append(tradeManagerTradeDate());
        builder.append(", applSeqTradeDate=").append(applSeqTradeDate());
        builder.append(", t7EntryServiceTradeDate=").append(t7EntryServiceTradeDate());
        builder.append(", t7EntryServiceRtmTradeDate=").append(t7EntryServiceRtmTradeDate());
        builder.append(", partitionId=").append(partitionId());
        MatchingEngineStatus matchingEngineStatus = matchingEngineStatus();
        if (matchingEngineStatus == null) {
            builder.append(", matchingEngineStatus=").append(matchingEngineStatusRaw());
        }
        else {
            builder.append(", matchingEngineStatus=").append(matchingEngineStatus.name());
        }
        TradeManagerStatus tradeManagerStatus = tradeManagerStatus();
        if (tradeManagerStatus == null) {
            builder.append(", tradeManagerStatus=").append(tradeManagerStatusRaw());
        }
        else {
            builder.append(", tradeManagerStatus=").append(tradeManagerStatus.name());
        }
        ApplSeqStatus applSeqStatus = applSeqStatus();
        if (applSeqStatus == null) {
            builder.append(", applSeqStatus=").append(applSeqStatusRaw());
        }
        else {
            builder.append(", applSeqStatus=").append(applSeqStatus.name());
        }
        T7EntryServiceStatus t7EntryServiceStatus = t7EntryServiceStatus();
        if (t7EntryServiceStatus == null) {
            builder.append(", t7EntryServiceStatus=").append(t7EntryServiceStatusRaw());
        }
        else {
            builder.append(", t7EntryServiceStatus=").append(t7EntryServiceStatus.name());
        }
        T7EntryServiceRtmStatus t7EntryServiceRtmStatus = t7EntryServiceRtmStatus();
        if (t7EntryServiceRtmStatus == null) {
            builder.append(", t7EntryServiceRtmStatus=").append(t7EntryServiceRtmStatusRaw());
        }
        else {
            builder.append(", t7EntryServiceRtmStatus=").append(t7EntryServiceRtmStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
