package omi.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.AnnualPerformanceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.BenchmarkDateField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.BenchmarkNameField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.BenchmarkValueField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.DailyPerformanceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.DecimalAmountField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.IndicesField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.IntegerAmountField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.Last12Months24HoursPerformanceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.Last12MonthsPerformanceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.MonthlyPerformanceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.OutstandingField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields.RebalanceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields._24HoursAnnualPerformanceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields._24HoursDailyPerformanceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.fields._24HoursMonthlyPerformanceField;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.snapshot.intra.v1_1.types.PrintOptions;

/**
 * Represents the BenchmarkMessage message from the Snapshot protocol.
 *
 * <p>Benchmark</p>
 */
public final class BenchmarkMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 149;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Benchmark Message";

    /**
     * Benchmark Name
     */
    private final BenchmarkNameField benchmarkName = new BenchmarkNameField();

    /**
     * Benchmark Date
     */
    private final BenchmarkDateField benchmarkDate = new BenchmarkDateField();

    /**
     * Sum of outstanding shares of all groups up to calculation date
     */
    private final OutstandingField outstanding = new OutstandingField();

    /**
     * Integer amount of Circulation field
     */
    private final IntegerAmountField integerAmount = new IntegerAmountField();

    /**
     * Decimal amount of Circulation field
     */
    private final DecimalAmountField decimalAmount = new DecimalAmountField();

    /**
     * Benchmark value at calculation date
     */
    private final BenchmarkValueField benchmarkValue = new BenchmarkValueField();

    /**
     * Benchmark value 24 hours at calculation date
     */
    private final IndicesField indices = new IndicesField();

    /**
     * "R" if benchmark was rebalanced in this calculation date, "N" otherwise
     */
    private final RebalanceField rebalance = new RebalanceField();

    /**
     * Daily Performance
     */
    private final DailyPerformanceField dailyPerformance = new DailyPerformanceField();

    /**
     * Annual Performance
     */
    private final AnnualPerformanceField annualPerformance = new AnnualPerformanceField();

    /**
     * Monthly Performance
     */
    private final MonthlyPerformanceField monthlyPerformance = new MonthlyPerformanceField();

    /**
     * Last 12 Months Performance
     */
    private final Last12MonthsPerformanceField last12MonthsPerformance = new Last12MonthsPerformanceField();

    /**
     * 24 Hours Daily Performance
     */
    private final _24HoursDailyPerformanceField _24HoursDailyPerformance = new _24HoursDailyPerformanceField();

    /**
     * 24 Hours Annual Performance
     */
    private final _24HoursAnnualPerformanceField _24HoursAnnualPerformance = new _24HoursAnnualPerformanceField();

    /**
     * 24 Hours Monthly Performance
     */
    private final _24HoursMonthlyPerformanceField _24HoursMonthlyPerformance = new _24HoursMonthlyPerformanceField();

    /**
     * Last 12 Months 24 Hours Performance
     */
    private final Last12Months24HoursPerformanceField last12Months24HoursPerformance = new Last12Months24HoursPerformanceField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(benchmarkName, benchmarkDate, outstanding, integerAmount, decimalAmount, benchmarkValue, indices, rebalance, dailyPerformance, annualPerformance, monthlyPerformance, last12MonthsPerformance, _24HoursDailyPerformance, _24HoursAnnualPerformance, _24HoursMonthlyPerformance, last12Months24HoursPerformance);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Benchmark Name
     *
     * @return the BenchmarkName field
     */
    public BenchmarkNameField benchmarkName() {
        return benchmarkName;
    }

    /**
     * Benchmark Date
     *
     * @return the BenchmarkDate field
     */
    public BenchmarkDateField benchmarkDate() {
        return benchmarkDate;
    }

    /**
     * Sum of outstanding shares of all groups up to calculation date
     *
     * @return the Outstanding field
     */
    public OutstandingField outstanding() {
        return outstanding;
    }

    /**
     * Integer amount of Circulation field
     *
     * @return the IntegerAmount field
     */
    public IntegerAmountField integerAmount() {
        return integerAmount;
    }

    /**
     * Decimal amount of Circulation field
     *
     * @return the DecimalAmount field
     */
    public DecimalAmountField decimalAmount() {
        return decimalAmount;
    }

    /**
     * Benchmark value at calculation date
     *
     * @return the BenchmarkValue field
     */
    public BenchmarkValueField benchmarkValue() {
        return benchmarkValue;
    }

    /**
     * Benchmark value 24 hours at calculation date
     *
     * @return the Indices field
     */
    public IndicesField indices() {
        return indices;
    }

    /**
     * "R" if benchmark was rebalanced in this calculation date, "N" otherwise
     *
     * @return the Rebalance field
     */
    public RebalanceField rebalance() {
        return rebalance;
    }

    /**
     * Daily Performance
     *
     * @return the DailyPerformance field
     */
    public DailyPerformanceField dailyPerformance() {
        return dailyPerformance;
    }

    /**
     * Annual Performance
     *
     * @return the AnnualPerformance field
     */
    public AnnualPerformanceField annualPerformance() {
        return annualPerformance;
    }

    /**
     * Monthly Performance
     *
     * @return the MonthlyPerformance field
     */
    public MonthlyPerformanceField monthlyPerformance() {
        return monthlyPerformance;
    }

    /**
     * Last 12 Months Performance
     *
     * @return the Last12MonthsPerformance field
     */
    public Last12MonthsPerformanceField last12MonthsPerformance() {
        return last12MonthsPerformance;
    }

    /**
     * 24 Hours Daily Performance
     *
     * @return the _24HoursDailyPerformance field
     */
    public _24HoursDailyPerformanceField _24HoursDailyPerformance() {
        return _24HoursDailyPerformance;
    }

    /**
     * 24 Hours Annual Performance
     *
     * @return the _24HoursAnnualPerformance field
     */
    public _24HoursAnnualPerformanceField _24HoursAnnualPerformance() {
        return _24HoursAnnualPerformance;
    }

    /**
     * 24 Hours Monthly Performance
     *
     * @return the _24HoursMonthlyPerformance field
     */
    public _24HoursMonthlyPerformanceField _24HoursMonthlyPerformance() {
        return _24HoursMonthlyPerformance;
    }

    /**
     * Last 12 Months 24 Hours Performance
     *
     * @return the Last12Months24HoursPerformance field
     */
    public Last12Months24HoursPerformanceField last12Months24HoursPerformance() {
        return last12Months24HoursPerformance;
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
        if (!benchmarkName.parse(data, cursor)) {
            return false;
        }
        cursor += BenchmarkNameField.BYTE_LENGTH;
        if (!benchmarkDate.parse(data, cursor)) {
            return false;
        }
        cursor += BenchmarkDateField.BYTE_LENGTH;
        if (!outstanding.parse(data, cursor)) {
            return false;
        }
        cursor += OutstandingField.BYTE_LENGTH;
        if (!integerAmount.parse(data, cursor)) {
            return false;
        }
        cursor += IntegerAmountField.BYTE_LENGTH;
        if (!decimalAmount.parse(data, cursor)) {
            return false;
        }
        cursor += DecimalAmountField.BYTE_LENGTH;
        if (!benchmarkValue.parse(data, cursor)) {
            return false;
        }
        cursor += BenchmarkValueField.BYTE_LENGTH;
        if (!indices.parse(data, cursor)) {
            return false;
        }
        cursor += IndicesField.BYTE_LENGTH;
        if (!rebalance.parse(data, cursor)) {
            return false;
        }
        cursor += RebalanceField.BYTE_LENGTH;
        if (!dailyPerformance.parse(data, cursor)) {
            return false;
        }
        cursor += DailyPerformanceField.BYTE_LENGTH;
        if (!annualPerformance.parse(data, cursor)) {
            return false;
        }
        cursor += AnnualPerformanceField.BYTE_LENGTH;
        if (!monthlyPerformance.parse(data, cursor)) {
            return false;
        }
        cursor += MonthlyPerformanceField.BYTE_LENGTH;
        if (!last12MonthsPerformance.parse(data, cursor)) {
            return false;
        }
        cursor += Last12MonthsPerformanceField.BYTE_LENGTH;
        if (!_24HoursDailyPerformance.parse(data, cursor)) {
            return false;
        }
        cursor += _24HoursDailyPerformanceField.BYTE_LENGTH;
        if (!_24HoursAnnualPerformance.parse(data, cursor)) {
            return false;
        }
        cursor += _24HoursAnnualPerformanceField.BYTE_LENGTH;
        if (!_24HoursMonthlyPerformance.parse(data, cursor)) {
            return false;
        }
        cursor += _24HoursMonthlyPerformanceField.BYTE_LENGTH;
        return last12Months24HoursPerformance.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = benchmarkName.encode(data, cursor);
        cursor = benchmarkDate.encode(data, cursor);
        cursor = outstanding.encode(data, cursor);
        cursor = integerAmount.encode(data, cursor);
        cursor = decimalAmount.encode(data, cursor);
        cursor = benchmarkValue.encode(data, cursor);
        cursor = indices.encode(data, cursor);
        cursor = rebalance.encode(data, cursor);
        cursor = dailyPerformance.encode(data, cursor);
        cursor = annualPerformance.encode(data, cursor);
        cursor = monthlyPerformance.encode(data, cursor);
        cursor = last12MonthsPerformance.encode(data, cursor);
        cursor = _24HoursDailyPerformance.encode(data, cursor);
        cursor = _24HoursAnnualPerformance.encode(data, cursor);
        cursor = _24HoursMonthlyPerformance.encode(data, cursor);
        cursor = last12Months24HoursPerformance.encode(data, cursor);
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
            case "BenchmarkName" -> Optional.of(benchmarkName);
            case "BenchmarkDate" -> Optional.of(benchmarkDate);
            case "Outstanding" -> Optional.of(outstanding);
            case "IntegerAmount" -> Optional.of(integerAmount);
            case "DecimalAmount" -> Optional.of(decimalAmount);
            case "BenchmarkValue" -> Optional.of(benchmarkValue);
            case "Indices" -> Optional.of(indices);
            case "Rebalance" -> Optional.of(rebalance);
            case "DailyPerformance" -> Optional.of(dailyPerformance);
            case "AnnualPerformance" -> Optional.of(annualPerformance);
            case "MonthlyPerformance" -> Optional.of(monthlyPerformance);
            case "Last12MonthsPerformance" -> Optional.of(last12MonthsPerformance);
            case "_24HoursDailyPerformance" -> Optional.of(_24HoursDailyPerformance);
            case "_24HoursAnnualPerformance" -> Optional.of(_24HoursAnnualPerformance);
            case "_24HoursMonthlyPerformance" -> Optional.of(_24HoursMonthlyPerformance);
            case "Last12Months24HoursPerformance" -> Optional.of(last12Months24HoursPerformance);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BenchmarkMessage message)) {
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
        if (!(other instanceof BenchmarkMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
