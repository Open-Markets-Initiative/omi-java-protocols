package omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.messages.application;

import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.Codec;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.Flyweight;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.Message;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.TextView;

/**
 * Represents the QuoteMessage message from the Level1 protocol.
 *
 * <p>
 * Full update quote sent whenever either the bid or the ask has changed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 71;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 3;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 21;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 3;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 39;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 48;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteMessage() {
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
     * Bid price for the equity.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long bidPrice() {
        return Codec.getTextDecimal(buffer, offset + BID_PRICE_OFFSET, 9, 3, false);
    }

    /**
     * Volume on the bid side.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidSize() {
        return Codec.getDigits(buffer, offset + BID_SIZE_OFFSET, 9);
    }

    /**
     * Ask price for the equity.
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long askPrice() {
        return Codec.getTextDecimal(buffer, offset + ASK_PRICE_OFFSET, 9, 3, false);
    }

    /**
     * Volume on the ask side.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askSize() {
        return Codec.getDigits(buffer, offset + ASK_SIZE_OFFSET, 9);
    }

    /**
     * The time at which the business action occurred.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingSystemTimeStamp() {
        return Codec.getClock(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23, "yyyyooddhhiissfffffffff");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", bidPrice=");
        Codec.appendText(builder, buffer, offset + BID_PRICE_OFFSET, 9);
        builder.append(", bidSize=");
        Codec.appendText(builder, buffer, offset + BID_SIZE_OFFSET, 9);
        builder.append(", askPrice=");
        Codec.appendText(builder, buffer, offset + ASK_PRICE_OFFSET, 9);
        builder.append(", askSize=");
        Codec.appendText(builder, buffer, offset + ASK_SIZE_OFFSET, 9);
        builder.append(", tradingSystemTimeStamp=");
        Codec.appendText(builder, buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
