package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.TextView;

/**
 * Represents the EquityDerivativesAdjustmentDetailsMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Equity Derivatives Adjustment Details. Corporate-action and contract-spec adjustments to equity-derivatives positions.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquityDerivativesAdjustmentDetailsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equity Derivatives Adjustment Details Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 151;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 8;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 16;

    /**
     * Where {@link #denominatorCoefficientOfAdjustment()} starts, from the message's start.
     */
    public static final int DENOMINATOR_COEFFICIENT_OF_ADJUSTMENT_OFFSET = 28;

    /**
     * The decimal places of {@link #denominatorCoefficientOfAdjustment()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int DENOMINATOR_COEFFICIENT_OF_ADJUSTMENT_DECIMALS = 8;

    /**
     * Where {@link #numeratorAdjustmentOfCoefficient()} starts, from the message's start.
     */
    public static final int NUMERATOR_ADJUSTMENT_OF_COEFFICIENT_OFFSET = 46;

    /**
     * The decimal places of {@link #numeratorAdjustmentOfCoefficient()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int NUMERATOR_ADJUSTMENT_OF_COEFFICIENT_DECIMALS = 8;

    /**
     * Where {@link #tradingMultiplierBeforeAdjustment()} starts, from the message's start.
     */
    public static final int TRADING_MULTIPLIER_BEFORE_ADJUSTMENT_OFFSET = 64;

    /**
     * The decimal places of {@link #tradingMultiplierBeforeAdjustment()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TRADING_MULTIPLIER_BEFORE_ADJUSTMENT_DECIMALS = 8;

    /**
     * Where {@link #tradingMultiplierAfterAdjustmentEquityOptions()} starts, from the message's start.
     */
    public static final int TRADING_MULTIPLIER_AFTER_ADJUSTMENT_EQUITY_OPTIONS_OFFSET = 86;

    /**
     * The decimal places of {@link #tradingMultiplierAfterAdjustmentEquityOptions()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TRADING_MULTIPLIER_AFTER_ADJUSTMENT_EQUITY_OPTIONS_DECIMALS = 8;

    /**
     * Where {@link #exercisePriceBeforeAdjustment()} starts, from the message's start.
     */
    public static final int EXERCISE_PRICE_BEFORE_ADJUSTMENT_OFFSET = 108;

    /**
     * The decimal places of {@link #exercisePriceBeforeAdjustment()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EXERCISE_PRICE_BEFORE_ADJUSTMENT_DECIMALS = 8;

    /**
     * Where {@link #exercisePriceAfterAdjustment()} starts, from the message's start.
     */
    public static final int EXERCISE_PRICE_AFTER_ADJUSTMENT_OFFSET = 126;

    /**
     * The decimal places of {@link #exercisePriceAfterAdjustment()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int EXERCISE_PRICE_AFTER_ADJUSTMENT_DECIMALS = 8;

    /**
     * Where {@link #adjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjusted()} starts, from the message's start.
     */
    public static final int ADJUSTMENT_COEFFICIENT_OF_OPEN_INTETEST_VOLUMES_THAT_HAVE_BEEN_ADJUSTED_OFFSET = 144;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 150;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquityDerivativesAdjustmentDetailsMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * Business Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long businessDate() {
        return Codec.getClock(buffer, offset + BUSINESS_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * Denominator Coefficient of Adjustment.
     *
     * @return the raw integer, the value times ten to the power of DENOMINATOR_COEFFICIENT_OF_ADJUSTMENT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long denominatorCoefficientOfAdjustment() {
        return Codec.getTextDecimal(buffer, offset + DENOMINATOR_COEFFICIENT_OF_ADJUSTMENT_OFFSET, 18, 8, true);
    }

    /**
     * Numerator Adjustment of Coefficient.
     *
     * @return the raw integer, the value times ten to the power of NUMERATOR_ADJUSTMENT_OF_COEFFICIENT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long numeratorAdjustmentOfCoefficient() {
        return Codec.getTextDecimal(buffer, offset + NUMERATOR_ADJUSTMENT_OF_COEFFICIENT_OFFSET, 18, 8, true);
    }

    /**
     * Trading Multiplier before Adjustment (Equity options: 10).
     *
     * @return the raw integer, the value times ten to the power of TRADING_MULTIPLIER_BEFORE_ADJUSTMENT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long tradingMultiplierBeforeAdjustment() {
        return Codec.getTextDecimal(buffer, offset + TRADING_MULTIPLIER_BEFORE_ADJUSTMENT_OFFSET, 22, 8, true);
    }

    /**
     * Trading Multiplier after Adjustment (Equity options: 10).
     *
     * @return the raw integer, the value times ten to the power of TRADING_MULTIPLIER_AFTER_ADJUSTMENT_EQUITY_OPTIONS_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long tradingMultiplierAfterAdjustmentEquityOptions() {
        return Codec.getTextDecimal(buffer, offset + TRADING_MULTIPLIER_AFTER_ADJUSTMENT_EQUITY_OPTIONS_OFFSET, 22, 8, true);
    }

    /**
     * Exercise Price before Adjustment.
     *
     * @return the raw integer, the value times ten to the power of EXERCISE_PRICE_BEFORE_ADJUSTMENT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long exercisePriceBeforeAdjustment() {
        return Codec.getTextDecimal(buffer, offset + EXERCISE_PRICE_BEFORE_ADJUSTMENT_OFFSET, 18, 8, true);
    }

    /**
     * Exercise Price after Adjustment.
     *
     * @return the raw integer, the value times ten to the power of EXERCISE_PRICE_AFTER_ADJUSTMENT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long exercisePriceAfterAdjustment() {
        return Codec.getTextDecimal(buffer, offset + EXERCISE_PRICE_AFTER_ADJUSTMENT_OFFSET, 18, 8, true);
    }

    /**
     * Adjustment Coefficient of Open Intetest Volumes that have been adjusted.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long adjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjusted() {
        return Codec.getDigits(buffer, offset + ADJUSTMENT_COEFFICIENT_OF_OPEN_INTETEST_VOLUMES_THAT_HAVE_BEEN_ADJUSTED_OFFSET, 6);
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", businessDate=");
        Codec.appendText(builder, buffer, offset + BUSINESS_DATE_OFFSET, 8);
        builder.append(", isinCode=").append(isinCode());
        builder.append(", denominatorCoefficientOfAdjustment=");
        Codec.appendText(builder, buffer, offset + DENOMINATOR_COEFFICIENT_OF_ADJUSTMENT_OFFSET, 18);
        builder.append(", numeratorAdjustmentOfCoefficient=");
        Codec.appendText(builder, buffer, offset + NUMERATOR_ADJUSTMENT_OF_COEFFICIENT_OFFSET, 18);
        builder.append(", tradingMultiplierBeforeAdjustment=");
        Codec.appendText(builder, buffer, offset + TRADING_MULTIPLIER_BEFORE_ADJUSTMENT_OFFSET, 22);
        builder.append(", tradingMultiplierAfterAdjustmentEquityOptions=");
        Codec.appendText(builder, buffer, offset + TRADING_MULTIPLIER_AFTER_ADJUSTMENT_EQUITY_OPTIONS_OFFSET, 22);
        builder.append(", exercisePriceBeforeAdjustment=");
        Codec.appendText(builder, buffer, offset + EXERCISE_PRICE_BEFORE_ADJUSTMENT_OFFSET, 18);
        builder.append(", exercisePriceAfterAdjustment=");
        Codec.appendText(builder, buffer, offset + EXERCISE_PRICE_AFTER_ADJUSTMENT_OFFSET, 18);
        builder.append(", adjustmentCoefficientOfOpenIntetestVolumesThatHaveBeenAdjusted=");
        Codec.appendText(builder, buffer, offset + ADJUSTMENT_COEFFICIENT_OF_OPEN_INTETEST_VOLUMES_THAT_HAVE_BEEN_ADJUSTED_OFFSET, 6);
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
