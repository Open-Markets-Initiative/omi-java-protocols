package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.Sign;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.TradingVolumeTurnoverUnitFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.TextView;

/**
 * Represents the MarketValueMessage message from the IndexStatistics protocol.
 *
 * <p>
 * In this tag, total market value information for each market (issue classification) will be set. This data appears as part of a statistics message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketValueMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Value Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #timeC6Hhmm()} starts, from the message's start.
     */
    public static final int TIME_C6_HHMM_OFFSET = 2;

    /**
     * Where {@link #issueClassificationCode()} starts, from the message's start.
     */
    public static final int ISSUE_CLASSIFICATION_CODE_OFFSET = 8;

    /**
     * Where {@link #totalMarketValueTradingVolumeTurnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TOTAL_MARKET_VALUE_TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET = 12;

    /**
     * Where {@link #totalMarketValueAmount()} starts, from the message's start.
     */
    public static final int TOTAL_MARKET_VALUE_AMOUNT_OFFSET = 13;

    /**
     * The decimal places of {@link #totalMarketValueAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_MARKET_VALUE_AMOUNT_DECIMALS = 4;

    /**
     * Where {@link #marketValueDayOnDayComparisonTradingVolumeTurnoverUnitFlag()} starts, from the message's start.
     */
    public static final int MARKET_VALUE_DAY_ON_DAY_COMPARISON_TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET = 27;

    /**
     * Where {@link #dayOnDayComparison()} starts, from the message's start.
     */
    public static final int DAY_ON_DAY_COMPARISON_OFFSET = 28;

    /**
     * The decimal places of {@link #dayOnDayComparison()}: its raw integer is the value times ten to this power.
     */
    public static final int DAY_ON_DAY_COMPARISON_DECIMALS = 4;

    /**
     * Where {@link #sign()} starts, from the message's start.
     */
    public static final int SIGN_OFFSET = 42;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    private final TextView issueClassificationCodeView = new TextView(4, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketValueMessage() {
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
    public long timeC6Hhmm() {
        return Codec.getClock(buffer, offset + TIME_C6_HHMM_OFFSET, 6, "hhii");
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
     * Indicates the unit of the turnover.
     *
     * @return the value, or null when the protocol declares none for {@link #totalMarketValueTradingVolumeTurnoverUnitFlagRaw()}
     */
    public TradingVolumeTurnoverUnitFlag totalMarketValueTradingVolumeTurnoverUnitFlag() {
        return TradingVolumeTurnoverUnitFlag.get(totalMarketValueTradingVolumeTurnoverUnitFlagRaw());
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value as it was sent
     */
    public char totalMarketValueTradingVolumeTurnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TOTAL_MARKET_VALUE_TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the total market value. The unit used for the computation is 1 million yen.
     *
     * @return the raw integer, the value times ten to the power of TOTAL_MARKET_VALUE_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long totalMarketValueAmount() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_MARKET_VALUE_AMOUNT_OFFSET, 14, 4, false);
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value, or null when the protocol declares none for {@link #marketValueDayOnDayComparisonTradingVolumeTurnoverUnitFlagRaw()}
     */
    public TradingVolumeTurnoverUnitFlag marketValueDayOnDayComparisonTradingVolumeTurnoverUnitFlag() {
        return TradingVolumeTurnoverUnitFlag.get(marketValueDayOnDayComparisonTradingVolumeTurnoverUnitFlagRaw());
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value as it was sent
     */
    public char marketValueDayOnDayComparisonTradingVolumeTurnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + MARKET_VALUE_DAY_ON_DAY_COMPARISON_TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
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
     * @return the value, or null when the protocol declares none for {@link #signRaw()}
     */
    public Sign sign() {
        return Sign.get(signRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char signRaw() {
        return (char) (buffer.getByte(offset + SIGN_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        builder.append(", timeC6Hhmm=");
        Codec.appendText(builder, buffer, offset + TIME_C6_HHMM_OFFSET, 6);
        builder.append(", issueClassificationCode=").append(issueClassificationCode());
        TradingVolumeTurnoverUnitFlag totalMarketValueTradingVolumeTurnoverUnitFlag = totalMarketValueTradingVolumeTurnoverUnitFlag();
        if (totalMarketValueTradingVolumeTurnoverUnitFlag == null) {
            builder.append(", totalMarketValueTradingVolumeTurnoverUnitFlag=").append(totalMarketValueTradingVolumeTurnoverUnitFlagRaw());
        }
        else {
            builder.append(", totalMarketValueTradingVolumeTurnoverUnitFlag=").append(totalMarketValueTradingVolumeTurnoverUnitFlag.name());
        }
        builder.append(", totalMarketValueAmount=");
        Codec.appendText(builder, buffer, offset + TOTAL_MARKET_VALUE_AMOUNT_OFFSET, 14);
        TradingVolumeTurnoverUnitFlag marketValueDayOnDayComparisonTradingVolumeTurnoverUnitFlag = marketValueDayOnDayComparisonTradingVolumeTurnoverUnitFlag();
        if (marketValueDayOnDayComparisonTradingVolumeTurnoverUnitFlag == null) {
            builder.append(", marketValueDayOnDayComparisonTradingVolumeTurnoverUnitFlag=").append(marketValueDayOnDayComparisonTradingVolumeTurnoverUnitFlagRaw());
        }
        else {
            builder.append(", marketValueDayOnDayComparisonTradingVolumeTurnoverUnitFlag=").append(marketValueDayOnDayComparisonTradingVolumeTurnoverUnitFlag.name());
        }
        builder.append(", dayOnDayComparison=");
        Codec.appendText(builder, buffer, offset + DAY_ON_DAY_COMPARISON_OFFSET, 14);
        Sign sign = sign();
        if (sign == null) {
            builder.append(", sign=").append(signRaw());
        }
        else {
            builder.append(", sign=").append(sign.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
