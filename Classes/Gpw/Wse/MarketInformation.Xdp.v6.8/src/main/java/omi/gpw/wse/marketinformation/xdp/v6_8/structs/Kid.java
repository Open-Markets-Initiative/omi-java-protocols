package omi.gpw.wse.marketinformation.xdp.v6_8.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.HoldingPeriodField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.IsinCodeField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.KidIssueDateField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.KidTypeOfInstrumentField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.KidVersionField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.PriipKidUrlField;
import omi.gpw.wse.marketinformation.xdp.v6_8.fields.ValueAtRiskField;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.Field;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.GroupEntry;
import omi.gpw.wse.marketinformation.xdp.v6_8.types.PrintOptions;

/**
 * The Kid record a message holds.
 *
 * <p>Body Message for InternalMsgType field = 03, which informs about the selected values for PRIIPs key information for the given trading day and includes the link to the issuer's website</p>
 */
public final class Kid implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 220;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "Kid";

    /**
     * Treasury Bond Future ISIN Code
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Type of instrument / Categorization code
     */
    private final KidTypeOfInstrumentField kidTypeOfInstrument = new KidTypeOfInstrumentField();

    /**
     * Specifies the version of KID
     */
    private final KidVersionField kidVersion = new KidVersionField();

    /**
     * Date of creation and first publication of KID for given instrument / Issue date
     */
    private final KidIssueDateField kidIssueDate = new KidIssueDateField();

    /**
     * Value included in this field depends on the information delivered
     */
    private final ValueAtRiskField valueAtRisk = new ValueAtRiskField();

    /**
     * Specifies the PRIIPs recommended holding period
     */
    private final HoldingPeriodField holdingPeriod = new HoldingPeriodField();

    /**
     * Specifies the URL from which the KID can be retrieved, written PRIIP KID/url in the document
     */
    private final PriipKidUrlField priipKidUrl = new PriipKidUrlField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(isinCode, kidTypeOfInstrument, kidVersion, kidIssueDate, valueAtRisk, holdingPeriod, priipKidUrl);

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
     * Type of instrument / Categorization code
     *
     * @return the KidTypeOfInstrument field
     */
    public KidTypeOfInstrumentField kidTypeOfInstrument() {
        return kidTypeOfInstrument;
    }

    /**
     * Specifies the version of KID
     *
     * @return the KidVersion field
     */
    public KidVersionField kidVersion() {
        return kidVersion;
    }

    /**
     * Date of creation and first publication of KID for given instrument / Issue date
     *
     * @return the KidIssueDate field
     */
    public KidIssueDateField kidIssueDate() {
        return kidIssueDate;
    }

    /**
     * Value included in this field depends on the information delivered
     *
     * @return the ValueAtRisk field
     */
    public ValueAtRiskField valueAtRisk() {
        return valueAtRisk;
    }

    /**
     * Specifies the PRIIPs recommended holding period
     *
     * @return the HoldingPeriod field
     */
    public HoldingPeriodField holdingPeriod() {
        return holdingPeriod;
    }

    /**
     * Specifies the URL from which the KID can be retrieved, written PRIIP KID/url in the document
     *
     * @return the PriipKidUrl field
     */
    public PriipKidUrlField priipKidUrl() {
        return priipKidUrl;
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
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!kidTypeOfInstrument.parse(data, cursor)) {
            return false;
        }
        cursor += KidTypeOfInstrumentField.BYTE_LENGTH;
        if (!kidVersion.parse(data, cursor)) {
            return false;
        }
        cursor += KidVersionField.BYTE_LENGTH;
        if (!kidIssueDate.parse(data, cursor)) {
            return false;
        }
        cursor += KidIssueDateField.BYTE_LENGTH;
        if (!valueAtRisk.parse(data, cursor)) {
            return false;
        }
        cursor += ValueAtRiskField.BYTE_LENGTH;
        if (!holdingPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += HoldingPeriodField.BYTE_LENGTH;
        return priipKidUrl.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = isinCode.encode(data, cursor);
        cursor = kidTypeOfInstrument.encode(data, cursor);
        cursor = kidVersion.encode(data, cursor);
        cursor = kidIssueDate.encode(data, cursor);
        cursor = valueAtRisk.encode(data, cursor);
        cursor = holdingPeriod.encode(data, cursor);
        cursor = priipKidUrl.encode(data, cursor);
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
            case "KidTypeOfInstrument" -> Optional.of(kidTypeOfInstrument);
            case "KidVersion" -> Optional.of(kidVersion);
            case "KidIssueDate" -> Optional.of(kidIssueDate);
            case "ValueAtRisk" -> Optional.of(valueAtRisk);
            case "HoldingPeriod" -> Optional.of(holdingPeriod);
            case "PriipKidUrl" -> Optional.of(priipKidUrl);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof Kid message)) {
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
        if (!(other instanceof Kid message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
