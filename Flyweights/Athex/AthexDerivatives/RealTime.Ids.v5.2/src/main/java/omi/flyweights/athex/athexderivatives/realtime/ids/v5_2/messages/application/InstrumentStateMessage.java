package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.HaltSuspendReason;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.InstrumentStatus;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.PhaseId;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Codec;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Flyweight;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.TextView;

/**
 * Represents the InstrumentStateMessage message from the RealTime protocol.
 *
 * <p>
 * Transmitted at the beginning of the trading day, and whenever the instrument changes its trading phase or its status
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentStateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument State Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #phaseId()} starts, from the message's start.
     */
    public static final int PHASE_ID_OFFSET = 15;

    /**
     * Where {@link #instrumentStatus()} starts, from the message's start.
     */
    public static final int INSTRUMENT_STATUS_OFFSET = 16;

    /**
     * Where {@link #haltSuspendReason()} starts, from the message's start.
     */
    public static final int HALT_SUSPEND_REASON_OFFSET = 17;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 18;

    private final TextView symbolView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentStateMessage() {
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
     * The Instrument's fifteen character symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The Instrument's trading phase
     *
     * @return the value, or null when the protocol declares none for {@link #phaseIdRaw()}
     */
    public PhaseId phaseId() {
        return PhaseId.get(phaseIdRaw());
    }

    /**
     * The Instrument's trading phase
     *
     * @return the value as it was sent
     */
    public char phaseIdRaw() {
        return (char) (buffer.getByte(offset + PHASE_ID_OFFSET) & 0xFF);
    }

    /**
     * The Instrument's status
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentStatusRaw()}
     */
    public InstrumentStatus instrumentStatus() {
        return InstrumentStatus.get(instrumentStatusRaw());
    }

    /**
     * The Instrument's status
     *
     * @return the value as it was sent
     */
    public char instrumentStatusRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The Reason for Halting or Suspending the Instrument
     *
     * @return the value, or null when the protocol declares none for {@link #haltSuspendReasonRaw()}
     */
    public HaltSuspendReason haltSuspendReason() {
        return HaltSuspendReason.get(haltSuspendReasonRaw());
    }

    /**
     * The Reason for Halting or Suspending the Instrument
     *
     * @return the value as it was sent
     */
    public char haltSuspendReasonRaw() {
        return (char) (buffer.getByte(offset + HALT_SUSPEND_REASON_OFFSET) & 0xFF);
    }

    /**
     * Time the message was created in the Trading System, as local time to the microsecond
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long timeStamp() {
        return Codec.getClock(buffer, offset + TIME_STAMP_OFFSET, 20, "yyyyooddhhiissffffff");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        PhaseId phaseId = phaseId();
        if (phaseId == null) {
            builder.append(", phaseId=").append(phaseIdRaw());
        }
        else {
            builder.append(", phaseId=").append(phaseId.name());
        }
        InstrumentStatus instrumentStatus = instrumentStatus();
        if (instrumentStatus == null) {
            builder.append(", instrumentStatus=").append(instrumentStatusRaw());
        }
        else {
            builder.append(", instrumentStatus=").append(instrumentStatus.name());
        }
        HaltSuspendReason haltSuspendReason = haltSuspendReason();
        if (haltSuspendReason == null) {
            builder.append(", haltSuspendReason=").append(haltSuspendReasonRaw());
        }
        else {
            builder.append(", haltSuspendReason=").append(haltSuspendReason.name());
        }
        builder.append(", timeStamp=");
        Codec.appendText(builder, buffer, offset + TIME_STAMP_OFFSET, 20);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
