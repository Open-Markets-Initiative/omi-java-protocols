package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.enums.MessagePriceNotation;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.enums.OrderActorType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.enums.OrderType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.enums.Side;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.groups.CrossClearingFieldsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.groups.CrossClearingFieldsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.groups.CrossStrategyFieldsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.groups.CrossStrategyFieldsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.groups.FreeTextGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.groups.FreeTextGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.groups.MifidShortCodesGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.groups.MifidShortCodesGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_35.types.TextView;

/**
 * Represents the CrossOrderMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * CrossOrderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cross Order Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 76;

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
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 28;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 32;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 33;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 34;

    /**
     * Where {@link #orderPx()} starts, from the message's start.
     */
    public static final int ORDER_PX_OFFSET = 35;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 43;

    /**
     * Where {@link #executionWithinFirmShortCode()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET = 51;

    /**
     * Where {@link #mifidIndicators()} starts, from the message's start.
     */
    public static final int MIFID_INDICATORS_OFFSET = 55;

    /**
     * Where {@link #nonExecutingClientId()} starts, from the message's start.
     */
    public static final int NON_EXECUTING_CLIENT_ID_OFFSET = 56;

    /**
     * Where {@link #orderActorType()} starts, from the message's start.
     */
    public static final int ORDER_ACTOR_TYPE_OFFSET = 58;

    /**
     * Where {@link #messagePriceNotation()} starts, from the message's start.
     */
    public static final int MESSAGE_PRICE_NOTATION_OFFSET = 59;

    /**
     * Where {@link #orderTolerablePrice()} starts, from the message's start.
     */
    public static final int ORDER_TOLERABLE_PRICE_OFFSET = 60;

    /**
     * Where {@link #freeTextGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int FREE_TEXT_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 68;

    /**
     * Where {@link #freeTextGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int FREE_TEXT_GROUPS_NUM_IN_GROUP_OFFSET = 69;

    /**
     * Where {@link #freeTextGroup()} starts, from the message's start.
     */
    public static final int FREE_TEXT_GROUP_OFFSET = 70;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final FreeTextGroupList freeTextGroupList = new FreeTextGroupList();

    private final MifidShortCodesGroupList mifidShortCodesGroupList = new MifidShortCodesGroupList();

    private final CrossClearingFieldsGroupList crossClearingFieldsGroupList = new CrossClearingFieldsGroupList();

    private final CrossStrategyFieldsGroupList crossStrategyFieldsGroupList = new CrossStrategyFieldsGroupList();

    private int freeTextGroupStart;

    private int freeTextGroupCount;

    private int freeTextGroupStride;

    private int freeTextGroupEnd;

    private int mifidShortCodesGroupStart;

    private int mifidShortCodesGroupCount;

    private int mifidShortCodesGroupStride;

    private int mifidShortCodesGroupEnd;

    private int crossClearingFieldsGroupStart;

    private int crossClearingFieldsGroupCount;

    private int crossClearingFieldsGroupStride;

    private int crossClearingFieldsGroupEnd;

    private int crossStrategyFieldsGroupStart;

    private int crossStrategyFieldsGroupCount;

    private int crossStrategyFieldsGroupStride;

    private int crossStrategyFieldsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossOrderMessage() {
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

        at = FREE_TEXT_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = freeTextGroupsNumInGroup();
        stride = freeTextGroupsBlockLengthShort();
        if (stride < FreeTextGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Cross Order Message states its Free Text Group entries are " + stride + " bytes, fewer than the " + FreeTextGroupEntry.BYTE_LENGTH + " this library reads");
        }
        freeTextGroupStart = (int) at;
        freeTextGroupCount = (int) count;
        freeTextGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        freeTextGroupEnd = (int) at;

        at = freeTextGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = mifidShortCodesGroupsNumInGroup();
        stride = mifidShortCodesGroupsBlockLengthShort();
        if (stride < MifidShortCodesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Cross Order Message states its Mifid Short Codes Group entries are " + stride + " bytes, fewer than the " + MifidShortCodesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        mifidShortCodesGroupStart = (int) at;
        mifidShortCodesGroupCount = (int) count;
        mifidShortCodesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        mifidShortCodesGroupEnd = (int) at;

        at = mifidShortCodesGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = crossClearingFieldsGroupsNumInGroup();
        stride = crossClearingFieldsGroupsBlockLengthShort();
        if (stride < CrossClearingFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Cross Order Message states its Cross Clearing Fields Group entries are " + stride + " bytes, fewer than the " + CrossClearingFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        crossClearingFieldsGroupStart = (int) at;
        crossClearingFieldsGroupCount = (int) count;
        crossClearingFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        crossClearingFieldsGroupEnd = (int) at;

        at = crossClearingFieldsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = crossStrategyFieldsGroupsNumInGroup();
        stride = crossStrategyFieldsGroupsBlockLengthShort();
        if (stride < CrossStrategyFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Cross Order Message states its Cross Strategy Fields Group entries are " + stride + " bytes, fewer than the " + CrossStrategyFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        crossStrategyFieldsGroupStart = (int) at;
        crossStrategyFieldsGroupCount = (int) count;
        crossStrategyFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        crossStrategyFieldsGroupEnd = (int) at;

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
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * orderType
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * orderType
     *
     * @return the value as it was sent
     */
    public short orderTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * orderPx
     *
     * @return the value
     */
    public long orderPx() {
        return Codec.getLongLE(buffer, offset + ORDER_PX_OFFSET);
    }

    /**
     * orderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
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
     * nonExecutingClientID
     *
     * @return the value
     */
    public int nonExecutingClientId() {
        return Codec.getShortLE(buffer, offset + NON_EXECUTING_CLIENT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * orderActorType
     *
     * @return the value, or null when the protocol declares none for {@link #orderActorTypeRaw()}
     */
    public OrderActorType orderActorType() {
        return OrderActorType.get(orderActorTypeRaw());
    }

    /**
     * orderActorType
     *
     * @return the value as it was sent
     */
    public short orderActorTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_ACTOR_TYPE_OFFSET) & 0xFF);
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
     * orderTolerablePrice
     *
     * @return the value
     */
    public long orderTolerablePrice() {
        return Codec.getLongLE(buffer, offset + ORDER_TOLERABLE_PRICE_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short freeTextGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + FREE_TEXT_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short freeTextGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + FREE_TEXT_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short mifidShortCodesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfMifidShortCodesGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfMifidShortCodesGroupsBlockLengthShort() {
        return freeTextGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short mifidShortCodesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfMifidShortCodesGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfMifidShortCodesGroupsNumInGroup() {
        return freeTextGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short crossClearingFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfCrossClearingFieldsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfCrossClearingFieldsGroupsBlockLengthShort() {
        return mifidShortCodesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short crossClearingFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfCrossClearingFieldsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfCrossClearingFieldsGroupsNumInGroup() {
        return mifidShortCodesGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short crossStrategyFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfCrossStrategyFieldsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfCrossStrategyFieldsGroupsBlockLengthShort() {
        return crossClearingFieldsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short crossStrategyFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfCrossStrategyFieldsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfCrossStrategyFieldsGroupsNumInGroup() {
        return crossClearingFieldsGroupEnd + 1;
    }

    /**
     * FreeTextSection
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #freeTextGroupsNumInGroup()} counts
     */
    public FreeTextGroupList freeTextGroup() {
        return freeTextGroupList.wrap(buffer, offset + freeTextGroupStart, freeTextGroupCount, freeTextGroupStride);
    }

    /**
     * MiFIDShortcodes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #mifidShortCodesGroupsNumInGroup()} counts
     */
    public MifidShortCodesGroupList mifidShortCodesGroup() {
        return mifidShortCodesGroupList.wrap(buffer, offset + mifidShortCodesGroupStart, mifidShortCodesGroupCount, mifidShortCodesGroupStride);
    }

    /**
     * ClearingFieldsX
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #crossClearingFieldsGroupsNumInGroup()} counts
     */
    public CrossClearingFieldsGroupList crossClearingFieldsGroup() {
        return crossClearingFieldsGroupList.wrap(buffer, offset + crossClearingFieldsGroupStart, crossClearingFieldsGroupCount, crossClearingFieldsGroupStride);
    }

    /**
     * StrategyFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #crossStrategyFieldsGroupsNumInGroup()} counts
     */
    public CrossStrategyFieldsGroupList crossStrategyFieldsGroup() {
        return crossStrategyFieldsGroupList.wrap(buffer, offset + crossStrategyFieldsGroupStart, crossStrategyFieldsGroupCount, crossStrategyFieldsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clMsgSeqNum=").append(clMsgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", orderPx=").append(orderPx());
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
        builder.append(", executionWithinFirmShortCode=").append(executionWithinFirmShortCode());
        builder.append(", mifidIndicators=").append(mifidIndicators());
        builder.append(", nonExecutingClientId=").append(nonExecutingClientId());
        OrderActorType orderActorType = orderActorType();
        if (orderActorType == null) {
            builder.append(", orderActorType=").append(orderActorTypeRaw());
        }
        else {
            builder.append(", orderActorType=").append(orderActorType.name());
        }
        MessagePriceNotation messagePriceNotation = messagePriceNotation();
        if (messagePriceNotation == null) {
            builder.append(", messagePriceNotation=").append(messagePriceNotationRaw());
        }
        else {
            builder.append(", messagePriceNotation=").append(messagePriceNotation.name());
        }
        builder.append(", orderTolerablePrice=").append(orderTolerablePrice());
        builder.append(", freeTextGroupsBlockLengthShort=").append(freeTextGroupsBlockLengthShort());
        builder.append(", freeTextGroupsNumInGroup=").append(freeTextGroupsNumInGroup());
        builder.append(", mifidShortCodesGroupsBlockLengthShort=").append(mifidShortCodesGroupsBlockLengthShort());
        builder.append(", mifidShortCodesGroupsNumInGroup=").append(mifidShortCodesGroupsNumInGroup());
        builder.append(", crossClearingFieldsGroupsBlockLengthShort=").append(crossClearingFieldsGroupsBlockLengthShort());
        builder.append(", crossClearingFieldsGroupsNumInGroup=").append(crossClearingFieldsGroupsNumInGroup());
        builder.append(", crossStrategyFieldsGroupsBlockLengthShort=").append(crossStrategyFieldsGroupsBlockLengthShort());
        builder.append(", crossStrategyFieldsGroupsNumInGroup=").append(crossStrategyFieldsGroupsNumInGroup());
        builder.append(", freeTextGroup=[");
        FreeTextGroupList entries = freeTextGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", mifidShortCodesGroup=[");
        MifidShortCodesGroupList entries1 = mifidShortCodesGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", crossClearingFieldsGroup=[");
        CrossClearingFieldsGroupList entries2 = crossClearingFieldsGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", crossStrategyFieldsGroup=[");
        CrossStrategyFieldsGroupList entries3 = crossStrategyFieldsGroup();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
