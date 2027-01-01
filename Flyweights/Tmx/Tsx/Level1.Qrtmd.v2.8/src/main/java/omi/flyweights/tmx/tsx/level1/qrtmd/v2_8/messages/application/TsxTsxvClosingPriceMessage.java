package omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.messages.application;

import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Codec;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Flyweight;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Message;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.TextView;

/**
 * Represents the TsxTsxvClosingPriceMessage message from the Level1 protocol.
 *
 * <p>
 * Closing price of the trading day with the last bid and ask behind it.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TsxTsxvClosingPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tsx Tsxv Closing Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #cusip()} starts, from the message's start.
     */
    public static final int CUSIP_OFFSET = 12;

    /**
     * Where {@link #tsxTsxvClosingPrice()} starts, from the message's start.
     */
    public static final int TSX_TSXV_CLOSING_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #tsxTsxvClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TSX_TSXV_CLOSING_PRICE_DECIMALS = 5;

    /**
     * Where {@link #tsxTsxvLastBid()} starts, from the message's start.
     */
    public static final int TSX_TSXV_LAST_BID_OFFSET = 35;

    /**
     * The decimal places of {@link #tsxTsxvLastBid()}: its raw integer is the value times ten to this power.
     */
    public static final int TSX_TSXV_LAST_BID_DECIMALS = 3;

    /**
     * Where {@link #tsxTsxvLastAsk()} starts, from the message's start.
     */
    public static final int TSX_TSXV_LAST_ASK_OFFSET = 44;

    /**
     * The decimal places of {@link #tsxTsxvLastAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int TSX_TSXV_LAST_ASK_DECIMALS = 3;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 53;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView cusipView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TsxTsxvClosingPriceMessage() {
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
     * Stock symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Clearing and settlement registration number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusip() {
        return cusipView.wrap(buffer, offset + CUSIP_OFFSET);
    }

    /**
     * For non ETF securities the Last Sales Price of the current trading day is the closing price.
     *
     * @return the raw integer, the value times ten to the power of TSX_TSXV_CLOSING_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long tsxTsxvClosingPrice() {
        return Codec.getTextDecimal(buffer, offset + TSX_TSXV_CLOSING_PRICE_OFFSET, 11, 5, false);
    }

    /**
     * The time weighted average price of the best bids during the last ten minutes of the trading session.
     *
     * @return the raw integer, the value times ten to the power of TSX_TSXV_LAST_BID_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long tsxTsxvLastBid() {
        return Codec.getTextDecimal(buffer, offset + TSX_TSXV_LAST_BID_OFFSET, 9, 3, false);
    }

    /**
     * The time weighted average price of the best offers during the last ten minutes of the trading session.
     *
     * @return the raw integer, the value times ten to the power of TSX_TSXV_LAST_ASK_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long tsxTsxvLastAsk() {
        return Codec.getTextDecimal(buffer, offset + TSX_TSXV_LAST_ASK_OFFSET, 9, 3, false);
    }

    /**
     * Business Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long businessDate() {
        return Codec.getClock(buffer, offset + BUSINESS_DATE_OFFSET, 8, "yyyyoodd");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", cusip=").append(cusip());
        builder.append(", tsxTsxvClosingPrice=");
        Codec.appendText(builder, buffer, offset + TSX_TSXV_CLOSING_PRICE_OFFSET, 11);
        builder.append(", tsxTsxvLastBid=");
        Codec.appendText(builder, buffer, offset + TSX_TSXV_LAST_BID_OFFSET, 9);
        builder.append(", tsxTsxvLastAsk=");
        Codec.appendText(builder, buffer, offset + TSX_TSXV_LAST_ASK_OFFSET, 9);
        builder.append(", businessDate=");
        Codec.appendText(builder, buffer, offset + BUSINESS_DATE_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
