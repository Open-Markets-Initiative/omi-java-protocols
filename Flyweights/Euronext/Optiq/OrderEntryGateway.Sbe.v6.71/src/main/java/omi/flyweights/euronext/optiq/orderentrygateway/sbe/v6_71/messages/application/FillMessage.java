package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.enums.ExecutionPhase;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.enums.Side;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.enums.TradeType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.FillDerivativesFieldGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.FillDerivativesFieldGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.FillOptionalFieldGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.FillOptionalFieldGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.FillStrategyFieldGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.FillStrategyFieldGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.MifidFieldsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.MifidFieldsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.TextView;

/**
 * Represents the FillMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * FillMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FillMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fill Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 126;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 12;

    /**
     * Where {@link #bookOutTimeOptional()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #oegInFromMeOptional()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_ME_OPTIONAL_OFFSET = 28;

    /**
     * Where {@link #oegOutToMemberOptional()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET = 36;

    /**
     * Where {@link #clientOrderIdOptional()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OPTIONAL_OFFSET = 44;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 52;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 56;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 57;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 58;

    /**
     * Where {@link #tradeQualifier()} starts, from the message's start.
     */
    public static final int TRADE_QUALIFIER_OFFSET = 59;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 60;

    /**
     * Where {@link #lastTradedPx()} starts, from the message's start.
     */
    public static final int LAST_TRADED_PX_OFFSET = 68;

    /**
     * Where {@link #lastShares()} starts, from the message's start.
     */
    public static final int LAST_SHARES_OFFSET = 76;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 84;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 92;

    /**
     * Where {@link #executionPhase()} starts, from the message's start.
     */
    public static final int EXECUTION_PHASE_OFFSET = 96;

    /**
     * Where {@link #lisTransactionId()} starts, from the message's start.
     */
    public static final int LIS_TRANSACTION_ID_OFFSET = 97;

    /**
     * Where {@link #escbMembership()} starts, from the message's start.
     */
    public static final int ESCB_MEMBERSHIP_OFFSET = 101;

    /**
     * Where {@link #tradeUniqueIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_UNIQUE_IDENTIFIER_OFFSET = 102;

    /**
     * Where {@link #fillOptionalFieldGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int FILL_OPTIONAL_FIELD_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 118;

    /**
     * Where {@link #fillOptionalFieldGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int FILL_OPTIONAL_FIELD_GROUPS_NUM_IN_GROUP_OFFSET = 119;

    /**
     * Where {@link #fillOptionalFieldGroup()} starts, from the message's start.
     */
    public static final int FILL_OPTIONAL_FIELD_GROUP_OFFSET = 120;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView tradeUniqueIdentifierView = new TextView(16, (byte) '\u0000', false, true);

    private final FillOptionalFieldGroupList fillOptionalFieldGroupList = new FillOptionalFieldGroupList();

    private final FillStrategyFieldGroupList fillStrategyFieldGroupList = new FillStrategyFieldGroupList();

    private final MifidFieldsGroupList mifidFieldsGroupList = new MifidFieldsGroupList();

    private final FillDerivativesFieldGroupList fillDerivativesFieldGroupList = new FillDerivativesFieldGroupList();

    private int fillOptionalFieldGroupStart;

    private int fillOptionalFieldGroupCount;

    private int fillOptionalFieldGroupStride;

    private int fillOptionalFieldGroupEnd;

    private int fillStrategyFieldGroupStart;

    private int fillStrategyFieldGroupCount;

    private int fillStrategyFieldGroupStride;

    private int fillStrategyFieldGroupEnd;

    private int mifidFieldsGroupStart;

    private int mifidFieldsGroupCount;

    private int mifidFieldsGroupStride;

    private int mifidFieldsGroupEnd;

    private int fillDerivativesFieldGroupStart;

    private int fillDerivativesFieldGroupCount;

    private int fillDerivativesFieldGroupStride;

    private int fillDerivativesFieldGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FillMessage() {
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

        at = FILL_OPTIONAL_FIELD_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = fillOptionalFieldGroupsNumInGroup();
        stride = fillOptionalFieldGroupsBlockLengthShort();
        if (stride < FillOptionalFieldGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Fill Message states its Fill Optional Field Group entries are " + stride + " bytes, fewer than the " + FillOptionalFieldGroupEntry.BYTE_LENGTH + " this library reads");
        }
        fillOptionalFieldGroupStart = (int) at;
        fillOptionalFieldGroupCount = (int) count;
        fillOptionalFieldGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        fillOptionalFieldGroupEnd = (int) at;

        at = fillOptionalFieldGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = fillStrategyFieldGroupsNumInGroup();
        stride = fillStrategyFieldGroupsBlockLengthShort();
        if (stride < FillStrategyFieldGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Fill Message states its Fill Strategy Field Group entries are " + stride + " bytes, fewer than the " + FillStrategyFieldGroupEntry.BYTE_LENGTH + " this library reads");
        }
        fillStrategyFieldGroupStart = (int) at;
        fillStrategyFieldGroupCount = (int) count;
        fillStrategyFieldGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        fillStrategyFieldGroupEnd = (int) at;

        at = fillStrategyFieldGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = mifidFieldsGroupsNumInGroup();
        stride = mifidFieldsGroupsBlockLengthShort();
        if (stride < MifidFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Fill Message states its Mifid Fields Group entries are " + stride + " bytes, fewer than the " + MifidFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        mifidFieldsGroupStart = (int) at;
        mifidFieldsGroupCount = (int) count;
        mifidFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        mifidFieldsGroupEnd = (int) at;

        at = mifidFieldsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = fillDerivativesFieldGroupsNumInGroup();
        stride = fillDerivativesFieldGroupsBlockLengthShort();
        if (stride < FillDerivativesFieldGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Fill Message states its Fill Derivatives Field Group entries are " + stride + " bytes, fewer than the " + FillDerivativesFieldGroupEntry.BYTE_LENGTH + " this library reads");
        }
        fillDerivativesFieldGroupStart = (int) at;
        fillDerivativesFieldGroupCount = (int) count;
        fillDerivativesFieldGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        fillDerivativesFieldGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
     * tradeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTime() {
        return Codec.getLongLE(buffer, offset + TRADE_TIME_OFFSET);
    }

    /**
     * bookOUTTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookOutTimeOptional() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OPTIONAL_OFFSET);
    }

    /**
     * oEGINFromME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegInFromMeOptional() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_ME_OPTIONAL_OFFSET);
    }

    /**
     * oEGOUTToMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegOutToMemberOptional() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET);
    }

    /**
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderIdOptional() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OPTIONAL_OFFSET);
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
     * tradeType
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * tradeType
     *
     * @return the value as it was sent
     */
    public short tradeTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * TradeQualifier_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeQualifier() {
        return buffer.getByte(offset + TRADE_QUALIFIER_OFFSET);
    }

    /**
     * UncrossingTrade
     *
     * @return bit 0 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierUncrossingTrade() {
        return (tradeQualifier() & 1L) != 0L;
    }

    /**
     * FirstTradePrice
     *
     * @return bit 1 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierFirstTradePrice() {
        return ((tradeQualifier() >>> 1) & 1L) != 0L;
    }

    /**
     * PassiveOrder
     *
     * @return bit 2 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierPassiveOrder() {
        return ((tradeQualifier() >>> 2) & 1L) != 0L;
    }

    /**
     * AggressiveOrder
     *
     * @return bit 3 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierAggressiveOrder() {
        return ((tradeQualifier() >>> 3) & 1L) != 0L;
    }

    /**
     * TradeCreationByMarketOperations
     *
     * @return bit 4 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierTradeCreationByMarketOperations() {
        return ((tradeQualifier() >>> 4) & 1L) != 0L;
    }

    /**
     * NAVTradeExpressedInBps
     *
     * @return bit 5 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierNavTradeExpressedInBps() {
        return ((tradeQualifier() >>> 5) & 1L) != 0L;
    }

    /**
     * NAVTradeExpressedInPriceCurrency
     *
     * @return bit 6 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierNavTradeExpressedInPriceCurrency() {
        return ((tradeQualifier() >>> 6) & 1L) != 0L;
    }

    /**
     * DeferredPublication
     *
     * @return bit 7 of {@link #tradeQualifier()}
     */
    public boolean tradeQualifierDeferredPublication() {
        return ((tradeQualifier() >>> 7) & 1L) != 0L;
    }

    /**
     * orderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * lastTradedPx
     *
     * @return the value
     */
    public long lastTradedPx() {
        return Codec.getLongLE(buffer, offset + LAST_TRADED_PX_OFFSET);
    }

    /**
     * lastShares
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastShares() {
        return Codec.getLongLE(buffer, offset + LAST_SHARES_OFFSET);
    }

    /**
     * leavesQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long leavesQty() {
        return Codec.getLongLE(buffer, offset + LEAVES_QTY_OFFSET);
    }

    /**
     * executionID
     *
     * @return the value
     */
    public long executionId() {
        return Codec.getIntLE(buffer, offset + EXECUTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * executionPhase
     *
     * @return the value, or null when the protocol declares none for {@link #executionPhaseRaw()}
     */
    public ExecutionPhase executionPhase() {
        return ExecutionPhase.get(executionPhaseRaw());
    }

    /**
     * executionPhase
     *
     * @return the value as it was sent
     */
    public short executionPhaseRaw() {
        return (short) (buffer.getByte(offset + EXECUTION_PHASE_OFFSET) & 0xFF);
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
     * eSCBMembership
     *
     * @return the value
     */
    public short escbMembership() {
        return (short) (buffer.getByte(offset + ESCB_MEMBERSHIP_OFFSET) & 0xFF);
    }

    /**
     * tradeUniqueIdentifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeUniqueIdentifier() {
        return tradeUniqueIdentifierView.wrap(buffer, offset + TRADE_UNIQUE_IDENTIFIER_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short fillOptionalFieldGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + FILL_OPTIONAL_FIELD_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short fillOptionalFieldGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + FILL_OPTIONAL_FIELD_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short fillStrategyFieldGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfFillStrategyFieldGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfFillStrategyFieldGroupsBlockLengthShort() {
        return fillOptionalFieldGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short fillStrategyFieldGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfFillStrategyFieldGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfFillStrategyFieldGroupsNumInGroup() {
        return fillOptionalFieldGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short mifidFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfMifidFieldsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfMifidFieldsGroupsBlockLengthShort() {
        return fillStrategyFieldGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short mifidFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfMifidFieldsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfMifidFieldsGroupsNumInGroup() {
        return fillStrategyFieldGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short fillDerivativesFieldGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfFillDerivativesFieldGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfFillDerivativesFieldGroupsBlockLengthShort() {
        return mifidFieldsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short fillDerivativesFieldGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfFillDerivativesFieldGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfFillDerivativesFieldGroupsNumInGroup() {
        return mifidFieldsGroupEnd + 1;
    }

    /**
     * OptionalFieldsFill
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #fillOptionalFieldGroupsNumInGroup()} counts
     */
    public FillOptionalFieldGroupList fillOptionalFieldGroup() {
        return fillOptionalFieldGroupList.wrap(buffer, offset + fillOptionalFieldGroupStart, fillOptionalFieldGroupCount, fillOptionalFieldGroupStride);
    }

    /**
     * StrategyFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #fillStrategyFieldGroupsNumInGroup()} counts
     */
    public FillStrategyFieldGroupList fillStrategyFieldGroup() {
        return fillStrategyFieldGroupList.wrap(buffer, offset + fillStrategyFieldGroupStart, fillStrategyFieldGroupCount, fillStrategyFieldGroupStride);
    }

    /**
     * MiFIDFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #mifidFieldsGroupsNumInGroup()} counts
     */
    public MifidFieldsGroupList mifidFieldsGroup() {
        return mifidFieldsGroupList.wrap(buffer, offset + mifidFieldsGroupStart, mifidFieldsGroupCount, mifidFieldsGroupStride);
    }

    /**
     * OptionalFieldsDerivatives
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #fillDerivativesFieldGroupsNumInGroup()} counts
     */
    public FillDerivativesFieldGroupList fillDerivativesFieldGroup() {
        return fillDerivativesFieldGroupList.wrap(buffer, offset + fillDerivativesFieldGroupStart, fillDerivativesFieldGroupCount, fillDerivativesFieldGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", tradeTime=").append(tradeTime());
        builder.append(", bookOutTimeOptional=").append(bookOutTimeOptional());
        builder.append(", oegInFromMeOptional=").append(oegInFromMeOptional());
        builder.append(", oegOutToMemberOptional=").append(oegOutToMemberOptional());
        builder.append(", clientOrderIdOptional=").append(clientOrderIdOptional());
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
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", tradeQualifier=").append(tradeQualifier());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", lastTradedPx=").append(lastTradedPx());
        builder.append(", lastShares=").append(Long.toUnsignedString(lastShares()));
        builder.append(", leavesQty=").append(Long.toUnsignedString(leavesQty()));
        builder.append(", executionId=").append(executionId());
        ExecutionPhase executionPhase = executionPhase();
        if (executionPhase == null) {
            builder.append(", executionPhase=").append(executionPhaseRaw());
        }
        else {
            builder.append(", executionPhase=").append(executionPhase.name());
        }
        builder.append(", lisTransactionId=").append(lisTransactionId());
        builder.append(", escbMembership=").append(escbMembership());
        builder.append(", tradeUniqueIdentifier=").append(tradeUniqueIdentifier());
        builder.append(", fillOptionalFieldGroupsBlockLengthShort=").append(fillOptionalFieldGroupsBlockLengthShort());
        builder.append(", fillOptionalFieldGroupsNumInGroup=").append(fillOptionalFieldGroupsNumInGroup());
        builder.append(", fillStrategyFieldGroupsBlockLengthShort=").append(fillStrategyFieldGroupsBlockLengthShort());
        builder.append(", fillStrategyFieldGroupsNumInGroup=").append(fillStrategyFieldGroupsNumInGroup());
        builder.append(", mifidFieldsGroupsBlockLengthShort=").append(mifidFieldsGroupsBlockLengthShort());
        builder.append(", mifidFieldsGroupsNumInGroup=").append(mifidFieldsGroupsNumInGroup());
        builder.append(", fillDerivativesFieldGroupsBlockLengthShort=").append(fillDerivativesFieldGroupsBlockLengthShort());
        builder.append(", fillDerivativesFieldGroupsNumInGroup=").append(fillDerivativesFieldGroupsNumInGroup());
        builder.append(", fillOptionalFieldGroup=[");
        FillOptionalFieldGroupList entries = fillOptionalFieldGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", fillStrategyFieldGroup=[");
        FillStrategyFieldGroupList entries1 = fillStrategyFieldGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", mifidFieldsGroup=[");
        MifidFieldsGroupList entries2 = mifidFieldsGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", fillDerivativesFieldGroup=[");
        FillDerivativesFieldGroupList entries3 = fillDerivativesFieldGroup();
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
