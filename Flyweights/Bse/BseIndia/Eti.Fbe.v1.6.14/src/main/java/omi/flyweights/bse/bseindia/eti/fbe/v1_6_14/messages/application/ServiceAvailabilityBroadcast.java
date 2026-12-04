package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplId;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplSeqStatus;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.LastFragment;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.MatchingEngineStatus;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.TradeManagerStatus;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;

/**
 * Represents the ServiceAvailabilityBroadcast message from the Eti protocol.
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
    public static final int BYTE_LENGTH = 42;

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
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 30;

    /**
     * Where {@link #matchingEngineStatus()} starts, from the message's start.
     */
    public static final int MATCHING_ENGINE_STATUS_OFFSET = 32;

    /**
     * Where {@link #tradeManagerStatus()} starts, from the message's start.
     */
    public static final int TRADE_MANAGER_STATUS_OFFSET = 33;

    /**
     * Where {@link #applSeqStatus()} starts, from the message's start.
     */
    public static final int APPL_SEQ_STATUS_OFFSET = 34;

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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
