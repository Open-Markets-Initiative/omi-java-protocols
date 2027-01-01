package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.TextView;

/**
 * Represents the SecuritiesProgramTradingActivityPerInvestorMessage message from the SecuritiesA protocol.
 *
 * <p>
 * Program Trading Activity per Investor (IFMSSTD0008). Aggregated arbitrage / non-arbitrage bid/ask volumes and values per investor category.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesProgramTradingActivityPerInvestorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Program Trading Activity Per Investor Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 159;

    /**
     * Where {@link #calculationTime()} starts, from the message's start.
     */
    public static final int CALCULATION_TIME_OFFSET = 0;

    /**
     * Where {@link #investorCode()} starts, from the message's start.
     */
    public static final int INVESTOR_CODE_OFFSET = 6;

    /**
     * Where {@link #sellSideArbitrageVolume()} starts, from the message's start.
     */
    public static final int SELL_SIDE_ARBITRAGE_VOLUME_OFFSET = 10;

    /**
     * Where {@link #sellSideArbitrageValue()} starts, from the message's start.
     */
    public static final int SELL_SIDE_ARBITRAGE_VALUE_OFFSET = 25;

    /**
     * The decimal places of {@link #sellSideArbitrageValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SELL_SIDE_ARBITRAGE_VALUE_DECIMALS = 3;

    /**
     * Where {@link #sellSideNonArbitrageVolume()} starts, from the message's start.
     */
    public static final int SELL_SIDE_NON_ARBITRAGE_VOLUME_OFFSET = 47;

    /**
     * Where {@link #sellSideNonArbitrageValue()} starts, from the message's start.
     */
    public static final int SELL_SIDE_NON_ARBITRAGE_VALUE_OFFSET = 62;

    /**
     * The decimal places of {@link #sellSideNonArbitrageValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SELL_SIDE_NON_ARBITRAGE_VALUE_DECIMALS = 3;

    /**
     * Where {@link #buySideArbitrageVolume()} starts, from the message's start.
     */
    public static final int BUY_SIDE_ARBITRAGE_VOLUME_OFFSET = 84;

    /**
     * Where {@link #buySideArbitrageValue()} starts, from the message's start.
     */
    public static final int BUY_SIDE_ARBITRAGE_VALUE_OFFSET = 99;

    /**
     * The decimal places of {@link #buySideArbitrageValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BUY_SIDE_ARBITRAGE_VALUE_DECIMALS = 3;

    /**
     * Where {@link #buySideNonArbitrageVolume()} starts, from the message's start.
     */
    public static final int BUY_SIDE_NON_ARBITRAGE_VOLUME_OFFSET = 121;

    /**
     * Where {@link #buySideNonArbitrageValue()} starts, from the message's start.
     */
    public static final int BUY_SIDE_NON_ARBITRAGE_VALUE_OFFSET = 136;

    /**
     * The decimal places of {@link #buySideNonArbitrageValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BUY_SIDE_NON_ARBITRAGE_VALUE_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 158;

    private final TextView investorCodeView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesProgramTradingActivityPerInvestorMessage() {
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
     * Calculation Time (HHMMSS).
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long calculationTime() {
        return Codec.getClock(buffer, offset + CALCULATION_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * Investor category code (e.g. 1000 Financial Investors, 2000 Insurance, 3000 Asset Management, etc.).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investorCode() {
        return investorCodeView.wrap(buffer, offset + INVESTOR_CODE_OFFSET);
    }

    /**
     * Investor category code (e.g. 1000 Financial Investors, 2000 Insurance, 3000 Asset Management, etc.).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long investorCodeRaw() {
        return (Codec.getIntBE(buffer, offset + INVESTOR_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Sell-side Arbitrage Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sellSideArbitrageVolume() {
        return Codec.getDigits(buffer, offset + SELL_SIDE_ARBITRAGE_VOLUME_OFFSET, 15);
    }

    /**
     * Sell-side Arbitrage Value.
     *
     * @return the raw integer, the value times ten to the power of SELL_SIDE_ARBITRAGE_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long sellSideArbitrageValue() {
        return Codec.getTextDecimal(buffer, offset + SELL_SIDE_ARBITRAGE_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Sell-side Non-arbitrage Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sellSideNonArbitrageVolume() {
        return Codec.getDigits(buffer, offset + SELL_SIDE_NON_ARBITRAGE_VOLUME_OFFSET, 15);
    }

    /**
     * Sell-side Non-arbitrage Value.
     *
     * @return the raw integer, the value times ten to the power of SELL_SIDE_NON_ARBITRAGE_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long sellSideNonArbitrageValue() {
        return Codec.getTextDecimal(buffer, offset + SELL_SIDE_NON_ARBITRAGE_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Buy-side Arbitrage Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buySideArbitrageVolume() {
        return Codec.getDigits(buffer, offset + BUY_SIDE_ARBITRAGE_VOLUME_OFFSET, 15);
    }

    /**
     * Buy-side Arbitrage Value.
     *
     * @return the raw integer, the value times ten to the power of BUY_SIDE_ARBITRAGE_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long buySideArbitrageValue() {
        return Codec.getTextDecimal(buffer, offset + BUY_SIDE_ARBITRAGE_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Buy-side Non-arbitrage Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buySideNonArbitrageVolume() {
        return Codec.getDigits(buffer, offset + BUY_SIDE_NON_ARBITRAGE_VOLUME_OFFSET, 15);
    }

    /**
     * Buy-side Non-arbitrage Value.
     *
     * @return the raw integer, the value times ten to the power of BUY_SIDE_NON_ARBITRAGE_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long buySideNonArbitrageValue() {
        return Codec.getTextDecimal(buffer, offset + BUY_SIDE_NON_ARBITRAGE_VALUE_OFFSET, 22, 3, true);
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
        builder.append("calculationTime=");
        Codec.appendText(builder, buffer, offset + CALCULATION_TIME_OFFSET, 6);
        builder.append(", investorCode=").append(investorCode());
        builder.append(", sellSideArbitrageVolume=");
        Codec.appendText(builder, buffer, offset + SELL_SIDE_ARBITRAGE_VOLUME_OFFSET, 15);
        builder.append(", sellSideArbitrageValue=");
        Codec.appendText(builder, buffer, offset + SELL_SIDE_ARBITRAGE_VALUE_OFFSET, 22);
        builder.append(", sellSideNonArbitrageVolume=");
        Codec.appendText(builder, buffer, offset + SELL_SIDE_NON_ARBITRAGE_VOLUME_OFFSET, 15);
        builder.append(", sellSideNonArbitrageValue=");
        Codec.appendText(builder, buffer, offset + SELL_SIDE_NON_ARBITRAGE_VALUE_OFFSET, 22);
        builder.append(", buySideArbitrageVolume=");
        Codec.appendText(builder, buffer, offset + BUY_SIDE_ARBITRAGE_VOLUME_OFFSET, 15);
        builder.append(", buySideArbitrageValue=");
        Codec.appendText(builder, buffer, offset + BUY_SIDE_ARBITRAGE_VALUE_OFFSET, 22);
        builder.append(", buySideNonArbitrageVolume=");
        Codec.appendText(builder, buffer, offset + BUY_SIDE_NON_ARBITRAGE_VOLUME_OFFSET, 15);
        builder.append(", buySideNonArbitrageValue=");
        Codec.appendText(builder, buffer, offset + BUY_SIDE_NON_ARBITRAGE_VALUE_OFFSET, 22);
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
