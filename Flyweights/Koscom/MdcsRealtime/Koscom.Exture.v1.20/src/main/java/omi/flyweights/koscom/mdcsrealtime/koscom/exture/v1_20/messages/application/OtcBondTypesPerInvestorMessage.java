package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the OtcBondTypesPerInvestorMessage message from the Koscom protocol.
 *
 * <p>
 * OTC Bond trade aggregates per investor category. Bid/ask yields and trading volumes/values per ISIN and investor category.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OtcBondTypesPerInvestorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Otc Bond Types Per Investor Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 135;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 12;

    /**
     * Where {@link #tradingDate()} starts, from the message's start.
     */
    public static final int TRADING_DATE_OFFSET = 20;

    /**
     * Where {@link #investorCategory()} starts, from the message's start.
     */
    public static final int INVESTOR_CATEGORY_OFFSET = 28;

    /**
     * Where {@link #askYieldInvestor()} starts, from the message's start.
     */
    public static final int ASK_YIELD_INVESTOR_OFFSET = 32;

    /**
     * The decimal places of {@link #askYieldInvestor()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_YIELD_INVESTOR_DECIMALS = 5;

    /**
     * Where {@link #bidYieldInvestor()} starts, from the message's start.
     */
    public static final int BID_YIELD_INVESTOR_OFFSET = 42;

    /**
     * The decimal places of {@link #bidYieldInvestor()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_YIELD_INVESTOR_DECIMALS = 5;

    /**
     * Where {@link #askTradingVolumeInvestor()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VOLUME_INVESTOR_OFFSET = 52;

    /**
     * Where {@link #bidTradingVolumeInvestor()} starts, from the message's start.
     */
    public static final int BID_TRADING_VOLUME_INVESTOR_OFFSET = 72;

    /**
     * Where {@link #askTradingValueInvestor()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VALUE_INVESTOR_OFFSET = 92;

    /**
     * Where {@link #bidTradingValueInvestor()} starts, from the message's start.
     */
    public static final int BID_TRADING_VALUE_INVESTOR_OFFSET = 112;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 134;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView investorCategoryView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OtcBondTypesPerInvestorMessage() {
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
     * 1~99999999 Records Checking Purpose.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sequenceNumber() {
        return Codec.getDigits(buffer, offset + SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * YYYYMMDD.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long tradingDate() {
        return Codec.getClock(buffer, offset + TRADING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Refer to Code Table.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investorCategory() {
        return investorCategoryView.wrap(buffer, offset + INVESTOR_CATEGORY_OFFSET);
    }

    /**
     * Refer to Code Table.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long investorCategoryRaw() {
        return (Codec.getIntBE(buffer, offset + INVESTOR_CATEGORY_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * 99999V99999.
     *
     * @return the raw integer, the value times ten to the power of ASK_YIELD_INVESTOR_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long askYieldInvestor() {
        return Codec.getTextDecimal(buffer, offset + ASK_YIELD_INVESTOR_OFFSET, 10, 5, false);
    }

    /**
     * 99999V99999.
     *
     * @return the raw integer, the value times ten to the power of BID_YIELD_INVESTOR_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long bidYieldInvestor() {
        return Codec.getTextDecimal(buffer, offset + BID_YIELD_INVESTOR_OFFSET, 10, 5, false);
    }

    /**
     * Ask Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank, not digits, or a number past {@code Long.MAX_VALUE}
     */
    public long askTradingVolumeInvestor() {
        return Codec.getDigits(buffer, offset + ASK_TRADING_VOLUME_INVESTOR_OFFSET, 20);
    }

    /**
     * Bid Trading Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank, not digits, or a number past {@code Long.MAX_VALUE}
     */
    public long bidTradingVolumeInvestor() {
        return Codec.getDigits(buffer, offset + BID_TRADING_VOLUME_INVESTOR_OFFSET, 20);
    }

    /**
     * Ask Trading Value.
     *
     * @return the number the digits spell, or -1 when the characters are blank, not digits, or a number past {@code Long.MAX_VALUE}
     */
    public long askTradingValueInvestor() {
        return Codec.getDigits(buffer, offset + ASK_TRADING_VALUE_INVESTOR_OFFSET, 20);
    }

    /**
     * Bid Trading Value.
     *
     * @return the number the digits spell, or -1 when the characters are blank, not digits, or a number past {@code Long.MAX_VALUE}
     */
    public long bidTradingValueInvestor() {
        return Codec.getDigits(buffer, offset + BID_TRADING_VALUE_INVESTOR_OFFSET, 20);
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
        builder.append(", sequenceNumber=");
        Codec.appendText(builder, buffer, offset + SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", tradingDate=");
        Codec.appendText(builder, buffer, offset + TRADING_DATE_OFFSET, 8);
        builder.append(", investorCategory=").append(investorCategory());
        builder.append(", askYieldInvestor=");
        Codec.appendText(builder, buffer, offset + ASK_YIELD_INVESTOR_OFFSET, 10);
        builder.append(", bidYieldInvestor=");
        Codec.appendText(builder, buffer, offset + BID_YIELD_INVESTOR_OFFSET, 10);
        builder.append(", askTradingVolumeInvestor=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VOLUME_INVESTOR_OFFSET, 20);
        builder.append(", bidTradingVolumeInvestor=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VOLUME_INVESTOR_OFFSET, 20);
        builder.append(", askTradingValueInvestor=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VALUE_INVESTOR_OFFSET, 20);
        builder.append(", bidTradingValueInvestor=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VALUE_INVESTOR_OFFSET, 20);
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
