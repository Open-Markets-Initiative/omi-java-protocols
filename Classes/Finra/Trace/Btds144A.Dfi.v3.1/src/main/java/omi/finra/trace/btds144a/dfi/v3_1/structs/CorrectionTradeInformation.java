package omi.finra.trace.btds144a.dfi.v3_1.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.finra.trace.btds144a.dfi.v3_1.fields.AllocationsField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.AsOfIndicatorField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.AtsIndicatorField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.ContraPartyTypeField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.FutureUseField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.PriceField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.QuantityField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.QuantityIndicatorField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.RemunerationField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.ReportingPartyTypeField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.SaleCondition3Field;
import omi.finra.trace.btds144a.dfi.v3_1.fields.SaleCondition4Field;
import omi.finra.trace.btds144a.dfi.v3_1.fields.SideField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.SpecialPriceIndicatorField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.WhenIssuedIndicatorField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.YieldDirectionField;
import omi.finra.trace.btds144a.dfi.v3_1.fields.YieldField;
import omi.finra.trace.btds144a.dfi.v3_1.structs.ExecutionDatetime;
import omi.finra.trace.btds144a.dfi.v3_1.structs.SettlementDate;
import omi.finra.trace.btds144a.dfi.v3_1.types.Field;
import omi.finra.trace.btds144a.dfi.v3_1.types.GroupEntry;
import omi.finra.trace.btds144a.dfi.v3_1.types.PrintOptions;

/**
 * The CorrectionTradeInformation record a message holds.
 *
 * <p>Correction Trade Information</p>
 */
public final class CorrectionTradeInformation implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 79;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "CorrectionTradeInformation";

    /**
     * Indicates if the quantity reported is actual or estimated
     */
    private final QuantityIndicatorField quantityIndicator = new QuantityIndicatorField();

    /**
     * The par value volume of the transaction
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * The bond price inclusive of any commission, mark-ups, and/or mark-downs reported by the sell-side firm
     */
    private final PriceField price = new PriceField();

    /**
     * Identifies if the reported trade price includes remuneration
     */
    private final RemunerationField remuneration = new RemunerationField();

    /**
     * Indicates the existence of a special trade condition that impacted the execution price
     */
    private final SpecialPriceIndicatorField specialPriceIndicator = new SpecialPriceIndicatorField();

    /**
     * Identifies the side from the reporting party's perspective
     */
    private final SideField side = new SideField();

    /**
     * Populated if the transaction being reported is an As/Of trade, Reversal, Cancel or Correction from a prior business day
     */
    private final AsOfIndicatorField asOfIndicator = new AsOfIndicatorField();

    /**
     * Reserved for future use
     */
    private final FutureUseField futureUse = new FutureUseField();

    /**
     * Indicates if there are any special conditions or modifiers applicable to the trade transaction
     */
    private final SaleCondition3Field saleCondition3 = new SaleCondition3Field();

    /**
     * Describes a second sale condition that is applicable to the trade
     */
    private final SaleCondition4Field saleCondition4 = new SaleCondition4Field();

    /**
     * Indicates the yield direction for the subsequent Yield field
     */
    private final YieldDirectionField yieldDirection = new YieldDirectionField();

    /**
     * Indicates the effective rate of return earned on a security
     */
    private final YieldField yield = new YieldField();

    /**
     * Indicates if the issue is trading on a when issued basis
     */
    private final WhenIssuedIndicatorField whenIssuedIndicator = new WhenIssuedIndicatorField();

    /**
     * Identifies the type of entity that reported the trade
     */
    private final ReportingPartyTypeField reportingPartyType = new ReportingPartyTypeField();

    /**
     * Identifies the type of contra party which the reported trade was executed against
     */
    private final ContraPartyTypeField contraPartyType = new ContraPartyTypeField();

    /**
     * Populated if the transaction being reported is an Ats execution
     */
    private final AtsIndicatorField atsIndicator = new AtsIndicatorField();

    /**
     * The reported number of managed accounts to which the trade quantity is allocated, 00000 when none is reported
     */
    private final AllocationsField allocations = new AllocationsField();

    /**
     * Execution Datetime
     */
    private final ExecutionDatetime executionDatetime = new ExecutionDatetime();

    /**
     * Settlement Date
     */
    private final SettlementDate settlementDate = new SettlementDate();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(quantityIndicator), List.<Field>of(quantity), List.<Field>of(price), List.<Field>of(remuneration), List.<Field>of(specialPriceIndicator), List.<Field>of(side), List.<Field>of(asOfIndicator), executionDatetime.fields(), List.<Field>of(futureUse), List.<Field>of(saleCondition3), List.<Field>of(saleCondition4), settlementDate.fields(), List.<Field>of(yieldDirection), List.<Field>of(yield), List.<Field>of(whenIssuedIndicator), List.<Field>of(reportingPartyType), List.<Field>of(contraPartyType), List.<Field>of(atsIndicator), List.<Field>of(allocations)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Indicates if the quantity reported is actual or estimated
     *
     * @return the QuantityIndicator field
     */
    public QuantityIndicatorField quantityIndicator() {
        return quantityIndicator;
    }

    /**
     * The par value volume of the transaction
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * The bond price inclusive of any commission, mark-ups, and/or mark-downs reported by the sell-side firm
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Identifies if the reported trade price includes remuneration
     *
     * @return the Remuneration field
     */
    public RemunerationField remuneration() {
        return remuneration;
    }

    /**
     * Indicates the existence of a special trade condition that impacted the execution price
     *
     * @return the SpecialPriceIndicator field
     */
    public SpecialPriceIndicatorField specialPriceIndicator() {
        return specialPriceIndicator;
    }

    /**
     * Identifies the side from the reporting party's perspective
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Populated if the transaction being reported is an As/Of trade, Reversal, Cancel or Correction from a prior business day
     *
     * @return the AsOfIndicator field
     */
    public AsOfIndicatorField asOfIndicator() {
        return asOfIndicator;
    }

    /**
     * Reserved for future use
     *
     * @return the FutureUse field
     */
    public FutureUseField futureUse() {
        return futureUse;
    }

    /**
     * Indicates if there are any special conditions or modifiers applicable to the trade transaction
     *
     * @return the SaleCondition3 field
     */
    public SaleCondition3Field saleCondition3() {
        return saleCondition3;
    }

    /**
     * Describes a second sale condition that is applicable to the trade
     *
     * @return the SaleCondition4 field
     */
    public SaleCondition4Field saleCondition4() {
        return saleCondition4;
    }

    /**
     * Indicates the yield direction for the subsequent Yield field
     *
     * @return the YieldDirection field
     */
    public YieldDirectionField yieldDirection() {
        return yieldDirection;
    }

    /**
     * Indicates the effective rate of return earned on a security
     *
     * @return the Yield field
     */
    public YieldField yield() {
        return yield;
    }

    /**
     * Indicates if the issue is trading on a when issued basis
     *
     * @return the WhenIssuedIndicator field
     */
    public WhenIssuedIndicatorField whenIssuedIndicator() {
        return whenIssuedIndicator;
    }

    /**
     * Identifies the type of entity that reported the trade
     *
     * @return the ReportingPartyType field
     */
    public ReportingPartyTypeField reportingPartyType() {
        return reportingPartyType;
    }

    /**
     * Identifies the type of contra party which the reported trade was executed against
     *
     * @return the ContraPartyType field
     */
    public ContraPartyTypeField contraPartyType() {
        return contraPartyType;
    }

    /**
     * Populated if the transaction being reported is an Ats execution
     *
     * @return the AtsIndicator field
     */
    public AtsIndicatorField atsIndicator() {
        return atsIndicator;
    }

    /**
     * The reported number of managed accounts to which the trade quantity is allocated, 00000 when none is reported
     *
     * @return the Allocations field
     */
    public AllocationsField allocations() {
        return allocations;
    }

    /**
     * Execution Datetime
     *
     * @return the ExecutionDatetime record
     */
    public ExecutionDatetime executionDatetime() {
        return executionDatetime;
    }

    /**
     * Settlement Date
     *
     * @return the SettlementDate record
     */
    public SettlementDate settlementDate() {
        return settlementDate;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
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
        if (!quantityIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityIndicatorField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!remuneration.parse(data, cursor)) {
            return false;
        }
        cursor += RemunerationField.BYTE_LENGTH;
        if (!specialPriceIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += SpecialPriceIndicatorField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!asOfIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += AsOfIndicatorField.BYTE_LENGTH;
        if (!executionDatetime.parseFrom(data, cursor, end - 35)) {
            return false;
        }
        cursor += executionDatetime.byteLength();
        if (!futureUse.parse(data, cursor)) {
            return false;
        }
        cursor += FutureUseField.BYTE_LENGTH;
        if (!saleCondition3.parse(data, cursor)) {
            return false;
        }
        cursor += SaleCondition3Field.BYTE_LENGTH;
        if (!saleCondition4.parse(data, cursor)) {
            return false;
        }
        cursor += SaleCondition4Field.BYTE_LENGTH;
        if (!settlementDate.parseFrom(data, cursor, end - 23)) {
            return false;
        }
        cursor += settlementDate.byteLength();
        if (!yieldDirection.parse(data, cursor)) {
            return false;
        }
        cursor += YieldDirectionField.BYTE_LENGTH;
        if (!yield.parse(data, cursor)) {
            return false;
        }
        cursor += YieldField.BYTE_LENGTH;
        if (!whenIssuedIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += WhenIssuedIndicatorField.BYTE_LENGTH;
        if (!reportingPartyType.parse(data, cursor)) {
            return false;
        }
        cursor += ReportingPartyTypeField.BYTE_LENGTH;
        if (!contraPartyType.parse(data, cursor)) {
            return false;
        }
        cursor += ContraPartyTypeField.BYTE_LENGTH;
        if (!atsIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += AtsIndicatorField.BYTE_LENGTH;
        return allocations.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = quantityIndicator.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = remuneration.encode(data, cursor);
        cursor = specialPriceIndicator.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = asOfIndicator.encode(data, cursor);
        cursor = executionDatetime.encode(data, cursor);
        cursor = futureUse.encode(data, cursor);
        cursor = saleCondition3.encode(data, cursor);
        cursor = saleCondition4.encode(data, cursor);
        cursor = settlementDate.encode(data, cursor);
        cursor = yieldDirection.encode(data, cursor);
        cursor = yield.encode(data, cursor);
        cursor = whenIssuedIndicator.encode(data, cursor);
        cursor = reportingPartyType.encode(data, cursor);
        cursor = contraPartyType.encode(data, cursor);
        cursor = atsIndicator.encode(data, cursor);
        cursor = allocations.encode(data, cursor);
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
        executionDatetime.clear();
        settlementDate.clear();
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
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "QuantityIndicator" -> Optional.of(quantityIndicator);
            case "Quantity" -> Optional.of(quantity);
            case "Price" -> Optional.of(price);
            case "Remuneration" -> Optional.of(remuneration);
            case "SpecialPriceIndicator" -> Optional.of(specialPriceIndicator);
            case "Side" -> Optional.of(side);
            case "AsOfIndicator" -> Optional.of(asOfIndicator);
            case "FutureUse" -> Optional.of(futureUse);
            case "SaleCondition3" -> Optional.of(saleCondition3);
            case "SaleCondition4" -> Optional.of(saleCondition4);
            case "YieldDirection" -> Optional.of(yieldDirection);
            case "Yield" -> Optional.of(yield);
            case "WhenIssuedIndicator" -> Optional.of(whenIssuedIndicator);
            case "ReportingPartyType" -> Optional.of(reportingPartyType);
            case "ContraPartyType" -> Optional.of(contraPartyType);
            case "AtsIndicator" -> Optional.of(atsIndicator);
            case "Allocations" -> Optional.of(allocations);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof CorrectionTradeInformation message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof CorrectionTradeInformation message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
