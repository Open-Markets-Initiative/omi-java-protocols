package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.TypeCodeOfSettlementPriceAfterExercisingAnOption;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.TextView;

/**
 * Represents the OptionsBasePriceOfClearingMarginsMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Options Base Price of Clearing Margins. Base price used for margin calculation.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsBasePriceOfClearingMarginsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Base Price Of Clearing Margins Message";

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
     * Where {@link #basePriceOfClearingMargins()} starts, from the message's start.
     */
    public static final int BASE_PRICE_OF_CLEARING_MARGINS_OFFSET = 18;

    /**
     * The decimal places of {@link #basePriceOfClearingMargins()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BASE_PRICE_OF_CLEARING_MARGINS_DECIMALS = 8;

    /**
     * Where {@link #basePriceOfClearingMarginsTypeCode()} starts, from the message's start.
     */
    public static final int BASE_PRICE_OF_CLEARING_MARGINS_TYPE_CODE_OFFSET = 36;

    /**
     * Where {@link #settlementPriceAfterExercisingAnOption()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_AFTER_EXERCISING_AN_OPTION_OFFSET = 38;

    /**
     * The decimal places of {@link #settlementPriceAfterExercisingAnOption()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int SETTLEMENT_PRICE_AFTER_EXERCISING_AN_OPTION_DECIMALS = 8;

    /**
     * Where {@link #typeCodeOfSettlementPriceAfterExercisingAnOption()} starts, from the message's start.
     */
    public static final int TYPE_CODE_OF_SETTLEMENT_PRICE_AFTER_EXERCISING_AN_OPTION_OFFSET = 56;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 57;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView basePriceOfClearingMarginsTypeCodeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsBasePriceOfClearingMarginsMessage() {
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
     * Base Price of Clearing Margins.
     *
     * @return the raw integer, the value times ten to the power of BASE_PRICE_OF_CLEARING_MARGINS_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long basePriceOfClearingMargins() {
        return Codec.getTextDecimal(buffer, offset + BASE_PRICE_OF_CLEARING_MARGINS_OFFSET, 18, 8, true);
    }

    /**
     * 10: No BPMM 11: Today's Closing Price (regular price) 12: Today's quote with no trade (a quote with no trade made after trade) 13: Previous day’s BPMM (no closing price after trade) 14: Today’s theore.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basePriceOfClearingMarginsTypeCode() {
        return basePriceOfClearingMarginsTypeCodeView.wrap(buffer, offset + BASE_PRICE_OF_CLEARING_MARGINS_TYPE_CODE_OFFSET);
    }

    /**
     * 10: No BPMM 11: Today's Closing Price (regular price) 12: Today's quote with no trade (a quote with no trade made after trade) 13: Previous day’s BPMM (no closing price after trade) 14: Today’s theore.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long basePriceOfClearingMarginsTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + BASE_PRICE_OF_CLEARING_MARGINS_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Settlement Price after Exercising an Option.
     *
     * @return the raw integer, the value times ten to the power of SETTLEMENT_PRICE_AFTER_EXERCISING_AN_OPTION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long settlementPriceAfterExercisingAnOption() {
        return Codec.getTextDecimal(buffer, offset + SETTLEMENT_PRICE_AFTER_EXERCISING_AN_OPTION_OFFSET, 18, 8, true);
    }

    /**
     * Type Code of Settlement Price after Exercising an Option 1: KOSPI200 Closing Price Index 2: No KOSPI200 3: Sprecial Quotation 4: Adjusted closing price 5: closing price on the recent day.
     *
     * @return the value, or null when the protocol declares none for {@link #typeCodeOfSettlementPriceAfterExercisingAnOptionRaw()}
     */
    public TypeCodeOfSettlementPriceAfterExercisingAnOption typeCodeOfSettlementPriceAfterExercisingAnOption() {
        return TypeCodeOfSettlementPriceAfterExercisingAnOption.get(typeCodeOfSettlementPriceAfterExercisingAnOptionRaw());
    }

    /**
     * Type Code of Settlement Price after Exercising an Option 1: KOSPI200 Closing Price Index 2: No KOSPI200 3: Sprecial Quotation 4: Adjusted closing price 5: closing price on the recent day.
     *
     * @return the value as it was sent
     */
    public char typeCodeOfSettlementPriceAfterExercisingAnOptionRaw() {
        return (char) (buffer.getByte(offset + TYPE_CODE_OF_SETTLEMENT_PRICE_AFTER_EXERCISING_AN_OPTION_OFFSET) & 0xFF);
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
        builder.append(", basePriceOfClearingMargins=");
        Codec.appendText(builder, buffer, offset + BASE_PRICE_OF_CLEARING_MARGINS_OFFSET, 18);
        builder.append(", basePriceOfClearingMarginsTypeCode=").append(basePriceOfClearingMarginsTypeCode());
        builder.append(", settlementPriceAfterExercisingAnOption=");
        Codec.appendText(builder, buffer, offset + SETTLEMENT_PRICE_AFTER_EXERCISING_AN_OPTION_OFFSET, 18);
        TypeCodeOfSettlementPriceAfterExercisingAnOption typeCodeOfSettlementPriceAfterExercisingAnOption = typeCodeOfSettlementPriceAfterExercisingAnOption();
        if (typeCodeOfSettlementPriceAfterExercisingAnOption == null) {
            builder.append(", typeCodeOfSettlementPriceAfterExercisingAnOption=").append(typeCodeOfSettlementPriceAfterExercisingAnOptionRaw());
        }
        else {
            builder.append(", typeCodeOfSettlementPriceAfterExercisingAnOption=").append(typeCodeOfSettlementPriceAfterExercisingAnOption.name());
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
