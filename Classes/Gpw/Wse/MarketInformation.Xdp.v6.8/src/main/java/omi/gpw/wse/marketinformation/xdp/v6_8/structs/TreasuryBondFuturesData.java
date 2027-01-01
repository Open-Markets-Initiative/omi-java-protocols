package omi.gpw.wse.marketinformation.xdp.v6_8.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.ConversionCoefficientFactor1Field;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.ConversionCoefficientFactor2Field;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.ConversionCoefficientFactor3Field;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.ConversionCoefficientFactor4Field;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.ConversionCoefficientFactor5Field;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.DateOfFirstQuotationField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.IsinCodeField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.ShortNameField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.StartDateField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.TreasuryBond1IsinCodeField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.TreasuryBond2IsinCodeField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.TreasuryBond3IsinCodeField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.TreasuryBond4IsinCodeField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.TreasuryBond5IsinCodeField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.UnderlyingIsinCodeField;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.Field;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.GroupEntry;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.PrintOptions;

/**
 * The TreasuryBondFuturesData record a message holds.
 *
 * <p>Body Message for InternalMsgType = 02, which informs about the structure of the basket of treasury bonds for a given bond future for the next trading day</p>
 */
public final class TreasuryBondFuturesData implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 220;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "TreasuryBondFuturesData";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 161, 59 };

    /**
     * Treasury Bond Future ISIN Code
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Date of first quotation of given futures indicated in field ISIN Code
     */
    private final DateOfFirstQuotationField dateOfFirstQuotation = new DateOfFirstQuotationField();

    /**
     * Treasury Bond Future short name
     */
    private final ShortNameField shortName = new ShortNameField();

    /**
     * Start date
     */
    private final StartDateField startDate = new StartDateField();

    /**
     * Gives the ISIN Code of a warrant or a derivatives instrument
     */
    private final UnderlyingIsinCodeField underlyingIsinCode = new UnderlyingIsinCodeField();

    /**
     * ISIN Code of (1) Treasury Bond series included in the bond basket
     */
    private final TreasuryBond1IsinCodeField treasuryBond1IsinCode = new TreasuryBond1IsinCodeField();

    /**
     * Conversion coefficient value for (1) Treasury Bonds series, a numeric value with a fixed decimal places of 6
     */
    private final ConversionCoefficientFactor1Field conversionCoefficientFactor1 = new ConversionCoefficientFactor1Field();

    /**
     * ISIN Code of (2) Treasury Bond series included in the bond basket
     */
    private final TreasuryBond2IsinCodeField treasuryBond2IsinCode = new TreasuryBond2IsinCodeField();

    /**
     * Conversion coefficient value for (2) Treasury Bonds series, a numeric value with a fixed decimal places of 6
     */
    private final ConversionCoefficientFactor2Field conversionCoefficientFactor2 = new ConversionCoefficientFactor2Field();

    /**
     * ISIN Code of (3) Treasury Bond series included in the bond basket
     */
    private final TreasuryBond3IsinCodeField treasuryBond3IsinCode = new TreasuryBond3IsinCodeField();

    /**
     * Conversion coefficient value for (3) Treasury Bonds series, a numeric value with a fixed decimal places of 6
     */
    private final ConversionCoefficientFactor3Field conversionCoefficientFactor3 = new ConversionCoefficientFactor3Field();

    /**
     * ISIN Code of (4) Treasury Bond series included in the bond basket
     */
    private final TreasuryBond4IsinCodeField treasuryBond4IsinCode = new TreasuryBond4IsinCodeField();

    /**
     * Conversion coefficient value for (4) Treasury Bonds series, a numeric value with a fixed decimal places of 6
     */
    private final ConversionCoefficientFactor4Field conversionCoefficientFactor4 = new ConversionCoefficientFactor4Field();

    /**
     * ISIN Code of (5) Treasury Bond series included in the bond basket
     */
    private final TreasuryBond5IsinCodeField treasuryBond5IsinCode = new TreasuryBond5IsinCodeField();

    /**
     * Conversion coefficient value for (5) Treasury Bonds series, a numeric value with a fixed decimal places of 6
     */
    private final ConversionCoefficientFactor5Field conversionCoefficientFactor5 = new ConversionCoefficientFactor5Field();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(isinCode, dateOfFirstQuotation, shortName, startDate, underlyingIsinCode, treasuryBond1IsinCode, conversionCoefficientFactor1, treasuryBond2IsinCode, conversionCoefficientFactor2, treasuryBond3IsinCode, conversionCoefficientFactor3, treasuryBond4IsinCode, conversionCoefficientFactor4, treasuryBond5IsinCode, conversionCoefficientFactor5);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Treasury Bond Future ISIN Code
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * Date of first quotation of given futures indicated in field ISIN Code
     *
     * @return the DateOfFirstQuotation field
     */
    public DateOfFirstQuotationField dateOfFirstQuotation() {
        return dateOfFirstQuotation;
    }

    /**
     * Treasury Bond Future short name
     *
     * @return the ShortName field
     */
    public ShortNameField shortName() {
        return shortName;
    }

    /**
     * Start date
     *
     * @return the StartDate field
     */
    public StartDateField startDate() {
        return startDate;
    }

    /**
     * Gives the ISIN Code of a warrant or a derivatives instrument
     *
     * @return the UnderlyingIsinCode field
     */
    public UnderlyingIsinCodeField underlyingIsinCode() {
        return underlyingIsinCode;
    }

    /**
     * ISIN Code of (1) Treasury Bond series included in the bond basket
     *
     * @return the TreasuryBond1IsinCode field
     */
    public TreasuryBond1IsinCodeField treasuryBond1IsinCode() {
        return treasuryBond1IsinCode;
    }

    /**
     * Conversion coefficient value for (1) Treasury Bonds series, a numeric value with a fixed decimal places of 6
     *
     * @return the ConversionCoefficientFactor1 field
     */
    public ConversionCoefficientFactor1Field conversionCoefficientFactor1() {
        return conversionCoefficientFactor1;
    }

    /**
     * ISIN Code of (2) Treasury Bond series included in the bond basket
     *
     * @return the TreasuryBond2IsinCode field
     */
    public TreasuryBond2IsinCodeField treasuryBond2IsinCode() {
        return treasuryBond2IsinCode;
    }

    /**
     * Conversion coefficient value for (2) Treasury Bonds series, a numeric value with a fixed decimal places of 6
     *
     * @return the ConversionCoefficientFactor2 field
     */
    public ConversionCoefficientFactor2Field conversionCoefficientFactor2() {
        return conversionCoefficientFactor2;
    }

    /**
     * ISIN Code of (3) Treasury Bond series included in the bond basket
     *
     * @return the TreasuryBond3IsinCode field
     */
    public TreasuryBond3IsinCodeField treasuryBond3IsinCode() {
        return treasuryBond3IsinCode;
    }

    /**
     * Conversion coefficient value for (3) Treasury Bonds series, a numeric value with a fixed decimal places of 6
     *
     * @return the ConversionCoefficientFactor3 field
     */
    public ConversionCoefficientFactor3Field conversionCoefficientFactor3() {
        return conversionCoefficientFactor3;
    }

    /**
     * ISIN Code of (4) Treasury Bond series included in the bond basket
     *
     * @return the TreasuryBond4IsinCode field
     */
    public TreasuryBond4IsinCodeField treasuryBond4IsinCode() {
        return treasuryBond4IsinCode;
    }

    /**
     * Conversion coefficient value for (4) Treasury Bonds series, a numeric value with a fixed decimal places of 6
     *
     * @return the ConversionCoefficientFactor4 field
     */
    public ConversionCoefficientFactor4Field conversionCoefficientFactor4() {
        return conversionCoefficientFactor4;
    }

    /**
     * ISIN Code of (5) Treasury Bond series included in the bond basket
     *
     * @return the TreasuryBond5IsinCode field
     */
    public TreasuryBond5IsinCodeField treasuryBond5IsinCode() {
        return treasuryBond5IsinCode;
    }

    /**
     * Conversion coefficient value for (5) Treasury Bonds series, a numeric value with a fixed decimal places of 6
     *
     * @return the ConversionCoefficientFactor5 field
     */
    public ConversionCoefficientFactor5Field conversionCoefficientFactor5() {
        return conversionCoefficientFactor5;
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
        return PADDING.clone();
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
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!dateOfFirstQuotation.parse(data, cursor)) {
            return false;
        }
        cursor += DateOfFirstQuotationField.BYTE_LENGTH;
        if (!shortName.parse(data, cursor)) {
            return false;
        }
        cursor += ShortNameField.BYTE_LENGTH;
        if (!startDate.parse(data, cursor)) {
            return false;
        }
        cursor += StartDateField.BYTE_LENGTH;
        if (!underlyingIsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingIsinCodeField.BYTE_LENGTH;
        if (!treasuryBond1IsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += TreasuryBond1IsinCodeField.BYTE_LENGTH;
        if (!conversionCoefficientFactor1.parse(data, cursor)) {
            return false;
        }
        cursor += ConversionCoefficientFactor1Field.BYTE_LENGTH;
        if (!treasuryBond2IsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += TreasuryBond2IsinCodeField.BYTE_LENGTH;
        if (!conversionCoefficientFactor2.parse(data, cursor)) {
            return false;
        }
        cursor += ConversionCoefficientFactor2Field.BYTE_LENGTH;
        if (!treasuryBond3IsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += TreasuryBond3IsinCodeField.BYTE_LENGTH;
        if (!conversionCoefficientFactor3.parse(data, cursor)) {
            return false;
        }
        cursor += ConversionCoefficientFactor3Field.BYTE_LENGTH;
        if (!treasuryBond4IsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += TreasuryBond4IsinCodeField.BYTE_LENGTH;
        if (!conversionCoefficientFactor4.parse(data, cursor)) {
            return false;
        }
        cursor += ConversionCoefficientFactor4Field.BYTE_LENGTH;
        if (!treasuryBond5IsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += TreasuryBond5IsinCodeField.BYTE_LENGTH;
        if (!conversionCoefficientFactor5.parse(data, cursor)) {
            return false;
        }
        cursor += ConversionCoefficientFactor5Field.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = isinCode.encode(data, cursor);
        cursor = dateOfFirstQuotation.encode(data, cursor);
        cursor = shortName.encode(data, cursor);
        cursor = startDate.encode(data, cursor);
        cursor = underlyingIsinCode.encode(data, cursor);
        cursor = treasuryBond1IsinCode.encode(data, cursor);
        cursor = conversionCoefficientFactor1.encode(data, cursor);
        cursor = treasuryBond2IsinCode.encode(data, cursor);
        cursor = conversionCoefficientFactor2.encode(data, cursor);
        cursor = treasuryBond3IsinCode.encode(data, cursor);
        cursor = conversionCoefficientFactor3.encode(data, cursor);
        cursor = treasuryBond4IsinCode.encode(data, cursor);
        cursor = conversionCoefficientFactor4.encode(data, cursor);
        cursor = treasuryBond5IsinCode.encode(data, cursor);
        cursor = conversionCoefficientFactor5.encode(data, cursor);
        if (buffer != null && buffer.length >= 220) {
            System.arraycopy(buffer, 161, data, cursor, 59); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 59, (byte) 0); // padding
        }
        cursor += 59;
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
            case "IsinCode" -> Optional.of(isinCode);
            case "DateOfFirstQuotation" -> Optional.of(dateOfFirstQuotation);
            case "ShortName" -> Optional.of(shortName);
            case "StartDate" -> Optional.of(startDate);
            case "UnderlyingIsinCode" -> Optional.of(underlyingIsinCode);
            case "TreasuryBond1IsinCode" -> Optional.of(treasuryBond1IsinCode);
            case "ConversionCoefficientFactor1" -> Optional.of(conversionCoefficientFactor1);
            case "TreasuryBond2IsinCode" -> Optional.of(treasuryBond2IsinCode);
            case "ConversionCoefficientFactor2" -> Optional.of(conversionCoefficientFactor2);
            case "TreasuryBond3IsinCode" -> Optional.of(treasuryBond3IsinCode);
            case "ConversionCoefficientFactor3" -> Optional.of(conversionCoefficientFactor3);
            case "TreasuryBond4IsinCode" -> Optional.of(treasuryBond4IsinCode);
            case "ConversionCoefficientFactor4" -> Optional.of(conversionCoefficientFactor4);
            case "TreasuryBond5IsinCode" -> Optional.of(treasuryBond5IsinCode);
            case "ConversionCoefficientFactor5" -> Optional.of(conversionCoefficientFactor5);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof TreasuryBondFuturesData message)) {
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
        if (!(other instanceof TreasuryBondFuturesData message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
