package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application;

import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Codec;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Message;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.TextView;

/**
 * Represents the QuotationMessage message from the Basic protocol.
 *
 * <p>
 * Combined Quotation Report of the Nasdaq Canada best bid and offer, with size attributed to the CXC and CX2 trading books.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuotationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quotation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 0;

    /**
     * Where {@link #stockSymbol()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #nasdaqCanadaBestBidPrice()} starts, from the message's start.
     */
    public static final int NASDAQ_CANADA_BEST_BID_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #nasdaqCanadaBestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NASDAQ_CANADA_BEST_BID_PRICE_DECIMALS = 8;

    /**
     * Where {@link #nasdaqCanadaBestBidSize()} starts, from the message's start.
     */
    public static final int NASDAQ_CANADA_BEST_BID_SIZE_OFFSET = 26;

    /**
     * Where {@link #nasdaqCxcBestBidSize()} starts, from the message's start.
     */
    public static final int NASDAQ_CXC_BEST_BID_SIZE_OFFSET = 30;

    /**
     * Where {@link #nasdaqCx2BestBidSize()} starts, from the message's start.
     */
    public static final int NASDAQ_CX_2_BEST_BID_SIZE_OFFSET = 34;

    /**
     * Where {@link #nasdaqCanadaBestAskPrice()} starts, from the message's start.
     */
    public static final int NASDAQ_CANADA_BEST_ASK_PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #nasdaqCanadaBestAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NASDAQ_CANADA_BEST_ASK_PRICE_DECIMALS = 8;

    /**
     * Where {@link #nasdaqCanadaBestAskSize()} starts, from the message's start.
     */
    public static final int NASDAQ_CANADA_BEST_ASK_SIZE_OFFSET = 46;

    /**
     * Where {@link #nasdaqCxcBestAskSize()} starts, from the message's start.
     */
    public static final int NASDAQ_CXC_BEST_ASK_SIZE_OFFSET = 50;

    /**
     * Where {@link #nasdaqCx2BestAskSize()} starts, from the message's start.
     */
    public static final int NASDAQ_CX_2_BEST_ASK_SIZE_OFFSET = 54;

    private final TextView stockSymbolView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuotationMessage() {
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
     * Denotes the best bid price across Nasdaq Canada Market Centers.
     *
     * @return the raw integer, the value times ten to the power of NASDAQ_CANADA_BEST_BID_PRICE_DECIMALS
     */
    public long nasdaqCanadaBestBidPrice() {
        return Codec.getLongBE(buffer, offset + NASDAQ_CANADA_BEST_BID_PRICE_OFFSET);
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq Canada trading book(s) at the best bid price.
     *
     * @return the value
     */
    public long nasdaqCanadaBestBidSize() {
        return Codec.getIntBE(buffer, offset + NASDAQ_CANADA_BEST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq CXC trading book at the Nasdaq Canada best bid price.
     *
     * @return the value
     */
    public long nasdaqCxcBestBidSize() {
        return Codec.getIntBE(buffer, offset + NASDAQ_CXC_BEST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq CX2 trading book at the Nasdaq Canada best bid price.
     *
     * @return the value
     */
    public long nasdaqCx2BestBidSize() {
        return Codec.getIntBE(buffer, offset + NASDAQ_CX_2_BEST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the best ask price across Nasdaq Canada Market Centers.
     *
     * @return the raw integer, the value times ten to the power of NASDAQ_CANADA_BEST_ASK_PRICE_DECIMALS
     */
    public long nasdaqCanadaBestAskPrice() {
        return Codec.getLongBE(buffer, offset + NASDAQ_CANADA_BEST_ASK_PRICE_OFFSET);
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq Canada trading book(s) at the best ask price.
     *
     * @return the value
     */
    public long nasdaqCanadaBestAskSize() {
        return Codec.getIntBE(buffer, offset + NASDAQ_CANADA_BEST_ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq CXC trading book at the Nasdaq Canada best ask price.
     *
     * @return the value
     */
    public long nasdaqCxcBestAskSize() {
        return Codec.getIntBE(buffer, offset + NASDAQ_CXC_BEST_ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the aggregated number of shares available for display within the Nasdaq CX2 trading book at the Nasdaq Canada best ask price.
     *
     * @return the value
     */
    public long nasdaqCx2BestAskSize() {
        return Codec.getIntBE(buffer, offset + NASDAQ_CX_2_BEST_ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeStamp=").append(Long.toUnsignedString(timeStamp()));
        builder.append(", stockSymbol=").append(stockSymbol());
        builder.append(", nasdaqCanadaBestBidPrice=").append(Long.toUnsignedString(nasdaqCanadaBestBidPrice()));
        builder.append(", nasdaqCanadaBestBidSize=").append(nasdaqCanadaBestBidSize());
        builder.append(", nasdaqCxcBestBidSize=").append(nasdaqCxcBestBidSize());
        builder.append(", nasdaqCx2BestBidSize=").append(nasdaqCx2BestBidSize());
        builder.append(", nasdaqCanadaBestAskPrice=").append(Long.toUnsignedString(nasdaqCanadaBestAskPrice()));
        builder.append(", nasdaqCanadaBestAskSize=").append(nasdaqCanadaBestAskSize());
        builder.append(", nasdaqCxcBestAskSize=").append(nasdaqCxcBestAskSize());
        builder.append(", nasdaqCx2BestAskSize=").append(nasdaqCx2BestAskSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
