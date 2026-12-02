package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.BookState;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.ChangeType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.InstrumentOrderEntryQualifier;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.InstrumentState;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.OrderEntryQualifier;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.PhaseId;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.PriceLimitStyle;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.PriceLimits;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.QuoteSpreadMultiplier;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.ScheduledEvent;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.Session;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.StatusReason;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.TradingGroupOrderEntryQualifier;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.TradingGroupState;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.TradingPeriod;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.TradingSide;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.Message;

/**
 * Represents the DcMarketStatusChangeMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCMarketStatusChangeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcMarketStatusChangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Market Status Change Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 79;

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
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 20;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 21;

    /**
     * Where {@link #phaseId()} starts, from the message's start.
     */
    public static final int PHASE_ID_OFFSET = 29;

    /**
     * Where {@link #tradingGroupState()} starts, from the message's start.
     */
    public static final int TRADING_GROUP_STATE_OFFSET = 30;

    /**
     * Where {@link #instrumentState()} starts, from the message's start.
     */
    public static final int INSTRUMENT_STATE_OFFSET = 31;

    /**
     * Where {@link #changeType()} starts, from the message's start.
     */
    public static final int CHANGE_TYPE_OFFSET = 32;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 33;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 37;

    /**
     * Where {@link #bookState()} starts, from the message's start.
     */
    public static final int BOOK_STATE_OFFSET = 45;

    /**
     * Where {@link #statusReason()} starts, from the message's start.
     */
    public static final int STATUS_REASON_OFFSET = 46;

    /**
     * Where {@link #phaseQualifier()} starts, from the message's start.
     */
    public static final int PHASE_QUALIFIER_OFFSET = 47;

    /**
     * Where {@link #tradingPeriod()} starts, from the message's start.
     */
    public static final int TRADING_PERIOD_OFFSET = 49;

    /**
     * Where {@link #tradingSide()} starts, from the message's start.
     */
    public static final int TRADING_SIDE_OFFSET = 50;

    /**
     * Where {@link #priceLimits()} starts, from the message's start.
     */
    public static final int PRICE_LIMITS_OFFSET = 51;

    /**
     * Where {@link #quoteSpreadMultiplier()} starts, from the message's start.
     */
    public static final int QUOTE_SPREAD_MULTIPLIER_OFFSET = 52;

    /**
     * Where {@link #orderEntryQualifier()} starts, from the message's start.
     */
    public static final int ORDER_ENTRY_QUALIFIER_OFFSET = 53;

    /**
     * Where {@link #session()} starts, from the message's start.
     */
    public static final int SESSION_OFFSET = 54;

    /**
     * Where {@link #scheduledEvent()} starts, from the message's start.
     */
    public static final int SCHEDULED_EVENT_OFFSET = 55;

    /**
     * Where {@link #scheduledEventTime()} starts, from the message's start.
     */
    public static final int SCHEDULED_EVENT_TIME_OFFSET = 56;

    /**
     * Where {@link #tradingGroupOrderEntryQualifier()} starts, from the message's start.
     */
    public static final int TRADING_GROUP_ORDER_ENTRY_QUALIFIER_OFFSET = 64;

    /**
     * Where {@link #instrumentOrderEntryQualifier()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ORDER_ENTRY_QUALIFIER_OFFSET = 65;

    /**
     * Where {@link #phaseTime()} starts, from the message's start.
     */
    public static final int PHASE_TIME_OFFSET = 66;

    /**
     * Where {@link #contractSymbolIndex()} starts, from the message's start.
     */
    public static final int CONTRACT_SYMBOL_INDEX_OFFSET = 74;

    /**
     * Where {@link #priceLimitStyle()} starts, from the message's start.
     */
    public static final int PRICE_LIMIT_STYLE_OFFSET = 78;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcMarketStatusChangeMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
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
     * eventId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
    }

    /**
     * phaseId
     *
     * @return the value, or null when the protocol declares none for {@link #phaseIdRaw()}
     */
    public PhaseId phaseId() {
        return PhaseId.get(phaseIdRaw());
    }

    /**
     * phaseId
     *
     * @return the value as it was sent
     */
    public short phaseIdRaw() {
        return (short) (buffer.getByte(offset + PHASE_ID_OFFSET) & 0xFF);
    }

    /**
     * tradingGroupState
     *
     * @return the value, or null when the protocol declares none for {@link #tradingGroupStateRaw()}
     */
    public TradingGroupState tradingGroupState() {
        return TradingGroupState.get(tradingGroupStateRaw());
    }

    /**
     * tradingGroupState
     *
     * @return the value as it was sent
     */
    public short tradingGroupStateRaw() {
        return (short) (buffer.getByte(offset + TRADING_GROUP_STATE_OFFSET) & 0xFF);
    }

    /**
     * instrumentState
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentStateRaw()}
     */
    public InstrumentState instrumentState() {
        return InstrumentState.get(instrumentStateRaw());
    }

    /**
     * instrumentState
     *
     * @return the value as it was sent
     */
    public short instrumentStateRaw() {
        return (short) (buffer.getByte(offset + INSTRUMENT_STATE_OFFSET) & 0xFF);
    }

    /**
     * changeType
     *
     * @return the value, or null when the protocol declares none for {@link #changeTypeRaw()}
     */
    public ChangeType changeType() {
        return ChangeType.get(changeTypeRaw());
    }

    /**
     * changeType
     *
     * @return the value as it was sent
     */
    public short changeTypeRaw() {
        return (short) (buffer.getByte(offset + CHANGE_TYPE_OFFSET) & 0xFF);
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
     * eventTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    /**
     * bookState
     *
     * @return the value, or null when the protocol declares none for {@link #bookStateRaw()}
     */
    public BookState bookState() {
        return BookState.get(bookStateRaw());
    }

    /**
     * bookState
     *
     * @return the value as it was sent
     */
    public short bookStateRaw() {
        return (short) (buffer.getByte(offset + BOOK_STATE_OFFSET) & 0xFF);
    }

    /**
     * statusReason
     *
     * @return the value, or null when the protocol declares none for {@link #statusReasonRaw()}
     */
    public StatusReason statusReason() {
        return StatusReason.get(statusReasonRaw());
    }

    /**
     * statusReason
     *
     * @return the value as it was sent
     */
    public short statusReasonRaw() {
        return (short) (buffer.getByte(offset + STATUS_REASON_OFFSET) & 0xFF);
    }

    /**
     * PhaseQualifier_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short phaseQualifier() {
        return Codec.getShortLE(buffer, offset + PHASE_QUALIFIER_OFFSET);
    }

    /**
     * NoQualifier
     *
     * @return bit 0 of {@link #phaseQualifier()}
     */
    public boolean phaseQualifierNoQualifier() {
        return (phaseQualifier() & 1L) != 0L;
    }

    /**
     * CallBBOOnly
     *
     * @return bit 1 of {@link #phaseQualifier()}
     */
    public boolean phaseQualifierCallBboOnly() {
        return ((phaseQualifier() >>> 1) & 1L) != 0L;
    }

    /**
     * TradingAtLast
     *
     * @return bit 2 of {@link #phaseQualifier()}
     */
    public boolean phaseQualifierTradingAtLast() {
        return ((phaseQualifier() >>> 2) & 1L) != 0L;
    }

    /**
     * RandomUncrossing
     *
     * @return bit 3 of {@link #phaseQualifier()}
     */
    public boolean phaseQualifierRandomUncrossing() {
        return ((phaseQualifier() >>> 3) & 1L) != 0L;
    }

    /**
     * Suspended
     *
     * @return bit 4 of {@link #phaseQualifier()}
     */
    public boolean phaseQualifierSuspended() {
        return ((phaseQualifier() >>> 4) & 1L) != 0L;
    }

    /**
     * WholesaleAllowed
     *
     * @return bit 5 of {@link #phaseQualifier()}
     */
    public boolean phaseQualifierWholesaleAllowed() {
        return ((phaseQualifier() >>> 5) & 1L) != 0L;
    }

    /**
     * StressedMarketConditions
     *
     * @return bit 6 of {@link #phaseQualifier()}
     */
    public boolean phaseQualifierStressedMarketConditions() {
        return ((phaseQualifier() >>> 6) & 1L) != 0L;
    }

    /**
     * ExceptionalMarketConditions
     *
     * @return bit 7 of {@link #phaseQualifier()}
     */
    public boolean phaseQualifierExceptionalMarketConditions() {
        return ((phaseQualifier() >>> 7) & 1L) != 0L;
    }

    /**
     * PriceImprovementOnly
     *
     * @return bit 8 of {@link #phaseQualifier()}
     */
    public boolean phaseQualifierPriceImprovementOnly() {
        return ((phaseQualifier() >>> 8) & 1L) != 0L;
    }

    /**
     * QuotingPeriod
     *
     * @return bit 9 of {@link #phaseQualifier()}
     */
    public boolean phaseQualifierQuotingPeriod() {
        return ((phaseQualifier() >>> 9) & 1L) != 0L;
    }

    /**
     * ExecutionPreventionAcrossAllFirms
     *
     * @return bit 10 of {@link #phaseQualifier()}
     */
    public boolean phaseQualifierExecutionPreventionAcrossAllFirms() {
        return ((phaseQualifier() >>> 10) & 1L) != 0L;
    }

    /**
     * 5 reserved bits
     *
     * @return bits 11 through 15 of {@link #phaseQualifier()}
     */
    public int phaseQualifierReserved12To() {
        return (int) ((phaseQualifier() >>> 11) & 0x1FL);
    }

    /**
     * tradingPeriod
     *
     * @return the value, or null when the protocol declares none for {@link #tradingPeriodRaw()}
     */
    public TradingPeriod tradingPeriod() {
        return TradingPeriod.get(tradingPeriodRaw());
    }

    /**
     * tradingPeriod
     *
     * @return the value as it was sent
     */
    public short tradingPeriodRaw() {
        return (short) (buffer.getByte(offset + TRADING_PERIOD_OFFSET) & 0xFF);
    }

    /**
     * tradingSide
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSideRaw()}
     */
    public TradingSide tradingSide() {
        return TradingSide.get(tradingSideRaw());
    }

    /**
     * tradingSide
     *
     * @return the value as it was sent
     */
    public short tradingSideRaw() {
        return (short) (buffer.getByte(offset + TRADING_SIDE_OFFSET) & 0xFF);
    }

    /**
     * priceLimits
     *
     * @return the value, or null when the protocol declares none for {@link #priceLimitsRaw()}
     */
    public PriceLimits priceLimits() {
        return PriceLimits.get(priceLimitsRaw());
    }

    /**
     * priceLimits
     *
     * @return the value as it was sent
     */
    public short priceLimitsRaw() {
        return (short) (buffer.getByte(offset + PRICE_LIMITS_OFFSET) & 0xFF);
    }

    /**
     * quoteSpreadMultiplier
     *
     * @return the value, or null when the protocol declares none for {@link #quoteSpreadMultiplierRaw()}
     */
    public QuoteSpreadMultiplier quoteSpreadMultiplier() {
        return QuoteSpreadMultiplier.get(quoteSpreadMultiplierRaw());
    }

    /**
     * quoteSpreadMultiplier
     *
     * @return the value as it was sent
     */
    public short quoteSpreadMultiplierRaw() {
        return (short) (buffer.getByte(offset + QUOTE_SPREAD_MULTIPLIER_OFFSET) & 0xFF);
    }

    /**
     * orderEntryQualifier
     *
     * @return the value, or null when the protocol declares none for {@link #orderEntryQualifierRaw()}
     */
    public OrderEntryQualifier orderEntryQualifier() {
        return OrderEntryQualifier.get(orderEntryQualifierRaw());
    }

    /**
     * orderEntryQualifier
     *
     * @return the value as it was sent
     */
    public short orderEntryQualifierRaw() {
        return (short) (buffer.getByte(offset + ORDER_ENTRY_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * session
     *
     * @return the value, or null when the protocol declares none for {@link #sessionRaw()}
     */
    public Session session() {
        return Session.get(sessionRaw());
    }

    /**
     * session
     *
     * @return the value as it was sent
     */
    public short sessionRaw() {
        return (short) (buffer.getByte(offset + SESSION_OFFSET) & 0xFF);
    }

    /**
     * scheduledEvent
     *
     * @return the value, or null when the protocol declares none for {@link #scheduledEventRaw()}
     */
    public ScheduledEvent scheduledEvent() {
        return ScheduledEvent.get(scheduledEventRaw());
    }

    /**
     * scheduledEvent
     *
     * @return the value as it was sent
     */
    public short scheduledEventRaw() {
        return (short) (buffer.getByte(offset + SCHEDULED_EVENT_OFFSET) & 0xFF);
    }

    /**
     * scheduledEventTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long scheduledEventTime() {
        return Codec.getLongLE(buffer, offset + SCHEDULED_EVENT_TIME_OFFSET);
    }

    /**
     * tradingGroupOrderEntryQualifier
     *
     * @return the value, or null when the protocol declares none for {@link #tradingGroupOrderEntryQualifierRaw()}
     */
    public TradingGroupOrderEntryQualifier tradingGroupOrderEntryQualifier() {
        return TradingGroupOrderEntryQualifier.get(tradingGroupOrderEntryQualifierRaw());
    }

    /**
     * tradingGroupOrderEntryQualifier
     *
     * @return the value as it was sent
     */
    public short tradingGroupOrderEntryQualifierRaw() {
        return (short) (buffer.getByte(offset + TRADING_GROUP_ORDER_ENTRY_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * instrumentOrderEntryQualifier
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentOrderEntryQualifierRaw()}
     */
    public InstrumentOrderEntryQualifier instrumentOrderEntryQualifier() {
        return InstrumentOrderEntryQualifier.get(instrumentOrderEntryQualifierRaw());
    }

    /**
     * instrumentOrderEntryQualifier
     *
     * @return the value as it was sent
     */
    public short instrumentOrderEntryQualifierRaw() {
        return (short) (buffer.getByte(offset + INSTRUMENT_ORDER_ENTRY_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * phaseTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long phaseTime() {
        return Codec.getLongLE(buffer, offset + PHASE_TIME_OFFSET);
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
     * priceLimitStyle
     *
     * @return the value, or null when the protocol declares none for {@link #priceLimitStyleRaw()}
     */
    public PriceLimitStyle priceLimitStyle() {
        return PriceLimitStyle.get(priceLimitStyleRaw());
    }

    /**
     * priceLimitStyle
     *
     * @return the value as it was sent
     */
    public short priceLimitStyleRaw() {
        return (short) (buffer.getByte(offset + PRICE_LIMIT_STYLE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        PhaseId phaseId = phaseId();
        if (phaseId == null) {
            builder.append(", phaseId=").append(phaseIdRaw());
        }
        else {
            builder.append(", phaseId=").append(phaseId.name());
        }
        TradingGroupState tradingGroupState = tradingGroupState();
        if (tradingGroupState == null) {
            builder.append(", tradingGroupState=").append(tradingGroupStateRaw());
        }
        else {
            builder.append(", tradingGroupState=").append(tradingGroupState.name());
        }
        InstrumentState instrumentState = instrumentState();
        if (instrumentState == null) {
            builder.append(", instrumentState=").append(instrumentStateRaw());
        }
        else {
            builder.append(", instrumentState=").append(instrumentState.name());
        }
        ChangeType changeType = changeType();
        if (changeType == null) {
            builder.append(", changeType=").append(changeTypeRaw());
        }
        else {
            builder.append(", changeType=").append(changeType.name());
        }
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", eventTime=").append(eventTime());
        BookState bookState = bookState();
        if (bookState == null) {
            builder.append(", bookState=").append(bookStateRaw());
        }
        else {
            builder.append(", bookState=").append(bookState.name());
        }
        StatusReason statusReason = statusReason();
        if (statusReason == null) {
            builder.append(", statusReason=").append(statusReasonRaw());
        }
        else {
            builder.append(", statusReason=").append(statusReason.name());
        }
        builder.append(", phaseQualifier=").append(phaseQualifier());
        TradingPeriod tradingPeriod = tradingPeriod();
        if (tradingPeriod == null) {
            builder.append(", tradingPeriod=").append(tradingPeriodRaw());
        }
        else {
            builder.append(", tradingPeriod=").append(tradingPeriod.name());
        }
        TradingSide tradingSide = tradingSide();
        if (tradingSide == null) {
            builder.append(", tradingSide=").append(tradingSideRaw());
        }
        else {
            builder.append(", tradingSide=").append(tradingSide.name());
        }
        PriceLimits priceLimits = priceLimits();
        if (priceLimits == null) {
            builder.append(", priceLimits=").append(priceLimitsRaw());
        }
        else {
            builder.append(", priceLimits=").append(priceLimits.name());
        }
        QuoteSpreadMultiplier quoteSpreadMultiplier = quoteSpreadMultiplier();
        if (quoteSpreadMultiplier == null) {
            builder.append(", quoteSpreadMultiplier=").append(quoteSpreadMultiplierRaw());
        }
        else {
            builder.append(", quoteSpreadMultiplier=").append(quoteSpreadMultiplier.name());
        }
        OrderEntryQualifier orderEntryQualifier = orderEntryQualifier();
        if (orderEntryQualifier == null) {
            builder.append(", orderEntryQualifier=").append(orderEntryQualifierRaw());
        }
        else {
            builder.append(", orderEntryQualifier=").append(orderEntryQualifier.name());
        }
        Session session = session();
        if (session == null) {
            builder.append(", session=").append(sessionRaw());
        }
        else {
            builder.append(", session=").append(session.name());
        }
        ScheduledEvent scheduledEvent = scheduledEvent();
        if (scheduledEvent == null) {
            builder.append(", scheduledEvent=").append(scheduledEventRaw());
        }
        else {
            builder.append(", scheduledEvent=").append(scheduledEvent.name());
        }
        builder.append(", scheduledEventTime=").append(scheduledEventTime());
        TradingGroupOrderEntryQualifier tradingGroupOrderEntryQualifier = tradingGroupOrderEntryQualifier();
        if (tradingGroupOrderEntryQualifier == null) {
            builder.append(", tradingGroupOrderEntryQualifier=").append(tradingGroupOrderEntryQualifierRaw());
        }
        else {
            builder.append(", tradingGroupOrderEntryQualifier=").append(tradingGroupOrderEntryQualifier.name());
        }
        InstrumentOrderEntryQualifier instrumentOrderEntryQualifier = instrumentOrderEntryQualifier();
        if (instrumentOrderEntryQualifier == null) {
            builder.append(", instrumentOrderEntryQualifier=").append(instrumentOrderEntryQualifierRaw());
        }
        else {
            builder.append(", instrumentOrderEntryQualifier=").append(instrumentOrderEntryQualifier.name());
        }
        builder.append(", phaseTime=").append(Long.toUnsignedString(phaseTime()));
        builder.append(", contractSymbolIndex=").append(contractSymbolIndex());
        PriceLimitStyle priceLimitStyle = priceLimitStyle();
        if (priceLimitStyle == null) {
            builder.append(", priceLimitStyle=").append(priceLimitStyleRaw());
        }
        else {
            builder.append(", priceLimitStyle=").append(priceLimitStyle.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
