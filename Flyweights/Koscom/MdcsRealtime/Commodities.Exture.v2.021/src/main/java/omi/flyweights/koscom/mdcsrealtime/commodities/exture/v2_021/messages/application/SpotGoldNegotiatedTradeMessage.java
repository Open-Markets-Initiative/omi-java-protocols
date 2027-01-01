package omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_021.types.TextView;

/**
 * Represents the SpotGoldNegotiatedTradeMessage message from the Commodities protocol.
 *
 * <p>
 * Spot Gold Negotiated Trade Data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpotGoldNegotiatedTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spot Gold Negotiated Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 93;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 0;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 12;

    /**
     * Where {@link #negotiatedTradeAccumulatedTradingVolume()} starts, from the message's start.
     */
    public static final int NEGOTIATED_TRADE_ACCUMULATED_TRADING_VOLUME_OFFSET = 18;

    /**
     * Where {@link #negotiatedTradeAccumulatedTradingValue()} starts, from the message's start.
     */
    public static final int NEGOTIATED_TRADE_ACCUMULATED_TRADING_VALUE_OFFSET = 33;

    /**
     * The decimal places of {@link #negotiatedTradeAccumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int NEGOTIATED_TRADE_ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #totalAccumulatedTradingVolume()} starts, from the message's start.
     */
    public static final int TOTAL_ACCUMULATED_TRADING_VOLUME_OFFSET = 55;

    /**
     * Where {@link #totalAccumulatedTradingValue()} starts, from the message's start.
     */
    public static final int TOTAL_ACCUMULATED_TRADING_VALUE_OFFSET = 70;

    /**
     * The decimal places of {@link #totalAccumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 92;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpotGoldNegotiatedTradeMessage() {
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
     * Negotiated Trade_Accumulated Trading volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long negotiatedTradeAccumulatedTradingVolume() {
        return Codec.getDigits(buffer, offset + NEGOTIATED_TRADE_ACCUMULATED_TRADING_VOLUME_OFFSET, 15);
    }

    /**
     * Negotiated Trade_Accumulated Trading value.
     *
     * @return the raw integer, the value times ten to the power of NEGOTIATED_TRADE_ACCUMULATED_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long negotiatedTradeAccumulatedTradingValue() {
        return Codec.getTextDecimal(buffer, offset + NEGOTIATED_TRADE_ACCUMULATED_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Total Accumulated Trading volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalAccumulatedTradingVolume() {
        return Codec.getDigits(buffer, offset + TOTAL_ACCUMULATED_TRADING_VOLUME_OFFSET, 15);
    }

    /**
     * Total Accumulated Trading Value.
     *
     * @return the raw integer, the value times ten to the power of TOTAL_ACCUMULATED_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long totalAccumulatedTradingValue() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_ACCUMULATED_TRADING_VALUE_OFFSET, 22, 3, true);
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
        builder.append(", negotiatedTradeAccumulatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + NEGOTIATED_TRADE_ACCUMULATED_TRADING_VOLUME_OFFSET, 15);
        builder.append(", negotiatedTradeAccumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + NEGOTIATED_TRADE_ACCUMULATED_TRADING_VALUE_OFFSET, 22);
        builder.append(", totalAccumulatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + TOTAL_ACCUMULATED_TRADING_VOLUME_OFFSET, 15);
        builder.append(", totalAccumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + TOTAL_ACCUMULATED_TRADING_VALUE_OFFSET, 22);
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
