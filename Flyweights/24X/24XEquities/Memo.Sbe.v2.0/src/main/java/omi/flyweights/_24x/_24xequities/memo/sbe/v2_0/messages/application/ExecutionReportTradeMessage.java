package omi.flyweights._24x._24xequities.memo.sbe.v2_0.messages.application;

import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.AuctionType;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.LastLiquidityInd;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.OrdStatus;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.groups.PartiesGroupEntry;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.groups.PartiesGroupList;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.types.Codec;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.types.DecodeException;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.types.Flyweight;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.types.Message;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.types.TextView;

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
    public static final int MINIMUM_BYTE_LENGTH = 100;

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
     * Where {@link #executionDetails()} starts, from the message's start.
     */
    public static final int EXECUTION_DETAILS_OFFSET = 87;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 89;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 90;

    /**
     * Where {@link #partiesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 98;

    /**
     * Where {@link #partiesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_NUM_IN_GROUP_OFFSET = 99;

    /**
     * Where {@link #partiesGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUP_OFFSET = 100;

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
     * SendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * OrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * ClOrdID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * ExecID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongBE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * OrdStatus
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * OrdStatus
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * LastQty
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntBE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * LastPx
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongBE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * LeavesQty
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntBE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CumQty
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntBE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * TransactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * LastLiquidityInd
     *
     * @return the value, or null when the protocol declares none for {@link #lastLiquidityIndRaw()}
     */
    public LastLiquidityInd lastLiquidityInd() {
        return LastLiquidityInd.get(lastLiquidityIndRaw());
    }

    /**
     * LastLiquidityInd
     *
     * @return the value as it was sent
     */
    public short lastLiquidityIndRaw() {
        return (short) (buffer.getByte(offset + LAST_LIQUIDITY_IND_OFFSET) & 0xFF);
    }

    /**
     * LastMkt
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lastMkt() {
        return lastMktView.wrap(buffer, offset + LAST_MKT_OFFSET);
    }

    /**
     * LastMkt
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
     * TrdMatchingID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long trdMatchingId() {
        return Codec.getLongBE(buffer, offset + TRD_MATCHING_ID_OFFSET);
    }

    /**
     * LnkID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView linkIdOptional() {
        return linkIdOptionalView.wrap(buffer, offset + LINK_ID_OPTIONAL_OFFSET);
    }

    /**
     * LnkID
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
     * SecurityGroup
     *
     * @return the character
     */
    public char securityGroup() {
        return (char) (buffer.getByte(offset + SECURITY_GROUP_OFFSET) & 0xFF);
    }

    /**
     * ExecutionDetailsType bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short executionDetails() {
        return Codec.getShortBE(buffer, offset + EXECUTION_DETAILS_OFFSET);
    }

    /**
     * OnEntry
     *
     * @return bit 0 of {@link #executionDetails()}
     */
    public boolean executionDetailsOnEntry() {
        return (executionDetails() & 1L) != 0L;
    }

    /**
     * NBBOJoiner
     *
     * @return bit 1 of {@link #executionDetails()}
     */
    public boolean executionDetailsNbboJoiner() {
        return ((executionDetails() >>> 1) & 1L) != 0L;
    }

    /**
     * NBBOSetter
     *
     * @return bit 2 of {@link #executionDetails()}
     */
    public boolean executionDetailsNbboSetter() {
        return ((executionDetails() >>> 2) & 1L) != 0L;
    }

    /**
     * HiddenQuantity
     *
     * @return bit 3 of {@link #executionDetails()}
     */
    public boolean executionDetailsHiddenQuantity() {
        return ((executionDetails() >>> 3) & 1L) != 0L;
    }

    /**
     * DisplayedQuantity
     *
     * @return bit 4 of {@link #executionDetails()}
     */
    public boolean executionDetailsDisplayedQuantity() {
        return ((executionDetails() >>> 4) & 1L) != 0L;
    }

    /**
     * MidpointOrder
     *
     * @return bit 5 of {@link #executionDetails()}
     */
    public boolean executionDetailsMidpointOrder() {
        return ((executionDetails() >>> 5) & 1L) != 0L;
    }

    /**
     * ImmediateOrder
     *
     * @return bit 6 of {@link #executionDetails()}
     */
    public boolean executionDetailsImmediateOrder() {
        return ((executionDetails() >>> 6) & 1L) != 0L;
    }

    /**
     * RetailOrder
     *
     * @return bit 7 of {@link #executionDetails()}
     */
    public boolean executionDetailsRetailOrder() {
        return ((executionDetails() >>> 7) & 1L) != 0L;
    }

    /**
     * TradedAtMidpoint
     *
     * @return bit 8 of {@link #executionDetails()}
     */
    public boolean executionDetailsTradedAtMidpoint() {
        return ((executionDetails() >>> 8) & 1L) != 0L;
    }

    /**
     * PriceImprovement
     *
     * @return bit 9 of {@link #executionDetails()}
     */
    public boolean executionDetailsPriceImprovement() {
        return ((executionDetails() >>> 9) & 1L) != 0L;
    }

    /**
     * TradedAgainstRetail
     *
     * @return bit 10 of {@link #executionDetails()}
     */
    public boolean executionDetailsTradedAgainstRetail() {
        return ((executionDetails() >>> 10) & 1L) != 0L;
    }

    /**
     * TradedAgainstHidden
     *
     * @return bit 11 of {@link #executionDetails()}
     */
    public boolean executionDetailsTradedAgainstHidden() {
        return ((executionDetails() >>> 11) & 1L) != 0L;
    }

    /**
     * 4 reserved bits
     *
     * @return bits 12 through 15 of {@link #executionDetails()}
     */
    public int executionDetailsReserved13To() {
        return (int) ((executionDetails() >>> 12) & 0xFL);
    }

    /**
     * AuctionType
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * AuctionType
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * AuctionId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongBE(buffer, offset + AUCTION_ID_OFFSET);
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
        builder.append(", executionDetails=").append(executionDetails());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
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
