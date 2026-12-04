package omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.ApplId;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.LastFragment;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.SessionRejectReason;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Message;

/**
 * Represents the OrderRejectNotification message from the Edci protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderRejectNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Reject Notification";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #applSeqNum()} starts, from the message's start.
     */
    public static final int APPL_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #partyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int PARTY_ID_EXECUTING_UNIT_OFFSET = 18;

    /**
     * Where {@link #partyIdGroup()} starts, from the message's start.
     */
    public static final int PARTY_ID_GROUP_OFFSET = 22;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 26;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 28;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 29;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 30;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 34;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 42;

    /**
     * Where {@link #partyIdEnteringTrader()} starts, from the message's start.
     */
    public static final int PARTY_ID_ENTERING_TRADER_OFFSET = 46;

    /**
     * Where {@link #partyIdEnteringUnit()} starts, from the message's start.
     */
    public static final int PARTY_ID_ENTERING_UNIT_OFFSET = 50;

    /**
     * Where {@link #sessionRejectReason()} starts, from the message's start.
     */
    public static final int SESSION_REJECT_REASON_OFFSET = 54;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderRejectNotification() {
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
     * Appl Seq Num
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applSeqNum() {
        return Codec.getLongLE(buffer, offset + APPL_SEQ_NUM_OFFSET);
    }

    /**
     * Party Id Executing Unit
     *
     * @return the value
     */
    public long partyIdExecutingUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_EXECUTING_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Group
     *
     * @return the value
     */
    public long partyIdGroup() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_GROUP_OFFSET) & 0xFFFFFFFFL;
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
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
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
     * Party Id Entering Trader
     *
     * @return the value
     */
    public long partyIdEnteringTrader() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_ENTERING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Entering Unit
     *
     * @return the value
     */
    public long partyIdEnteringUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_ENTERING_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Session Reject Reason
     *
     * @return the value, or null when the protocol declares none for {@link #sessionRejectReasonRaw()}
     */
    public SessionRejectReason sessionRejectReason() {
        return SessionRejectReason.get(sessionRejectReasonRaw());
    }

    /**
     * Session Reject Reason
     *
     * @return the value as it was sent
     */
    public long sessionRejectReasonRaw() {
        return Codec.getIntLE(buffer, offset + SESSION_REJECT_REASON_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", applSeqNum=").append(Long.toUnsignedString(applSeqNum()));
        builder.append(", partyIdExecutingUnit=").append(partyIdExecutingUnit());
        builder.append(", partyIdGroup=").append(partyIdGroup());
        builder.append(", partitionId=").append(partitionId());
        ApplResendFlag applResendFlag = applResendFlag();
        if (applResendFlag == null) {
            builder.append(", applResendFlag=").append(applResendFlagRaw());
        }
        else {
            builder.append(", applResendFlag=").append(applResendFlag.name());
        }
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
        builder.append(", securityId=").append(securityId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", partyIdEnteringTrader=").append(partyIdEnteringTrader());
        builder.append(", partyIdEnteringUnit=").append(partyIdEnteringUnit());
        SessionRejectReason sessionRejectReason = sessionRejectReason();
        if (sessionRejectReason == null) {
            builder.append(", sessionRejectReason=").append(sessionRejectReasonRaw());
        }
        else {
            builder.append(", sessionRejectReason=").append(sessionRejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
