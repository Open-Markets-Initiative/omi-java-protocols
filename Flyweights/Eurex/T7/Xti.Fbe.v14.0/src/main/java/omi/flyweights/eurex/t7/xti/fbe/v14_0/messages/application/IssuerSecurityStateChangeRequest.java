package omi.flyweights.eurex.t7.xti.fbe.v14_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v14_0.enums.SecurityStatus;
import omi.flyweights.eurex.t7.xti.fbe.v14_0.enums.SoldOutIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v14_0.groups.SecurityStatusEventGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v14_0.groups.SecurityStatusEventGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v14_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v14_0.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v14_0.types.TextView;

/**
 * Represents the IssuerSecurityStateChangeRequest message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IssuerSecurityStateChangeRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Issuer Security State Change Request";

    /**
     * The least length of the message in bytes, with no Security Status Event Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 42;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 18;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 26;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 34;

    /**
     * Where {@link #noEvents()} starts, from the message's start.
     */
    public static final int NO_EVENTS_OFFSET = 38;

    /**
     * Where {@link #securityStatus()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_OFFSET = 39;

    /**
     * Where {@link #soldOutIndicator()} starts, from the message's start.
     */
    public static final int SOLD_OUT_INDICATOR_OFFSET = 40;

    /**
     * Where {@link #securityStatusEventGrpComp()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_EVENT_GRP_COMP_OFFSET = 42;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final SecurityStatusEventGrpCompList securityStatusEventGrpCompList = new SecurityStatusEventGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IssuerSecurityStateChangeRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Security Status Event Grp Comp entries as {@link #noEvents()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = SECURITY_STATUS_EVENT_GRP_COMP_OFFSET + (long) noEvents() * SecurityStatusEventGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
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
     * No Events
     *
     * @return the value
     */
    public short noEvents() {
        return (short) (buffer.getByte(offset + NO_EVENTS_OFFSET) & 0xFF);
    }

    /**
     * Security Status
     *
     * @return the value, or null when the protocol declares none for {@link #securityStatusRaw()}
     */
    public SecurityStatus securityStatus() {
        return SecurityStatus.get(securityStatusRaw());
    }

    /**
     * Security Status
     *
     * @return the value as it was sent
     */
    public short securityStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Sold Out Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #soldOutIndicatorRaw()}
     */
    public SoldOutIndicator soldOutIndicator() {
        return SoldOutIndicator.get(soldOutIndicatorRaw());
    }

    /**
     * Sold Out Indicator
     *
     * @return the value as it was sent
     */
    public short soldOutIndicatorRaw() {
        return (short) (buffer.getByte(offset + SOLD_OUT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Security Status Event Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noEvents()} counts
     */
    public SecurityStatusEventGrpCompList securityStatusEventGrpComp() {
        return securityStatusEventGrpCompList.wrap(buffer, offset + SECURITY_STATUS_EVENT_GRP_COMP_OFFSET, (int) noEvents());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", securityId=").append(securityId());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", noEvents=").append(noEvents());
        SecurityStatus securityStatus = securityStatus();
        if (securityStatus == null) {
            builder.append(", securityStatus=").append(securityStatusRaw());
        }
        else {
            builder.append(", securityStatus=").append(securityStatus.name());
        }
        SoldOutIndicator soldOutIndicator = soldOutIndicator();
        if (soldOutIndicator == null) {
            builder.append(", soldOutIndicator=").append(soldOutIndicatorRaw());
        }
        else {
            builder.append(", soldOutIndicator=").append(soldOutIndicator.name());
        }
        builder.append(", securityStatusEventGrpComp=[");
        SecurityStatusEventGrpCompList entries = securityStatusEventGrpComp();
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
