package omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.messages.application;

import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.enums.SubscriptionReqType;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.groups.RelatedSymbolGroupEntry;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.groups.RelatedSymbolGroupList;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.groups.RequestedSecurityGroupEntry;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.groups.RequestedSecurityGroupList;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Codec;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.DecodeException;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Flyweight;
import omi.flyweights.cme.globex.sessionmgmt.sbe.v0_2.types.Message;

/**
 * Represents the SecurityStatusRequest message from the SessionMgmt protocol.
 *
 * <p>
 * SecurityStatusRequest
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityStatusRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Status Request";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 11;

    /**
     * Where {@link #mdReqId()} starts, from the message's start.
     */
    public static final int MD_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #subscriptionReqType()} starts, from the message's start.
     */
    public static final int SUBSCRIPTION_REQ_TYPE_OFFSET = 4;

    /**
     * Where {@link #requestedSecurityGroupsBlockLength()} starts, from the message's start.
     */
    public static final int REQUESTED_SECURITY_GROUPS_BLOCK_LENGTH_OFFSET = 5;

    /**
     * Where {@link #requestedSecurityGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int REQUESTED_SECURITY_GROUPS_NUM_IN_GROUP_OFFSET = 7;

    /**
     * Where {@link #requestedSecurityGroup()} starts, from the message's start.
     */
    public static final int REQUESTED_SECURITY_GROUP_OFFSET = 8;

    private final RequestedSecurityGroupList requestedSecurityGroupList = new RequestedSecurityGroupList();

    private final RelatedSymbolGroupList relatedSymbolGroupList = new RelatedSymbolGroupList();

    private int requestedSecurityGroupStart;

    private int requestedSecurityGroupCount;

    private int requestedSecurityGroupStride;

    private int requestedSecurityGroupEnd;

    private int relatedSymbolGroupStart;

    private int relatedSymbolGroupCount;

    private int relatedSymbolGroupStride;

    private int relatedSymbolGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityStatusRequest() {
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

        at = REQUESTED_SECURITY_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = requestedSecurityGroupsNumInGroup();
        stride = requestedSecurityGroupsBlockLength();
        if (stride < RequestedSecurityGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Status Request states its Requested Security Group entries are " + stride + " bytes, fewer than the " + RequestedSecurityGroupEntry.BYTE_LENGTH + " this library reads");
        }
        requestedSecurityGroupStart = (int) at;
        requestedSecurityGroupCount = (int) count;
        requestedSecurityGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        requestedSecurityGroupEnd = (int) at;

        at = requestedSecurityGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = relatedSymbolGroupsNumInGroup();
        stride = relatedSymbolGroupsBlockLength();
        if (stride < RelatedSymbolGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Status Request states its Related Symbol Group entries are " + stride + " bytes, fewer than the " + RelatedSymbolGroupEntry.BYTE_LENGTH + " this library reads");
        }
        relatedSymbolGroupStart = (int) at;
        relatedSymbolGroupCount = (int) count;
        relatedSymbolGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        relatedSymbolGroupEnd = (int) at;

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
     * Block Length
     *
     * @return the value
     */
    public int requestedSecurityGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + REQUESTED_SECURITY_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short requestedSecurityGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + REQUESTED_SECURITY_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int relatedSymbolGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfRelatedSymbolGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfRelatedSymbolGroupsBlockLength() {
        return requestedSecurityGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short relatedSymbolGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfRelatedSymbolGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfRelatedSymbolGroupsNumInGroup() {
        return requestedSecurityGroupEnd + 2;
    }

    /**
     * Number of SecurityGroups specified in subscription request. Should be equal 0, when subscription is requested for all groups on the segment or individual Security IDs are listed in the criteria for subscription
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #requestedSecurityGroupsNumInGroup()} counts
     */
    public RequestedSecurityGroupList requestedSecurityGroup() {
        return requestedSecurityGroupList.wrap(buffer, offset + requestedSecurityGroupStart, requestedSecurityGroupCount, requestedSecurityGroupStride);
    }

    /**
     * Number of instruments requested. When NoSecurityGroups &gt; 0 specified in the request, the NoRelatedSym should be equal 0
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #relatedSymbolGroupsNumInGroup()} counts
     */
    public RelatedSymbolGroupList relatedSymbolGroup() {
        return relatedSymbolGroupList.wrap(buffer, offset + relatedSymbolGroupStart, relatedSymbolGroupCount, relatedSymbolGroupStride);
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
        builder.append(", requestedSecurityGroupsBlockLength=").append(requestedSecurityGroupsBlockLength());
        builder.append(", requestedSecurityGroupsNumInGroup=").append(requestedSecurityGroupsNumInGroup());
        builder.append(", relatedSymbolGroupsBlockLength=").append(relatedSymbolGroupsBlockLength());
        builder.append(", relatedSymbolGroupsNumInGroup=").append(relatedSymbolGroupsNumInGroup());
        builder.append(", requestedSecurityGroup=[");
        RequestedSecurityGroupList entries = requestedSecurityGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", relatedSymbolGroup=[");
        RelatedSymbolGroupList entries1 = relatedSymbolGroup();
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
