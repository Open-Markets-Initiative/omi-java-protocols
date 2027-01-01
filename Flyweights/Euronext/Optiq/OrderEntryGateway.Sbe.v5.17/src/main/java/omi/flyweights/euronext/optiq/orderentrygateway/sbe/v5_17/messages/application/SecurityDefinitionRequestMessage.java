package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_17.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_17.enums.StrategyCode;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_17.groups.StrategyLegsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_17.groups.StrategyLegsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_17.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_17.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_17.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_17.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_17.types.TextView;

/**
 * Represents the SecurityDefinitionRequestMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * SecurityDefinitionRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 35;

    /**
     * Where {@link #clMsgSeqNum()} starts, from the message's start.
     */
    public static final int CL_MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 12;

    /**
     * Where {@link #securityReqId()} starts, from the message's start.
     */
    public static final int SECURITY_REQ_ID_OFFSET = 20;

    /**
     * Where {@link #contractSymbolIndex()} starts, from the message's start.
     */
    public static final int CONTRACT_SYMBOL_INDEX_OFFSET = 28;

    /**
     * Where {@link #strategyCode()} starts, from the message's start.
     */
    public static final int STRATEGY_CODE_OFFSET = 32;

    /**
     * Where {@link #strategyLegsGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int STRATEGY_LEGS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 33;

    /**
     * Where {@link #strategyLegsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int STRATEGY_LEGS_GROUPS_NUM_IN_GROUP_OFFSET = 34;

    /**
     * Where {@link #strategyLegsGroup()} starts, from the message's start.
     */
    public static final int STRATEGY_LEGS_GROUP_OFFSET = 35;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final StrategyLegsGroupList strategyLegsGroupList = new StrategyLegsGroupList();

    private int strategyLegsGroupStart;

    private int strategyLegsGroupCount;

    private int strategyLegsGroupStride;

    private int strategyLegsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionRequestMessage() {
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

        at = STRATEGY_LEGS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = strategyLegsGroupsNumInGroup();
        stride = strategyLegsGroupsBlockLengthShort();
        if (stride < StrategyLegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Request Message states its Strategy Legs Group entries are " + stride + " bytes, fewer than the " + StrategyLegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        strategyLegsGroupStart = (int) at;
        strategyLegsGroupCount = (int) count;
        strategyLegsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        strategyLegsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * clMsgSeqNum
     *
     * @return the value
     */
    public long clMsgSeqNum() {
        return Codec.getIntLE(buffer, offset + CL_MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * securityReqID
     *
     * @return the value
     */
    public long securityReqId() {
        return Codec.getLongLE(buffer, offset + SECURITY_REQ_ID_OFFSET);
    }

    /**
     * contractSymbolIndex
     *
     * @return the value
     */
    public long contractSymbolIndex() {
        return Codec.getIntLE(buffer, offset + CONTRACT_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * strategyCode
     *
     * @return the value, or null when the protocol declares none for {@link #strategyCodeRaw()}
     */
    public StrategyCode strategyCode() {
        return StrategyCode.get(strategyCodeRaw());
    }

    /**
     * strategyCode
     *
     * @return the value as it was sent
     */
    public char strategyCodeRaw() {
        return (char) (buffer.getByte(offset + STRATEGY_CODE_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short strategyLegsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + STRATEGY_LEGS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short strategyLegsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + STRATEGY_LEGS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * StrategyLegs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #strategyLegsGroupsNumInGroup()} counts
     */
    public StrategyLegsGroupList strategyLegsGroup() {
        return strategyLegsGroupList.wrap(buffer, offset + strategyLegsGroupStart, strategyLegsGroupCount, strategyLegsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clMsgSeqNum=").append(clMsgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", securityReqId=").append(securityReqId());
        builder.append(", contractSymbolIndex=").append(contractSymbolIndex());
        StrategyCode strategyCode = strategyCode();
        if (strategyCode == null) {
            builder.append(", strategyCode=").append(strategyCodeRaw());
        }
        else {
            builder.append(", strategyCode=").append(strategyCode.name());
        }
        builder.append(", strategyLegsGroupsBlockLengthShort=").append(strategyLegsGroupsBlockLengthShort());
        builder.append(", strategyLegsGroupsNumInGroup=").append(strategyLegsGroupsNumInGroup());
        builder.append(", strategyLegsGroup=[");
        StrategyLegsGroupList entries = strategyLegsGroup();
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
