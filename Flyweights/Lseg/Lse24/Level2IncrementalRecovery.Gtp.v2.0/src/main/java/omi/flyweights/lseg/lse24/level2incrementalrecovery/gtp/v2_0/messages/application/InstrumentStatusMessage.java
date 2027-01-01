package omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v2_0.messages.application;

import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v2_0.enums.OrderBookType;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v2_0.enums.SessionChangeReason;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v2_0.enums.SourceVenue;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v2_0.enums.TradingStatus;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v2_0.types.Codec;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v2_0.types.Flyweight;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v2_0.types.Message;

/**
 * Represents the InstrumentStatusMessage message from the Level2IncrementalRecovery protocol.
 *
 * <p>
 * Used to communicate scheduled and unscheduled session changes. When sent in the recovery channel, used to indicate the current trading status of an instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 8;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 16;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 18;

    /**
     * Where {@link #sessionChangeReason()} starts, from the message's start.
     */
    public static final int SESSION_CHANGE_REASON_OFFSET = 19;

    /**
     * Where {@link #newEndTime()} starts, from the message's start.
     */
    public static final int NEW_END_TIME_OFFSET = 20;

    /**
     * Where {@link #orderBookType()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_TYPE_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentStatusMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * GTP Instrument identifier if Request Level is 0. Blank if not.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * Current Trading status of the Instrument. Populated only when the message is sent at the end of individual order book snapshots during a trading session.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Current Trading status of the Instrument. Populated only when the message is sent at the end of individual order book snapshots during a trading session.
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reason the trading session changed.
     *
     * @return the value, or null when the protocol declares none for {@link #sessionChangeReasonRaw()}
     */
    public SessionChangeReason sessionChangeReason() {
        return SessionChangeReason.get(sessionChangeReasonRaw());
    }

    /**
     * Reason the trading session changed.
     *
     * @return the value as it was sent
     */
    public short sessionChangeReasonRaw() {
        return (short) (buffer.getByte(offset + SESSION_CHANGE_REASON_OFFSET) & 0xFF);
    }

    /**
     * New time the session will end. The field will contain only spaces if Session Change Reason is '0' or the Session Change Reason is not present. New End Time will be in terms of the local time on the server (i.e., not UTC).
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long newEndTime() {
        return Codec.getClock(buffer, offset + NEW_END_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * Order book the status applies to.
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookTypeRaw()}
     */
    public OrderBookType orderBookType() {
        return OrderBookType.get(orderBookTypeRaw());
    }

    /**
     * Order book the status applies to.
     *
     * @return the value as it was sent
     */
    public short orderBookTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        SessionChangeReason sessionChangeReason = sessionChangeReason();
        if (sessionChangeReason == null) {
            builder.append(", sessionChangeReason=").append(sessionChangeReasonRaw());
        }
        else {
            builder.append(", sessionChangeReason=").append(sessionChangeReason.name());
        }
        builder.append(", newEndTime=");
        Codec.appendText(builder, buffer, offset + NEW_END_TIME_OFFSET, 6);
        OrderBookType orderBookType = orderBookType();
        if (orderBookType == null) {
            builder.append(", orderBookType=").append(orderBookTypeRaw());
        }
        else {
            builder.append(", orderBookType=").append(orderBookType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
