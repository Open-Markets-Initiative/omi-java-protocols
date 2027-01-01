package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Codec;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Flyweight;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.TextView;

/**
 * Represents the InstrumentSummaryMessage message from the RealTime protocol.
 *
 * <p>
 * Transmitted for each instrument right after the corresponding market status changes to End of Day
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 103;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 15;

    /**
     * The decimal places of {@link #openingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #high()} starts, from the message's start.
     */
    public static final int HIGH_OFFSET = 24;

    /**
     * The decimal places of {@link #high()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_DECIMALS = 4;

    /**
     * Where {@link #low()} starts, from the message's start.
     */
    public static final int LOW_OFFSET = 33;

    /**
     * The decimal places of {@link #low()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_DECIMALS = 4;

    /**
     * Where {@link #last()} starts, from the message's start.
     */
    public static final int LAST_OFFSET = 42;

    /**
     * The decimal places of {@link #last()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_DECIMALS = 4;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 51;

    /**
     * The decimal places of {@link #closingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #startOfDayPrice()} starts, from the message's start.
     */
    public static final int START_OF_DAY_PRICE_OFFSET = 60;

    /**
     * The decimal places of {@link #startOfDayPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int START_OF_DAY_PRICE_DECIMALS = 4;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 69;

    /**
     * The decimal places of {@link #totalVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_DECIMALS = 2;

    /**
     * Where {@link #totalValue()} starts, from the message's start.
     */
    public static final int TOTAL_VALUE_OFFSET = 86;

    /**
     * The decimal places of {@link #totalValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VALUE_DECIMALS = 2;

    private final TextView symbolView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentSummaryMessage() {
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
     * The Instrument's fifteen character symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The Instrument's opening price
     *
     * @return the raw integer, the value times ten to the power of OPENING_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long openingPrice() {
        return Codec.getTextDecimal(buffer, offset + OPENING_PRICE_OFFSET, 9, 4, false);
    }

    /**
     * The highest price with which the given Instrument was traded, during the trading day
     *
     * @return the raw integer, the value times ten to the power of HIGH_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long high() {
        return Codec.getTextDecimal(buffer, offset + HIGH_OFFSET, 9, 4, false);
    }

    /**
     * The lowest price with which the given Instrument was traded, during the trading day
     *
     * @return the raw integer, the value times ten to the power of LOW_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long low() {
        return Codec.getTextDecimal(buffer, offset + LOW_OFFSET, 9, 4, false);
    }

    /**
     * The last price with which the given Instrument was traded, during the trading day
     *
     * @return the raw integer, the value times ten to the power of LAST_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long last() {
        return Codec.getTextDecimal(buffer, offset + LAST_OFFSET, 9, 4, false);
    }

    /**
     * The Instrument's closing price
     *
     * @return the raw integer, the value times ten to the power of CLOSING_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long closingPrice() {
        return Codec.getTextDecimal(buffer, offset + CLOSING_PRICE_OFFSET, 9, 4, false);
    }

    /**
     * Usually the previous day's closing price adjusted, if necessary, from various corporate actions
     *
     * @return the raw integer, the value times ten to the power of START_OF_DAY_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long startOfDayPrice() {
        return Codec.getTextDecimal(buffer, offset + START_OF_DAY_PRICE_OFFSET, 9, 4, false);
    }

    /**
     * The total number of stocks or contracts traded up to that point
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long totalVolume() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_OFFSET, 17, 2, false);
    }

    /**
     * The total value traded in the given Market for the given Instrument, during the trading day
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long totalValue() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VALUE_OFFSET, 17, 2, false);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", openingPrice=");
        Codec.appendText(builder, buffer, offset + OPENING_PRICE_OFFSET, 9);
        builder.append(", high=");
        Codec.appendText(builder, buffer, offset + HIGH_OFFSET, 9);
        builder.append(", low=");
        Codec.appendText(builder, buffer, offset + LOW_OFFSET, 9);
        builder.append(", last=");
        Codec.appendText(builder, buffer, offset + LAST_OFFSET, 9);
        builder.append(", closingPrice=");
        Codec.appendText(builder, buffer, offset + CLOSING_PRICE_OFFSET, 9);
        builder.append(", startOfDayPrice=");
        Codec.appendText(builder, buffer, offset + START_OF_DAY_PRICE_OFFSET, 9);
        builder.append(", totalVolume=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_OFFSET, 17);
        builder.append(", totalValue=");
        Codec.appendText(builder, buffer, offset + TOTAL_VALUE_OFFSET, 17);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
