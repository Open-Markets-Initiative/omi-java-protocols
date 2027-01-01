package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.ContraTradingCapacity;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.LastLiquidityInd;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.OrdStatus;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.PositionEffect;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.Side;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.TradingCapacity;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.groups.PartiesGroupEntry;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.groups.PartiesGroupList;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Codec;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.DecodeException;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Message;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.TextView;

/**
 * Represents the ExecutionReportTradeMessage message from the Memo protocol.
 *
 * <p>
 * ExecutionReport_TradeMessage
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
    public static final int MINIMUM_BYTE_LENGTH = 101;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 8;

    /**
     * Where {@link #listSeqNo()} starts, from the message's start.
     */
    public static final int LIST_SEQ_NO_OFFSET = 28;

    /**
     * Where {@link #trdMatchId()} starts, from the message's start.
     */
    public static final int TRD_MATCH_ID_OFFSET = 29;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 37;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 45;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 46;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 54;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 55;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 59;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 67;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 71;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 75;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 83;

    /**
     * Where {@link #lastLiquidityInd()} starts, from the message's start.
     */
    public static final int LAST_LIQUIDITY_IND_OFFSET = 91;

    /**
     * Where {@link #lastMkt()} starts, from the message's start.
     */
    public static final int LAST_MKT_OFFSET = 92;

    /**
     * Where {@link #positionEffect()} starts, from the message's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 96;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 97;

    /**
     * Where {@link #contraTradingCapacity()} starts, from the message's start.
     */
    public static final int CONTRA_TRADING_CAPACITY_OFFSET = 98;

    /**
     * Where {@link #partiesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 99;

    /**
     * Where {@link #partiesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_NUM_IN_GROUP_OFFSET = 100;

    /**
     * Where {@link #partiesGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUP_OFFSET = 101;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView lastMktView = new TextView(4, (byte) '\u0000', false, true);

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
     * OrderID as assigned by the exchange.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Unique identifier of the order as assigned by the client.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Unique identifier for a single Quote within the collection. Note the ListSeqNo must be continuous starting with a value of 1 for the quote group.
     *
     * @return the value
     */
    public short listSeqNo() {
        return (short) (buffer.getByte(offset + LIST_SEQ_NO_OFFSET) & 0xFF);
    }

    /**
     * Identifier assigned to the Trade by the matching system.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long trdMatchId() {
        return Codec.getLongBE(buffer, offset + TRD_MATCH_ID_OFFSET);
    }

    /**
     * Identifier of execution message as assigned by the exchange. The ExecID can be correlated with the Memoir OrderID value.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongBE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * The status of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * The status of the order.
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityId() {
        return securityIdView.wrap(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityIdRaw() {
        return Codec.getLongBE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Side of the quote.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the quote.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Qty of original Trade
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntBE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of this (last) fill.
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongBE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Quantity open for further execution.
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntBE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity (e.g. number of contracts) filled.
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntBE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * The time at which the transaction occurred. UTC timestamp since epoch with nanosecond precision.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Whether the referenced order removed liquidity from or added liquidity to the MEMX book.
     *
     * @return the value, or null when the protocol declares none for {@link #lastLiquidityIndRaw()}
     */
    public LastLiquidityInd lastLiquidityInd() {
        return LastLiquidityInd.get(lastLiquidityIndRaw());
    }

    /**
     * Whether the referenced order removed liquidity from or added liquidity to the MEMX book.
     *
     * @return the value as it was sent
     */
    public short lastLiquidityIndRaw() {
        return (short) (buffer.getByte(offset + LAST_LIQUIDITY_IND_OFFSET) & 0xFF);
    }

    /**
     * Market of execution for last fill, or an indication of the market where an order was routed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lastMkt() {
        return lastMktView.wrap(buffer, offset + LAST_MKT_OFFSET);
    }

    /**
     * Market of execution for last fill, or an indication of the market where an order was routed.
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
     * Opening or closing a position.
     *
     * @return the value, or null when the protocol declares none for {@link #positionEffectRaw()}
     */
    public PositionEffect positionEffect() {
        return PositionEffect.get(positionEffectRaw());
    }

    /**
     * Opening or closing a position.
     *
     * @return the value as it was sent
     */
    public char positionEffectRaw() {
        return (char) (buffer.getByte(offset + POSITION_EFFECT_OFFSET) & 0xFF);
    }

    /**
     * Trading Capacity of allocation
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityRaw()}
     */
    public TradingCapacity tradingCapacity() {
        return TradingCapacity.get(tradingCapacityRaw());
    }

    /**
     * Trading Capacity of allocation
     *
     * @return the value as it was sent
     */
    public short tradingCapacityRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * TradingCapacity of the contra order. This field is provided for MEMX exchange executions. This field will not be provided for executions on remote exchanges.
     *
     * @return the value, or null when the protocol declares none for {@link #contraTradingCapacityRaw()}
     */
    public ContraTradingCapacity contraTradingCapacity() {
        return ContraTradingCapacity.get(contraTradingCapacityRaw());
    }

    /**
     * TradingCapacity of the contra order. This field is provided for MEMX exchange executions. This field will not be provided for executions on remote exchanges.
     *
     * @return the value as it was sent
     */
    public short contraTradingCapacityRaw() {
        return (short) (buffer.getByte(offset + CONTRA_TRADING_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short partiesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + PARTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short partiesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + PARTIES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Parties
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
        builder.append("orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clordid=").append(clordid());
        builder.append(", listSeqNo=").append(listSeqNo());
        builder.append(", trdMatchId=").append(Long.toUnsignedString(trdMatchId()));
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        builder.append(", securityId=").append(securityId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", lastQty=").append(lastQty());
        builder.append(", lastPx=").append(Long.toUnsignedString(lastPx()));
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", transactTime=").append(transactTime());
        LastLiquidityInd lastLiquidityInd = lastLiquidityInd();
        if (lastLiquidityInd == null) {
            builder.append(", lastLiquidityInd=").append(lastLiquidityIndRaw());
        }
        else {
            builder.append(", lastLiquidityInd=").append(lastLiquidityInd.name());
        }
        builder.append(", lastMkt=").append(lastMkt());
        PositionEffect positionEffect = positionEffect();
        if (positionEffect == null) {
            builder.append(", positionEffect=").append(positionEffectRaw());
        }
        else {
            builder.append(", positionEffect=").append(positionEffect.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        ContraTradingCapacity contraTradingCapacity = contraTradingCapacity();
        if (contraTradingCapacity == null) {
            builder.append(", contraTradingCapacity=").append(contraTradingCapacityRaw());
        }
        else {
            builder.append(", contraTradingCapacity=").append(contraTradingCapacity.name());
        }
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
