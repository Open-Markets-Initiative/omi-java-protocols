package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.AmountPlacedField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.CouponPeriodField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.CurrentNominalValueField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.DateOfIssuanceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.DateOfMaturityField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.DateOfReferenceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.IsinField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.IssuanceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.IssuingCompanyField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.MarketField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.NumberOfTheInstrumentField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.OriginField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.OriginalNominalValueField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.OutstandingSharesField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.PriceRateOfReferenceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.ReferenceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.TermDaysField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.TradesRatePriceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.TypeOfValueField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.PrintOptions;

/**
 * Represents the CatalogueOfDebtAndMetalsInstrumentsMessage message from the Snapshot protocol.
 *
 * <p>Catalogue sent for instruments pertaining to the Local Fixed rate, Global Fixed rate and metals markets.</p>
 */
public final class CatalogueOfDebtAndMetalsInstrumentsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 103;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Catalogue Of Debt And Metals Instruments Message";

    /**
     * Sole code throughout the life of the instrument
     */
    private final NumberOfTheInstrumentField numberOfTheInstrument = new NumberOfTheInstrumentField();

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     */
    private final OriginField origin = new OriginField();

    /**
     * Code of the Type Value
     */
    private final TypeOfValueField typeOfValue = new TypeOfValueField();

    /**
     * Code of the issuing Company
     */
    private final IssuingCompanyField issuingCompany = new IssuingCompanyField();

    /**
     * Code of the issuance
     */
    private final IssuanceField issuance = new IssuanceField();

    /**
     * Date of issuance and placement
     */
    private final DateOfIssuanceField dateOfIssuance = new DateOfIssuanceField();

    /**
     * Date of maturity
     */
    private final DateOfMaturityField dateOfMaturity = new DateOfMaturityField();

    /**
     * Last reference price or rate
     */
    private final PriceRateOfReferenceField priceRateOfReference = new PriceRateOfReferenceField();

    /**
     * Last reference date
     */
    private final DateOfReferenceField dateOfReference = new DateOfReferenceField();

    /**
     * N – Prior, “ ” – W/O Price, V – Adjusted Nominal Value
     */
    private final ReferenceField reference = new ReferenceField();

    /**
     * Term Days
     */
    private final TermDaysField termDays = new TermDaysField();

    /**
     * Coupon number in effect or period number
     */
    private final CouponPeriodField couponPeriod = new CouponPeriodField();

    /**
     * ISIN Code of the instrument
     */
    private final IsinField isin = new IsinField();

    /**
     * See the table of Markets Catalog (only used when there is an official recess) on the Connections and Appendix document
     */
    private final MarketField market = new MarketField();

    /**
     * Current nominal value
     */
    private final CurrentNominalValueField currentNominalValue = new CurrentNominalValueField();

    /**
     * Original nominal value
     */
    private final OriginalNominalValueField originalNominalValue = new OriginalNominalValueField();

    /**
     * Outstanding Shares
     */
    private final OutstandingSharesField outstandingShares = new OutstandingSharesField();

    /**
     * Amount Placed
     */
    private final AmountPlacedField amountPlaced = new AmountPlacedField();

    /**
     * T - Rate P - Price " "- By default
     */
    private final TradesRatePriceField tradesRatePrice = new TradesRatePriceField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(numberOfTheInstrument, origin, typeOfValue, issuingCompany, issuance, dateOfIssuance, dateOfMaturity, priceRateOfReference, dateOfReference, reference, termDays, couponPeriod, isin, market, currentNominalValue, originalNominalValue, outstandingShares, amountPlaced, tradesRatePrice);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Sole code throughout the life of the instrument
     *
     * @return the NumberOfTheInstrument field
     */
    public NumberOfTheInstrumentField numberOfTheInstrument() {
        return numberOfTheInstrument;
    }

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the Origin field
     */
    public OriginField origin() {
        return origin;
    }

    /**
     * Code of the Type Value
     *
     * @return the TypeOfValue field
     */
    public TypeOfValueField typeOfValue() {
        return typeOfValue;
    }

    /**
     * Code of the issuing Company
     *
     * @return the IssuingCompany field
     */
    public IssuingCompanyField issuingCompany() {
        return issuingCompany;
    }

    /**
     * Code of the issuance
     *
     * @return the Issuance field
     */
    public IssuanceField issuance() {
        return issuance;
    }

    /**
     * Date of issuance and placement
     *
     * @return the DateOfIssuance field
     */
    public DateOfIssuanceField dateOfIssuance() {
        return dateOfIssuance;
    }

    /**
     * Date of maturity
     *
     * @return the DateOfMaturity field
     */
    public DateOfMaturityField dateOfMaturity() {
        return dateOfMaturity;
    }

    /**
     * Last reference price or rate
     *
     * @return the PriceRateOfReference field
     */
    public PriceRateOfReferenceField priceRateOfReference() {
        return priceRateOfReference;
    }

    /**
     * Last reference date
     *
     * @return the DateOfReference field
     */
    public DateOfReferenceField dateOfReference() {
        return dateOfReference;
    }

    /**
     * N – Prior, “ ” – W/O Price, V – Adjusted Nominal Value
     *
     * @return the Reference field
     */
    public ReferenceField reference() {
        return reference;
    }

    /**
     * Term Days
     *
     * @return the TermDays field
     */
    public TermDaysField termDays() {
        return termDays;
    }

    /**
     * Coupon number in effect or period number
     *
     * @return the CouponPeriod field
     */
    public CouponPeriodField couponPeriod() {
        return couponPeriod;
    }

    /**
     * ISIN Code of the instrument
     *
     * @return the Isin field
     */
    public IsinField isin() {
        return isin;
    }

    /**
     * See the table of Markets Catalog (only used when there is an official recess) on the Connections and Appendix document
     *
     * @return the Market field
     */
    public MarketField market() {
        return market;
    }

    /**
     * Current nominal value
     *
     * @return the CurrentNominalValue field
     */
    public CurrentNominalValueField currentNominalValue() {
        return currentNominalValue;
    }

    /**
     * Original nominal value
     *
     * @return the OriginalNominalValue field
     */
    public OriginalNominalValueField originalNominalValue() {
        return originalNominalValue;
    }

    /**
     * Outstanding Shares
     *
     * @return the OutstandingShares field
     */
    public OutstandingSharesField outstandingShares() {
        return outstandingShares;
    }

    /**
     * Amount Placed
     *
     * @return the AmountPlaced field
     */
    public AmountPlacedField amountPlaced() {
        return amountPlaced;
    }

    /**
     * T - Rate P - Price " "- By default
     *
     * @return the TradesRatePrice field
     */
    public TradesRatePriceField tradesRatePrice() {
        return tradesRatePrice;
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
        if (!numberOfTheInstrument.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfTheInstrumentField.BYTE_LENGTH;
        if (!origin.parse(data, cursor)) {
            return false;
        }
        cursor += OriginField.BYTE_LENGTH;
        if (!typeOfValue.parse(data, cursor)) {
            return false;
        }
        cursor += TypeOfValueField.BYTE_LENGTH;
        if (!issuingCompany.parse(data, cursor)) {
            return false;
        }
        cursor += IssuingCompanyField.BYTE_LENGTH;
        if (!issuance.parse(data, cursor)) {
            return false;
        }
        cursor += IssuanceField.BYTE_LENGTH;
        if (!dateOfIssuance.parse(data, cursor)) {
            return false;
        }
        cursor += DateOfIssuanceField.BYTE_LENGTH;
        if (!dateOfMaturity.parse(data, cursor)) {
            return false;
        }
        cursor += DateOfMaturityField.BYTE_LENGTH;
        if (!priceRateOfReference.parse(data, cursor)) {
            return false;
        }
        cursor += PriceRateOfReferenceField.BYTE_LENGTH;
        if (!dateOfReference.parse(data, cursor)) {
            return false;
        }
        cursor += DateOfReferenceField.BYTE_LENGTH;
        if (!reference.parse(data, cursor)) {
            return false;
        }
        cursor += ReferenceField.BYTE_LENGTH;
        if (!termDays.parse(data, cursor)) {
            return false;
        }
        cursor += TermDaysField.BYTE_LENGTH;
        if (!couponPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += CouponPeriodField.BYTE_LENGTH;
        if (!isin.parse(data, cursor)) {
            return false;
        }
        cursor += IsinField.BYTE_LENGTH;
        if (!market.parse(data, cursor)) {
            return false;
        }
        cursor += MarketField.BYTE_LENGTH;
        if (!currentNominalValue.parse(data, cursor)) {
            return false;
        }
        cursor += CurrentNominalValueField.BYTE_LENGTH;
        if (!originalNominalValue.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalNominalValueField.BYTE_LENGTH;
        if (!outstandingShares.parse(data, cursor)) {
            return false;
        }
        cursor += OutstandingSharesField.BYTE_LENGTH;
        if (!amountPlaced.parse(data, cursor)) {
            return false;
        }
        cursor += AmountPlacedField.BYTE_LENGTH;
        return tradesRatePrice.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = numberOfTheInstrument.encode(data, cursor);
        cursor = origin.encode(data, cursor);
        cursor = typeOfValue.encode(data, cursor);
        cursor = issuingCompany.encode(data, cursor);
        cursor = issuance.encode(data, cursor);
        cursor = dateOfIssuance.encode(data, cursor);
        cursor = dateOfMaturity.encode(data, cursor);
        cursor = priceRateOfReference.encode(data, cursor);
        cursor = dateOfReference.encode(data, cursor);
        cursor = reference.encode(data, cursor);
        cursor = termDays.encode(data, cursor);
        cursor = couponPeriod.encode(data, cursor);
        cursor = isin.encode(data, cursor);
        cursor = market.encode(data, cursor);
        cursor = currentNominalValue.encode(data, cursor);
        cursor = originalNominalValue.encode(data, cursor);
        cursor = outstandingShares.encode(data, cursor);
        cursor = amountPlaced.encode(data, cursor);
        cursor = tradesRatePrice.encode(data, cursor);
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
            case "NumberOfTheInstrument" -> Optional.of(numberOfTheInstrument);
            case "Origin" -> Optional.of(origin);
            case "TypeOfValue" -> Optional.of(typeOfValue);
            case "IssuingCompany" -> Optional.of(issuingCompany);
            case "Issuance" -> Optional.of(issuance);
            case "DateOfIssuance" -> Optional.of(dateOfIssuance);
            case "DateOfMaturity" -> Optional.of(dateOfMaturity);
            case "PriceRateOfReference" -> Optional.of(priceRateOfReference);
            case "DateOfReference" -> Optional.of(dateOfReference);
            case "Reference" -> Optional.of(reference);
            case "TermDays" -> Optional.of(termDays);
            case "CouponPeriod" -> Optional.of(couponPeriod);
            case "Isin" -> Optional.of(isin);
            case "Market" -> Optional.of(market);
            case "CurrentNominalValue" -> Optional.of(currentNominalValue);
            case "OriginalNominalValue" -> Optional.of(originalNominalValue);
            case "OutstandingShares" -> Optional.of(outstandingShares);
            case "AmountPlaced" -> Optional.of(amountPlaced);
            case "TradesRatePrice" -> Optional.of(tradesRatePrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CatalogueOfDebtAndMetalsInstrumentsMessage message)) {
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
        if (!(other instanceof CatalogueOfDebtAndMetalsInstrumentsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
