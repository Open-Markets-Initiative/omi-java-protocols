package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application;

import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums.OriginatingMarketCenterIdentifier;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Codec;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Message;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.TextView;

/**
 * Represents the TradeCorrectionMessage message from the Basic protocol.
 *
 * <p>
 * Sent if a Trade is corrected during the same day as its execution.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 47;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 0;

    /**
     * Where {@link #originatingMarketCenterIdentifier()} starts, from the message's start.
     */
    public static final int ORIGINATING_MARKET_CENTER_IDENTIFIER_OFFSET = 8;

    /**
     * Where {@link #stockSymbol()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_OFFSET = 9;

    /**
     * Where {@link #originalTradeNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_NUMBER_OFFSET = 19;

    /**
     * Where {@link #originalTradePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #originalTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #originalTradeSize()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_SIZE_OFFSET = 31;

    /**
     * Where {@link #correctedTradePrice()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_PRICE_OFFSET = 35;

    /**
     * The decimal places of {@link #correctedTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_TRADE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #correctedTradeSize()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_SIZE_OFFSET = 43;

    private final TextView stockSymbolView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCorrectionMessage() {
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

    /**
     * Denotes the Nasdaq Canada stock identifier for which the QBBO quotation message is being generated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockSymbol() {
        return stockSymbolView.wrap(buffer, offset + STOCK_SYMBOL_OFFSET);
    }

    /**
     * Indicates the source's internal number associated with the given trade transaction.
     *
     * @return the value
     */
    public long originalTradeNumber() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_TRADE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price associated with the original trade transaction.
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_PRICE_DECIMALS
     */
    public long originalTradePrice() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_TRADE_PRICE_OFFSET);
    }

    /**
     * Indicates the reported number of shares on the original trade transaction.
     *
     * @return the value
     */
    public long originalTradeSize() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price associated with the trade correction being reported.
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_TRADE_PRICE_DECIMALS
     */
    public long correctedTradePrice() {
        return Codec.getLongBE(buffer, offset + CORRECTED_TRADE_PRICE_OFFSET);
    }

    /**
     * Indicates the reported number of shares on the trade correction.
     *
     * @return the value
     */
    public long correctedTradeSize() {
        return Codec.getIntBE(buffer, offset + CORRECTED_TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeStamp=").append(Long.toUnsignedString(timeStamp()));
        OriginatingMarketCenterIdentifier originatingMarketCenterIdentifier = originatingMarketCenterIdentifier();
        if (originatingMarketCenterIdentifier == null) {
            builder.append(", originatingMarketCenterIdentifier=").append(originatingMarketCenterIdentifierRaw());
        }
        else {
            builder.append(", originatingMarketCenterIdentifier=").append(originatingMarketCenterIdentifier.name());
        }
        builder.append(", stockSymbol=").append(stockSymbol());
        builder.append(", originalTradeNumber=").append(originalTradeNumber());
        builder.append(", originalTradePrice=").append(Long.toUnsignedString(originalTradePrice()));
        builder.append(", originalTradeSize=").append(originalTradeSize());
        builder.append(", correctedTradePrice=").append(Long.toUnsignedString(correctedTradePrice()));
        builder.append(", correctedTradeSize=").append(correctedTradeSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
