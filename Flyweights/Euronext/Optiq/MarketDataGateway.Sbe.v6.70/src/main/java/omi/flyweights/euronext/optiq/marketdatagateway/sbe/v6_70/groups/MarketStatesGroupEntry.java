package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.groups;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums.BookState;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums.ChangeType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums.InstrumentState;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums.OrderEntryQualifier;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums.PriceLimits;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums.QuoteSpreadMultiplier;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums.ScheduledEvent;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums.Session;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums.StatusReason;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums.TradingPeriodOptional;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums.TradingPhase;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.enums.TradingSide;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_70.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Market States Group.
 *
 * <p>
 * MarketStates
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MarketStatesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #changeType()} starts, from the entry's start.
     */
    public static final int CHANGE_TYPE_OFFSET = 0;

    /**
     * Where {@link #symbolIndex()} starts, from the entry's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 1;

    /**
     * Where {@link #eventTime()} starts, from the entry's start.
     */
    public static final int EVENT_TIME_OFFSET = 5;

    /**
     * Where {@link #bookState()} starts, from the entry's start.
     */
    public static final int BOOK_STATE_OFFSET = 13;

    /**
     * Where {@link #statusReason()} starts, from the entry's start.
     */
    public static final int STATUS_REASON_OFFSET = 14;

    /**
     * Where {@link #phaseQualifier()} starts, from the entry's start.
     */
    public static final int PHASE_QUALIFIER_OFFSET = 15;

    /**
     * Where {@link #tradingPeriodOptional()} starts, from the entry's start.
     */
    public static final int TRADING_PERIOD_OPTIONAL_OFFSET = 17;

    /**
     * Where {@link #tradingSide()} starts, from the entry's start.
     */
    public static final int TRADING_SIDE_OFFSET = 18;

    /**
     * Where {@link #priceLimits()} starts, from the entry's start.
     */
    public static final int PRICE_LIMITS_OFFSET = 19;

    /**
     * Where {@link #quoteSpreadMultiplier()} starts, from the entry's start.
     */
    public static final int QUOTE_SPREAD_MULTIPLIER_OFFSET = 20;

    /**
     * Where {@link #orderEntryQualifier()} starts, from the entry's start.
     */
    public static final int ORDER_ENTRY_QUALIFIER_OFFSET = 21;

    /**
     * Where {@link #session()} starts, from the entry's start.
     */
    public static final int SESSION_OFFSET = 22;

    /**
     * Where {@link #scheduledEvent()} starts, from the entry's start.
     */
    public static final int SCHEDULED_EVENT_OFFSET = 23;

    /**
     * Where {@link #scheduledEventTime()} starts, from the entry's start.
     */
    public static final int SCHEDULED_EVENT_TIME_OFFSET = 24;

    /**
     * Where {@link #instrumentState()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_STATE_OFFSET = 32;

    /**
     * Where {@link #tradingPhase()} starts, from the entry's start.
     */
    public static final int TRADING_PHASE_OFFSET = 33;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MarketStatesGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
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
     * 1 unused bit
     *
     * @return bit 8 of {@link #phaseQualifier()}
     */
    public boolean phaseQualifierUnusedBit() {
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
     * @return the value, or null when the protocol declares none for {@link #tradingPeriodOptionalRaw()}
     */
    public TradingPeriodOptional tradingPeriodOptional() {
        return TradingPeriodOptional.get(tradingPeriodOptionalRaw());
    }

    /**
     * tradingPeriod
     *
     * @return the value as it was sent
     */
    public short tradingPeriodOptionalRaw() {
        return (short) (buffer.getByte(offset + TRADING_PERIOD_OPTIONAL_OFFSET) & 0xFF);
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
     * tradingPhase
     *
     * @return the value, or null when the protocol declares none for {@link #tradingPhaseRaw()}
     */
    public TradingPhase tradingPhase() {
        return TradingPhase.get(tradingPhaseRaw());
    }

    /**
     * tradingPhase
     *
     * @return the value as it was sent
     */
    public short tradingPhaseRaw() {
        return (short) (buffer.getByte(offset + TRADING_PHASE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        ChangeType changeType = changeType();
        if (changeType == null) {
            builder.append("changeType=").append(changeTypeRaw());
        }
        else {
            builder.append("changeType=").append(changeType.name());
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
        TradingPeriodOptional tradingPeriodOptional = tradingPeriodOptional();
        if (tradingPeriodOptional == null) {
            builder.append(", tradingPeriodOptional=").append(tradingPeriodOptionalRaw());
        }
        else {
            builder.append(", tradingPeriodOptional=").append(tradingPeriodOptional.name());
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
        InstrumentState instrumentState = instrumentState();
        if (instrumentState == null) {
            builder.append(", instrumentState=").append(instrumentStateRaw());
        }
        else {
            builder.append(", instrumentState=").append(instrumentState.name());
        }
        TradingPhase tradingPhase = tradingPhase();
        if (tradingPhase == null) {
            builder.append(", tradingPhase=").append(tradingPhaseRaw());
        }
        else {
            builder.append(", tradingPhase=").append(tradingPhase.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
