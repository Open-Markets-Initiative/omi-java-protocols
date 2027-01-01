package omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.messages.application;

import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.enums.MdReqIdStatus;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.enums.SubscriptionReqType;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.groups.RequestAckRelatedSymbolGroupEntry;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.groups.RequestAckRelatedSymbolGroupList;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.groups.RequestAckSecurityGroupEntry;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.groups.RequestAckSecurityGroupList;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Codec;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.DecodeException;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Flyweight;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Message;

/**
 * Represents the RequestAck message from the SessionMgmt protocol.
 *
 * <p>
 * RequestAck
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RequestAck extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Request Ack";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 12;

    /**
     * Where {@link #mdReqId()} starts, from the message's start.
     */
    public static final int MD_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #subscriptionReqType()} starts, from the message's start.
     */
    public static final int SUBSCRIPTION_REQ_TYPE_OFFSET = 4;

    /**
     * Where {@link #mdReqIdStatus()} starts, from the message's start.
     */
    public static final int MD_REQ_ID_STATUS_OFFSET = 5;

    /**
     * Where {@link #requestAckSecurityGroupsBlockLength()} starts, from the message's start.
     */
    public static final int REQUEST_ACK_SECURITY_GROUPS_BLOCK_LENGTH_OFFSET = 6;

    /**
     * Where {@link #requestAckSecurityGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int REQUEST_ACK_SECURITY_GROUPS_NUM_IN_GROUP_OFFSET = 8;

    /**
     * Where {@link #requestAckSecurityGroup()} starts, from the message's start.
     */
    public static final int REQUEST_ACK_SECURITY_GROUP_OFFSET = 9;

    private final RequestAckSecurityGroupList requestAckSecurityGroupList = new RequestAckSecurityGroupList();

    private final RequestAckRelatedSymbolGroupList requestAckRelatedSymbolGroupList = new RequestAckRelatedSymbolGroupList();

    private int requestAckSecurityGroupStart;

    private int requestAckSecurityGroupCount;

    private int requestAckSecurityGroupStride;

    private int requestAckSecurityGroupEnd;

    private int requestAckRelatedSymbolGroupStart;

    private int requestAckRelatedSymbolGroupCount;

    private int requestAckRelatedSymbolGroupStride;

    private int requestAckRelatedSymbolGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RequestAck() {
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

        at = REQUEST_ACK_SECURITY_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = requestAckSecurityGroupsNumInGroup();
        stride = requestAckSecurityGroupsBlockLength();
        if (stride < RequestAckSecurityGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Request Ack states its Request Ack Security Group entries are " + stride + " bytes, fewer than the " + RequestAckSecurityGroupEntry.BYTE_LENGTH + " this library reads");
        }
        requestAckSecurityGroupStart = (int) at;
        requestAckSecurityGroupCount = (int) count;
        requestAckSecurityGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        requestAckSecurityGroupEnd = (int) at;

        at = requestAckSecurityGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = requestAckRelatedSymbolGroupsNumInGroup();
        stride = requestAckRelatedSymbolGroupsBlockLength();
        if (stride < RequestAckRelatedSymbolGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Request Ack states its Request Ack Related Symbol Group entries are " + stride + " bytes, fewer than the " + RequestAckRelatedSymbolGroupEntry.BYTE_LENGTH + " this library reads");
        }
        requestAckRelatedSymbolGroupStart = (int) at;
        requestAckRelatedSymbolGroupCount = (int) count;
        requestAckRelatedSymbolGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        requestAckRelatedSymbolGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Unique identifier for Market Data Request. Must be unique per session so it can be referenced in Request Ack or Request Reject responses from the exchange
     *
     * @return the value
     */
    public long mdReqId() {
        return Codec.getIntLE(buffer, offset + MD_REQ_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Subscription Request Type indicates to the type of response expected
     *
     * @return the value, or null when the protocol declares none for {@link #subscriptionReqTypeRaw()}
     */
    public SubscriptionReqType subscriptionReqType() {
        return SubscriptionReqType.get(subscriptionReqTypeRaw());
    }

    /**
     * Subscription Request Type indicates to the type of response expected
     *
     * @return the value as it was sent
     */
    public short subscriptionReqTypeRaw() {
        return (short) (buffer.getByte(offset + SUBSCRIPTION_REQ_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Status of the request acknowledgement
     *
     * @return the value, or null when the protocol declares none for {@link #mdReqIdStatusRaw()}
     */
    public MdReqIdStatus mdReqIdStatus() {
        return MdReqIdStatus.get(mdReqIdStatusRaw());
    }

    /**
     * Status of the request acknowledgement
     *
     * @return the value as it was sent
     */
    public short mdReqIdStatusRaw() {
        return (short) (buffer.getByte(offset + MD_REQ_ID_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int requestAckSecurityGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + REQUEST_ACK_SECURITY_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short requestAckSecurityGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + REQUEST_ACK_SECURITY_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int requestAckRelatedSymbolGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfRequestAckRelatedSymbolGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfRequestAckRelatedSymbolGroupsBlockLength() {
        return requestAckSecurityGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short requestAckRelatedSymbolGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfRequestAckRelatedSymbolGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfRequestAckRelatedSymbolGroupsNumInGroup() {
        return requestAckSecurityGroupEnd + 2;
    }

    /**
     * Number of SecurityGroups acknowledged
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #requestAckSecurityGroupsNumInGroup()} counts
     */
    public RequestAckSecurityGroupList requestAckSecurityGroup() {
        return requestAckSecurityGroupList.wrap(buffer, offset + requestAckSecurityGroupStart, requestAckSecurityGroupCount, requestAckSecurityGroupStride);
    }

    /**
     * Number of securities acknowledged
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #requestAckRelatedSymbolGroupsNumInGroup()} counts
     */
    public RequestAckRelatedSymbolGroupList requestAckRelatedSymbolGroup() {
        return requestAckRelatedSymbolGroupList.wrap(buffer, offset + requestAckRelatedSymbolGroupStart, requestAckRelatedSymbolGroupCount, requestAckRelatedSymbolGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdReqId=").append(mdReqId());
        SubscriptionReqType subscriptionReqType = subscriptionReqType();
        if (subscriptionReqType == null) {
            builder.append(", subscriptionReqType=").append(subscriptionReqTypeRaw());
        }
        else {
            builder.append(", subscriptionReqType=").append(subscriptionReqType.name());
        }
        MdReqIdStatus mdReqIdStatus = mdReqIdStatus();
        if (mdReqIdStatus == null) {
            builder.append(", mdReqIdStatus=").append(mdReqIdStatusRaw());
        }
        else {
            builder.append(", mdReqIdStatus=").append(mdReqIdStatus.name());
        }
        builder.append(", requestAckSecurityGroupsBlockLength=").append(requestAckSecurityGroupsBlockLength());
        builder.append(", requestAckSecurityGroupsNumInGroup=").append(requestAckSecurityGroupsNumInGroup());
        builder.append(", requestAckRelatedSymbolGroupsBlockLength=").append(requestAckRelatedSymbolGroupsBlockLength());
        builder.append(", requestAckRelatedSymbolGroupsNumInGroup=").append(requestAckRelatedSymbolGroupsNumInGroup());
        builder.append(", requestAckSecurityGroup=[");
        RequestAckSecurityGroupList entries = requestAckSecurityGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", requestAckRelatedSymbolGroup=[");
        RequestAckRelatedSymbolGroupList entries1 = requestAckRelatedSymbolGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
