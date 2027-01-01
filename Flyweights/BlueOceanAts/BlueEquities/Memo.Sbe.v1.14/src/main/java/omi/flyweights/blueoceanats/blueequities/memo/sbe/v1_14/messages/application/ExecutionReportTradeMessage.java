package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application;

import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.LastLiquidityInd;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.OrdStatus;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.groups.PartiesGroupEntry;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.groups.PartiesGroupList;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Codec;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.DecodeException;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Message;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.TextView;

/**
 * Represents the ExecutionReportTradeMessage message from the Memo protocol.
 *
 * <p>
 * Unsolicited report of a trade, carrying all the data describing it
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Trade Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 89;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 16;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 32;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 40;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 41;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 45;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 6;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 53;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 57;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 61;

    /**
     * Where {@link #lastLiquidityInd()} starts, from the message's start.
     */
    public static final int LAST_LIQUIDITY_IND_OFFSET = 69;

    /**
     * Where {@link #lastMkt()} starts, from the message's start.
     */
    public static final int LAST_MKT_OFFSET = 70;

    /**
     * Where {@link #trdMatchingId()} starts, from the message's start.
     */
    public static final int TRD_MATCHING_ID_OFFSET = 74;

    /**
     * Where {@link #linkIdOptional()} starts, from the message's start.
     */
    public static final int LINK_ID_OPTIONAL_OFFSET = 82;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 86;

    /**
     * Where {@link #partiesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 87;

    /**
     * Where {@link #partiesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_NUM_IN_GROUP_OFFSET = 88;

    /**
     * Where {@link #partiesGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUP_OFFSET = 89;

    private final TextView clordidView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView lastMktView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView linkIdOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final PartiesGroupList partiesGroupList = new PartiesGroupList();

    private int partiesGroupStart;

    private int partiesGroupCount;

    private int partiesGroupStride;

    private int partiesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportTradeMessage() {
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

        at = PARTIES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = partiesGroupsNumInGroup();
        stride = partiesGroupsBlockLengthShort();
        if (stride < PartiesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Execution Report Trade Message states its Parties Group entries are " + stride + " bytes, fewer than the " + PartiesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        partiesGroupStart = (int) at;
        partiesGroupCount = (int) count;
        partiesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        partiesGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The time the message was sent, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Order Id as assigned by the exchange
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Unique identifier of the order as assigned by the client, unique within a single trading day
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Unique identifier of the execution message as assigned by the exchange, unique within a single trading day
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongBE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * The status of the order
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * The status of the order
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Quantity bought or sold on this last fill
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntBE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of this last fill, a signed mantissa scaled by a constant exponent of -6
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongBE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Quantity open for further execution
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntBE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity filled
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntBE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The time at which the transaction occurred, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Indicator denoting whether the referenced order removed liquidity from or added liquidity to the book
     *
     * @return the value, or null when the protocol declares none for {@link #lastLiquidityIndRaw()}
     */
    public LastLiquidityInd lastLiquidityInd() {
        return LastLiquidityInd.get(lastLiquidityIndRaw());
    }

    /**
     * Indicator denoting whether the referenced order removed liquidity from or added liquidity to the book
     *
     * @return the value as it was sent
     */
    public short lastLiquidityIndRaw() {
        return (short) (buffer.getByte(offset + LAST_LIQUIDITY_IND_OFFSET) & 0xFF);
    }

    /**
     * Market of execution for the last fill, or the market an order was routed to, as an Iso 10383 Mic
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lastMkt() {
        return lastMktView.wrap(buffer, offset + LAST_MKT_OFFSET);
    }

    /**
     * Market of execution for the last fill, or the market an order was routed to, as an Iso 10383 Mic
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long lastMktRaw() {
        return (Codec.getIntBE(buffer, offset + LAST_MKT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifier assigned to the trade by the matching system; filled on a best effort basis for executions routed to another exchange
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long trdMatchingId() {
        return Codec.getLongBE(buffer, offset + TRD_MATCHING_ID_OFFSET);
    }

    /**
     * A link identifier clients assign for their own order tracking
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView linkIdOptional() {
        return linkIdOptionalView.wrap(buffer, offset + LINK_ID_OPTIONAL_OFFSET);
    }

    /**
     * A link identifier clients assign for their own order tracking
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long linkIdOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + LINK_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Security listing tape indicator, A, B or C
     *
     * @return the character
     */
    public char securityGroup() {
        return (char) (buffer.getByte(offset + SECURITY_GROUP_OFFSET) & 0xFF);
    }

    /**
     * The total space reserved for a single repeating group entry
     *
     * @return the value
     */
    public short partiesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + PARTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * A counter representing the number of entries in the repeating group
     *
     * @return the value
     */
    public short partiesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + PARTIES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * One party identifier associated with the order
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #partiesGroupsNumInGroup()} counts
     */
    public PartiesGroupList partiesGroup() {
        return partiesGroupList.wrap(buffer, offset + partiesGroupStart, partiesGroupCount, partiesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clordid=").append(clordid());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        builder.append(", lastQty=").append(lastQty());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", transactTime=").append(transactTime());
        LastLiquidityInd lastLiquidityInd = lastLiquidityInd();
        if (lastLiquidityInd == null) {
            builder.append(", lastLiquidityInd=").append(lastLiquidityIndRaw());
        }
        else {
            builder.append(", lastLiquidityInd=").append(lastLiquidityInd.name());
        }
        builder.append(", lastMkt=").append(lastMkt());
        builder.append(", trdMatchingId=").append(Long.toUnsignedString(trdMatchingId()));
        builder.append(", linkIdOptional=").append(linkIdOptional());
        builder.append(", securityGroup=").append(securityGroup());
        builder.append(", partiesGroupsBlockLengthShort=").append(partiesGroupsBlockLengthShort());
        builder.append(", partiesGroupsNumInGroup=").append(partiesGroupsNumInGroup());
        builder.append(", partiesGroup=[");
        PartiesGroupList entries = partiesGroup();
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
