package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.ImpliedVolatilityTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.TextView;

/**
 * Represents the OptionsSensitivityMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Options Sensitivity. Greeks (Delta, Gamma, Theta, Vega, Rho) per option contract.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsSensitivityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Sensitivity Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 140;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 0;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 12;

    /**
     * Where {@link #calculatingDate()} starts, from the message's start.
     */
    public static final int CALCULATING_DATE_OFFSET = 18;

    /**
     * Where {@link #calculationTimeSensitivity()} starts, from the message's start.
     */
    public static final int CALCULATION_TIME_SENSITIVITY_OFFSET = 26;

    /**
     * Where {@link #impliedVolatilityTypeCode()} starts, from the message's start.
     */
    public static final int IMPLIED_VOLATILITY_TYPE_CODE_OFFSET = 35;

    /**
     * Where {@link #underlyingAssetId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_ID_OFFSET = 36;

    /**
     * Where {@link #sensitivityDelta()} starts, from the message's start.
     */
    public static final int SENSITIVITY_DELTA_OFFSET = 39;

    /**
     * The decimal places of {@link #sensitivityDelta()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SENSITIVITY_DELTA_DECIMALS = 6;

    /**
     * Where {@link #sensitivityTheta()} starts, from the message's start.
     */
    public static final int SENSITIVITY_THETA_OFFSET = 59;

    /**
     * The decimal places of {@link #sensitivityTheta()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SENSITIVITY_THETA_DECIMALS = 6;

    /**
     * Where {@link #sensitivityVega()} starts, from the message's start.
     */
    public static final int SENSITIVITY_VEGA_OFFSET = 79;

    /**
     * The decimal places of {@link #sensitivityVega()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SENSITIVITY_VEGA_DECIMALS = 6;

    /**
     * Where {@link #sensitivityGamma()} starts, from the message's start.
     */
    public static final int SENSITIVITY_GAMMA_OFFSET = 99;

    /**
     * The decimal places of {@link #sensitivityGamma()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SENSITIVITY_GAMMA_DECIMALS = 6;

    /**
     * Where {@link #sensitivityRho()} starts, from the message's start.
     */
    public static final int SENSITIVITY_RHO_OFFSET = 119;

    /**
     * The decimal places of {@link #sensitivityRho()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SENSITIVITY_RHO_DECIMALS = 6;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 139;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView underlyingAssetIdView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsSensitivityMessage() {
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
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * Calculating Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long calculatingDate() {
        return Codec.getClock(buffer, offset + CALCULATING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Calculation Time.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long calculationTimeSensitivity() {
        return Codec.getClock(buffer, offset + CALCULATION_TIME_SENSITIVITY_OFFSET, 9, "hhiissfff");
    }

    /**
     * 1: Yesterday's final data 2: Today's temporary data 3: Today's final data.
     *
     * @return the value, or null when the protocol declares none for {@link #impliedVolatilityTypeCodeRaw()}
     */
    public ImpliedVolatilityTypeCode impliedVolatilityTypeCode() {
        return ImpliedVolatilityTypeCode.get(impliedVolatilityTypeCodeRaw());
    }

    /**
     * 1: Yesterday's final data 2: Today's temporary data 3: Today's final data.
     *
     * @return the value as it was sent
     */
    public char impliedVolatilityTypeCodeRaw() {
        return (char) (buffer.getByte(offset + IMPLIED_VOLATILITY_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Underlying Asset ID of Derivatives.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAssetId() {
        return underlyingAssetIdView.wrap(buffer, offset + UNDERLYING_ASSET_ID_OFFSET);
    }

    /**
     * Underlying Asset ID of Derivatives.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingAssetIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + UNDERLYING_ASSET_ID_OFFSET);
    }

    /**
     * Sensitivity Delta.
     *
     * @return the raw integer, the value times ten to the power of SENSITIVITY_DELTA_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long sensitivityDelta() {
        return Codec.getTextDecimal(buffer, offset + SENSITIVITY_DELTA_OFFSET, 20, 6, true);
    }

    /**
     * Sensitivity Theta.
     *
     * @return the raw integer, the value times ten to the power of SENSITIVITY_THETA_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long sensitivityTheta() {
        return Codec.getTextDecimal(buffer, offset + SENSITIVITY_THETA_OFFSET, 20, 6, true);
    }

    /**
     * Sensitivity Vega.
     *
     * @return the raw integer, the value times ten to the power of SENSITIVITY_VEGA_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long sensitivityVega() {
        return Codec.getTextDecimal(buffer, offset + SENSITIVITY_VEGA_OFFSET, 20, 6, true);
    }

    /**
     * Sensitivity Gamma.
     *
     * @return the raw integer, the value times ten to the power of SENSITIVITY_GAMMA_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long sensitivityGamma() {
        return Codec.getTextDecimal(buffer, offset + SENSITIVITY_GAMMA_OFFSET, 20, 6, true);
    }

    /**
     * Sensitivity Rho.
     *
     * @return the raw integer, the value times ten to the power of SENSITIVITY_RHO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long sensitivityRho() {
        return Codec.getTextDecimal(buffer, offset + SENSITIVITY_RHO_OFFSET, 20, 6, true);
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
        builder.append("isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", calculatingDate=");
        Codec.appendText(builder, buffer, offset + CALCULATING_DATE_OFFSET, 8);
        builder.append(", calculationTimeSensitivity=");
        Codec.appendText(builder, buffer, offset + CALCULATION_TIME_SENSITIVITY_OFFSET, 9);
        ImpliedVolatilityTypeCode impliedVolatilityTypeCode = impliedVolatilityTypeCode();
        if (impliedVolatilityTypeCode == null) {
            builder.append(", impliedVolatilityTypeCode=").append(impliedVolatilityTypeCodeRaw());
        }
        else {
            builder.append(", impliedVolatilityTypeCode=").append(impliedVolatilityTypeCode.name());
        }
        builder.append(", underlyingAssetId=").append(underlyingAssetId());
        builder.append(", sensitivityDelta=");
        Codec.appendText(builder, buffer, offset + SENSITIVITY_DELTA_OFFSET, 20);
        builder.append(", sensitivityTheta=");
        Codec.appendText(builder, buffer, offset + SENSITIVITY_THETA_OFFSET, 20);
        builder.append(", sensitivityVega=");
        Codec.appendText(builder, buffer, offset + SENSITIVITY_VEGA_OFFSET, 20);
        builder.append(", sensitivityGamma=");
        Codec.appendText(builder, buffer, offset + SENSITIVITY_GAMMA_OFFSET, 20);
        builder.append(", sensitivityRho=");
        Codec.appendText(builder, buffer, offset + SENSITIVITY_RHO_OFFSET, 20);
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
