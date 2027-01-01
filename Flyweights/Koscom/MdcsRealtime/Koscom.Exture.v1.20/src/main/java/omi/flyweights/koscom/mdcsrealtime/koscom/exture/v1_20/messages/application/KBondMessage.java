package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the KBondMessage message from the Koscom protocol.
 *
 * <p>
 * K-BOND dissemination. Quotes and trades with profit rate or price, contract category, settlement date, and replacement order details.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class KBondMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "K Bond Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 145;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #dataSmallCategory()} starts, from the message's start.
     */
    public static final int DATA_SMALL_CATEGORY_OFFSET = 12;

    /**
     * Where {@link #dataSourceType()} starts, from the message's start.
     */
    public static final int DATA_SOURCE_TYPE_OFFSET = 14;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 15;

    /**
     * Where {@link #originalSequenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_SEQUENCE_NUMBER_OFFSET = 23;

    /**
     * Where {@link #replacementType()} starts, from the message's start.
     */
    public static final int REPLACEMENT_TYPE_OFFSET = 31;

    /**
     * Where {@link #previousIsinOfReplacement()} starts, from the message's start.
     */
    public static final int PREVIOUS_ISIN_OF_REPLACEMENT_OFFSET = 32;

    /**
     * Where {@link #inputDate()} starts, from the message's start.
     */
    public static final int INPUT_DATE_OFFSET = 40;

    /**
     * Where {@link #quotesOfferTime()} starts, from the message's start.
     */
    public static final int QUOTES_OFFER_TIME_OFFSET = 48;

    /**
     * Where {@link #bondTypeName()} starts, from the message's start.
     */
    public static final int BOND_TYPE_NAME_OFFSET = 54;

    /**
     * Where {@link #changeCategory()} starts, from the message's start.
     */
    public static final int CHANGE_CATEGORY_OFFSET = 94;

    /**
     * Where {@link #marketDataType()} starts, from the message's start.
     */
    public static final int MARKET_DATA_TYPE_OFFSET = 95;

    /**
     * Where {@link #profitRateQuotesTrading()} starts, from the message's start.
     */
    public static final int PROFIT_RATE_QUOTES_TRADING_OFFSET = 96;

    /**
     * The decimal places of {@link #profitRateQuotesTrading()}: its raw integer is the value times ten to this power.
     */
    public static final int PROFIT_RATE_QUOTES_TRADING_DECIMALS = 5;

    /**
     * Where {@link #priceQuotesTrading()} starts, from the message's start.
     */
    public static final int PRICE_QUOTES_TRADING_OFFSET = 104;

    /**
     * The decimal places of {@link #priceQuotesTrading()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_QUOTES_TRADING_DECIMALS = 3;

    /**
     * Where {@link #contractCategory()} starts, from the message's start.
     */
    public static final int CONTRACT_CATEGORY_OFFSET = 112;

    /**
     * Where {@link #quotesAmount()} starts, from the message's start.
     */
    public static final int QUOTES_AMOUNT_OFFSET = 113;

    /**
     * Where {@link #contractDate()} starts, from the message's start.
     */
    public static final int CONTRACT_DATE_OFFSET = 129;

    /**
     * Where {@link #settlementDateKBond()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_K_BOND_OFFSET = 131;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 144;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView dataSmallCategoryView = new TextView(2, (byte) ' ', false, true);

    private final TextView bondTypeNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView quotesAmountView = new TextView(16, (byte) ' ', false, true);

    private final TextView contractDateView = new TextView(2, (byte) ' ', false, true);

    private final TextView settlementDateKBondView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public KBondMessage() {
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
     * H1:Quotes /Trading H2:Quotes /Trading Change Detail.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView dataSmallCategory() {
        return dataSmallCategoryView.wrap(buffer, offset + DATA_SMALL_CATEGORY_OFFSET);
    }

    /**
     * H1:Quotes /Trading H2:Quotes /Trading Change Detail.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long dataSmallCategoryRaw() {
        return (Codec.getShortBE(buffer, offset + DATA_SMALL_CATEGORY_OFFSET) & 0xFFFFL);
    }

    /**
     * SPACE set to FILLER.
     *
     * @return the character
     */
    public char dataSourceType() {
        return (char) (buffer.getByte(offset + DATA_SOURCE_TYPE_OFFSET) & 0xFF);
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
     * In case of H1 data : 00000000 Original Sequence Number ← Previous ISIN.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long originalSequenceNumber() {
        return Codec.getDigits(buffer, offset + ORIGINAL_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * 0:ordinary order, 1:replacement order.
     *
     * @return the character
     */
    public char replacementType() {
        return (char) (buffer.getByte(offset + REPLACEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Except for the second price of replacement order : 00000000.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long previousIsinOfReplacement() {
        return Codec.getDigits(buffer, offset + PREVIOUS_ISIN_OF_REPLACEMENT_OFFSET, 8);
    }

    /**
     * YYYYMMDD.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long inputDate() {
        return Codec.getClock(buffer, offset + INPUT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Quotes generated time(HHMMSS).
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long quotesOfferTime() {
        return Codec.getClock(buffer, offset + QUOTES_OFFER_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * Traded Bond Type Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bondTypeName() {
        return bondTypeNameView.wrap(buffer, offset + BOND_TYPE_NAME_OFFSET);
    }

    /**
     * 1:Newly added, 2:Update a current announcemet, 3:Deleted.
     *
     * @return the character
     */
    public char changeCategory() {
        return (char) (buffer.getByte(offset + CHANGE_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * 1:Profit rate, 2:Price.
     *
     * @return the character
     */
    public char marketDataType() {
        return (char) (buffer.getByte(offset + MARKET_DATA_TYPE_OFFSET) & 0xFF);
    }

    /**
     * 999V99999.
     *
     * @return the raw integer, the value times ten to the power of PROFIT_RATE_QUOTES_TRADING_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long profitRateQuotesTrading() {
        return Codec.getTextDecimal(buffer, offset + PROFIT_RATE_QUOTES_TRADING_OFFSET, 8, 5, false);
    }

    /**
     * 99999V999 Unit: KRW.
     *
     * @return the raw integer, the value times ten to the power of PRICE_QUOTES_TRADING_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long priceQuotesTrading() {
        return Codec.getTextDecimal(buffer, offset + PRICE_QUOTES_TRADING_OFFSET, 8, 3, false);
    }

    /**
     * 1:Bid 2:Ask 3: Trading.
     *
     * @return the character
     */
    public char contractCategory() {
        return (char) (buffer.getByte(offset + CONTRACT_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * KRW(Data transmitted only for Bid(1)/Ask(2) on 'Contract category' field).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quotesAmount() {
        return quotesAmountView.wrap(buffer, offset + QUOTES_AMOUNT_OFFSET);
    }

    /**
     * 1:Outstanding Negotiation, 2:T+0, 3:T+1, 4:T+2, ~ 32:T+30.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contractDate() {
        return contractDateView.wrap(buffer, offset + CONTRACT_DATE_OFFSET);
    }

    /**
     * 1:Outstanding Negotiation, 2:T+0, 3:T+1, 4:T+2, ~ 32:T+30.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contractDateRaw() {
        return (Codec.getShortBE(buffer, offset + CONTRACT_DATE_OFFSET) & 0xFFFFL);
    }

    /**
     * 2:T+0(On one day), 3:T+1(Next day), 4:T+2, ~ 32:T+30.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementDateKBond() {
        return settlementDateKBondView.wrap(buffer, offset + SETTLEMENT_DATE_K_BOND_OFFSET);
    }

    /**
     * 2:T+0(On one day), 3:T+1(Next day), 4:T+2, ~ 32:T+30.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlementDateKBondRaw() {
        return (Codec.getShortBE(buffer, offset + SETTLEMENT_DATE_K_BOND_OFFSET) & 0xFFFFL);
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
        builder.append(", dataSmallCategory=").append(dataSmallCategory());
        builder.append(", dataSourceType=").append(dataSourceType());
        builder.append(", sequenceNumber=");
        Codec.appendText(builder, buffer, offset + SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", originalSequenceNumber=");
        Codec.appendText(builder, buffer, offset + ORIGINAL_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", replacementType=").append(replacementType());
        builder.append(", previousIsinOfReplacement=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_ISIN_OF_REPLACEMENT_OFFSET, 8);
        builder.append(", inputDate=");
        Codec.appendText(builder, buffer, offset + INPUT_DATE_OFFSET, 8);
        builder.append(", quotesOfferTime=");
        Codec.appendText(builder, buffer, offset + QUOTES_OFFER_TIME_OFFSET, 6);
        builder.append(", bondTypeName=").append(bondTypeName());
        builder.append(", changeCategory=").append(changeCategory());
        builder.append(", marketDataType=").append(marketDataType());
        builder.append(", profitRateQuotesTrading=");
        Codec.appendText(builder, buffer, offset + PROFIT_RATE_QUOTES_TRADING_OFFSET, 8);
        builder.append(", priceQuotesTrading=");
        Codec.appendText(builder, buffer, offset + PRICE_QUOTES_TRADING_OFFSET, 8);
        builder.append(", contractCategory=").append(contractCategory());
        builder.append(", quotesAmount=").append(quotesAmount());
        builder.append(", contractDate=").append(contractDate());
        builder.append(", settlementDateKBond=").append(settlementDateKBond());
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
