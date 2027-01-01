package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_63.groups;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_63.enums.OrderEntryQualifier;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_63.enums.PhaseId;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_63.enums.ScheduledEvent;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_63.enums.Session;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_63.enums.TradingPeriod;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_63.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_63.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Timetables Group.
 *
 * <p>
 * Timetables
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class TimetablesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #phaseTime()} starts, from the entry's start.
     */
    public static final int PHASE_TIME_OFFSET = 0;

    /**
     * Where {@link #phaseId()} starts, from the entry's start.
     */
    public static final int PHASE_ID_OFFSET = 8;

    /**
     * Where {@link #phaseQualifier()} starts, from the entry's start.
     */
    public static final int PHASE_QUALIFIER_OFFSET = 9;

    /**
     * Where {@link #tradingPeriod()} starts, from the entry's start.
     */
    public static final int TRADING_PERIOD_OFFSET = 11;

    /**
     * Where {@link #orderEntryQualifier()} starts, from the entry's start.
     */
    public static final int ORDER_ENTRY_QUALIFIER_OFFSET = 12;

    /**
     * Where {@link #session()} starts, from the entry's start.
     */
    public static final int SESSION_OFFSET = 13;

    /**
     * Where {@link #scheduledEvent()} starts, from the entry's start.
     */
    public static final int SCHEDULED_EVENT_OFFSET = 14;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public TimetablesGroupEntry() {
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
     * phaseTime
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long phaseTime() {
        return Codec.getLongLE(buffer, offset + PHASE_TIME_OFFSET);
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("phaseTime=").append(Long.toUnsignedString(phaseTime()));
        PhaseId phaseId = phaseId();
        if (phaseId == null) {
            builder.append(", phaseId=").append(phaseIdRaw());
        }
        else {
            builder.append(", phaseId=").append(phaseId.name());
        }
        builder.append(", phaseQualifier=").append(phaseQualifier());
        TradingPeriod tradingPeriod = tradingPeriod();
        if (tradingPeriod == null) {
            builder.append(", tradingPeriod=").append(tradingPeriodRaw());
        }
        else {
            builder.append(", tradingPeriod=").append(tradingPeriod.name());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
