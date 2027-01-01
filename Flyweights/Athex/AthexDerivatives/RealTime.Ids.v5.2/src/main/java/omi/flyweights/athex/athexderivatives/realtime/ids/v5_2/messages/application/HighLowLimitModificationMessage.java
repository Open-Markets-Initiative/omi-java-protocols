package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Codec;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Flyweight;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.TextView;

/**
 * Represents the HighLowLimitModificationMessage message from the RealTime protocol.
 *
 * <p>
 * Transmitted at the beginning of the trading day, and whenever the static High and Low limits for the given instrument change
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class HighLowLimitModificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "High Low Limit Modification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #ceilingPrice()} starts, from the message's start.
     */
    public static final int CEILING_PRICE_OFFSET = 15;

    /**
     * The decimal places of {@link #ceilingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CEILING_PRICE_DECIMALS = 4;

    /**
     * Where {@link #floorPrice()} starts, from the message's start.
     */
    public static final int FLOOR_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #floorPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FLOOR_PRICE_DECIMALS = 4;

    /**
     * Where {@link #startOfDayPrice()} starts, from the message's start.
     */
    public static final int START_OF_DAY_PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #startOfDayPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int START_OF_DAY_PRICE_DECIMALS = 4;

    /**
     * Where {@link #accruedInterest()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_OFFSET = 42;

    /**
     * The decimal places of {@link #accruedInterest()}: its raw integer is the value times ten to this power.
     */
    public static final int ACCRUED_INTEREST_DECIMALS = 6;

    private final TextView symbolView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public HighLowLimitModificationMessage() {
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
     * The Instrument's ceiling price
     *
     * @return the raw integer, the value times ten to the power of CEILING_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long ceilingPrice() {
        return Codec.getTextDecimal(buffer, offset + CEILING_PRICE_OFFSET, 9, 4, false);
    }

    /**
     * The Instrument's floor price
     *
     * @return the raw integer, the value times ten to the power of FLOOR_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long floorPrice() {
        return Codec.getTextDecimal(buffer, offset + FLOOR_PRICE_OFFSET, 9, 4, false);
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
     * For bonds
     *
     * @return the raw integer, the value times ten to the power of ACCRUED_INTEREST_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long accruedInterest() {
        return Codec.getTextDecimal(buffer, offset + ACCRUED_INTEREST_OFFSET, 14, 6, false);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", ceilingPrice=");
        Codec.appendText(builder, buffer, offset + CEILING_PRICE_OFFSET, 9);
        builder.append(", floorPrice=");
        Codec.appendText(builder, buffer, offset + FLOOR_PRICE_OFFSET, 9);
        builder.append(", startOfDayPrice=");
        Codec.appendText(builder, buffer, offset + START_OF_DAY_PRICE_OFFSET, 9);
        builder.append(", accruedInterest=");
        Codec.appendText(builder, buffer, offset + ACCRUED_INTEREST_OFFSET, 14);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
