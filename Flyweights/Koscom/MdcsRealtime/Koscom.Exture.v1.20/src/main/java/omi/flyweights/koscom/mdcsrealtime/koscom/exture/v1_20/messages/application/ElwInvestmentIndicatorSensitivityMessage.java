package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the ElwInvestmentIndicatorSensitivityMessage message from the Koscom protocol.
 *
 * <p>
 * ELW Investment Indicator Sensitivity. Theoretical warrant price plus signed Delta/Gamma/Theta/Vega/Rho sensitivities, intrinsic volatility, and prerequisite cost.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ElwInvestmentIndicatorSensitivityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Elw Investment Indicator Sensitivity Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 105;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 12;

    /**
     * Where {@link #theoreticalWarrantPrice()} starts, from the message's start.
     */
    public static final int THEORETICAL_WARRANT_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #theoreticalWarrantPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int THEORETICAL_WARRANT_PRICE_DECIMALS = 2;

    /**
     * Where {@link #sensitivityDeltaSign()} starts, from the message's start.
     */
    public static final int SENSITIVITY_DELTA_SIGN_OFFSET = 28;

    /**
     * Where {@link #sensitivityDelta()} starts, from the message's start.
     */
    public static final int SENSITIVITY_DELTA_OFFSET = 29;

    /**
     * The decimal places of {@link #sensitivityDelta()}: its raw integer is the value times ten to this power.
     */
    public static final int SENSITIVITY_DELTA_DECIMALS = 6;

    /**
     * Where {@link #sensitivityGammaSign()} starts, from the message's start.
     */
    public static final int SENSITIVITY_GAMMA_SIGN_OFFSET = 36;

    /**
     * Where {@link #sensitivityGamma()} starts, from the message's start.
     */
    public static final int SENSITIVITY_GAMMA_OFFSET = 37;

    /**
     * The decimal places of {@link #sensitivityGamma()}: its raw integer is the value times ten to this power.
     */
    public static final int SENSITIVITY_GAMMA_DECIMALS = 6;

    /**
     * Where {@link #sensitivityThetaSign()} starts, from the message's start.
     */
    public static final int SENSITIVITY_THETA_SIGN_OFFSET = 44;

    /**
     * Where {@link #sensitivityTheta()} starts, from the message's start.
     */
    public static final int SENSITIVITY_THETA_OFFSET = 45;

    /**
     * The decimal places of {@link #sensitivityTheta()}: its raw integer is the value times ten to this power.
     */
    public static final int SENSITIVITY_THETA_DECIMALS = 6;

    /**
     * Where {@link #sensitivityVegaSign()} starts, from the message's start.
     */
    public static final int SENSITIVITY_VEGA_SIGN_OFFSET = 57;

    /**
     * Where {@link #sensitivityVega()} starts, from the message's start.
     */
    public static final int SENSITIVITY_VEGA_OFFSET = 58;

    /**
     * The decimal places of {@link #sensitivityVega()}: its raw integer is the value times ten to this power.
     */
    public static final int SENSITIVITY_VEGA_DECIMALS = 6;

    /**
     * Where {@link #sensitivityRhoSign()} starts, from the message's start.
     */
    public static final int SENSITIVITY_RHO_SIGN_OFFSET = 70;

    /**
     * Where {@link #sensitivityRho()} starts, from the message's start.
     */
    public static final int SENSITIVITY_RHO_OFFSET = 71;

    /**
     * The decimal places of {@link #sensitivityRho()}: its raw integer is the value times ten to this power.
     */
    public static final int SENSITIVITY_RHO_DECIMALS = 6;

    /**
     * Where {@link #intrinsicVolatility()} starts, from the message's start.
     */
    public static final int INTRINSIC_VOLATILITY_OFFSET = 83;

    /**
     * The decimal places of {@link #intrinsicVolatility()}: its raw integer is the value times ten to this power.
     */
    public static final int INTRINSIC_VOLATILITY_DECIMALS = 2;

    /**
     * Where {@link #prerequisiteCost()} starts, from the message's start.
     */
    public static final int PREREQUISITE_COST_OFFSET = 88;

    /**
     * The decimal places of {@link #prerequisiteCost()}: its raw integer is the value times ten to this power.
     */
    public static final int PREREQUISITE_COST_DECIMALS = 2;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 104;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ElwInvestmentIndicatorSensitivityMessage() {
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
     * Standard Code(ISIN) ISIN ← ETN Symbol Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * During market: HHMMSS (Time:min:Sec) 090000 ~ Market Closing: JUNJJJ.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * 9(8)9V9(2).
     *
     * @return the raw integer, the value times ten to the power of THEORETICAL_WARRANT_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long theoreticalWarrantPrice() {
        return Codec.getTextDecimal(buffer, offset + THEORETICAL_WARRANT_PRICE_OFFSET, 10, 2, false);
    }

    /**
     * "+", "-", " ".
     *
     * @return the character
     */
    public char sensitivityDeltaSign() {
        return (char) (buffer.getByte(offset + SENSITIVITY_DELTA_SIGN_OFFSET) & 0xFF);
    }

    /**
     * 9V9(6).
     *
     * @return the raw integer, the value times ten to the power of SENSITIVITY_DELTA_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long sensitivityDelta() {
        return Codec.getTextDecimal(buffer, offset + SENSITIVITY_DELTA_OFFSET, 7, 6, false);
    }

    /**
     * "+", "-", " ".
     *
     * @return the character
     */
    public char sensitivityGammaSign() {
        return (char) (buffer.getByte(offset + SENSITIVITY_GAMMA_SIGN_OFFSET) & 0xFF);
    }

    /**
     * 9V9(6).
     *
     * @return the raw integer, the value times ten to the power of SENSITIVITY_GAMMA_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long sensitivityGamma() {
        return Codec.getTextDecimal(buffer, offset + SENSITIVITY_GAMMA_OFFSET, 7, 6, false);
    }

    /**
     * "+", "-", " ".
     *
     * @return the character
     */
    public char sensitivityThetaSign() {
        return (char) (buffer.getByte(offset + SENSITIVITY_THETA_SIGN_OFFSET) & 0xFF);
    }

    /**
     * 9(6)V9(6).
     *
     * @return the raw integer, the value times ten to the power of SENSITIVITY_THETA_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long sensitivityTheta() {
        return Codec.getTextDecimal(buffer, offset + SENSITIVITY_THETA_OFFSET, 12, 6, false);
    }

    /**
     * "+", "-", " ".
     *
     * @return the character
     */
    public char sensitivityVegaSign() {
        return (char) (buffer.getByte(offset + SENSITIVITY_VEGA_SIGN_OFFSET) & 0xFF);
    }

    /**
     * 9(6)V9(6).
     *
     * @return the raw integer, the value times ten to the power of SENSITIVITY_VEGA_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long sensitivityVega() {
        return Codec.getTextDecimal(buffer, offset + SENSITIVITY_VEGA_OFFSET, 12, 6, false);
    }

    /**
     * "+", "-", " ".
     *
     * @return the character
     */
    public char sensitivityRhoSign() {
        return (char) (buffer.getByte(offset + SENSITIVITY_RHO_SIGN_OFFSET) & 0xFF);
    }

    /**
     * 9(6)V9(6).
     *
     * @return the raw integer, the value times ten to the power of SENSITIVITY_RHO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long sensitivityRho() {
        return Codec.getTextDecimal(buffer, offset + SENSITIVITY_RHO_OFFSET, 12, 6, false);
    }

    /**
     * 9(3)V9(2) "0" for Early Closed ELW.
     *
     * @return the raw integer, the value times ten to the power of INTRINSIC_VOLATILITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long intrinsicVolatility() {
        return Codec.getTextDecimal(buffer, offset + INTRINSIC_VOLATILITY_OFFSET, 5, 2, false);
    }

    /**
     * 9(8)V9(2) "0" for Standard ELW.
     *
     * @return the raw integer, the value times ten to the power of PREREQUISITE_COST_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long prerequisiteCost() {
        return Codec.getTextDecimal(buffer, offset + PREREQUISITE_COST_OFFSET, 10, 2, false);
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("isin=").append(isin());
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        builder.append(", theoreticalWarrantPrice=");
        Codec.appendText(builder, buffer, offset + THEORETICAL_WARRANT_PRICE_OFFSET, 10);
        builder.append(", sensitivityDeltaSign=").append(sensitivityDeltaSign());
        builder.append(", sensitivityDelta=");
        Codec.appendText(builder, buffer, offset + SENSITIVITY_DELTA_OFFSET, 7);
        builder.append(", sensitivityGammaSign=").append(sensitivityGammaSign());
        builder.append(", sensitivityGamma=");
        Codec.appendText(builder, buffer, offset + SENSITIVITY_GAMMA_OFFSET, 7);
        builder.append(", sensitivityThetaSign=").append(sensitivityThetaSign());
        builder.append(", sensitivityTheta=");
        Codec.appendText(builder, buffer, offset + SENSITIVITY_THETA_OFFSET, 12);
        builder.append(", sensitivityVegaSign=").append(sensitivityVegaSign());
        builder.append(", sensitivityVega=");
        Codec.appendText(builder, buffer, offset + SENSITIVITY_VEGA_OFFSET, 12);
        builder.append(", sensitivityRhoSign=").append(sensitivityRhoSign());
        builder.append(", sensitivityRho=");
        Codec.appendText(builder, buffer, offset + SENSITIVITY_RHO_OFFSET, 12);
        builder.append(", intrinsicVolatility=");
        Codec.appendText(builder, buffer, offset + INTRINSIC_VOLATILITY_OFFSET, 5);
        builder.append(", prerequisiteCost=");
        Codec.appendText(builder, buffer, offset + PREREQUISITE_COST_OFFSET, 10);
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
