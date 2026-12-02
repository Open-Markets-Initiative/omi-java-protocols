package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.SubBook;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.TextView;

/**
 * Represents the ExtendedStatisticsMessage message from the RealTime protocol.
 *
 * <p>
 * Sent to disseminate the high, low, VWAP, volume, turnover and other statistics of an instrument for a sub book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExtendedStatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Extended Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 93;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 4;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 4;

    /**
     * Where {@link #vwap()} starts, from the message's start.
     */
    public static final int VWAP_OFFSET = 24;

    /**
     * The decimal places of {@link #vwap()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_DECIMALS = 4;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 28;

    /**
     * Where {@link #turnover()} starts, from the message's start.
     */
    public static final int TURNOVER_OFFSET = 32;

    /**
     * The decimal places of {@link #turnover()}: its raw integer is the value times ten to this power.
     */
    public static final int TURNOVER_DECIMALS = 8;

    /**
     * Where {@link #trades()} starts, from the message's start.
     */
    public static final int TRADES_OFFSET = 40;

    /**
     * Where {@link #subBook()} starts, from the message's start.
     */
    public static final int SUB_BOOK_OFFSET = 52;

    /**
     * Where {@link #notionalExposure()} starts, from the message's start.
     */
    public static final int NOTIONAL_EXPOSURE_OFFSET = 53;

    /**
     * The decimal places of {@link #notionalExposure()}: its raw integer is the value times ten to this power.
     */
    public static final int NOTIONAL_EXPOSURE_DECIMALS = 8;

    /**
     * Where {@link #notionalDeltaExposure()} starts, from the message's start.
     */
    public static final int NOTIONAL_DELTA_EXPOSURE_OFFSET = 61;

    /**
     * The decimal places of {@link #notionalDeltaExposure()}: its raw integer is the value times ten to this power.
     */
    public static final int NOTIONAL_DELTA_EXPOSURE_DECIMALS = 8;

    /**
     * Where {@link #dailyForeignBuyValue()} starts, from the message's start.
     */
    public static final int DAILY_FOREIGN_BUY_VALUE_OFFSET = 69;

    /**
     * The decimal places of {@link #dailyForeignBuyValue()}: its raw integer is the value times ten to this power.
     */
    public static final int DAILY_FOREIGN_BUY_VALUE_DECIMALS = 8;

    /**
     * Where {@link #dailyForeignSellValue()} starts, from the message's start.
     */
    public static final int DAILY_FOREIGN_SELL_VALUE_OFFSET = 77;

    /**
     * The decimal places of {@link #dailyForeignSellValue()}: its raw integer is the value times ten to this power.
     */
    public static final int DAILY_FOREIGN_SELL_VALUE_DECIMALS = 8;

    /**
     * Where {@link #marketCapitalization()} starts, from the message's start.
     */
    public static final int MARKET_CAPITALIZATION_OFFSET = 85;

    /**
     * The decimal places of {@link #marketCapitalization()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_CAPITALIZATION_DECIMALS = 8;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExtendedStatisticsMessage() {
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
     * High price for the sub book. Will be set to a negative value if the value is not set or withdrawn.
     *
     * @return the raw integer, the value times ten to the power of HIGH_PRICE_DECIMALS
     */
    public int highPrice() {
        return Codec.getIntLE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * Low price for the sub book. Will be set to a negative value if the value is not set or withdrawn.
     *
     * @return the raw integer, the value times ten to the power of LOW_PRICE_DECIMALS
     */
    public int lowPrice() {
        return Codec.getIntLE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * VWAP for the sub book. Will be set to a negative value if the value is not set or withdrawn.
     *
     * @return the raw integer, the value times ten to the power of VWAP_DECIMALS
     */
    public int vwap() {
        return Codec.getIntLE(buffer, offset + VWAP_OFFSET);
    }

    /**
     * Volume for the sub book. Will be set to a negative value if the value is not set or withdrawn. The document types the field as an unsigned integer.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Turnover for the sub book. Will be set to a negative value if the value is not set or withdrawn.
     *
     * @return the raw integer, the value times ten to the power of TURNOVER_DECIMALS
     */
    public long turnover() {
        return Codec.getLongLE(buffer, offset + TURNOVER_OFFSET);
    }

    /**
     * Number of trades for the sub book. Will be set to a negative value if the value is not set or withdrawn. The document types the field as an unsigned integer.
     *
     * @return the value
     */
    public long trades() {
        return Codec.getIntLE(buffer, offset + TRADES_OFFSET) & 0xFFFFFFFFL;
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

    /**
     * Notional exposure related to the options trade executions.
     *
     * @return the raw integer, the value times ten to the power of NOTIONAL_EXPOSURE_DECIMALS
     */
    public long notionalExposure() {
        return Codec.getLongLE(buffer, offset + NOTIONAL_EXPOSURE_OFFSET);
    }

    /**
     * Notional exposure updated by the delta of the option based on trade executions.
     *
     * @return the raw integer, the value times ten to the power of NOTIONAL_DELTA_EXPOSURE_DECIMALS
     */
    public long notionalDeltaExposure() {
        return Codec.getLongLE(buffer, offset + NOTIONAL_DELTA_EXPOSURE_OFFSET);
    }

    /**
     * Total foreign buy trade value for the day for the sub book. Will be set to a negative value if the value is not set or withdrawn.
     *
     * @return the raw integer, the value times ten to the power of DAILY_FOREIGN_BUY_VALUE_DECIMALS
     */
    public long dailyForeignBuyValue() {
        return Codec.getLongLE(buffer, offset + DAILY_FOREIGN_BUY_VALUE_OFFSET);
    }

    /**
     * Total foreign sell trade value for the day for the sub book. Will be set to a negative value if the value is not set or withdrawn.
     *
     * @return the raw integer, the value times ten to the power of DAILY_FOREIGN_SELL_VALUE_DECIMALS
     */
    public long dailyForeignSellValue() {
        return Codec.getLongLE(buffer, offset + DAILY_FOREIGN_SELL_VALUE_OFFSET);
    }

    /**
     * Market Capitalization of the instrument. Will be set to a negative value if the value is not set or withdrawn.
     *
     * @return the raw integer, the value times ten to the power of MARKET_CAPITALIZATION_DECIMALS
     */
    public long marketCapitalization() {
        return Codec.getLongLE(buffer, offset + MARKET_CAPITALIZATION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", symbol=").append(symbol());
        builder.append(", highPrice=").append(highPrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", vwap=").append(vwap());
        builder.append(", volume=").append(volume());
        builder.append(", turnover=").append(turnover());
        builder.append(", trades=").append(trades());
        SubBook subBook = subBook();
        if (subBook == null) {
            builder.append(", subBook=").append(subBookRaw());
        }
        else {
            builder.append(", subBook=").append(subBook.name());
        }
        builder.append(", notionalExposure=").append(notionalExposure());
        builder.append(", notionalDeltaExposure=").append(notionalDeltaExposure());
        builder.append(", dailyForeignBuyValue=").append(dailyForeignBuyValue());
        builder.append(", dailyForeignSellValue=").append(dailyForeignSellValue());
        builder.append(", marketCapitalization=").append(marketCapitalization());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
