package omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.EnglishNameOfIssuerField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.EtnEarlyRedemptionPeriodField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.EtnEarlyRedemptionPossibilityField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.EtnLpHoldingQuantityField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.EtnMaximumRedemptionPriceField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.EtnMinimumRedemptionPriceField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.EtnPaymentDateField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.InstitutionCode1AppraisedPriceCalculationField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.InstitutionCode2AppraisedPriceCalculationField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.LastTradingDateField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.LossProtectionEtnProfitStructureCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.NameOfIssuerField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.NumbersOfIssuerField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.PaymentMethodsField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.PrintOptions;

/**
 * Represents the SecuritiesEtnBatchDataMessage message from the SecuritiesA protocol.
 *
 * <p>ETN Batch Data. Per-issue reference data for Exchange Traded Notes.</p>
 */
public final class SecuritiesEtnBatchDataMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 255;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Etn Batch Data Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * Name of issuer such as institutions, exchanges and members.
     */
    private final NameOfIssuerField nameOfIssuer = new NameOfIssuerField();

    /**
     * English name of issuer such as institutions, exchanges and members.
     */
    private final EnglishNameOfIssuerField englishNameOfIssuer = new EnglishNameOfIssuerField();

    /**
     * Numbers of issuer such as institutions, exchanges and members.
     */
    private final NumbersOfIssuerField numbersOfIssuer = new NumbersOfIssuerField();

    /**
     * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
     */
    private final PaymentMethodsField paymentMethods = new PaymentMethodsField();

    /**
     * Last Trading Date.
     */
    private final LastTradingDateField lastTradingDate = new LastTradingDateField();

    /**
     * The date when a payment is being made due to the execution of ETN rights.
     */
    private final EtnPaymentDateField etnPaymentDate = new EtnPaymentDateField();

    /**
     * An amount of ETN that LP accounts hold.
     */
    private final EtnLpHoldingQuantityField etnLpHoldingQuantity = new EtnLpHoldingQuantityField();

    /**
     * An ETN product that its profit is based on differences of underlying asset and limits loss at certain level to minimizes a sudden increase/decrease of a price. 01: Call 02: Put 03: Call spread 04: Put.
     */
    private final LossProtectionEtnProfitStructureCodeField lossProtectionEtnProfitStructureCode = new LossProtectionEtnProfitStructureCodeField();

    /**
     * A maximum redemption price before subtracting expenses.
     */
    private final EtnMaximumRedemptionPriceField etnMaximumRedemptionPrice = new EtnMaximumRedemptionPriceField();

    /**
     * A mimimum redemption price before subtracting expenses.
     */
    private final EtnMinimumRedemptionPriceField etnMinimumRedemptionPrice = new EtnMinimumRedemptionPriceField();

    /**
     * Y/N to the possibility of early redemption.
     */
    private final EtnEarlyRedemptionPossibilityField etnEarlyRedemptionPossibility = new EtnEarlyRedemptionPossibilityField();

    /**
     * To identify the period of early redemption for loss protection ETN Available to choose only if ETN Early Redemption Possibility is [Y] ▦▦Code Values▦▦ 01: Permanent(everyday) 02: Every three months 03.
     */
    private final EtnEarlyRedemptionPeriodField etnEarlyRedemptionPeriod = new EtnEarlyRedemptionPeriodField();

    /**
     * Institutions calculating appraised price for ETN - Code 1 ▦▦Code Values▦▦ 01:Korea Asset Pricing(KAP) 02:NICE P&amp;I 03:KIS Pricing 04:FnPricing.
     */
    private final InstitutionCode1AppraisedPriceCalculationField institutionCode1AppraisedPriceCalculation = new InstitutionCode1AppraisedPriceCalculationField();

    /**
     * Institutions calculating appraised price for ETN - Code 2 ▦▦Code Values▦▦ 01:Korea Asset Pricing(KAP) 02:NICE P&amp;I 03:KIS Pricing 04:FnPricing.
     */
    private final InstitutionCode2AppraisedPriceCalculationField institutionCode2AppraisedPriceCalculation = new InstitutionCode2AppraisedPriceCalculationField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, isinCode, aDesignatedNumberForAnIssue, nameOfIssuer, englishNameOfIssuer, numbersOfIssuer, paymentMethods, lastTradingDate, etnPaymentDate, etnLpHoldingQuantity, lossProtectionEtnProfitStructureCode, etnMaximumRedemptionPrice, etnMinimumRedemptionPrice, etnEarlyRedemptionPossibility, etnEarlyRedemptionPeriod, institutionCode1AppraisedPriceCalculation, institutionCode2AppraisedPriceCalculation, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the ADesignatedNumberForAnIssue field
     */
    public ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue() {
        return aDesignatedNumberForAnIssue;
    }

    /**
     * Name of issuer such as institutions, exchanges and members.
     *
     * @return the NameOfIssuer field
     */
    public NameOfIssuerField nameOfIssuer() {
        return nameOfIssuer;
    }

    /**
     * English name of issuer such as institutions, exchanges and members.
     *
     * @return the EnglishNameOfIssuer field
     */
    public EnglishNameOfIssuerField englishNameOfIssuer() {
        return englishNameOfIssuer;
    }

    /**
     * Numbers of issuer such as institutions, exchanges and members.
     *
     * @return the NumbersOfIssuer field
     */
    public NumbersOfIssuerField numbersOfIssuer() {
        return numbersOfIssuer;
    }

    /**
     * Payment methods C: Cash D: Spot A: Cash + Spot O: N/A.
     *
     * @return the PaymentMethods field
     */
    public PaymentMethodsField paymentMethods() {
        return paymentMethods;
    }

    /**
     * Last Trading Date.
     *
     * @return the LastTradingDate field
     */
    public LastTradingDateField lastTradingDate() {
        return lastTradingDate;
    }

    /**
     * The date when a payment is being made due to the execution of ETN rights.
     *
     * @return the EtnPaymentDate field
     */
    public EtnPaymentDateField etnPaymentDate() {
        return etnPaymentDate;
    }

    /**
     * An amount of ETN that LP accounts hold.
     *
     * @return the EtnLpHoldingQuantity field
     */
    public EtnLpHoldingQuantityField etnLpHoldingQuantity() {
        return etnLpHoldingQuantity;
    }

    /**
     * An ETN product that its profit is based on differences of underlying asset and limits loss at certain level to minimizes a sudden increase/decrease of a price. 01: Call 02: Put 03: Call spread 04: Put.
     *
     * @return the LossProtectionEtnProfitStructureCode field
     */
    public LossProtectionEtnProfitStructureCodeField lossProtectionEtnProfitStructureCode() {
        return lossProtectionEtnProfitStructureCode;
    }

    /**
     * A maximum redemption price before subtracting expenses.
     *
     * @return the EtnMaximumRedemptionPrice field
     */
    public EtnMaximumRedemptionPriceField etnMaximumRedemptionPrice() {
        return etnMaximumRedemptionPrice;
    }

    /**
     * A mimimum redemption price before subtracting expenses.
     *
     * @return the EtnMinimumRedemptionPrice field
     */
    public EtnMinimumRedemptionPriceField etnMinimumRedemptionPrice() {
        return etnMinimumRedemptionPrice;
    }

    /**
     * Y/N to the possibility of early redemption.
     *
     * @return the EtnEarlyRedemptionPossibility field
     */
    public EtnEarlyRedemptionPossibilityField etnEarlyRedemptionPossibility() {
        return etnEarlyRedemptionPossibility;
    }

    /**
     * To identify the period of early redemption for loss protection ETN Available to choose only if ETN Early Redemption Possibility is [Y] ▦▦Code Values▦▦ 01: Permanent(everyday) 02: Every three months 03.
     *
     * @return the EtnEarlyRedemptionPeriod field
     */
    public EtnEarlyRedemptionPeriodField etnEarlyRedemptionPeriod() {
        return etnEarlyRedemptionPeriod;
    }

    /**
     * Institutions calculating appraised price for ETN - Code 1 ▦▦Code Values▦▦ 01:Korea Asset Pricing(KAP) 02:NICE P&amp;I 03:KIS Pricing 04:FnPricing.
     *
     * @return the InstitutionCode1AppraisedPriceCalculation field
     */
    public InstitutionCode1AppraisedPriceCalculationField institutionCode1AppraisedPriceCalculation() {
        return institutionCode1AppraisedPriceCalculation;
    }

    /**
     * Institutions calculating appraised price for ETN - Code 2 ▦▦Code Values▦▦ 01:Korea Asset Pricing(KAP) 02:NICE P&amp;I 03:KIS Pricing 04:FnPricing.
     *
     * @return the InstitutionCode2AppraisedPriceCalculation field
     */
    public InstitutionCode2AppraisedPriceCalculationField institutionCode2AppraisedPriceCalculation() {
        return institutionCode2AppraisedPriceCalculation;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!nameOfIssuer.parse(data, cursor)) {
            return false;
        }
        cursor += NameOfIssuerField.BYTE_LENGTH;
        if (!englishNameOfIssuer.parse(data, cursor)) {
            return false;
        }
        cursor += EnglishNameOfIssuerField.BYTE_LENGTH;
        if (!numbersOfIssuer.parse(data, cursor)) {
            return false;
        }
        cursor += NumbersOfIssuerField.BYTE_LENGTH;
        if (!paymentMethods.parse(data, cursor)) {
            return false;
        }
        cursor += PaymentMethodsField.BYTE_LENGTH;
        if (!lastTradingDate.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradingDateField.BYTE_LENGTH;
        if (!etnPaymentDate.parse(data, cursor)) {
            return false;
        }
        cursor += EtnPaymentDateField.BYTE_LENGTH;
        if (!etnLpHoldingQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += EtnLpHoldingQuantityField.BYTE_LENGTH;
        if (!lossProtectionEtnProfitStructureCode.parse(data, cursor)) {
            return false;
        }
        cursor += LossProtectionEtnProfitStructureCodeField.BYTE_LENGTH;
        if (!etnMaximumRedemptionPrice.parse(data, cursor)) {
            return false;
        }
        cursor += EtnMaximumRedemptionPriceField.BYTE_LENGTH;
        if (!etnMinimumRedemptionPrice.parse(data, cursor)) {
            return false;
        }
        cursor += EtnMinimumRedemptionPriceField.BYTE_LENGTH;
        if (!etnEarlyRedemptionPossibility.parse(data, cursor)) {
            return false;
        }
        cursor += EtnEarlyRedemptionPossibilityField.BYTE_LENGTH;
        if (!etnEarlyRedemptionPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += EtnEarlyRedemptionPeriodField.BYTE_LENGTH;
        if (!institutionCode1AppraisedPriceCalculation.parse(data, cursor)) {
            return false;
        }
        cursor += InstitutionCode1AppraisedPriceCalculationField.BYTE_LENGTH;
        if (!institutionCode2AppraisedPriceCalculation.parse(data, cursor)) {
            return false;
        }
        cursor += InstitutionCode2AppraisedPriceCalculationField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = nameOfIssuer.encode(data, cursor);
        cursor = englishNameOfIssuer.encode(data, cursor);
        cursor = numbersOfIssuer.encode(data, cursor);
        cursor = paymentMethods.encode(data, cursor);
        cursor = lastTradingDate.encode(data, cursor);
        cursor = etnPaymentDate.encode(data, cursor);
        cursor = etnLpHoldingQuantity.encode(data, cursor);
        cursor = lossProtectionEtnProfitStructureCode.encode(data, cursor);
        cursor = etnMaximumRedemptionPrice.encode(data, cursor);
        cursor = etnMinimumRedemptionPrice.encode(data, cursor);
        cursor = etnEarlyRedemptionPossibility.encode(data, cursor);
        cursor = etnEarlyRedemptionPeriod.encode(data, cursor);
        cursor = institutionCode1AppraisedPriceCalculation.encode(data, cursor);
        cursor = institutionCode2AppraisedPriceCalculation.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "NameOfIssuer" -> Optional.of(nameOfIssuer);
            case "EnglishNameOfIssuer" -> Optional.of(englishNameOfIssuer);
            case "NumbersOfIssuer" -> Optional.of(numbersOfIssuer);
            case "PaymentMethods" -> Optional.of(paymentMethods);
            case "LastTradingDate" -> Optional.of(lastTradingDate);
            case "EtnPaymentDate" -> Optional.of(etnPaymentDate);
            case "EtnLpHoldingQuantity" -> Optional.of(etnLpHoldingQuantity);
            case "LossProtectionEtnProfitStructureCode" -> Optional.of(lossProtectionEtnProfitStructureCode);
            case "EtnMaximumRedemptionPrice" -> Optional.of(etnMaximumRedemptionPrice);
            case "EtnMinimumRedemptionPrice" -> Optional.of(etnMinimumRedemptionPrice);
            case "EtnEarlyRedemptionPossibility" -> Optional.of(etnEarlyRedemptionPossibility);
            case "EtnEarlyRedemptionPeriod" -> Optional.of(etnEarlyRedemptionPeriod);
            case "InstitutionCode1AppraisedPriceCalculation" -> Optional.of(institutionCode1AppraisedPriceCalculation);
            case "InstitutionCode2AppraisedPriceCalculation" -> Optional.of(institutionCode2AppraisedPriceCalculation);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesEtnBatchDataMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecuritiesEtnBatchDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
