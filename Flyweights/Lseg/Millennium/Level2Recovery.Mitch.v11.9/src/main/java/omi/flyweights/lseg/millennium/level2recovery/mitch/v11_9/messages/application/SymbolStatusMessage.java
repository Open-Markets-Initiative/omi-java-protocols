package omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.messages.application;

import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.enums.BookType;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.enums.SessionChangeReason;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.enums.TradingStatus;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Codec;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Flyweight;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.Message;
import omi.flyweights.lseg.millennium.level2recovery.mitch.v11_9.types.TextView;

/**
 * Represents the SymbolStatusMessage message from the Level2Recovery protocol.
 *
 * <p>
 * Indicates the trading session (pre-opening, regular trading, etc.) that currently applies to an instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 10;

    /**
     * Where {@link #symbolStatusFlags()} starts, from the message's start.
     */
    public static final int SYMBOL_STATUS_FLAGS_OFFSET = 11;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 12;

    /**
     * Where {@link #sessionChangeReason()} starts, from the message's start.
     */
    public static final int SESSION_CHANGE_REASON_OFFSET = 16;

    /**
     * Where {@link #newEndTime()} starts, from the message's start.
     */
    public static final int NEW_END_TIME_OFFSET = 17;

    /**
     * Where {@link #bookType()} starts, from the message's start.
     */
    public static final int BOOK_TYPE_OFFSET = 25;

    private final TextView reasonView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolStatusMessage() {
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
     * Nanoseconds since last Time message, accurate to the nearest microsecond.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument the request relates to. The field should contain only zeros if it does not relate to an instrument.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading Status
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Trading Status
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Symbol Status Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte symbolStatusFlags() {
        return buffer.getByte(offset + SYMBOL_STATUS_FLAGS_OFFSET);
    }

    /**
     * Unused
     *
     * @return bits 0 through 4 of {@link #symbolStatusFlags()}
     */
    public int symbolStatusFlagsUnused5() {
        return (int) (symbolStatusFlags() & 0x1FL);
    }

    /**
     * Firm Quote
     *
     * @return bit 5 of {@link #symbolStatusFlags()}
     */
    public boolean symbolStatusFlagsFirmQuote() {
        return ((symbolStatusFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 6 through 7 of {@link #symbolStatusFlags()}
     */
    public int symbolStatusFlagsUnused2() {
        return (int) ((symbolStatusFlags() >>> 6) & 0x3L);
    }

    /**
     * Reason for the manual session change or the trading halt.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reason() {
        return reasonView.wrap(buffer, offset + REASON_OFFSET);
    }

    /**
     * Reason for the manual session change or the trading halt.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reasonRaw() {
        return (Codec.getIntBE(buffer, offset + REASON_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Session Change Reason
     *
     * @return the value, or null when the protocol declares none for {@link #sessionChangeReasonRaw()}
     */
    public SessionChangeReason sessionChangeReason() {
        return SessionChangeReason.get(sessionChangeReasonRaw());
    }

    /**
     * Session Change Reason
     *
     * @return the value as it was sent
     */
    public short sessionChangeReasonRaw() {
        return (short) (buffer.getByte(offset + SESSION_CHANGE_REASON_OFFSET) & 0xFF);
    }

    /**
     * New time the session will end. Will only be stamped if the session change was not in the original schedule e.g. AESP auction call or unscheduled session.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long newEndTime() {
        return Codec.getClock(buffer, offset + NEW_END_TIME_OFFSET, 8, "hh:ii:ss");
    }

    /**
     * Book Type
     *
     * @return the value, or null when the protocol declares none for {@link #bookTypeRaw()}
     */
    public BookType bookType() {
        return BookType.get(bookTypeRaw());
    }

    /**
     * Book Type
     *
     * @return the value as it was sent
     */
    public short bookTypeRaw() {
        return (short) (buffer.getByte(offset + BOOK_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", instrumentId=").append(instrumentId());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", symbolStatusFlags=").append(symbolStatusFlags());
        builder.append(", reason=").append(reason());
        SessionChangeReason sessionChangeReason = sessionChangeReason();
        if (sessionChangeReason == null) {
            builder.append(", sessionChangeReason=").append(sessionChangeReasonRaw());
        }
        else {
            builder.append(", sessionChangeReason=").append(sessionChangeReason.name());
        }
        builder.append(", newEndTime=");
        Codec.appendText(builder, buffer, offset + NEW_END_TIME_OFFSET, 8);
        BookType bookType = bookType();
        if (bookType == null) {
            builder.append(", bookType=").append(bookTypeRaw());
        }
        else {
            builder.append(", bookType=").append(bookType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
