package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.LastSettlementPriceTypeCode;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.TextView;

/**
 * Represents the FuturesSettledPriceMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Futures Settled Price. Daily settled price for futures contracts.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FuturesSettledPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Futures Settled Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 0;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 12;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #settlementPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SETTLEMENT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #settlementPriceTypeCode()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_TYPE_CODE_OFFSET = 36;

    /**
     * Where {@link #theLastSettlementPrice()} starts, from the message's start.
     */
    public static final int THE_LAST_SETTLEMENT_PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #theLastSettlementPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int THE_LAST_SETTLEMENT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #lastSettlementPriceTypeCode()} starts, from the message's start.
     */
    public static final int LAST_SETTLEMENT_PRICE_TYPE_CODE_OFFSET = 56;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 57;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView settlementPriceTypeCodeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FuturesSettledPriceMessage() {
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
     * Settlement Price.
     *
     * @return the raw integer, the value times ten to the power of SETTLEMENT_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long settlementPrice() {
        return Codec.getTextDecimal(buffer, offset + SETTLEMENT_PRICE_OFFSET, 18, 8, true);
    }

    /**
     * 10: No settlement price 11: Today’s closing price(real trade) 12: today's quote with no trade 13: previous day's settled price 14: Today’s theoretical price(no closing price after traded) 15: Closing .
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementPriceTypeCode() {
        return settlementPriceTypeCodeView.wrap(buffer, offset + SETTLEMENT_PRICE_TYPE_CODE_OFFSET);
    }

    /**
     * 10: No settlement price 11: Today’s closing price(real trade) 12: today's quote with no trade 13: previous day's settled price 14: Today’s theoretical price(no closing price after traded) 15: Closing .
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlementPriceTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + SETTLEMENT_PRICE_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * The Last Settlement Price.
     *
     * @return the raw integer, the value times ten to the power of THE_LAST_SETTLEMENT_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long theLastSettlementPrice() {
        return Codec.getTextDecimal(buffer, offset + THE_LAST_SETTLEMENT_PRICE_OFFSET, 18, 8, true);
    }

    /**
     * 1: Closing price of underlying asset 2: A price with calculation 3: No final settlement price 4: Special Quotation(SQ) 5: Closing price of underlying asset on a recent day (limited to equities) 6: Adj.
     *
     * @return the value, or null when the protocol declares none for {@link #lastSettlementPriceTypeCodeRaw()}
     */
    public LastSettlementPriceTypeCode lastSettlementPriceTypeCode() {
        return LastSettlementPriceTypeCode.get(lastSettlementPriceTypeCodeRaw());
    }

    /**
     * 1: Closing price of underlying asset 2: A price with calculation 3: No final settlement price 4: Special Quotation(SQ) 5: Closing price of underlying asset on a recent day (limited to equities) 6: Adj.
     *
     * @return the value as it was sent
     */
    public char lastSettlementPriceTypeCodeRaw() {
        return (char) (buffer.getByte(offset + LAST_SETTLEMENT_PRICE_TYPE_CODE_OFFSET) & 0xFF);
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
        builder.append(", settlementPrice=");
        Codec.appendText(builder, buffer, offset + SETTLEMENT_PRICE_OFFSET, 18);
        builder.append(", settlementPriceTypeCode=").append(settlementPriceTypeCode());
        builder.append(", theLastSettlementPrice=");
        Codec.appendText(builder, buffer, offset + THE_LAST_SETTLEMENT_PRICE_OFFSET, 18);
        LastSettlementPriceTypeCode lastSettlementPriceTypeCode = lastSettlementPriceTypeCode();
        if (lastSettlementPriceTypeCode == null) {
            builder.append(", lastSettlementPriceTypeCode=").append(lastSettlementPriceTypeCodeRaw());
        }
        else {
            builder.append(", lastSettlementPriceTypeCode=").append(lastSettlementPriceTypeCode.name());
        }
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
