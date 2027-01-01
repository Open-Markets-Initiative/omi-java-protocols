package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.SessionChangeReason;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.SubBook;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.TradingStatus;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.TextView;

/**
 * Represents the SymbolStatusMessage message from the RealTime protocol.
 *
 * <p>
 * Indicates the trading session (e.g. pre-opening, regular trading, etc.) that currently applies to an instrument.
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
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 16;

    /**
     * Where {@link #symbolStatusFlags()} starts, from the message's start.
     */
    public static final int SYMBOL_STATUS_FLAGS_OFFSET = 17;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 18;

    /**
     * Where {@link #sessionChangeReason()} starts, from the message's start.
     */
    public static final int SESSION_CHANGE_REASON_OFFSET = 22;

    /**
     * Where {@link #newEndTime()} starts, from the message's start.
     */
    public static final int NEW_END_TIME_OFFSET = 23;

    /**
     * Where {@link #subBook()} starts, from the message's start.
     */
    public static final int SUB_BOOK_OFFSET = 31;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView haltReasonView = new TextView(4, (byte) ' ', false, true);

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
     * Nanoseconds offset from the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument's symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Trading session that applies to the instrument.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Trading session that applies to the instrument.
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Flags of the Symbol Status message, which the document labels Flags and reserves for future use.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte symbolStatusFlags() {
        return buffer.getByte(offset + SYMBOL_STATUS_FLAGS_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return bits 0 through 7 of {@link #symbolStatusFlags()}
     */
    public int symbolStatusFlagsReserved() {
        return (int) (symbolStatusFlags() & 0xFFL);
    }

    /**
     * Reason for the trading halt. This field will contain only spaces if Trading Status is not "H".
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView haltReason() {
        return haltReasonView.wrap(buffer, offset + HALT_REASON_OFFSET);
    }

    /**
     * Reason for the trading halt. This field will contain only spaces if Trading Status is not "H".
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long haltReasonRaw() {
        return (Codec.getIntBE(buffer, offset + HALT_REASON_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Reason for the session change.
     *
     * @return the value, or null when the protocol declares none for {@link #sessionChangeReasonRaw()}
     */
    public SessionChangeReason sessionChangeReason() {
        return SessionChangeReason.get(sessionChangeReasonRaw());
    }

    /**
     * Reason for the session change.
     *
     * @return the value as it was sent
     */
    public short sessionChangeReasonRaw() {
        return (short) (buffer.getByte(offset + SESSION_CHANGE_REASON_OFFSET) & 0xFF);
    }

    /**
     * New session end time specified in terms of local time for server (i.e. not UTC). The field will contain only spaces if Session Change Reason is "0" or "9".
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long newEndTime() {
        return Codec.getClock(buffer, offset + NEW_END_TIME_OFFSET, 8, "hh:ii:ss");
    }

    /**
     * Order book the status relates to.
     *
     * @return the value, or null when the protocol declares none for {@link #subBookRaw()}
     */
    public SubBook subBook() {
        return SubBook.get(subBookRaw());
    }

    /**
     * Order book the status relates to.
     *
     * @return the value as it was sent
     */
    public short subBookRaw() {
        return (short) (buffer.getByte(offset + SUB_BOOK_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", symbol=").append(symbol());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", symbolStatusFlags=").append(symbolStatusFlags());
        builder.append(", haltReason=").append(haltReason());
        SessionChangeReason sessionChangeReason = sessionChangeReason();
        if (sessionChangeReason == null) {
            builder.append(", sessionChangeReason=").append(sessionChangeReasonRaw());
        }
        else {
            builder.append(", sessionChangeReason=").append(sessionChangeReason.name());
        }
        builder.append(", newEndTime=");
        Codec.appendText(builder, buffer, offset + NEW_END_TIME_OFFSET, 8);
        SubBook subBook = subBook();
        if (subBook == null) {
            builder.append(", subBook=").append(subBookRaw());
        }
        else {
            builder.append(", subBook=").append(subBook.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
