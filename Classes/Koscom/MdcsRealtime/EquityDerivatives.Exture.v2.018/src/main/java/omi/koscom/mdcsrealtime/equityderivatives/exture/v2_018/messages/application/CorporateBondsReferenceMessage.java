package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AbbreviatedIssueCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.AbbreviatedIssueNameField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BabyBondsTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CorporateBondsRelatedToSecuritiesExercisePriceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CouponPaymentDateTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CouponPaymentTimingCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CouponPaymentTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.CouponRateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.DateToEndExercisingField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.DateToStartExercisingField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ExerciseRatioField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.InterestPaymentField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IsinField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IssueDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IssuingAmountField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ListedAmountField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ListingDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.NumberOfAmortizationField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.NumberOfMonthsForGraceField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RecordDateOfDividendPayoutField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.RedemptionDateField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.SubstitutePriceOfSecuritiesField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.YieldToMaturityField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the CorporateBondsReferenceMessage message from the EquityDerivatives protocol.
 *
 * <p>Corporate Bonds related to Securities and Baby Bonds Issue reference data.</p>
 */
public final class CorporateBondsReferenceMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 240;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Corporate Bonds Reference Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Abbreviated issue Name.
     */
    private final AbbreviatedIssueNameField abbreviatedIssueName = new AbbreviatedIssueNameField();

    /**
     * Issue Date.
     */
    private final IssueDateField issueDate = new IssueDateField();

    /**
     * Redemption Date.
     */
    private final RedemptionDateField redemptionDate = new RedemptionDateField();

    /**
     * Listing Date of derivatives(CLASS) or issues.
     */
    private final ListingDateField listingDate = new ListingDateField();

    /**
     * 11: Fixed Rate_Discount Bond 12: Fixed Rate_Compounding Interest Bond 13: Fixed Rate_Coupon Bond 14: Fixed Rate_Simple Interest Bond 15: Fixed Rate_Compound(5yrs)+Simple(2yrs) 19: Fixed Rate_Others 21.
     */
    private final CouponPaymentTypeCodeField couponPaymentTypeCode = new CouponPaymentTypeCodeField();

    /**
     * Issuing Amount.
     */
    private final IssuingAmountField issuingAmount = new IssuingAmountField();

    /**
     * Listed Amount.
     */
    private final ListedAmountField listedAmount = new ListedAmountField();

    /**
     * 1: Paid in advance 2: Paid afterwards.
     */
    private final CouponPaymentTimingCodeField couponPaymentTimingCode = new CouponPaymentTimingCodeField();

    /**
     * Number of Months for Grace.
     */
    private final NumberOfMonthsForGraceField numberOfMonthsForGrace = new NumberOfMonthsForGraceField();

    /**
     * Number of Amortization.
     */
    private final NumberOfAmortizationField numberOfAmortization = new NumberOfAmortizationField();

    /**
     * 1: Issuing date 2: Redemption date.
     */
    private final InterestPaymentField interestPayment = new InterestPaymentField();

    /**
     * Coupon Payment Date Type Code 1: Based on the date 2: Based on the last date.
     */
    private final CouponPaymentDateTypeCodeField couponPaymentDateTypeCode = new CouponPaymentDateTypeCodeField();

    /**
     * A coupon rate=an amount of yearly interest/A bond's face value.
     */
    private final CouponRateField couponRate = new CouponRateField();

    /**
     * Substitute price of securities as a consignment guarantee money.
     */
    private final SubstitutePriceOfSecuritiesField substitutePriceOfSecurities = new SubstitutePriceOfSecuritiesField();

    /**
     * ISIN.
     */
    private final IsinField isin = new IsinField();

    /**
     * Date to Start Exercising.
     */
    private final DateToStartExercisingField dateToStartExercising = new DateToStartExercisingField();

    /**
     * Date to End Exercising.
     */
    private final DateToEndExercisingField dateToEndExercising = new DateToEndExercisingField();

    /**
     * Record date of dividend payout 1: Exercise day 2: Last day of previous year 3: Last day of current year.
     */
    private final RecordDateOfDividendPayoutField recordDateOfDividendPayout = new RecordDateOfDividendPayoutField();

    /**
     * Exercise Ratio.
     */
    private final ExerciseRatioField exerciseRatio = new ExerciseRatioField();

    /**
     * Yield to Maturity.
     */
    private final YieldToMaturityField yieldToMaturity = new YieldToMaturityField();

    /**
     * Equity-linked Bond Exercise Price.
     */
    private final CorporateBondsRelatedToSecuritiesExercisePriceField corporateBondsRelatedToSecuritiesExercisePrice = new CorporateBondsRelatedToSecuritiesExercisePriceField();

    /**
     * Abbreviated Issue Code.
     */
    private final AbbreviatedIssueCodeField abbreviatedIssueCode = new AbbreviatedIssueCodeField();

    /**
     * Baby Bonds Type Code.
     */
    private final BabyBondsTypeCodeField babyBondsTypeCode = new BabyBondsTypeCodeField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, isinCode, abbreviatedIssueName, issueDate, redemptionDate, listingDate, couponPaymentTypeCode, issuingAmount, listedAmount, couponPaymentTimingCode, numberOfMonthsForGrace, numberOfAmortization, interestPayment, couponPaymentDateTypeCode, couponRate, substitutePriceOfSecurities, isin, dateToStartExercising, dateToEndExercising, recordDateOfDividendPayout, exerciseRatio, yieldToMaturity, corporateBondsRelatedToSecuritiesExercisePrice, abbreviatedIssueCode, babyBondsTypeCode, endKeyword);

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
     * Abbreviated issue Name.
     *
     * @return the AbbreviatedIssueName field
     */
    public AbbreviatedIssueNameField abbreviatedIssueName() {
        return abbreviatedIssueName;
    }

    /**
     * Issue Date.
     *
     * @return the IssueDate field
     */
    public IssueDateField issueDate() {
        return issueDate;
    }

    /**
     * Redemption Date.
     *
     * @return the RedemptionDate field
     */
    public RedemptionDateField redemptionDate() {
        return redemptionDate;
    }

    /**
     * Listing Date of derivatives(CLASS) or issues.
     *
     * @return the ListingDate field
     */
    public ListingDateField listingDate() {
        return listingDate;
    }

    /**
     * 11: Fixed Rate_Discount Bond 12: Fixed Rate_Compounding Interest Bond 13: Fixed Rate_Coupon Bond 14: Fixed Rate_Simple Interest Bond 15: Fixed Rate_Compound(5yrs)+Simple(2yrs) 19: Fixed Rate_Others 21.
     *
     * @return the CouponPaymentTypeCode field
     */
    public CouponPaymentTypeCodeField couponPaymentTypeCode() {
        return couponPaymentTypeCode;
    }

    /**
     * Issuing Amount.
     *
     * @return the IssuingAmount field
     */
    public IssuingAmountField issuingAmount() {
        return issuingAmount;
    }

    /**
     * Listed Amount.
     *
     * @return the ListedAmount field
     */
    public ListedAmountField listedAmount() {
        return listedAmount;
    }

    /**
     * 1: Paid in advance 2: Paid afterwards.
     *
     * @return the CouponPaymentTimingCode field
     */
    public CouponPaymentTimingCodeField couponPaymentTimingCode() {
        return couponPaymentTimingCode;
    }

    /**
     * Number of Months for Grace.
     *
     * @return the NumberOfMonthsForGrace field
     */
    public NumberOfMonthsForGraceField numberOfMonthsForGrace() {
        return numberOfMonthsForGrace;
    }

    /**
     * Number of Amortization.
     *
     * @return the NumberOfAmortization field
     */
    public NumberOfAmortizationField numberOfAmortization() {
        return numberOfAmortization;
    }

    /**
     * 1: Issuing date 2: Redemption date.
     *
     * @return the InterestPayment field
     */
    public InterestPaymentField interestPayment() {
        return interestPayment;
    }

    /**
     * Coupon Payment Date Type Code 1: Based on the date 2: Based on the last date.
     *
     * @return the CouponPaymentDateTypeCode field
     */
    public CouponPaymentDateTypeCodeField couponPaymentDateTypeCode() {
        return couponPaymentDateTypeCode;
    }

    /**
     * A coupon rate=an amount of yearly interest/A bond's face value.
     *
     * @return the CouponRate field
     */
    public CouponRateField couponRate() {
        return couponRate;
    }

    /**
     * Substitute price of securities as a consignment guarantee money.
     *
     * @return the SubstitutePriceOfSecurities field
     */
    public SubstitutePriceOfSecuritiesField substitutePriceOfSecurities() {
        return substitutePriceOfSecurities;
    }

    /**
     * ISIN.
     *
     * @return the Isin field
     */
    public IsinField isin() {
        return isin;
    }

    /**
     * Date to Start Exercising.
     *
     * @return the DateToStartExercising field
     */
    public DateToStartExercisingField dateToStartExercising() {
        return dateToStartExercising;
    }

    /**
     * Date to End Exercising.
     *
     * @return the DateToEndExercising field
     */
    public DateToEndExercisingField dateToEndExercising() {
        return dateToEndExercising;
    }

    /**
     * Record date of dividend payout 1: Exercise day 2: Last day of previous year 3: Last day of current year.
     *
     * @return the RecordDateOfDividendPayout field
     */
    public RecordDateOfDividendPayoutField recordDateOfDividendPayout() {
        return recordDateOfDividendPayout;
    }

    /**
     * Exercise Ratio.
     *
     * @return the ExerciseRatio field
     */
    public ExerciseRatioField exerciseRatio() {
        return exerciseRatio;
    }

    /**
     * Yield to Maturity.
     *
     * @return the YieldToMaturity field
     */
    public YieldToMaturityField yieldToMaturity() {
        return yieldToMaturity;
    }

    /**
     * Equity-linked Bond Exercise Price.
     *
     * @return the CorporateBondsRelatedToSecuritiesExercisePrice field
     */
    public CorporateBondsRelatedToSecuritiesExercisePriceField corporateBondsRelatedToSecuritiesExercisePrice() {
        return corporateBondsRelatedToSecuritiesExercisePrice;
    }

    /**
     * Abbreviated Issue Code.
     *
     * @return the AbbreviatedIssueCode field
     */
    public AbbreviatedIssueCodeField abbreviatedIssueCode() {
        return abbreviatedIssueCode;
    }

    /**
     * Baby Bonds Type Code.
     *
     * @return the BabyBondsTypeCode field
     */
    public BabyBondsTypeCodeField babyBondsTypeCode() {
        return babyBondsTypeCode;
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
        if (!abbreviatedIssueName.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueNameField.BYTE_LENGTH;
        if (!issueDate.parse(data, cursor)) {
            return false;
        }
        cursor += IssueDateField.BYTE_LENGTH;
        if (!redemptionDate.parse(data, cursor)) {
            return false;
        }
        cursor += RedemptionDateField.BYTE_LENGTH;
        if (!listingDate.parse(data, cursor)) {
            return false;
        }
        cursor += ListingDateField.BYTE_LENGTH;
        if (!couponPaymentTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += CouponPaymentTypeCodeField.BYTE_LENGTH;
        if (!issuingAmount.parse(data, cursor)) {
            return false;
        }
        cursor += IssuingAmountField.BYTE_LENGTH;
        if (!listedAmount.parse(data, cursor)) {
            return false;
        }
        cursor += ListedAmountField.BYTE_LENGTH;
        if (!couponPaymentTimingCode.parse(data, cursor)) {
            return false;
        }
        cursor += CouponPaymentTimingCodeField.BYTE_LENGTH;
        if (!numberOfMonthsForGrace.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfMonthsForGraceField.BYTE_LENGTH;
        if (!numberOfAmortization.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfAmortizationField.BYTE_LENGTH;
        if (!interestPayment.parse(data, cursor)) {
            return false;
        }
        cursor += InterestPaymentField.BYTE_LENGTH;
        if (!couponPaymentDateTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += CouponPaymentDateTypeCodeField.BYTE_LENGTH;
        if (!couponRate.parse(data, cursor)) {
            return false;
        }
        cursor += CouponRateField.BYTE_LENGTH;
        if (!substitutePriceOfSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += SubstitutePriceOfSecuritiesField.BYTE_LENGTH;
        if (!isin.parse(data, cursor)) {
            return false;
        }
        cursor += IsinField.BYTE_LENGTH;
        if (!dateToStartExercising.parse(data, cursor)) {
            return false;
        }
        cursor += DateToStartExercisingField.BYTE_LENGTH;
        if (!dateToEndExercising.parse(data, cursor)) {
            return false;
        }
        cursor += DateToEndExercisingField.BYTE_LENGTH;
        if (!recordDateOfDividendPayout.parse(data, cursor)) {
            return false;
        }
        cursor += RecordDateOfDividendPayoutField.BYTE_LENGTH;
        if (!exerciseRatio.parse(data, cursor)) {
            return false;
        }
        cursor += ExerciseRatioField.BYTE_LENGTH;
        if (!yieldToMaturity.parse(data, cursor)) {
            return false;
        }
        cursor += YieldToMaturityField.BYTE_LENGTH;
        if (!corporateBondsRelatedToSecuritiesExercisePrice.parse(data, cursor)) {
            return false;
        }
        cursor += CorporateBondsRelatedToSecuritiesExercisePriceField.BYTE_LENGTH;
        if (!abbreviatedIssueCode.parse(data, cursor)) {
            return false;
        }
        cursor += AbbreviatedIssueCodeField.BYTE_LENGTH;
        if (!babyBondsTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += BabyBondsTypeCodeField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = abbreviatedIssueName.encode(data, cursor);
        cursor = issueDate.encode(data, cursor);
        cursor = redemptionDate.encode(data, cursor);
        cursor = listingDate.encode(data, cursor);
        cursor = couponPaymentTypeCode.encode(data, cursor);
        cursor = issuingAmount.encode(data, cursor);
        cursor = listedAmount.encode(data, cursor);
        cursor = couponPaymentTimingCode.encode(data, cursor);
        cursor = numberOfMonthsForGrace.encode(data, cursor);
        cursor = numberOfAmortization.encode(data, cursor);
        cursor = interestPayment.encode(data, cursor);
        cursor = couponPaymentDateTypeCode.encode(data, cursor);
        cursor = couponRate.encode(data, cursor);
        cursor = substitutePriceOfSecurities.encode(data, cursor);
        cursor = isin.encode(data, cursor);
        cursor = dateToStartExercising.encode(data, cursor);
        cursor = dateToEndExercising.encode(data, cursor);
        cursor = recordDateOfDividendPayout.encode(data, cursor);
        cursor = exerciseRatio.encode(data, cursor);
        cursor = yieldToMaturity.encode(data, cursor);
        cursor = corporateBondsRelatedToSecuritiesExercisePrice.encode(data, cursor);
        cursor = abbreviatedIssueCode.encode(data, cursor);
        cursor = babyBondsTypeCode.encode(data, cursor);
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
            case "AbbreviatedIssueName" -> Optional.of(abbreviatedIssueName);
            case "IssueDate" -> Optional.of(issueDate);
            case "RedemptionDate" -> Optional.of(redemptionDate);
            case "ListingDate" -> Optional.of(listingDate);
            case "CouponPaymentTypeCode" -> Optional.of(couponPaymentTypeCode);
            case "IssuingAmount" -> Optional.of(issuingAmount);
            case "ListedAmount" -> Optional.of(listedAmount);
            case "CouponPaymentTimingCode" -> Optional.of(couponPaymentTimingCode);
            case "NumberOfMonthsForGrace" -> Optional.of(numberOfMonthsForGrace);
            case "NumberOfAmortization" -> Optional.of(numberOfAmortization);
            case "InterestPayment" -> Optional.of(interestPayment);
            case "CouponPaymentDateTypeCode" -> Optional.of(couponPaymentDateTypeCode);
            case "CouponRate" -> Optional.of(couponRate);
            case "SubstitutePriceOfSecurities" -> Optional.of(substitutePriceOfSecurities);
            case "Isin" -> Optional.of(isin);
            case "DateToStartExercising" -> Optional.of(dateToStartExercising);
            case "DateToEndExercising" -> Optional.of(dateToEndExercising);
            case "RecordDateOfDividendPayout" -> Optional.of(recordDateOfDividendPayout);
            case "ExerciseRatio" -> Optional.of(exerciseRatio);
            case "YieldToMaturity" -> Optional.of(yieldToMaturity);
            case "CorporateBondsRelatedToSecuritiesExercisePrice" -> Optional.of(corporateBondsRelatedToSecuritiesExercisePrice);
            case "AbbreviatedIssueCode" -> Optional.of(abbreviatedIssueCode);
            case "BabyBondsTypeCode" -> Optional.of(babyBondsTypeCode);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CorporateBondsReferenceMessage message)) {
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
        if (!(other instanceof CorporateBondsReferenceMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
