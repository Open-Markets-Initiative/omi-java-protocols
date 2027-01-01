package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.groups.LimitIndicatorsGroupEntry;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.groups.LimitIndicatorsGroupList;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.TextView;

/**
 * Represents the LimitResponseMessage message from the FixApi protocol.
 *
 * <p>
 * LimitResponseMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LimitResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Limit Response Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 3;

    /**
     * Where {@link #limitIndicatorsGroupsBlockLengthUint()} starts, from the message's start.
     */
    public static final int LIMIT_INDICATORS_GROUPS_BLOCK_LENGTH_UINT_OFFSET = 0;

    /**
     * Where {@link #limitIndicatorsGroupsNumInGroupUint()} starts, from the message's start.
     */
    public static final int LIMIT_INDICATORS_GROUPS_NUM_IN_GROUP_UINT_OFFSET = 1;

    /**
     * Where {@link #limitIndicatorsGroup()} starts, from the message's start.
     */
    public static final int LIMIT_INDICATORS_GROUP_OFFSET = 2;

    private final TextView reqIdDataView = new TextView(0, (byte) ' ', false, false);

    private final LimitIndicatorsGroupList limitIndicatorsGroupList = new LimitIndicatorsGroupList();

    private int limitIndicatorsGroupStart;

    private int limitIndicatorsGroupCount;

    private int limitIndicatorsGroupStride;

    private int limitIndicatorsGroupEnd;

    private int reqIdDataStart;

    private int reqIdDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LimitResponseMessage() {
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

        at = LIMIT_INDICATORS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = limitIndicatorsGroupsNumInGroupUint();
        stride = limitIndicatorsGroupsBlockLengthUint();
        if (stride < LimitIndicatorsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Limit Response Message states its Limit Indicators Group entries are " + stride + " bytes, fewer than the " + LimitIndicatorsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        limitIndicatorsGroupStart = (int) at;
        limitIndicatorsGroupCount = (int) count;
        limitIndicatorsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        limitIndicatorsGroupEnd = (int) at;

        at = limitIndicatorsGroupEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = reqIdReqIdLength();
        if (count < 0) {
            throw new DecodeException("Limit Response Message states a Req Id Data of " + count + " bytes");
        }
        reqIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        reqIdDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short limitIndicatorsGroupsBlockLengthUint() {
        return (short) (buffer.getByte(offset + LIMIT_INDICATORS_GROUPS_BLOCK_LENGTH_UINT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short limitIndicatorsGroupsNumInGroupUint() {
        return (short) (buffer.getByte(offset + LIMIT_INDICATORS_GROUPS_NUM_IN_GROUP_UINT_OFFSET) & 0xFF);
    }

    /**
     * Req Id Length
     *
     * @return the value
     */
    public short reqIdReqIdLength() {
        return (short) (buffer.getByte(offset + offsetOfReqIdReqIdLength()) & 0xFF);
    }

    private int offsetOfReqIdReqIdLength() {
        return limitIndicatorsGroupEnd;
    }

    /**
     * Req Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView reqIdData() {
        return reqIdDataView.wrap(buffer, offset + offsetOfReqIdData(), reqIdDataEnd - reqIdDataStart);
    }

    private int offsetOfReqIdData() {
        return limitIndicatorsGroupEnd + 1;
    }

    /**
     * LimitIndicators
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #limitIndicatorsGroupsNumInGroupUint()} counts
     */
    public LimitIndicatorsGroupList limitIndicatorsGroup() {
        return limitIndicatorsGroupList.wrap(buffer, offset + limitIndicatorsGroupStart, limitIndicatorsGroupCount, limitIndicatorsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("limitIndicatorsGroupsBlockLengthUint=").append(limitIndicatorsGroupsBlockLengthUint());
        builder.append(", limitIndicatorsGroupsNumInGroupUint=").append(limitIndicatorsGroupsNumInGroupUint());
        builder.append(", reqIdReqIdLength=").append(reqIdReqIdLength());
        builder.append(", reqIdData=").append(reqIdData());
        builder.append(", limitIndicatorsGroup=[");
        LimitIndicatorsGroupList entries = limitIndicatorsGroup();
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
