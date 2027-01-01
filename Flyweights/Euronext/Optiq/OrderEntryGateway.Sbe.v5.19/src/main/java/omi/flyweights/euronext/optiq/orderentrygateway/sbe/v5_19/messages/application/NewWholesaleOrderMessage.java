package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.enums.MessagePriceNotation;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.enums.StrategyCodeOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.enums.WholesaleSide;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.enums.WholesaleTradeType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.groups.WholesaleClientGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.groups.WholesaleClientGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.groups.WholesaleLegsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.groups.WholesaleLegsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.types.TextView;

/**
 * Represents the NewWholesaleOrderMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * NewWholesaleOrderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewWholesaleOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Wholesale Order Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 66;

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
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #contractSymbolIndex()} starts, from the message's start.
     */
    public static final int CONTRACT_SYMBOL_INDEX_OFFSET = 28;

    /**
     * Where {@link #wholesaleTradeType()} starts, from the message's start.
     */
    public static final int WHOLESALE_TRADE_TYPE_OFFSET = 32;

    /**
     * Where {@link #lisTransactionId()} starts, from the message's start.
     */
    public static final int LIS_TRANSACTION_ID_OFFSET = 33;

    /**
     * Where {@link #strategyCodeOptional()} starts, from the message's start.
     */
    public static final int STRATEGY_CODE_OPTIONAL_OFFSET = 37;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 38;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 46;

    /**
     * Where {@link #executionWithinFirmShortCode()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET = 54;

    /**
     * Where {@link #mifidIndicators()} starts, from the message's start.
     */
    public static final int MIFID_INDICATORS_OFFSET = 58;

    /**
     * Where {@link #wholesaleSide()} starts, from the message's start.
     */
    public static final int WHOLESALE_SIDE_OFFSET = 59;

    /**
     * Where {@link #escbMembership()} starts, from the message's start.
     */
    public static final int ESCB_MEMBERSHIP_OFFSET = 60;

    /**
     * Where {@link #messagePriceNotation()} starts, from the message's start.
     */
    public static final int MESSAGE_PRICE_NOTATION_OFFSET = 61;

    /**
     * Where {@link #wholesaleLegsGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int WHOLESALE_LEGS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 62;

    /**
     * Where {@link #wholesaleLegsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int WHOLESALE_LEGS_GROUPS_NUM_IN_GROUP_OFFSET = 63;

    /**
     * Where {@link #wholesaleLegsGroup()} starts, from the message's start.
     */
    public static final int WHOLESALE_LEGS_GROUP_OFFSET = 64;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final WholesaleLegsGroupList wholesaleLegsGroupList = new WholesaleLegsGroupList();

    private final WholesaleClientGroupList wholesaleClientGroupList = new WholesaleClientGroupList();

    private int wholesaleLegsGroupStart;

    private int wholesaleLegsGroupCount;

    private int wholesaleLegsGroupStride;

    private int wholesaleLegsGroupEnd;

    private int wholesaleClientGroupStart;

    private int wholesaleClientGroupCount;

    private int wholesaleClientGroupStride;

    private int wholesaleClientGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewWholesaleOrderMessage() {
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

        at = WHOLESALE_LEGS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = wholesaleLegsGroupsNumInGroup();
        stride = wholesaleLegsGroupsBlockLengthShort();
        if (stride < WholesaleLegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("New Wholesale Order Message states its Wholesale Legs Group entries are " + stride + " bytes, fewer than the " + WholesaleLegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        wholesaleLegsGroupStart = (int) at;
        wholesaleLegsGroupCount = (int) count;
        wholesaleLegsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        wholesaleLegsGroupEnd = (int) at;

        at = wholesaleLegsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = wholesaleClientGroupsNumInGroup();
        stride = wholesaleClientGroupsBlockLengthShort();
        if (stride < WholesaleClientGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("New Wholesale Order Message states its Wholesale Client Group entries are " + stride + " bytes, fewer than the " + WholesaleClientGroupEntry.BYTE_LENGTH + " this library reads");
        }
        wholesaleClientGroupStart = (int) at;
        wholesaleClientGroupCount = (int) count;
        wholesaleClientGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        wholesaleClientGroupEnd = (int) at;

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
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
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
     * wholesaleTradeType
     *
     * @return the value, or null when the protocol declares none for {@link #wholesaleTradeTypeRaw()}
     */
    public WholesaleTradeType wholesaleTradeType() {
        return WholesaleTradeType.get(wholesaleTradeTypeRaw());
    }

    /**
     * wholesaleTradeType
     *
     * @return the value as it was sent
     */
    public short wholesaleTradeTypeRaw() {
        return (short) (buffer.getByte(offset + WHOLESALE_TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * lISTransactionID
     *
     * @return the value
     */
    public long lisTransactionId() {
        return Codec.getIntLE(buffer, offset + LIS_TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * strategyCode
     *
     * @return the value, or null when the protocol declares none for {@link #strategyCodeOptionalRaw()}
     */
    public StrategyCodeOptional strategyCodeOptional() {
        return StrategyCodeOptional.get(strategyCodeOptionalRaw());
    }

    /**
     * strategyCode
     *
     * @return the value as it was sent
     */
    public char strategyCodeOptionalRaw() {
        return (char) (buffer.getByte(offset + STRATEGY_CODE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * price
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * executionWithinFirmShortCode
     *
     * @return the value
     */
    public int executionWithinFirmShortCode() {
        return Codec.getIntLE(buffer, offset + EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * MiFIDIndicators_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte mifidIndicators() {
        return buffer.getByte(offset + MIFID_INDICATORS_OFFSET);
    }

    /**
     * DEAIndicator
     *
     * @return bit 0 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsDeaIndicator() {
        return (mifidIndicators() & 1L) != 0L;
    }

    /**
     * InvestmentAlgoIndicator
     *
     * @return bit 1 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsInvestmentAlgoIndicator() {
        return ((mifidIndicators() >>> 1) & 1L) != 0L;
    }

    /**
     * ExecutionAlgoIndicator
     *
     * @return bit 2 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsExecutionAlgoIndicator() {
        return ((mifidIndicators() >>> 2) & 1L) != 0L;
    }

    /**
     * CommodityDerivativeIndicator
     *
     * @return bit 3 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsCommodityDerivativeIndicator() {
        return ((mifidIndicators() >>> 3) & 1L) != 0L;
    }

    /**
     * DeferralIndicator
     *
     * @return bit 4 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsDeferralIndicator() {
        return ((mifidIndicators() >>> 4) & 1L) != 0L;
    }

    /**
     * FRMARAMPLP
     *
     * @return bit 5 of {@link #mifidIndicators()}
     */
    public boolean mifidIndicatorsFrmaramplp() {
        return ((mifidIndicators() >>> 5) & 1L) != 0L;
    }

    /**
     * 2 reserved bits
     *
     * @return bits 6 through 7 of {@link #mifidIndicators()}
     */
    public int mifidIndicatorsReserved7To() {
        return (int) ((mifidIndicators() >>> 6) & 0x3L);
    }

    /**
     * wholesaleSide
     *
     * @return the value, or null when the protocol declares none for {@link #wholesaleSideRaw()}
     */
    public WholesaleSide wholesaleSide() {
        return WholesaleSide.get(wholesaleSideRaw());
    }

    /**
     * wholesaleSide
     *
     * @return the value as it was sent
     */
    public short wholesaleSideRaw() {
        return (short) (buffer.getByte(offset + WHOLESALE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * eSCBMembership
     *
     * @return the value
     */
    public short escbMembership() {
        return (short) (buffer.getByte(offset + ESCB_MEMBERSHIP_OFFSET) & 0xFF);
    }

    /**
     * messagePriceNotation
     *
     * @return the value, or null when the protocol declares none for {@link #messagePriceNotationRaw()}
     */
    public MessagePriceNotation messagePriceNotation() {
        return MessagePriceNotation.get(messagePriceNotationRaw());
    }

    /**
     * messagePriceNotation
     *
     * @return the value as it was sent
     */
    public short messagePriceNotationRaw() {
        return (short) (buffer.getByte(offset + MESSAGE_PRICE_NOTATION_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short wholesaleLegsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + WHOLESALE_LEGS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short wholesaleLegsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + WHOLESALE_LEGS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short wholesaleClientGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfWholesaleClientGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfWholesaleClientGroupsBlockLengthShort() {
        return wholesaleLegsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short wholesaleClientGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfWholesaleClientGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfWholesaleClientGroupsNumInGroup() {
        return wholesaleLegsGroupEnd + 1;
    }

    /**
     * WholesaleLegsRep
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #wholesaleLegsGroupsNumInGroup()} counts
     */
    public WholesaleLegsGroupList wholesaleLegsGroup() {
        return wholesaleLegsGroupList.wrap(buffer, offset + wholesaleLegsGroupStart, wholesaleLegsGroupCount, wholesaleLegsGroupStride);
    }

    /**
     * WholesaleClientRep
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #wholesaleClientGroupsNumInGroup()} counts
     */
    public WholesaleClientGroupList wholesaleClientGroup() {
        return wholesaleClientGroupList.wrap(buffer, offset + wholesaleClientGroupStart, wholesaleClientGroupCount, wholesaleClientGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clMsgSeqNum=").append(clMsgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", contractSymbolIndex=").append(contractSymbolIndex());
        WholesaleTradeType wholesaleTradeType = wholesaleTradeType();
        if (wholesaleTradeType == null) {
            builder.append(", wholesaleTradeType=").append(wholesaleTradeTypeRaw());
        }
        else {
            builder.append(", wholesaleTradeType=").append(wholesaleTradeType.name());
        }
        builder.append(", lisTransactionId=").append(lisTransactionId());
        StrategyCodeOptional strategyCodeOptional = strategyCodeOptional();
        if (strategyCodeOptional == null) {
            builder.append(", strategyCodeOptional=").append(strategyCodeOptionalRaw());
        }
        else {
            builder.append(", strategyCodeOptional=").append(strategyCodeOptional.name());
        }
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", executionWithinFirmShortCode=").append(executionWithinFirmShortCode());
        builder.append(", mifidIndicators=").append(mifidIndicators());
        WholesaleSide wholesaleSide = wholesaleSide();
        if (wholesaleSide == null) {
            builder.append(", wholesaleSide=").append(wholesaleSideRaw());
        }
        else {
            builder.append(", wholesaleSide=").append(wholesaleSide.name());
        }
        builder.append(", escbMembership=").append(escbMembership());
        MessagePriceNotation messagePriceNotation = messagePriceNotation();
        if (messagePriceNotation == null) {
            builder.append(", messagePriceNotation=").append(messagePriceNotationRaw());
        }
        else {
            builder.append(", messagePriceNotation=").append(messagePriceNotation.name());
        }
        builder.append(", wholesaleLegsGroupsBlockLengthShort=").append(wholesaleLegsGroupsBlockLengthShort());
        builder.append(", wholesaleLegsGroupsNumInGroup=").append(wholesaleLegsGroupsNumInGroup());
        builder.append(", wholesaleClientGroupsBlockLengthShort=").append(wholesaleClientGroupsBlockLengthShort());
        builder.append(", wholesaleClientGroupsNumInGroup=").append(wholesaleClientGroupsNumInGroup());
        builder.append(", wholesaleLegsGroup=[");
        WholesaleLegsGroupList entries = wholesaleLegsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", wholesaleClientGroup=[");
        WholesaleClientGroupList entries1 = wholesaleClientGroup();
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
