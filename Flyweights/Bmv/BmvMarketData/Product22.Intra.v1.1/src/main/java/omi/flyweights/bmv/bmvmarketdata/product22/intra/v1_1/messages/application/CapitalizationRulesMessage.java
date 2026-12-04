package omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.enums.BetaCoefficientSign;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.enums.BursatilityIndicesSign;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.enums.CorrelationCoefficientSign;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product22.intra.v1_1.types.Message;

/**
 * Represents the CapitalizationRulesMessage message from the Product22 protocol.
 *
 * <p>
 * Capitalization Rules
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CapitalizationRulesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Capitalization Rules Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #dateIndicators()} starts, from the message's start.
     */
    public static final int DATE_INDICATORS_OFFSET = 4;

    /**
     * Where {@link #bursatilityIndices()} starts, from the message's start.
     */
    public static final int BURSATILITY_INDICES_OFFSET = 12;

    /**
     * The decimal places of {@link #bursatilityIndices()}: its raw integer is the value times ten to this power.
     */
    public static final int BURSATILITY_INDICES_DECIMALS = 4;

    /**
     * Where {@link #bursatilityIndicesSign()} starts, from the message's start.
     */
    public static final int BURSATILITY_INDICES_SIGN_OFFSET = 16;

    /**
     * Where {@link #betaCoefficient()} starts, from the message's start.
     */
    public static final int BETA_COEFFICIENT_OFFSET = 17;

    /**
     * The decimal places of {@link #betaCoefficient()}: its raw integer is the value times ten to this power.
     */
    public static final int BETA_COEFFICIENT_DECIMALS = 8;

    /**
     * Where {@link #betaCoefficientSign()} starts, from the message's start.
     */
    public static final int BETA_COEFFICIENT_SIGN_OFFSET = 25;

    /**
     * Where {@link #correlationCoefficient()} starts, from the message's start.
     */
    public static final int CORRELATION_COEFFICIENT_OFFSET = 26;

    /**
     * The decimal places of {@link #correlationCoefficient()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRELATION_COEFFICIENT_DECIMALS = 8;

    /**
     * Where {@link #correlationCoefficientSign()} starts, from the message's start.
     */
    public static final int CORRELATION_COEFFICIENT_SIGN_OFFSET = 34;

    /**
     * Where {@link #deltaDifference()} starts, from the message's start.
     */
    public static final int DELTA_DIFFERENCE_OFFSET = 35;

    /**
     * The decimal places of {@link #deltaDifference()}: its raw integer is the value times ten to this power.
     */
    public static final int DELTA_DIFFERENCE_DECIMALS = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CapitalizationRulesMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Date indicators
     *
     * @return the value
     */
    public long dateIndicators() {
        return Codec.getLongBE(buffer, offset + DATE_INDICATORS_OFFSET);
    }

    /**
     * Bursatility Indices
     *
     * @return the raw integer, the value times ten to the power of BURSATILITY_INDICES_DECIMALS
     */
    public int bursatilityIndices() {
        return Codec.getIntBE(buffer, offset + BURSATILITY_INDICES_OFFSET);
    }

    /**
     * Bursatility Indices Sign: " " - Positive, "_" - Negative
     *
     * @return the value, or null when the protocol declares none for {@link #bursatilityIndicesSignRaw()}
     */
    public BursatilityIndicesSign bursatilityIndicesSign() {
        return BursatilityIndicesSign.get(bursatilityIndicesSignRaw());
    }

    /**
     * Bursatility Indices Sign: " " - Positive, "_" - Negative
     *
     * @return the value as it was sent
     */
    public char bursatilityIndicesSignRaw() {
        return (char) (buffer.getByte(offset + BURSATILITY_INDICES_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Beta Coefficient
     *
     * @return the raw integer, the value times ten to the power of BETA_COEFFICIENT_DECIMALS
     */
    public long betaCoefficient() {
        return Codec.getLongBE(buffer, offset + BETA_COEFFICIENT_OFFSET);
    }

    /**
     * Beta Coefficient Sign: " " - Positive, "_" - Negative
     *
     * @return the value, or null when the protocol declares none for {@link #betaCoefficientSignRaw()}
     */
    public BetaCoefficientSign betaCoefficientSign() {
        return BetaCoefficientSign.get(betaCoefficientSignRaw());
    }

    /**
     * Beta Coefficient Sign: " " - Positive, "_" - Negative
     *
     * @return the value as it was sent
     */
    public char betaCoefficientSignRaw() {
        return (char) (buffer.getByte(offset + BETA_COEFFICIENT_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Correlation Coefficient
     *
     * @return the raw integer, the value times ten to the power of CORRELATION_COEFFICIENT_DECIMALS
     */
    public long correlationCoefficient() {
        return Codec.getLongBE(buffer, offset + CORRELATION_COEFFICIENT_OFFSET);
    }

    /**
     * Correlation Coefficient Sign: " " - Positive, "_" - Negative
     *
     * @return the value, or null when the protocol declares none for {@link #correlationCoefficientSignRaw()}
     */
    public CorrelationCoefficientSign correlationCoefficientSign() {
        return CorrelationCoefficientSign.get(correlationCoefficientSignRaw());
    }

    /**
     * Correlation Coefficient Sign: " " - Positive, "_" - Negative
     *
     * @return the value as it was sent
     */
    public char correlationCoefficientSignRaw() {
        return (char) (buffer.getByte(offset + CORRELATION_COEFFICIENT_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Delta Difference
     *
     * @return the raw integer, the value times ten to the power of DELTA_DIFFERENCE_DECIMALS
     */
    public int deltaDifference() {
        return Codec.getIntBE(buffer, offset + DELTA_DIFFERENCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", dateIndicators=").append(dateIndicators());
        builder.append(", bursatilityIndices=").append(bursatilityIndices());
        BursatilityIndicesSign bursatilityIndicesSign = bursatilityIndicesSign();
        if (bursatilityIndicesSign == null) {
            builder.append(", bursatilityIndicesSign=").append(bursatilityIndicesSignRaw());
        }
        else {
            builder.append(", bursatilityIndicesSign=").append(bursatilityIndicesSign.name());
        }
        builder.append(", betaCoefficient=").append(betaCoefficient());
        BetaCoefficientSign betaCoefficientSign = betaCoefficientSign();
        if (betaCoefficientSign == null) {
            builder.append(", betaCoefficientSign=").append(betaCoefficientSignRaw());
        }
        else {
            builder.append(", betaCoefficientSign=").append(betaCoefficientSign.name());
        }
        builder.append(", correlationCoefficient=").append(correlationCoefficient());
        CorrelationCoefficientSign correlationCoefficientSign = correlationCoefficientSign();
        if (correlationCoefficientSign == null) {
            builder.append(", correlationCoefficientSign=").append(correlationCoefficientSignRaw());
        }
        else {
            builder.append(", correlationCoefficientSign=").append(correlationCoefficientSign.name());
        }
        builder.append(", deltaDifference=").append(deltaDifference());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
