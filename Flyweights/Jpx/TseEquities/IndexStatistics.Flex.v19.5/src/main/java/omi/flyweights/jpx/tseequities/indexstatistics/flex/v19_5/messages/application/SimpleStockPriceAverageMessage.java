package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.Sign;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.UnitFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.TextView;

/**
 * Represents the SimpleStockPriceAverageMessage message from the IndexStatistics protocol.
 *
 * <p>
 * In this tag, simple stock price average information for each market (issue classification) will be set. This data appears as part of a statistics message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleStockPriceAverageMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Stock Price Average Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #outputTime()} starts, from the message's start.
     */
    public static final int OUTPUT_TIME_OFFSET = 2;

    /**
     * Where {@link #issueClassificationCode()} starts, from the message's start.
     */
    public static final int ISSUE_CLASSIFICATION_CODE_OFFSET = 8;

    /**
     * Where {@link #simpleStockPriceAverageUnitFlag()} starts, from the message's start.
     */
    public static final int SIMPLE_STOCK_PRICE_AVERAGE_UNIT_FLAG_OFFSET = 12;

    /**
     * Where {@link #simpleStockPriceAverageValue()} starts, from the message's start.
     */
    public static final int SIMPLE_STOCK_PRICE_AVERAGE_VALUE_OFFSET = 13;

    /**
     * The decimal places of {@link #simpleStockPriceAverageValue()}: its raw integer is the value times ten to this power.
     */
    public static final int SIMPLE_STOCK_PRICE_AVERAGE_VALUE_DECIMALS = 4;

    /**
     * Where {@link #simpleStockPriceAverageSign()} starts, from the message's start.
     */
    public static final int SIMPLE_STOCK_PRICE_AVERAGE_SIGN_OFFSET = 27;

    /**
     * Where {@link #stockPriceAverageDayOnDayComparisonUnitFlag()} starts, from the message's start.
     */
    public static final int STOCK_PRICE_AVERAGE_DAY_ON_DAY_COMPARISON_UNIT_FLAG_OFFSET = 28;

    /**
     * Where {@link #dayOnDayComparison()} starts, from the message's start.
     */
    public static final int DAY_ON_DAY_COMPARISON_OFFSET = 29;

    /**
     * The decimal places of {@link #dayOnDayComparison()}: its raw integer is the value times ten to this power.
     */
    public static final int DAY_ON_DAY_COMPARISON_DECIMALS = 4;

    /**
     * Where {@link #stockPriceAverageDayOnDayComparisonSign()} starts, from the message's start.
     */
    public static final int STOCK_PRICE_AVERAGE_DAY_ON_DAY_COMPARISON_SIGN_OFFSET = 43;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    private final TextView issueClassificationCodeView = new TextView(4, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleStockPriceAverageMessage() {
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
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the time of computation.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long outputTime() {
        return Codec.getClock(buffer, offset + OUTPUT_TIME_OFFSET, 6, "hhii");
    }

    /**
     * Indicates the issue classification code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueClassificationCode() {
        return issueClassificationCodeView.wrap(buffer, offset + ISSUE_CLASSIFICATION_CODE_OFFSET);
    }

    /**
     * Indicates the issue classification code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueClassificationCodeRaw() {
        return (Codec.getIntBE(buffer, offset + ISSUE_CLASSIFICATION_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #simpleStockPriceAverageUnitFlagRaw()}
     */
    public UnitFlag simpleStockPriceAverageUnitFlag() {
        return UnitFlag.get(simpleStockPriceAverageUnitFlagRaw());
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value as it was sent
     */
    public char simpleStockPriceAverageUnitFlagRaw() {
        return (char) (buffer.getByte(offset + SIMPLE_STOCK_PRICE_AVERAGE_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the simple stock price average. The unit used for the computation is 1/100 yen (i.e., sen).
     *
     * @return the raw integer, the value times ten to the power of SIMPLE_STOCK_PRICE_AVERAGE_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long simpleStockPriceAverageValue() {
        return Codec.getTextDecimal(buffer, offset + SIMPLE_STOCK_PRICE_AVERAGE_VALUE_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value, or null when the protocol declares none for {@link #simpleStockPriceAverageSignRaw()}
     */
    public Sign simpleStockPriceAverageSign() {
        return Sign.get(simpleStockPriceAverageSignRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char simpleStockPriceAverageSignRaw() {
        return (char) (buffer.getByte(offset + SIMPLE_STOCK_PRICE_AVERAGE_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value, or null when the protocol declares none for {@link #stockPriceAverageDayOnDayComparisonUnitFlagRaw()}
     */
    public UnitFlag stockPriceAverageDayOnDayComparisonUnitFlag() {
        return UnitFlag.get(stockPriceAverageDayOnDayComparisonUnitFlagRaw());
    }

    /**
     * Indicates that this is the unit flag.
     *
     * @return the value as it was sent
     */
    public char stockPriceAverageDayOnDayComparisonUnitFlagRaw() {
        return (char) (buffer.getByte(offset + STOCK_PRICE_AVERAGE_DAY_ON_DAY_COMPARISON_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the change in the total market value (after adjustment) from the previous day.
     *
     * @return the raw integer, the value times ten to the power of DAY_ON_DAY_COMPARISON_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long dayOnDayComparison() {
        return Codec.getTextDecimal(buffer, offset + DAY_ON_DAY_COMPARISON_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value, or null when the protocol declares none for {@link #stockPriceAverageDayOnDayComparisonSignRaw()}
     */
    public Sign stockPriceAverageDayOnDayComparisonSign() {
        return Sign.get(stockPriceAverageDayOnDayComparisonSignRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char stockPriceAverageDayOnDayComparisonSignRaw() {
        return (char) (buffer.getByte(offset + STOCK_PRICE_AVERAGE_DAY_ON_DAY_COMPARISON_SIGN_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        builder.append(", outputTime=");
        Codec.appendText(builder, buffer, offset + OUTPUT_TIME_OFFSET, 6);
        builder.append(", issueClassificationCode=").append(issueClassificationCode());
        UnitFlag simpleStockPriceAverageUnitFlag = simpleStockPriceAverageUnitFlag();
        if (simpleStockPriceAverageUnitFlag == null) {
            builder.append(", simpleStockPriceAverageUnitFlag=").append(simpleStockPriceAverageUnitFlagRaw());
        }
        else {
            builder.append(", simpleStockPriceAverageUnitFlag=").append(simpleStockPriceAverageUnitFlag.name());
        }
        builder.append(", simpleStockPriceAverageValue=");
        Codec.appendText(builder, buffer, offset + SIMPLE_STOCK_PRICE_AVERAGE_VALUE_OFFSET, 14);
        Sign simpleStockPriceAverageSign = simpleStockPriceAverageSign();
        if (simpleStockPriceAverageSign == null) {
            builder.append(", simpleStockPriceAverageSign=").append(simpleStockPriceAverageSignRaw());
        }
        else {
            builder.append(", simpleStockPriceAverageSign=").append(simpleStockPriceAverageSign.name());
        }
        UnitFlag stockPriceAverageDayOnDayComparisonUnitFlag = stockPriceAverageDayOnDayComparisonUnitFlag();
        if (stockPriceAverageDayOnDayComparisonUnitFlag == null) {
            builder.append(", stockPriceAverageDayOnDayComparisonUnitFlag=").append(stockPriceAverageDayOnDayComparisonUnitFlagRaw());
        }
        else {
            builder.append(", stockPriceAverageDayOnDayComparisonUnitFlag=").append(stockPriceAverageDayOnDayComparisonUnitFlag.name());
        }
        builder.append(", dayOnDayComparison=");
        Codec.appendText(builder, buffer, offset + DAY_ON_DAY_COMPARISON_OFFSET, 14);
        Sign stockPriceAverageDayOnDayComparisonSign = stockPriceAverageDayOnDayComparisonSign();
        if (stockPriceAverageDayOnDayComparisonSign == null) {
            builder.append(", stockPriceAverageDayOnDayComparisonSign=").append(stockPriceAverageDayOnDayComparisonSignRaw());
        }
        else {
            builder.append(", stockPriceAverageDayOnDayComparisonSign=").append(stockPriceAverageDayOnDayComparisonSign.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
