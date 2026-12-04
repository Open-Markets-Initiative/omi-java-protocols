package omi.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.AccruedInterestRoundingField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.AccruedInterestUpdownField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CalculationConventionField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CleanPriceRoundingField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CleanPriceUpdownField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CouponDivDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CouponFrequencyField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CouponFromDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.CouponInterestField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.DateBooksCloseField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.DayCalculationRuleField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.DayCountConventionField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.DividendField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.EffectiveExpirationDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.EndOfMonthCountConventionField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ExCouponPeriodField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.FirstSettlementDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.FixedIncomeTypeField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.IssueDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.MaturityDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OrderBookIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ProceedDateField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.RateDeterminationDaysField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.SetEndConsiderationField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.SetStartConsiderationField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TimestampNanosecondsField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.YieldConventionField;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Field;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.PrintOptions;

/**
 * Represents the OrderBookDirectoryExtensionMessage message from the Mdf protocol.
 *
 * <p>Provides additional information that are valid only for Fixed Income instruments; sent for all instruments.</p>
 */
public final class OrderBookDirectoryExtensionMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'f';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 92;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Book Directory Extension Message";

    /**
     * Nanoseconds portion of the timestamp.
     */
    private final TimestampNanosecondsField timestampNanoseconds = new TimestampNanosecondsField();

    /**
     * Denotes the primary identifier of an order book.
     */
    private final OrderBookIdField orderBookId = new OrderBookIdField();

    /**
     * Accrued interest rounding decimals
     */
    private final AccruedInterestRoundingField accruedInterestRounding = new AccruedInterestRoundingField();

    /**
     * Accrued interest up/down.
     */
    private final AccruedInterestUpdownField accruedInterestUpdown = new AccruedInterestUpdownField();

    /**
     * Calculation Convention
     */
    private final CalculationConventionField calculationConvention = new CalculationConventionField();

    /**
     * Clean price rounding decimals
     */
    private final CleanPriceRoundingField cleanPriceRounding = new CleanPriceRoundingField();

    /**
     * Clean price up/down.
     */
    private final CleanPriceUpdownField cleanPriceUpdown = new CleanPriceUpdownField();

    /**
     * Number of coupons per year
     */
    private final CouponFrequencyField couponFrequency = new CouponFrequencyField();

    /**
     * Coupon interest for the underlying. Only applicable for interest related underlyings
     */
    private final CouponInterestField couponInterest = new CouponInterestField();

    /**
     * Dated date. Contains the date of the underlying from when the coupon interest is calculated.
     */
    private final CouponFromDateField couponFromDate = new CouponFromDateField();

    /**
     * Contains the issue date of the underlying if it has a limited lifetime.
     */
    private final IssueDateField issueDate = new IssueDateField();

    /**
     * Contains the maturity date of the underlying if it has a limited lifetime.
     */
    private final MaturityDateField maturityDate = new MaturityDateField();

    /**
     * Day Calculation Rule
     */
    private final DayCalculationRuleField dayCalculationRule = new DayCalculationRuleField();

    /**
     * Day Count Convention
     */
    private final DayCountConventionField dayCountConvention = new DayCountConventionField();

    /**
     * Ex coupon period
     */
    private final ExCouponPeriodField exCouponPeriod = new ExCouponPeriodField();

    /**
     * The dividend for the stock
     */
    private final DividendField dividend = new DividendField();

    /**
     * Type of fixed income security
     */
    private final FixedIncomeTypeField fixedIncomeType = new FixedIncomeTypeField();

    /**
     * Specifies number of rate determination days
     */
    private final RateDeterminationDaysField rateDeterminationDays = new RateDeterminationDaysField();

    /**
     * Yield convention. Number of months.
     */
    private final YieldConventionField yieldConvention = new YieldConventionField();

    /**
     * End of month count convention.
     */
    private final EndOfMonthCountConventionField endOfMonthCountConvention = new EndOfMonthCountConventionField();

    /**
     * First settlement date in YYYYMMDD format.
     */
    private final FirstSettlementDateField firstSettlementDate = new FirstSettlementDateField();

    /**
     * Coupon date for bond underlying or dividend date for stock underlying.
     */
    private final CouponDivDateField couponDivDate = new CouponDivDateField();

    /**
     * Books close date for bond underlying.
     */
    private final DateBooksCloseField dateBooksClose = new DateBooksCloseField();

    /**
     * The effective expiration date is the actual expiration date of the series.
     */
    private final EffectiveExpirationDateField effectiveExpirationDate = new EffectiveExpirationDateField();

    /**
     * Proceed date for fixed income underlying.
     */
    private final ProceedDateField proceedDate = new ProceedDateField();

    /**
     * End consideration.
     */
    private final SetEndConsiderationField setEndConsideration = new SetEndConsiderationField();

    /**
     * Start consideration.
     */
    private final SetStartConsiderationField setStartConsideration = new SetStartConsiderationField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampNanoseconds, orderBookId, accruedInterestRounding, accruedInterestUpdown, calculationConvention, cleanPriceRounding, cleanPriceUpdown, couponFrequency, couponInterest, couponFromDate, issueDate, maturityDate, dayCalculationRule, dayCountConvention, exCouponPeriod, dividend, fixedIncomeType, rateDeterminationDays, yieldConvention, endOfMonthCountConvention, firstSettlementDate, couponDivDate, dateBooksClose, effectiveExpirationDate, proceedDate, setEndConsideration, setStartConsideration);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds portion of the timestamp.
     *
     * @return the TimestampNanoseconds field
     */
    public TimestampNanosecondsField timestampNanoseconds() {
        return timestampNanoseconds;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the OrderBookId field
     */
    public OrderBookIdField orderBookId() {
        return orderBookId;
    }

    /**
     * Accrued interest rounding decimals
     *
     * @return the AccruedInterestRounding field
     */
    public AccruedInterestRoundingField accruedInterestRounding() {
        return accruedInterestRounding;
    }

    /**
     * Accrued interest up/down.
     *
     * @return the AccruedInterestUpdown field
     */
    public AccruedInterestUpdownField accruedInterestUpdown() {
        return accruedInterestUpdown;
    }

    /**
     * Calculation Convention
     *
     * @return the CalculationConvention field
     */
    public CalculationConventionField calculationConvention() {
        return calculationConvention;
    }

    /**
     * Clean price rounding decimals
     *
     * @return the CleanPriceRounding field
     */
    public CleanPriceRoundingField cleanPriceRounding() {
        return cleanPriceRounding;
    }

    /**
     * Clean price up/down.
     *
     * @return the CleanPriceUpdown field
     */
    public CleanPriceUpdownField cleanPriceUpdown() {
        return cleanPriceUpdown;
    }

    /**
     * Number of coupons per year
     *
     * @return the CouponFrequency field
     */
    public CouponFrequencyField couponFrequency() {
        return couponFrequency;
    }

    /**
     * Coupon interest for the underlying. Only applicable for interest related underlyings
     *
     * @return the CouponInterest field
     */
    public CouponInterestField couponInterest() {
        return couponInterest;
    }

    /**
     * Dated date. Contains the date of the underlying from when the coupon interest is calculated.
     *
     * @return the CouponFromDate field
     */
    public CouponFromDateField couponFromDate() {
        return couponFromDate;
    }

    /**
     * Contains the issue date of the underlying if it has a limited lifetime.
     *
     * @return the IssueDate field
     */
    public IssueDateField issueDate() {
        return issueDate;
    }

    /**
     * Contains the maturity date of the underlying if it has a limited lifetime.
     *
     * @return the MaturityDate field
     */
    public MaturityDateField maturityDate() {
        return maturityDate;
    }

    /**
     * Day Calculation Rule
     *
     * @return the DayCalculationRule field
     */
    public DayCalculationRuleField dayCalculationRule() {
        return dayCalculationRule;
    }

    /**
     * Day Count Convention
     *
     * @return the DayCountConvention field
     */
    public DayCountConventionField dayCountConvention() {
        return dayCountConvention;
    }

    /**
     * Ex coupon period
     *
     * @return the ExCouponPeriod field
     */
    public ExCouponPeriodField exCouponPeriod() {
        return exCouponPeriod;
    }

    /**
     * The dividend for the stock
     *
     * @return the Dividend field
     */
    public DividendField dividend() {
        return dividend;
    }

    /**
     * Type of fixed income security
     *
     * @return the FixedIncomeType field
     */
    public FixedIncomeTypeField fixedIncomeType() {
        return fixedIncomeType;
    }

    /**
     * Specifies number of rate determination days
     *
     * @return the RateDeterminationDays field
     */
    public RateDeterminationDaysField rateDeterminationDays() {
        return rateDeterminationDays;
    }

    /**
     * Yield convention. Number of months.
     *
     * @return the YieldConvention field
     */
    public YieldConventionField yieldConvention() {
        return yieldConvention;
    }

    /**
     * End of month count convention.
     *
     * @return the EndOfMonthCountConvention field
     */
    public EndOfMonthCountConventionField endOfMonthCountConvention() {
        return endOfMonthCountConvention;
    }

    /**
     * First settlement date in YYYYMMDD format.
     *
     * @return the FirstSettlementDate field
     */
    public FirstSettlementDateField firstSettlementDate() {
        return firstSettlementDate;
    }

    /**
     * Coupon date for bond underlying or dividend date for stock underlying.
     *
     * @return the CouponDivDate field
     */
    public CouponDivDateField couponDivDate() {
        return couponDivDate;
    }

    /**
     * Books close date for bond underlying.
     *
     * @return the DateBooksClose field
     */
    public DateBooksCloseField dateBooksClose() {
        return dateBooksClose;
    }

    /**
     * The effective expiration date is the actual expiration date of the series.
     *
     * @return the EffectiveExpirationDate field
     */
    public EffectiveExpirationDateField effectiveExpirationDate() {
        return effectiveExpirationDate;
    }

    /**
     * Proceed date for fixed income underlying.
     *
     * @return the ProceedDate field
     */
    public ProceedDateField proceedDate() {
        return proceedDate;
    }

    /**
     * End consideration.
     *
     * @return the SetEndConsideration field
     */
    public SetEndConsiderationField setEndConsideration() {
        return setEndConsideration;
    }

    /**
     * Start consideration.
     *
     * @return the SetStartConsideration field
     */
    public SetStartConsiderationField setStartConsideration() {
        return setStartConsideration;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        if (!timestampNanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampNanosecondsField.BYTE_LENGTH;
        if (!orderBookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderBookIdField.BYTE_LENGTH;
        if (!accruedInterestRounding.parse(data, cursor)) {
            return false;
        }
        cursor += AccruedInterestRoundingField.BYTE_LENGTH;
        if (!accruedInterestUpdown.parse(data, cursor)) {
            return false;
        }
        cursor += AccruedInterestUpdownField.BYTE_LENGTH;
        if (!calculationConvention.parse(data, cursor)) {
            return false;
        }
        cursor += CalculationConventionField.BYTE_LENGTH;
        if (!cleanPriceRounding.parse(data, cursor)) {
            return false;
        }
        cursor += CleanPriceRoundingField.BYTE_LENGTH;
        if (!cleanPriceUpdown.parse(data, cursor)) {
            return false;
        }
        cursor += CleanPriceUpdownField.BYTE_LENGTH;
        if (!couponFrequency.parse(data, cursor)) {
            return false;
        }
        cursor += CouponFrequencyField.BYTE_LENGTH;
        if (!couponInterest.parse(data, cursor)) {
            return false;
        }
        cursor += CouponInterestField.BYTE_LENGTH;
        if (!couponFromDate.parse(data, cursor)) {
            return false;
        }
        cursor += CouponFromDateField.BYTE_LENGTH;
        if (!issueDate.parse(data, cursor)) {
            return false;
        }
        cursor += IssueDateField.BYTE_LENGTH;
        if (!maturityDate.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateField.BYTE_LENGTH;
        if (!dayCalculationRule.parse(data, cursor)) {
            return false;
        }
        cursor += DayCalculationRuleField.BYTE_LENGTH;
        if (!dayCountConvention.parse(data, cursor)) {
            return false;
        }
        cursor += DayCountConventionField.BYTE_LENGTH;
        if (!exCouponPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += ExCouponPeriodField.BYTE_LENGTH;
        if (!dividend.parse(data, cursor)) {
            return false;
        }
        cursor += DividendField.BYTE_LENGTH;
        if (!fixedIncomeType.parse(data, cursor)) {
            return false;
        }
        cursor += FixedIncomeTypeField.BYTE_LENGTH;
        if (!rateDeterminationDays.parse(data, cursor)) {
            return false;
        }
        cursor += RateDeterminationDaysField.BYTE_LENGTH;
        if (!yieldConvention.parse(data, cursor)) {
            return false;
        }
        cursor += YieldConventionField.BYTE_LENGTH;
        if (!endOfMonthCountConvention.parse(data, cursor)) {
            return false;
        }
        cursor += EndOfMonthCountConventionField.BYTE_LENGTH;
        if (!firstSettlementDate.parse(data, cursor)) {
            return false;
        }
        cursor += FirstSettlementDateField.BYTE_LENGTH;
        if (!couponDivDate.parse(data, cursor)) {
            return false;
        }
        cursor += CouponDivDateField.BYTE_LENGTH;
        if (!dateBooksClose.parse(data, cursor)) {
            return false;
        }
        cursor += DateBooksCloseField.BYTE_LENGTH;
        if (!effectiveExpirationDate.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveExpirationDateField.BYTE_LENGTH;
        if (!proceedDate.parse(data, cursor)) {
            return false;
        }
        cursor += ProceedDateField.BYTE_LENGTH;
        if (!setEndConsideration.parse(data, cursor)) {
            return false;
        }
        cursor += SetEndConsiderationField.BYTE_LENGTH;
        return setStartConsideration.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampNanoseconds.encode(data, cursor);
        cursor = orderBookId.encode(data, cursor);
        cursor = accruedInterestRounding.encode(data, cursor);
        cursor = accruedInterestUpdown.encode(data, cursor);
        cursor = calculationConvention.encode(data, cursor);
        cursor = cleanPriceRounding.encode(data, cursor);
        cursor = cleanPriceUpdown.encode(data, cursor);
        cursor = couponFrequency.encode(data, cursor);
        cursor = couponInterest.encode(data, cursor);
        cursor = couponFromDate.encode(data, cursor);
        cursor = issueDate.encode(data, cursor);
        cursor = maturityDate.encode(data, cursor);
        cursor = dayCalculationRule.encode(data, cursor);
        cursor = dayCountConvention.encode(data, cursor);
        cursor = exCouponPeriod.encode(data, cursor);
        cursor = dividend.encode(data, cursor);
        cursor = fixedIncomeType.encode(data, cursor);
        cursor = rateDeterminationDays.encode(data, cursor);
        cursor = yieldConvention.encode(data, cursor);
        cursor = endOfMonthCountConvention.encode(data, cursor);
        cursor = firstSettlementDate.encode(data, cursor);
        cursor = couponDivDate.encode(data, cursor);
        cursor = dateBooksClose.encode(data, cursor);
        cursor = effectiveExpirationDate.encode(data, cursor);
        cursor = proceedDate.encode(data, cursor);
        cursor = setEndConsideration.encode(data, cursor);
        cursor = setStartConsideration.encode(data, cursor);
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
            case "TimestampNanoseconds" -> Optional.of(timestampNanoseconds);
            case "OrderBookId" -> Optional.of(orderBookId);
            case "AccruedInterestRounding" -> Optional.of(accruedInterestRounding);
            case "AccruedInterestUpdown" -> Optional.of(accruedInterestUpdown);
            case "CalculationConvention" -> Optional.of(calculationConvention);
            case "CleanPriceRounding" -> Optional.of(cleanPriceRounding);
            case "CleanPriceUpdown" -> Optional.of(cleanPriceUpdown);
            case "CouponFrequency" -> Optional.of(couponFrequency);
            case "CouponInterest" -> Optional.of(couponInterest);
            case "CouponFromDate" -> Optional.of(couponFromDate);
            case "IssueDate" -> Optional.of(issueDate);
            case "MaturityDate" -> Optional.of(maturityDate);
            case "DayCalculationRule" -> Optional.of(dayCalculationRule);
            case "DayCountConvention" -> Optional.of(dayCountConvention);
            case "ExCouponPeriod" -> Optional.of(exCouponPeriod);
            case "Dividend" -> Optional.of(dividend);
            case "FixedIncomeType" -> Optional.of(fixedIncomeType);
            case "RateDeterminationDays" -> Optional.of(rateDeterminationDays);
            case "YieldConvention" -> Optional.of(yieldConvention);
            case "EndOfMonthCountConvention" -> Optional.of(endOfMonthCountConvention);
            case "FirstSettlementDate" -> Optional.of(firstSettlementDate);
            case "CouponDivDate" -> Optional.of(couponDivDate);
            case "DateBooksClose" -> Optional.of(dateBooksClose);
            case "EffectiveExpirationDate" -> Optional.of(effectiveExpirationDate);
            case "ProceedDate" -> Optional.of(proceedDate);
            case "SetEndConsideration" -> Optional.of(setEndConsideration);
            case "SetStartConsideration" -> Optional.of(setStartConsideration);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderBookDirectoryExtensionMessage message)) {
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
        if (!(other instanceof OrderBookDirectoryExtensionMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
