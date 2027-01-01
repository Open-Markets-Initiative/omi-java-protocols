package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.BrokerNameField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.BrokerNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.OrgScopeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.ReportDateField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.TraderNameField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.TraderNumberField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.UserTypeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.GroupEntry;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.PrintOptions;

/**
 * The SpreadReportHeaderBody record a message holds.
 *
 * <p>Spread Report Header Body</p>
 */
public final class SpreadReportHeaderBody implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 67;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "SpreadReportHeaderBody";

    /**
     * Reserved for future use
     */
    private final OrgScopeField orgScope = new OrgScopeField();

    /**
     * Date of the report
     */
    private final ReportDateField reportDate = new ReportDateField();

    /**
     * Type of the user
     */
    private final UserTypeField userType = new UserTypeField();

    /**
     * Trading member Id
     */
    private final BrokerNumberField brokerNumber = new BrokerNumberField();

    /**
     * Name of the trading member
     */
    private final BrokerNameField brokerName = new BrokerNameField();

    /**
     * User Id that entered the order
     */
    private final TraderNumberField traderNumber = new TraderNumberField();

    /**
     * Name of the trader
     */
    private final TraderNameField traderName = new TraderNameField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(orgScope, reportDate, userType, brokerNumber, brokerName, traderNumber, traderName);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Reserved for future use
     *
     * @return the OrgScope field
     */
    public OrgScopeField orgScope() {
        return orgScope;
    }

    /**
     * Date of the report
     *
     * @return the ReportDate field
     */
    public ReportDateField reportDate() {
        return reportDate;
    }

    /**
     * Type of the user
     *
     * @return the UserType field
     */
    public UserTypeField userType() {
        return userType;
    }

    /**
     * Trading member Id
     *
     * @return the BrokerNumber field
     */
    public BrokerNumberField brokerNumber() {
        return brokerNumber;
    }

    /**
     * Name of the trading member
     *
     * @return the BrokerName field
     */
    public BrokerNameField brokerName() {
        return brokerName;
    }

    /**
     * User Id that entered the order
     *
     * @return the TraderNumber field
     */
    public TraderNumberField traderNumber() {
        return traderNumber;
    }

    /**
     * Name of the trader
     *
     * @return the TraderName field
     */
    public TraderNameField traderName() {
        return traderName;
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
        if (!orgScope.parse(data, cursor)) {
            return false;
        }
        cursor += OrgScopeField.BYTE_LENGTH;
        if (!reportDate.parse(data, cursor)) {
            return false;
        }
        cursor += ReportDateField.BYTE_LENGTH;
        if (!userType.parse(data, cursor)) {
            return false;
        }
        cursor += UserTypeField.BYTE_LENGTH;
        if (!brokerNumber.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerNumberField.BYTE_LENGTH;
        if (!brokerName.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerNameField.BYTE_LENGTH;
        if (!traderNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TraderNumberField.BYTE_LENGTH;
        return traderName.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orgScope.encode(data, cursor);
        cursor = reportDate.encode(data, cursor);
        cursor = userType.encode(data, cursor);
        cursor = brokerNumber.encode(data, cursor);
        cursor = brokerName.encode(data, cursor);
        cursor = traderNumber.encode(data, cursor);
        cursor = traderName.encode(data, cursor);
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
            case "OrgScope" -> Optional.of(orgScope);
            case "ReportDate" -> Optional.of(reportDate);
            case "UserType" -> Optional.of(userType);
            case "BrokerNumber" -> Optional.of(brokerNumber);
            case "BrokerName" -> Optional.of(brokerName);
            case "TraderNumber" -> Optional.of(traderNumber);
            case "TraderName" -> Optional.of(traderName);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof SpreadReportHeaderBody message)) {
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
        if (!(other instanceof SpreadReportHeaderBody message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
