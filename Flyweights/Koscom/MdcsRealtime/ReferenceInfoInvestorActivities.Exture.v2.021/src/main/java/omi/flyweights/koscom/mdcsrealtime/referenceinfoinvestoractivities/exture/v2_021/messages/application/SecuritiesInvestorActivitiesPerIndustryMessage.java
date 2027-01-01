package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesInvestorActivitiesPerIndustryMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>
 * Investor Activities per Industry. Aggregated bid/ask volumes and values per investor category and industry.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesInvestorActivitiesPerIndustryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Investor Activities Per Industry Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 100;

    /**
     * Where {@link #calculationTime()} starts, from the message's start.
     */
    public static final int CALCULATION_TIME_OFFSET = 0;

    /**
     * Where {@link #investorCode()} starts, from the message's start.
     */
    public static final int INVESTOR_CODE_OFFSET = 6;

    /**
     * Where {@link #indexId()} starts, from the message's start.
     */
    public static final int INDEX_ID_OFFSET = 10;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 16;

    /**
     * Where {@link #accumulatedAskTradingVolume()} starts, from the message's start.
     */
    public static final int ACCUMULATED_ASK_TRADING_VOLUME_OFFSET = 28;

    /**
     * Where {@link #accumulatedAskTradingValue()} starts, from the message's start.
     */
    public static final int ACCUMULATED_ASK_TRADING_VALUE_OFFSET = 40;

    /**
     * The decimal places of {@link #accumulatedAskTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_ASK_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #accumulatedBidTradingVolume()} starts, from the message's start.
     */
    public static final int ACCUMULATED_BID_TRADING_VOLUME_OFFSET = 62;

    /**
     * Where {@link #accumulatedBidTradingValue()} starts, from the message's start.
     */
    public static final int ACCUMULATED_BID_TRADING_VALUE_OFFSET = 74;

    /**
     * The decimal places of {@link #accumulatedBidTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int ACCUMULATED_BID_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 99;

    private final TextView investorCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView indexIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesInvestorActivitiesPerIndustryMessage() {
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
     * Investor Code 1000: Financial Investors 2000: Insurance Company 3000: Asset Management Company and Investment Trust Company 3100: Private Equity Fund 4000: Banks 5000: Other Financial Institutions 600.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investorCode() {
        return investorCodeView.wrap(buffer, offset + INVESTOR_CODE_OFFSET);
    }

    /**
     * Investor Code 1000: Financial Investors 2000: Insurance Company 3000: Asset Management Company and Investment Trust Company 3100: Private Equity Fund 4000: Banks 5000: Other Financial Institutions 600.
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
     * Index ID comprising of 6 digits.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexId() {
        return indexIdView.wrap(buffer, offset + INDEX_ID_OFFSET);
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INDEX_ID_OFFSET);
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
     * Accumulated Ask Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedAskTradingVolume() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_ASK_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Accumulated Ask Trading Value.
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_ASK_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedAskTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_ASK_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Accumulated Bid Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long accumulatedBidTradingVolume() {
        return Codec.getDigits(buffer, offset + ACCUMULATED_BID_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Accumulated Bid Trading Volume.
     *
     * @return the raw integer, the value times ten to the power of ACCUMULATED_BID_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long accumulatedBidTradingValue() {
        return Codec.getTextDecimal(buffer, offset + ACCUMULATED_BID_TRADING_VALUE_OFFSET, 22, 3, true);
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
        builder.append(", indexId=").append(indexId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", accumulatedAskTradingVolume=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_ASK_TRADING_VOLUME_OFFSET, 12);
        builder.append(", accumulatedAskTradingValue=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_ASK_TRADING_VALUE_OFFSET, 22);
        builder.append(", accumulatedBidTradingVolume=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_BID_TRADING_VOLUME_OFFSET, 12);
        builder.append(", accumulatedBidTradingValue=");
        Codec.appendText(builder, buffer, offset + ACCUMULATED_BID_TRADING_VALUE_OFFSET, 22);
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
