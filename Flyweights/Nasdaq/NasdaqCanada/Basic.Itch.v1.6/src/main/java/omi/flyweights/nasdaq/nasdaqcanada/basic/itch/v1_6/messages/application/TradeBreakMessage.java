package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application;

import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums.OriginatingMarketCenterIdentifier;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Codec;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Message;

/**
 * Represents the TradeBreakMessage message from the Basic protocol.
 *
 * <p>
 * Sent if a Trade is cancelled during the same day as its execution.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeBreakMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Break Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 0;

    /**
     * Where {@link #tradeControlNumber()} starts, from the message's start.
     */
    public static final int TRADE_CONTROL_NUMBER_OFFSET = 8;

    /**
     * Where {@link #originatingMarketCenterIdentifier()} starts, from the message's start.
     */
    public static final int ORIGINATING_MARKET_CENTER_IDENTIFIER_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeBreakMessage() {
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
     * Denotes the time stamp of the Nasdaq Canada trading book that generated the quote message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timeStamp() {
        return Codec.getLongBE(buffer, offset + TIME_STAMP_OFFSET);
    }

    /**
     * Indicates the source's internal control number associated with the given trade transaction.
     *
     * @return the value
     */
    public long tradeControlNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_CONTROL_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the Nasdaq Canada trading book that generated the trade message.
     *
     * @return the value, or null when the protocol declares none for {@link #originatingMarketCenterIdentifierRaw()}
     */
    public OriginatingMarketCenterIdentifier originatingMarketCenterIdentifier() {
        return OriginatingMarketCenterIdentifier.get(originatingMarketCenterIdentifierRaw());
    }

    /**
     * Denotes the Nasdaq Canada trading book that generated the trade message.
     *
     * @return the value as it was sent
     */
    public char originatingMarketCenterIdentifierRaw() {
        return (char) (buffer.getByte(offset + ORIGINATING_MARKET_CENTER_IDENTIFIER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeStamp=").append(Long.toUnsignedString(timeStamp()));
        builder.append(", tradeControlNumber=").append(tradeControlNumber());
        OriginatingMarketCenterIdentifier originatingMarketCenterIdentifier = originatingMarketCenterIdentifier();
        if (originatingMarketCenterIdentifier == null) {
            builder.append(", originatingMarketCenterIdentifier=").append(originatingMarketCenterIdentifierRaw());
        }
        else {
            builder.append(", originatingMarketCenterIdentifier=").append(originatingMarketCenterIdentifier.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
