package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application;

import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Codec;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Message;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.TextView;

/**
 * Represents the EndOfDayTradeSummaryMessage message from the Basic protocol.
 *
 * <p>
 * Published once at 4:15PM and again at 5:15PM, including all traded symbols from the day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfDayTradeSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Day Trade Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 0;

    /**
     * Where {@link #stockSymbol()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #consolidatedHighPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #consolidatedHighPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_DECIMALS = 8;

    /**
     * Where {@link #consolidatedLowPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LOW_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #consolidatedLowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LOW_PRICE_DECIMALS = 8;

    /**
     * Where {@link #consolidatedOpenPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_OPEN_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #consolidatedOpenPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_OPEN_PRICE_DECIMALS = 8;

    /**
     * Where {@link #listingCenterOpenPrice()} starts, from the message's start.
     */
    public static final int LISTING_CENTER_OPEN_PRICE_OFFSET = 42;

    /**
     * The decimal places of {@link #listingCenterOpenPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LISTING_CENTER_OPEN_PRICE_DECIMALS = 8;

    /**
     * Where {@link #consolidatedClosePrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_CLOSE_PRICE_OFFSET = 50;

    /**
     * The decimal places of {@link #consolidatedClosePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_CLOSE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #listingCenterClosePrice()} starts, from the message's start.
     */
    public static final int LISTING_CENTER_CLOSE_PRICE_OFFSET = 58;

    /**
     * The decimal places of {@link #listingCenterClosePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LISTING_CENTER_CLOSE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #consolidatedVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_VOLUME_OFFSET = 66;

    private final TextView stockSymbolView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfDayTradeSummaryMessage() {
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
     * The highest price of any high/low eligible transaction on the trading day for any exchange.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_HIGH_PRICE_DECIMALS
     */
    public long consolidatedHighPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_HIGH_PRICE_OFFSET);
    }

    /**
     * The lowest price of any high/low eligible transaction on the trading day for any exchange.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_LOW_PRICE_DECIMALS
     */
    public long consolidatedLowPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_LOW_PRICE_OFFSET);
    }

    /**
     * The first last sale eligible transactions received on the trading day for any participating exchange.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_OPEN_PRICE_DECIMALS
     */
    public long consolidatedOpenPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_OPEN_PRICE_OFFSET);
    }

    /**
     * The first last sale eligible transactions received on the trading day from the primary listing exchange.
     *
     * @return the raw integer, the value times ten to the power of LISTING_CENTER_OPEN_PRICE_DECIMALS
     */
    public long listingCenterOpenPrice() {
        return Codec.getLongBE(buffer, offset + LISTING_CENTER_OPEN_PRICE_OFFSET);
    }

    /**
     * The final last sale eligible transaction on any participating exchange received on the trading day.
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_CLOSE_PRICE_DECIMALS
     */
    public long consolidatedClosePrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_CLOSE_PRICE_OFFSET);
    }

    /**
     * The final last sale eligible transactions received on the trading day from the primary listing exchange.
     *
     * @return the raw integer, the value times ten to the power of LISTING_CENTER_CLOSE_PRICE_DECIMALS
     */
    public long listingCenterClosePrice() {
        return Codec.getLongBE(buffer, offset + LISTING_CENTER_CLOSE_PRICE_OFFSET);
    }

    /**
     * Reflects the sum of the total volume for the issue from all participating exchanges.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long consolidatedVolume() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeStamp=").append(Long.toUnsignedString(timeStamp()));
        builder.append(", stockSymbol=").append(stockSymbol());
        builder.append(", consolidatedHighPrice=").append(Long.toUnsignedString(consolidatedHighPrice()));
        builder.append(", consolidatedLowPrice=").append(Long.toUnsignedString(consolidatedLowPrice()));
        builder.append(", consolidatedOpenPrice=").append(Long.toUnsignedString(consolidatedOpenPrice()));
        builder.append(", listingCenterOpenPrice=").append(Long.toUnsignedString(listingCenterOpenPrice()));
        builder.append(", consolidatedClosePrice=").append(Long.toUnsignedString(consolidatedClosePrice()));
        builder.append(", listingCenterClosePrice=").append(Long.toUnsignedString(listingCenterClosePrice()));
        builder.append(", consolidatedVolume=").append(Long.toUnsignedString(consolidatedVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
