package omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.messages.application;

import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.enums.InstrumentTradingStatus;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.enums.InstrumentTradingStatusReason;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.enums.TradingSession;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.Codec;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.Message;
import omi.flyweights.memx.memxoptions.memoirdepth.sbe.v1_6_a.types.TextView;

/**
 * Represents the OptionsInstrumentStatusMessage message from the MemoirDepth protocol.
 *
 * <p>
 * OptionsInstrumentStatusMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsInstrumentStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Instrument Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #instrumentTradingStatus()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TRADING_STATUS_OFFSET = 16;

    /**
     * Where {@link #instrumentTradingStatusReason()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TRADING_STATUS_REASON_OFFSET = 17;

    /**
     * Where {@link #tradingSession()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_OFFSET = 18;

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsInstrumentStatusMessage() {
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
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * InstrumentTradingStatus
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTradingStatusRaw()}
     */
    public InstrumentTradingStatus instrumentTradingStatus() {
        return InstrumentTradingStatus.get(instrumentTradingStatusRaw());
    }

    /**
     * InstrumentTradingStatus
     *
     * @return the value as it was sent
     */
    public char instrumentTradingStatusRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * InstrumentTradingStatusReason
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTradingStatusReasonRaw()}
     */
    public InstrumentTradingStatusReason instrumentTradingStatusReason() {
        return InstrumentTradingStatusReason.get(instrumentTradingStatusReasonRaw());
    }

    /**
     * InstrumentTradingStatusReason
     *
     * @return the value as it was sent
     */
    public char instrumentTradingStatusReasonRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TRADING_STATUS_REASON_OFFSET) & 0xFF);
    }

    /**
     * TradingSession
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionRaw()}
     */
    public TradingSession tradingSession() {
        return TradingSession.get(tradingSessionRaw());
    }

    /**
     * TradingSession
     *
     * @return the value as it was sent
     */
    public char tradingSessionRaw() {
        return (char) (buffer.getByte(offset + TRADING_SESSION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        InstrumentTradingStatus instrumentTradingStatus = instrumentTradingStatus();
        if (instrumentTradingStatus == null) {
            builder.append(", instrumentTradingStatus=").append(instrumentTradingStatusRaw());
        }
        else {
            builder.append(", instrumentTradingStatus=").append(instrumentTradingStatus.name());
        }
        InstrumentTradingStatusReason instrumentTradingStatusReason = instrumentTradingStatusReason();
        if (instrumentTradingStatusReason == null) {
            builder.append(", instrumentTradingStatusReason=").append(instrumentTradingStatusReasonRaw());
        }
        else {
            builder.append(", instrumentTradingStatusReason=").append(instrumentTradingStatusReason.name());
        }
        TradingSession tradingSession = tradingSession();
        if (tradingSession == null) {
            builder.append(", tradingSession=").append(tradingSessionRaw());
        }
        else {
            builder.append(", tradingSession=").append(tradingSession.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
