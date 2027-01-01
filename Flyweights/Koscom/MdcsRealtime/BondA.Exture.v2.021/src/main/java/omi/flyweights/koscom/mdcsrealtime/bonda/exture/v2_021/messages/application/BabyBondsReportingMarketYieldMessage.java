package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.TextView;

/**
 * Represents the BabyBondsReportingMarketYieldMessage message from the BondA protocol.
 *
 * <p>
 * Baby Bonds reporting market yield. Reference yields per issue.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BabyBondsReportingMarketYieldMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Baby Bonds Reporting Market Yield Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 68;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 8;

    /**
     * Where {@link #babyBondsTypeCode()} starts, from the message's start.
     */
    public static final int BABY_BONDS_TYPE_CODE_OFFSET = 16;

    /**
     * Where {@link #reportMarketYieldRate()} starts, from the message's start.
     */
    public static final int REPORT_MARKET_YIELD_RATE_OFFSET = 19;

    /**
     * The decimal places of {@link #reportMarketYieldRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int REPORT_MARKET_YIELD_RATE_DECIMALS = 6;

    /**
     * Where {@link #reportMarketAPriceWithYield()} starts, from the message's start.
     */
    public static final int REPORT_MARKET_A_PRICE_WITH_YIELD_OFFSET = 32;

    /**
     * The decimal places of {@link #reportMarketAPriceWithYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int REPORT_MARKET_A_PRICE_WITH_YIELD_DECIMALS = 3;

    /**
     * Where {@link #closingPriceYieldRate()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_YIELD_RATE_OFFSET = 43;

    /**
     * The decimal places of {@link #closingPriceYieldRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_PRICE_YIELD_RATE_DECIMALS = 6;

    /**
     * Where {@link #closingPriceWithYield()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_WITH_YIELD_OFFSET = 56;

    /**
     * The decimal places of {@link #closingPriceWithYield()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_PRICE_WITH_YIELD_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 67;

    private final TextView babyBondsTypeCodeView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BabyBondsReportingMarketYieldMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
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
     * Baby Bonds Type Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView babyBondsTypeCode() {
        return babyBondsTypeCodeView.wrap(buffer, offset + BABY_BONDS_TYPE_CODE_OFFSET);
    }

    /**
     * Baby Bonds Type Code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long babyBondsTypeCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BABY_BONDS_TYPE_CODE_OFFSET);
    }

    /**
     * Report Market_Yield Rate.
     *
     * @return the raw integer, the value times ten to the power of REPORT_MARKET_YIELD_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long reportMarketYieldRate() {
        return Codec.getTextDecimal(buffer, offset + REPORT_MARKET_YIELD_RATE_OFFSET, 13, 6, true);
    }

    /**
     * Report Market_A price with Yield.
     *
     * @return the raw integer, the value times ten to the power of REPORT_MARKET_A_PRICE_WITH_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long reportMarketAPriceWithYield() {
        return Codec.getTextDecimal(buffer, offset + REPORT_MARKET_A_PRICE_WITH_YIELD_OFFSET, 11, 3, true);
    }

    /**
     * Closing Price_Yield Rate.
     *
     * @return the raw integer, the value times ten to the power of CLOSING_PRICE_YIELD_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long closingPriceYieldRate() {
        return Codec.getTextDecimal(buffer, offset + CLOSING_PRICE_YIELD_RATE_OFFSET, 13, 6, true);
    }

    /**
     * Closing Price with Yield.
     *
     * @return the raw integer, the value times ten to the power of CLOSING_PRICE_WITH_YIELD_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long closingPriceWithYield() {
        return Codec.getTextDecimal(buffer, offset + CLOSING_PRICE_WITH_YIELD_OFFSET, 11, 3, true);
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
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
        builder.append(", babyBondsTypeCode=").append(babyBondsTypeCode());
        builder.append(", reportMarketYieldRate=");
        Codec.appendText(builder, buffer, offset + REPORT_MARKET_YIELD_RATE_OFFSET, 13);
        builder.append(", reportMarketAPriceWithYield=");
        Codec.appendText(builder, buffer, offset + REPORT_MARKET_A_PRICE_WITH_YIELD_OFFSET, 11);
        builder.append(", closingPriceYieldRate=");
        Codec.appendText(builder, buffer, offset + CLOSING_PRICE_YIELD_RATE_OFFSET, 13);
        builder.append(", closingPriceWithYield=");
        Codec.appendText(builder, buffer, offset + CLOSING_PRICE_WITH_YIELD_OFFSET, 11);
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
