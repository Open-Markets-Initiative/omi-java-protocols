package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application;

import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Codec;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Flyweight;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Message;

/**
 * Represents the TradeCancellationMessage message from the Ntp protocol.
 *
 * <p>
 * This message is sent whenever a trade is cancelled by ASX
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancellationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancellation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #tradeableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADEABLE_INSTRUMENT_ID_OFFSET = 6;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancellationMessage() {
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
     * Nanoseconds portion of the Nanoseconds, accurate to 1,000 nanoseconds.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date. Represented as number of days since 1 January 1970.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifier of the Order Book.
     *
     * @return the value
     */
    public long tradeableInstrumentId() {
        return Codec.getIntBE(buffer, offset + TRADEABLE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Public trade id of the trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", tradeableInstrumentId=").append(tradeableInstrumentId());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
