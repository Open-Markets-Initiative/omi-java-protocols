package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityRequestType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.CreateStrategyLegsGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.CreateStrategyLegsGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.DecodeException;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;

/**
 * Represents the SecurityDefinitionRequestCreateStrategyMessage message from the Bgw protocol.
 *
 * <p>
 * SecurityDefinitionRequest_CreateStrategyMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionRequestCreateStrategyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Request Create Strategy Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 24;

    /**
     * Where {@link #securityReqId()} starts, from the message's start.
     */
    public static final int SECURITY_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #securityRequestType()} starts, from the message's start.
     */
    public static final int SECURITY_REQUEST_TYPE_OFFSET = 4;

    /**
     * Where {@link #marketTypeId()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_ID_OFFSET = 5;

    /**
     * Where {@link #securitySubTypeOptional()} starts, from the message's start.
     */
    public static final int SECURITY_SUB_TYPE_OPTIONAL_OFFSET = 9;

    /**
     * Where {@link #productIdOptional()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OPTIONAL_OFFSET = 11;

    /**
     * Where {@link #startDate()} starts, from the message's start.
     */
    public static final int START_DATE_OFFSET = 15;

    /**
     * Where {@link #endDate()} starts, from the message's start.
     */
    public static final int END_DATE_OFFSET = 17;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 19;

    /**
     * Where {@link #createStrategyLegsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int CREATE_STRATEGY_LEGS_GROUPS_BLOCK_LENGTH_OFFSET = 20;

    /**
     * Where {@link #createStrategyLegsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int CREATE_STRATEGY_LEGS_GROUPS_NUM_IN_GROUP_OFFSET = 22;

    /**
     * Where {@link #createStrategyLegsGroup()} starts, from the message's start.
     */
    public static final int CREATE_STRATEGY_LEGS_GROUP_OFFSET = 24;

    private final CreateStrategyLegsGroupList createStrategyLegsGroupList = new CreateStrategyLegsGroupList();

    private int createStrategyLegsGroupStart;

    private int createStrategyLegsGroupCount;

    private int createStrategyLegsGroupStride;

    private int createStrategyLegsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionRequestCreateStrategyMessage() {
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

        at = CREATE_STRATEGY_LEGS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = createStrategyLegsGroupsNumInGroup();
        stride = createStrategyLegsGroupsBlockLength();
        if (stride < CreateStrategyLegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Request Create Strategy Message states its Create Strategy Legs Group entries are " + stride + " bytes, fewer than the " + CreateStrategyLegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        createStrategyLegsGroupStart = (int) at;
        createStrategyLegsGroupCount = (int) count;
        createStrategyLegsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        createStrategyLegsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * securityReqID
     *
     * @return the value
     */
    public int securityReqId() {
        return Codec.getIntLE(buffer, offset + SECURITY_REQ_ID_OFFSET);
    }

    /**
     * securityRequestType
     *
     * @return the value, or null when the protocol declares none for {@link #securityRequestTypeRaw()}
     */
    public SecurityRequestType securityRequestType() {
        return SecurityRequestType.get(securityRequestTypeRaw());
    }

    /**
     * securityRequestType
     *
     * @return the value as it was sent
     */
    public short securityRequestTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * marketTypeID
     *
     * @return the value
     */
    public int marketTypeId() {
        return Codec.getIntLE(buffer, offset + MARKET_TYPE_ID_OFFSET);
    }

    /**
     * securitySubType
     *
     * @return the value
     */
    public short securitySubTypeOptional() {
        return Codec.getShortLE(buffer, offset + SECURITY_SUB_TYPE_OPTIONAL_OFFSET);
    }

    /**
     * productID
     *
     * @return the value
     */
    public int productIdOptional() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OPTIONAL_OFFSET);
    }

    /**
     * startDate
     *
     * @return the value
     */
    public int startDate() {
        return Codec.getShortLE(buffer, offset + START_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * endDate
     *
     * @return the value
     */
    public int endDate() {
        return Codec.getShortLE(buffer, offset + END_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * securityType
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * securityType
     *
     * @return the value as it was sent
     */
    public short securityTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int createStrategyLegsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + CREATE_STRATEGY_LEGS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int createStrategyLegsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + CREATE_STRATEGY_LEGS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * noLegs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #createStrategyLegsGroupsNumInGroup()} counts
     */
    public CreateStrategyLegsGroupList createStrategyLegsGroup() {
        return createStrategyLegsGroupList.wrap(buffer, offset + createStrategyLegsGroupStart, createStrategyLegsGroupCount, createStrategyLegsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityReqId=").append(securityReqId());
        SecurityRequestType securityRequestType = securityRequestType();
        if (securityRequestType == null) {
            builder.append(", securityRequestType=").append(securityRequestTypeRaw());
        }
        else {
            builder.append(", securityRequestType=").append(securityRequestType.name());
        }
        builder.append(", marketTypeId=").append(marketTypeId());
        builder.append(", securitySubTypeOptional=").append(securitySubTypeOptional());
        builder.append(", productIdOptional=").append(productIdOptional());
        builder.append(", startDate=").append(startDate());
        builder.append(", endDate=").append(endDate());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", createStrategyLegsGroupsBlockLength=").append(createStrategyLegsGroupsBlockLength());
        builder.append(", createStrategyLegsGroupsNumInGroup=").append(createStrategyLegsGroupsNumInGroup());
        builder.append(", createStrategyLegsGroup=[");
        CreateStrategyLegsGroupList entries = createStrategyLegsGroup();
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
