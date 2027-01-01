package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Message;

/**
 * Represents the OptionsImpliedVolatilityMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Options Implied Volatility per option contract.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsImpliedVolatilityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Implied Volatility Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * Where {@link #callAveragedImpliedVolatility()} starts, from the message's start.
     */
    public static final int CALL_AVERAGED_IMPLIED_VOLATILITY_OFFSET = 0;

    /**
     * The decimal places of {@link #callAveragedImpliedVolatility()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CALL_AVERAGED_IMPLIED_VOLATILITY_DECIMALS = 4;

    /**
     * Where {@link #putAveragedImpliedVolatility()} starts, from the message's start.
     */
    public static final int PUT_AVERAGED_IMPLIED_VOLATILITY_OFFSET = 11;

    /**
     * The decimal places of {@link #putAveragedImpliedVolatility()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PUT_AVERAGED_IMPLIED_VOLATILITY_DECIMALS = 4;

    /**
     * Where {@link #representativeImpliedVolatility()} starts, from the message's start.
     */
    public static final int REPRESENTATIVE_IMPLIED_VOLATILITY_OFFSET = 22;

    /**
     * The decimal places of {@link #representativeImpliedVolatility()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int REPRESENTATIVE_IMPLIED_VOLATILITY_DECIMALS = 4;

    /**
     * Where {@link #historicalVolatility90Days()} starts, from the message's start.
     */
    public static final int HISTORICAL_VOLATILITY_90_DAYS_OFFSET = 33;

    /**
     * The decimal places of {@link #historicalVolatility90Days()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int HISTORICAL_VOLATILITY_90_DAYS_DECIMALS = 4;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 44;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsImpliedVolatilityMessage() {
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
     * Call_Averaged Implied Volatility.
     *
     * @return the raw integer, the value times ten to the power of CALL_AVERAGED_IMPLIED_VOLATILITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long callAveragedImpliedVolatility() {
        return Codec.getTextDecimal(buffer, offset + CALL_AVERAGED_IMPLIED_VOLATILITY_OFFSET, 11, 4, true);
    }

    /**
     * Put_Averaged Implied Volatility.
     *
     * @return the raw integer, the value times ten to the power of PUT_AVERAGED_IMPLIED_VOLATILITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long putAveragedImpliedVolatility() {
        return Codec.getTextDecimal(buffer, offset + PUT_AVERAGED_IMPLIED_VOLATILITY_OFFSET, 11, 4, true);
    }

    /**
     * Representative Implied Volatility.
     *
     * @return the raw integer, the value times ten to the power of REPRESENTATIVE_IMPLIED_VOLATILITY_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long representativeImpliedVolatility() {
        return Codec.getTextDecimal(buffer, offset + REPRESENTATIVE_IMPLIED_VOLATILITY_OFFSET, 11, 4, true);
    }

    /**
     * Historical Volatility (90 days).
     *
     * @return the raw integer, the value times ten to the power of HISTORICAL_VOLATILITY_90_DAYS_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long historicalVolatility90Days() {
        return Codec.getTextDecimal(buffer, offset + HISTORICAL_VOLATILITY_90_DAYS_OFFSET, 11, 4, true);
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
        builder.append("callAveragedImpliedVolatility=");
        Codec.appendText(builder, buffer, offset + CALL_AVERAGED_IMPLIED_VOLATILITY_OFFSET, 11);
        builder.append(", putAveragedImpliedVolatility=");
        Codec.appendText(builder, buffer, offset + PUT_AVERAGED_IMPLIED_VOLATILITY_OFFSET, 11);
        builder.append(", representativeImpliedVolatility=");
        Codec.appendText(builder, buffer, offset + REPRESENTATIVE_IMPLIED_VOLATILITY_OFFSET, 11);
        builder.append(", historicalVolatility90Days=");
        Codec.appendText(builder, buffer, offset + HISTORICAL_VOLATILITY_90_DAYS_OFFSET, 11);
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
