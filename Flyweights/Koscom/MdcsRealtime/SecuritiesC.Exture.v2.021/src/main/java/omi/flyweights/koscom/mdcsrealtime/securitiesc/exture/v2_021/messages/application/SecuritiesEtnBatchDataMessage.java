package omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.EtnEarlyRedemptionPossibility;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.PaymentMethods;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesEtnBatchDataMessage message from the SecuritiesC protocol.
 *
 * <p>
 * ETN Batch Data. Per-issue reference data for Exchange Traded Notes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesEtnBatchDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Etn Batch Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 255;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 20;

    /**
     * Where {@link #nameOfIssuer()} starts, from the message's start.
     */
    public static final int NAME_OF_ISSUER_OFFSET = 26;

    /**
     * Where {@link #englishNameOfIssuer()} starts, from the message's start.
     */
    public static final int ENGLISH_NAME_OF_ISSUER_OFFSET = 106;

    /**
     * Where {@link #numbersOfIssuer()} starts, from the message's start.
     */
    public static final int NUMBERS_OF_ISSUER_OFFSET = 186;

    /**
     * Where {@link #paymentMethods()} starts, from the message's start.
     */
    public static final int PAYMENT_METHODS_OFFSET = 191;

    /**
     * Where {@link #lastTradingDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DATE_OFFSET = 192;

    /**
     * Where {@link #etnPaymentDate()} starts, from the message's start.
     */
    public static final int ETN_PAYMENT_DATE_OFFSET = 200;

    /**
     * Where {@link #etnLpHoldingQuantity()} starts, from the message's start.
     */
    public static final int ETN_LP_HOLDING_QUANTITY_OFFSET = 208;

    /**
     * Where {@link #lossProtectionEtnProfitStructureCode()} starts, from the message's start.
     */
    public static final int LOSS_PROTECTION_ETN_PROFIT_STRUCTURE_CODE_OFFSET = 223;

    /**
     * Where {@link #etnMaximumRedemptionPrice()} starts, from the message's start.
     */
    public static final int ETN_MAXIMUM_REDEMPTION_PRICE_OFFSET = 225;

    /**
     * Where {@link #etnMinimumRedemptionPrice()} starts, from the message's start.
     */
    public static final int ETN_MINIMUM_REDEMPTION_PRICE_OFFSET = 236;

    /**
     * Where {@link #etnEarlyRedemptionPossibility()} starts, from the message's start.
     */
    public static final int ETN_EARLY_REDEMPTION_POSSIBILITY_OFFSET = 247;

    /**
     * Where {@link #etnEarlyRedemptionPeriod()} starts, from the message's start.
     */
    public static final int ETN_EARLY_REDEMPTION_PERIOD_OFFSET = 248;

    /**
     * Where {@link #institutionCode1AppraisedPriceCalculation()} starts, from the message's start.
     */
    public static final int INSTITUTION_CODE_1_APPRAISED_PRICE_CALCULATION_OFFSET = 250;

    /**
     * Where {@link #institutionCode2AppraisedPriceCalculation()} starts, from the message's start.
     */
    public static final int INSTITUTION_CODE_2_APPRAISED_PRICE_CALCULATION_OFFSET = 252;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 254;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView nameOfIssuerView = new TextView(80, (byte) ' ', false, true);

    private final TextView englishNameOfIssuerView = new TextView(80, (byte) ' ', false, true);

    private final TextView numbersOfIssuerView = new TextView(5, (byte) ' ', false, true);

    private final TextView lossProtectionEtnProfitStructureCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView etnMaximumRedemptionPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView etnMinimumRedemptionPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView etnEarlyRedemptionPeriodView = new TextView(2, (byte) ' ', false, true);

    private final TextView institutionCode1AppraisedPriceCalculationView = new TextView(2, (byte) ' ', false, true);

    private final TextView institutionCode2AppraisedPriceCalculationView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesEtnBatchDataMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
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
     * Name of issuer such as institutions, exchanges and members.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameOfIssuer() {
        return nameOfIssuerView.wrap(buffer, offset + NAME_OF_ISSUER_OFFSET);
    }

    /**
     * English name of issuer such as institutions, exchanges and members.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView englishNameOfIssuer() {
        return englishNameOfIssuerView.wrap(buffer, offset + ENGLISH_NAME_OF_ISSUER_OFFSET);
    }

    /**
     * Numbers of issuer such as institutions, exchanges and members.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView numbersOfIssuer() {
        return numbersOfIssuerView.wrap(buffer, offset + NUMBERS_OF_ISSUER_OFFSET);
    }

    /**
     * Numbers of issuer such as institutions, exchanges and members.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long numbersOfIssuerRaw() {
        return Codec.getUnsigned5BE(buffer, offset + NUMBERS_OF_ISSUER_OFFSET);
    }

    /**
     * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
     *
     * @return the value, or null when the protocol declares none for {@link #paymentMethodsRaw()}
     */
    public PaymentMethods paymentMethods() {
        return PaymentMethods.get(paymentMethodsRaw());
    }

    /**
     * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
     *
     * @return the value as it was sent
     */
    public char paymentMethodsRaw() {
        return (char) (buffer.getByte(offset + PAYMENT_METHODS_OFFSET) & 0xFF);
    }

    /**
     * Last Trading Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long lastTradingDate() {
        return Codec.getClock(buffer, offset + LAST_TRADING_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The date when a payment is being made due to the execution of ETN rights.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long etnPaymentDate() {
        return Codec.getClock(buffer, offset + ETN_PAYMENT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * An amount of ETN that LP accounts hold.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long etnLpHoldingQuantity() {
        return Codec.getDigits(buffer, offset + ETN_LP_HOLDING_QUANTITY_OFFSET, 15);
    }

    /**
     * An ETN product that its profit is based on differences of underlying asset and limits loss at certain level to minimizes a sudden increase/decrease of a price. 01: Call 02: Put 03: Call spread 04: Put.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lossProtectionEtnProfitStructureCode() {
        return lossProtectionEtnProfitStructureCodeView.wrap(buffer, offset + LOSS_PROTECTION_ETN_PROFIT_STRUCTURE_CODE_OFFSET);
    }

    /**
     * An ETN product that its profit is based on differences of underlying asset and limits loss at certain level to minimizes a sudden increase/decrease of a price. 01: Call 02: Put 03: Call spread 04: Put.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long lossProtectionEtnProfitStructureCodeRaw() {
        return (Codec.getShortBE(buffer, offset + LOSS_PROTECTION_ETN_PROFIT_STRUCTURE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * A maximum redemption price before subtracting expenses.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView etnMaximumRedemptionPrice() {
        return etnMaximumRedemptionPriceView.wrap(buffer, offset + ETN_MAXIMUM_REDEMPTION_PRICE_OFFSET);
    }

    /**
     * A mimimum redemption price before subtracting expenses.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView etnMinimumRedemptionPrice() {
        return etnMinimumRedemptionPriceView.wrap(buffer, offset + ETN_MINIMUM_REDEMPTION_PRICE_OFFSET);
    }

    /**
     * Y/N to the possibility of early redemption.
     *
     * @return the value, or null when the protocol declares none for {@link #etnEarlyRedemptionPossibilityRaw()}
     */
    public EtnEarlyRedemptionPossibility etnEarlyRedemptionPossibility() {
        return EtnEarlyRedemptionPossibility.get(etnEarlyRedemptionPossibilityRaw());
    }

    /**
     * Y/N to the possibility of early redemption.
     *
     * @return the value as it was sent
     */
    public char etnEarlyRedemptionPossibilityRaw() {
        return (char) (buffer.getByte(offset + ETN_EARLY_REDEMPTION_POSSIBILITY_OFFSET) & 0xFF);
    }

    /**
     * To identify the period of early redemption for loss protection ETN Available to choose only if ETN Early Redemption Possibility is [Y] ▦▦Code Values▦▦ 01: Permanent(everyday) 02: Every three months 03.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView etnEarlyRedemptionPeriod() {
        return etnEarlyRedemptionPeriodView.wrap(buffer, offset + ETN_EARLY_REDEMPTION_PERIOD_OFFSET);
    }

    /**
     * To identify the period of early redemption for loss protection ETN Available to choose only if ETN Early Redemption Possibility is [Y] ▦▦Code Values▦▦ 01: Permanent(everyday) 02: Every three months 03.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long etnEarlyRedemptionPeriodRaw() {
        return (Codec.getShortBE(buffer, offset + ETN_EARLY_REDEMPTION_PERIOD_OFFSET) & 0xFFFFL);
    }

    /**
     * Institutions calculating appraised price for ETN - Code 1 ▦▦Code Values▦▦ 01:Korea Asset Pricing(KAP) 02:NICE P&amp;I 03:KIS Pricing 04:FnPricing.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView institutionCode1AppraisedPriceCalculation() {
        return institutionCode1AppraisedPriceCalculationView.wrap(buffer, offset + INSTITUTION_CODE_1_APPRAISED_PRICE_CALCULATION_OFFSET);
    }

    /**
     * Institutions calculating appraised price for ETN - Code 1 ▦▦Code Values▦▦ 01:Korea Asset Pricing(KAP) 02:NICE P&amp;I 03:KIS Pricing 04:FnPricing.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long institutionCode1AppraisedPriceCalculationRaw() {
        return (Codec.getShortBE(buffer, offset + INSTITUTION_CODE_1_APPRAISED_PRICE_CALCULATION_OFFSET) & 0xFFFFL);
    }

    /**
     * Institutions calculating appraised price for ETN - Code 2 ▦▦Code Values▦▦ 01:Korea Asset Pricing(KAP) 02:NICE P&amp;I 03:KIS Pricing 04:FnPricing.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView institutionCode2AppraisedPriceCalculation() {
        return institutionCode2AppraisedPriceCalculationView.wrap(buffer, offset + INSTITUTION_CODE_2_APPRAISED_PRICE_CALCULATION_OFFSET);
    }

    /**
     * Institutions calculating appraised price for ETN - Code 2 ▦▦Code Values▦▦ 01:Korea Asset Pricing(KAP) 02:NICE P&amp;I 03:KIS Pricing 04:FnPricing.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long institutionCode2AppraisedPriceCalculationRaw() {
        return (Codec.getShortBE(buffer, offset + INSTITUTION_CODE_2_APPRAISED_PRICE_CALCULATION_OFFSET) & 0xFFFFL);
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
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", nameOfIssuer=").append(nameOfIssuer());
        builder.append(", englishNameOfIssuer=").append(englishNameOfIssuer());
        builder.append(", numbersOfIssuer=").append(numbersOfIssuer());
        PaymentMethods paymentMethods = paymentMethods();
        if (paymentMethods == null) {
            builder.append(", paymentMethods=").append(paymentMethodsRaw());
        }
        else {
            builder.append(", paymentMethods=").append(paymentMethods.name());
        }
        builder.append(", lastTradingDate=");
        Codec.appendText(builder, buffer, offset + LAST_TRADING_DATE_OFFSET, 8);
        builder.append(", etnPaymentDate=");
        Codec.appendText(builder, buffer, offset + ETN_PAYMENT_DATE_OFFSET, 8);
        builder.append(", etnLpHoldingQuantity=");
        Codec.appendText(builder, buffer, offset + ETN_LP_HOLDING_QUANTITY_OFFSET, 15);
        builder.append(", lossProtectionEtnProfitStructureCode=").append(lossProtectionEtnProfitStructureCode());
        builder.append(", etnMaximumRedemptionPrice=").append(etnMaximumRedemptionPrice());
        builder.append(", etnMinimumRedemptionPrice=").append(etnMinimumRedemptionPrice());
        EtnEarlyRedemptionPossibility etnEarlyRedemptionPossibility = etnEarlyRedemptionPossibility();
        if (etnEarlyRedemptionPossibility == null) {
            builder.append(", etnEarlyRedemptionPossibility=").append(etnEarlyRedemptionPossibilityRaw());
        }
        else {
            builder.append(", etnEarlyRedemptionPossibility=").append(etnEarlyRedemptionPossibility.name());
        }
        builder.append(", etnEarlyRedemptionPeriod=").append(etnEarlyRedemptionPeriod());
        builder.append(", institutionCode1AppraisedPriceCalculation=").append(institutionCode1AppraisedPriceCalculation());
        builder.append(", institutionCode2AppraisedPriceCalculation=").append(institutionCode2AppraisedPriceCalculation());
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
