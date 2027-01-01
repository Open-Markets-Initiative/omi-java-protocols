package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.CounterpartyReasonType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.ExecPhase;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.GuaranteeFlagOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.SessionOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.TradeType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.TransparencyIndicator;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.MatchedDeclarationsGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.MatchedDeclarationsGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.MatchedOrdersGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.MatchedOrdersGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.DecodeException;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.Message;

/**
 * Represents the DcTradeMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCTradeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Trade Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 82;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #produceTime()} starts, from the message's start.
     */
    public static final int PRODUCE_TIME_OFFSET = 4;

    /**
     * Where {@link #consumeTime()} starts, from the message's start.
     */
    public static final int CONSUME_TIME_OFFSET = 12;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 20;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 28;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 32;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 40;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 48;

    /**
     * Where {@link #publicationTime()} starts, from the message's start.
     */
    public static final int PUBLICATION_TIME_OFFSET = 56;

    /**
     * Where {@link #sessionOptional()} starts, from the message's start.
     */
    public static final int SESSION_OPTIONAL_OFFSET = 64;

    /**
     * Where {@link #execPhase()} starts, from the message's start.
     */
    public static final int EXEC_PHASE_OFFSET = 65;

    /**
     * Where {@link #transparencyIndicator()} starts, from the message's start.
     */
    public static final int TRANSPARENCY_INDICATOR_OFFSET = 66;

    /**
     * Where {@link #tradeQualifier()} starts, from the message's start.
     */
    public static final int TRADE_QUALIFIER_OFFSET = 67;

    /**
     * Where {@link #settlementPeriodOptional()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PERIOD_OPTIONAL_OFFSET = 68;

    /**
     * Where {@link #settlementFlagOptional()} starts, from the message's start.
     */
    public static final int SETTLEMENT_FLAG_OPTIONAL_OFFSET = 69;

    /**
     * Where {@link #guaranteeFlagOptional()} starts, from the message's start.
     */
    public static final int GUARANTEE_FLAG_OPTIONAL_OFFSET = 70;

    /**
     * Where {@link #counterpartyReasonType()} starts, from the message's start.
     */
    public static final int COUNTERPARTY_REASON_TYPE_OFFSET = 71;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 72;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 76;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 77;

    /**
     * Where {@link #matchedOrdersGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int MATCHED_ORDERS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 78;

    /**
     * Where {@link #matchedOrdersGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int MATCHED_ORDERS_GROUPS_NUM_IN_GROUP_OFFSET = 79;

    /**
     * Where {@link #matchedOrdersGroup()} starts, from the message's start.
     */
    public static final int MATCHED_ORDERS_GROUP_OFFSET = 80;

    private final MatchedOrdersGroupList matchedOrdersGroupList = new MatchedOrdersGroupList();

    private final MatchedDeclarationsGroupList matchedDeclarationsGroupList = new MatchedDeclarationsGroupList();

    private int matchedOrdersGroupStart;

    private int matchedOrdersGroupCount;

    private int matchedOrdersGroupStride;

    private int matchedOrdersGroupEnd;

    private int matchedDeclarationsGroupStart;

    private int matchedDeclarationsGroupCount;

    private int matchedDeclarationsGroupStride;

    private int matchedDeclarationsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcTradeMessage() {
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

        at = MATCHED_ORDERS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = matchedOrdersGroupsNumInGroup();
        stride = matchedOrdersGroupsBlockLengthShort();
        if (stride < MatchedOrdersGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Trade Message states its Matched Orders Group entries are " + stride + " bytes, fewer than the " + MatchedOrdersGroupEntry.BYTE_LENGTH + " this library reads");
        }
        matchedOrdersGroupStart = (int) at;
        matchedOrdersGroupCount = (int) count;
        matchedOrdersGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        matchedOrdersGroupEnd = (int) at;

        at = matchedOrdersGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = matchedDeclarationsGroupsNumInGroup();
        stride = matchedDeclarationsGroupsBlockLengthShort();
        if (stride < MatchedDeclarationsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Trade Message states its Matched Declarations Group entries are " + stride + " bytes, fewer than the " + MatchedDeclarationsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        matchedDeclarationsGroupStart = (int) at;
        matchedDeclarationsGroupCount = (int) count;
        matchedDeclarationsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        matchedDeclarationsGroupEnd = (int) at;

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
     * produceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long produceTime() {
        return Codec.getLongLE(buffer, offset + PRODUCE_TIME_OFFSET);
    }

    /**
     * consumeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long consumeTime() {
        return Codec.getLongLE(buffer, offset + CONSUME_TIME_OFFSET);
    }

    /**
     * eventId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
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
     * quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * price
     *
     * @return the value
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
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
     * publicationTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long publicationTime() {
        return Codec.getLongLE(buffer, offset + PUBLICATION_TIME_OFFSET);
    }

    /**
     * session
     *
     * @return the value, or null when the protocol declares none for {@link #sessionOptionalRaw()}
     */
    public SessionOptional sessionOptional() {
        return SessionOptional.get(sessionOptionalRaw());
    }

    /**
     * session
     *
     * @return the value as it was sent
     */
    public short sessionOptionalRaw() {
        return (short) (buffer.getByte(offset + SESSION_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * execPhase
     *
     * @return the value, or null when the protocol declares none for {@link #execPhaseRaw()}
     */
    public ExecPhase execPhase() {
        return ExecPhase.get(execPhaseRaw());
    }

    /**
     * execPhase
     *
     * @return the value as it was sent
     */
    public short execPhaseRaw() {
        return (short) (buffer.getByte(offset + EXEC_PHASE_OFFSET) & 0xFF);
    }

    /**
     * transparencyIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #transparencyIndicatorRaw()}
     */
    public TransparencyIndicator transparencyIndicator() {
        return TransparencyIndicator.get(transparencyIndicatorRaw());
    }

    /**
     * transparencyIndicator
     *
     * @return the value as it was sent
     */
    public short transparencyIndicatorRaw() {
        return (short) (buffer.getByte(offset + TRANSPARENCY_INDICATOR_OFFSET) & 0xFF);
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
     * settlementPeriod
     *
     * @return the value
     */
    public short settlementPeriodOptional() {
        return (short) (buffer.getByte(offset + SETTLEMENT_PERIOD_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * settlementFlag
     *
     * @return the value
     */
    public short settlementFlagOptional() {
        return (short) (buffer.getByte(offset + SETTLEMENT_FLAG_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * guaranteeFlag
     *
     * @return the value, or null when the protocol declares none for {@link #guaranteeFlagOptionalRaw()}
     */
    public GuaranteeFlagOptional guaranteeFlagOptional() {
        return GuaranteeFlagOptional.get(guaranteeFlagOptionalRaw());
    }

    /**
     * guaranteeFlag
     *
     * @return the value as it was sent
     */
    public short guaranteeFlagOptionalRaw() {
        return (short) (buffer.getByte(offset + GUARANTEE_FLAG_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * counterpartyReasonType
     *
     * @return the value, or null when the protocol declares none for {@link #counterpartyReasonTypeRaw()}
     */
    public CounterpartyReasonType counterpartyReasonType() {
        return CounterpartyReasonType.get(counterpartyReasonTypeRaw());
    }

    /**
     * counterpartyReasonType
     *
     * @return the value as it was sent
     */
    public short counterpartyReasonTypeRaw() {
        return (short) (buffer.getByte(offset + COUNTERPARTY_REASON_TYPE_OFFSET) & 0xFF);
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
     * blockLength
     *
     * @return the value
     */
    public short matchedOrdersGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + MATCHED_ORDERS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short matchedOrdersGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + MATCHED_ORDERS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short matchedDeclarationsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfMatchedDeclarationsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfMatchedDeclarationsGroupsBlockLengthShort() {
        return matchedOrdersGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short matchedDeclarationsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfMatchedDeclarationsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfMatchedDeclarationsGroupsNumInGroup() {
        return matchedOrdersGroupEnd + 1;
    }

    /**
     * MatchedOrders
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #matchedOrdersGroupsNumInGroup()} counts
     */
    public MatchedOrdersGroupList matchedOrdersGroup() {
        return matchedOrdersGroupList.wrap(buffer, offset + matchedOrdersGroupStart, matchedOrdersGroupCount, matchedOrdersGroupStride);
    }

    /**
     * MatchedDeclarations
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #matchedDeclarationsGroupsNumInGroup()} counts
     */
    public MatchedDeclarationsGroupList matchedDeclarationsGroup() {
        return matchedDeclarationsGroupList.wrap(buffer, offset + matchedDeclarationsGroupStart, matchedDeclarationsGroupCount, matchedDeclarationsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        builder.append(", executionId=").append(executionId());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", tradeTime=").append(tradeTime());
        builder.append(", publicationTime=").append(publicationTime());
        SessionOptional sessionOptional = sessionOptional();
        if (sessionOptional == null) {
            builder.append(", sessionOptional=").append(sessionOptionalRaw());
        }
        else {
            builder.append(", sessionOptional=").append(sessionOptional.name());
        }
        ExecPhase execPhase = execPhase();
        if (execPhase == null) {
            builder.append(", execPhase=").append(execPhaseRaw());
        }
        else {
            builder.append(", execPhase=").append(execPhase.name());
        }
        TransparencyIndicator transparencyIndicator = transparencyIndicator();
        if (transparencyIndicator == null) {
            builder.append(", transparencyIndicator=").append(transparencyIndicatorRaw());
        }
        else {
            builder.append(", transparencyIndicator=").append(transparencyIndicator.name());
        }
        builder.append(", tradeQualifier=").append(tradeQualifier());
        builder.append(", settlementPeriodOptional=").append(settlementPeriodOptional());
        builder.append(", settlementFlagOptional=").append(settlementFlagOptional());
        GuaranteeFlagOptional guaranteeFlagOptional = guaranteeFlagOptional();
        if (guaranteeFlagOptional == null) {
            builder.append(", guaranteeFlagOptional=").append(guaranteeFlagOptionalRaw());
        }
        else {
            builder.append(", guaranteeFlagOptional=").append(guaranteeFlagOptional.name());
        }
        CounterpartyReasonType counterpartyReasonType = counterpartyReasonType();
        if (counterpartyReasonType == null) {
            builder.append(", counterpartyReasonType=").append(counterpartyReasonTypeRaw());
        }
        else {
            builder.append(", counterpartyReasonType=").append(counterpartyReasonType.name());
        }
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", matchedOrdersGroupsBlockLengthShort=").append(matchedOrdersGroupsBlockLengthShort());
        builder.append(", matchedOrdersGroupsNumInGroup=").append(matchedOrdersGroupsNumInGroup());
        builder.append(", matchedDeclarationsGroupsBlockLengthShort=").append(matchedDeclarationsGroupsBlockLengthShort());
        builder.append(", matchedDeclarationsGroupsNumInGroup=").append(matchedDeclarationsGroupsNumInGroup());
        builder.append(", matchedOrdersGroup=[");
        MatchedOrdersGroupList entries = matchedOrdersGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", matchedDeclarationsGroup=[");
        MatchedDeclarationsGroupList entries1 = matchedDeclarationsGroup();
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
