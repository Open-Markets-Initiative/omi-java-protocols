package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Rebalance;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the BenchmarkMessage message from the Snapshot protocol.
 *
 * <p>
 * Benchmark
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BenchmarkMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Benchmark Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 149;

    /**
     * Where {@link #benchmarkName()} starts, from the message's start.
     */
    public static final int BENCHMARK_NAME_OFFSET = 0;

    /**
     * Where {@link #benchmarkDate()} starts, from the message's start.
     */
    public static final int BENCHMARK_DATE_OFFSET = 40;

    /**
     * Where {@link #outstanding()} starts, from the message's start.
     */
    public static final int OUTSTANDING_OFFSET = 48;

    /**
     * Where {@link #integerAmount()} starts, from the message's start.
     */
    public static final int INTEGER_AMOUNT_OFFSET = 56;

    /**
     * Where {@link #decimalAmount()} starts, from the message's start.
     */
    public static final int DECIMAL_AMOUNT_OFFSET = 64;

    /**
     * Where {@link #benchmarkValue()} starts, from the message's start.
     */
    public static final int BENCHMARK_VALUE_OFFSET = 68;

    /**
     * The decimal places of {@link #benchmarkValue()}: its raw integer is the value times ten to this power.
     */
    public static final int BENCHMARK_VALUE_DECIMALS = 8;

    /**
     * Where {@link #indices()} starts, from the message's start.
     */
    public static final int INDICES_OFFSET = 76;

    /**
     * The decimal places of {@link #indices()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICES_DECIMALS = 8;

    /**
     * Where {@link #rebalance()} starts, from the message's start.
     */
    public static final int REBALANCE_OFFSET = 84;

    /**
     * Where {@link #dailyPerformance()} starts, from the message's start.
     */
    public static final int DAILY_PERFORMANCE_OFFSET = 85;

    /**
     * The decimal places of {@link #dailyPerformance()}: its raw integer is the value times ten to this power.
     */
    public static final int DAILY_PERFORMANCE_DECIMALS = 8;

    /**
     * Where {@link #annualPerformance()} starts, from the message's start.
     */
    public static final int ANNUAL_PERFORMANCE_OFFSET = 93;

    /**
     * The decimal places of {@link #annualPerformance()}: its raw integer is the value times ten to this power.
     */
    public static final int ANNUAL_PERFORMANCE_DECIMALS = 8;

    /**
     * Where {@link #monthlyPerformance()} starts, from the message's start.
     */
    public static final int MONTHLY_PERFORMANCE_OFFSET = 101;

    /**
     * The decimal places of {@link #monthlyPerformance()}: its raw integer is the value times ten to this power.
     */
    public static final int MONTHLY_PERFORMANCE_DECIMALS = 8;

    /**
     * Where {@link #last12MonthsPerformance()} starts, from the message's start.
     */
    public static final int LAST_12_MONTHS_PERFORMANCE_OFFSET = 109;

    /**
     * The decimal places of {@link #last12MonthsPerformance()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_12_MONTHS_PERFORMANCE_DECIMALS = 8;

    /**
     * Where {@link #_24HoursDailyPerformance()} starts, from the message's start.
     */
    public static final int _24_HOURS_DAILY_PERFORMANCE_OFFSET = 117;

    /**
     * The decimal places of {@link #_24HoursDailyPerformance()}: its raw integer is the value times ten to this power.
     */
    public static final int _24_HOURS_DAILY_PERFORMANCE_DECIMALS = 8;

    /**
     * Where {@link #_24HoursAnnualPerformance()} starts, from the message's start.
     */
    public static final int _24_HOURS_ANNUAL_PERFORMANCE_OFFSET = 125;

    /**
     * The decimal places of {@link #_24HoursAnnualPerformance()}: its raw integer is the value times ten to this power.
     */
    public static final int _24_HOURS_ANNUAL_PERFORMANCE_DECIMALS = 8;

    /**
     * Where {@link #_24HoursMonthlyPerformance()} starts, from the message's start.
     */
    public static final int _24_HOURS_MONTHLY_PERFORMANCE_OFFSET = 133;

    /**
     * The decimal places of {@link #_24HoursMonthlyPerformance()}: its raw integer is the value times ten to this power.
     */
    public static final int _24_HOURS_MONTHLY_PERFORMANCE_DECIMALS = 8;

    /**
     * Where {@link #last12Months24HoursPerformance()} starts, from the message's start.
     */
    public static final int LAST_12_MONTHS_24_HOURS_PERFORMANCE_OFFSET = 141;

    /**
     * The decimal places of {@link #last12Months24HoursPerformance()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_12_MONTHS_24_HOURS_PERFORMANCE_DECIMALS = 8;

    private final TextView benchmarkNameView = new TextView(40, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BenchmarkMessage() {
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
     * Benchmark Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView benchmarkName() {
        return benchmarkNameView.wrap(buffer, offset + BENCHMARK_NAME_OFFSET);
    }

    /**
     * Benchmark Date
     *
     * @return the value
     */
    public long benchmarkDate() {
        return Codec.getLongBE(buffer, offset + BENCHMARK_DATE_OFFSET);
    }

    /**
     * Sum of outstanding shares of all groups up to calculation date
     *
     * @return the value
     */
    public long outstanding() {
        return Codec.getLongBE(buffer, offset + OUTSTANDING_OFFSET);
    }

    /**
     * Integer amount of Circulation field
     *
     * @return the value
     */
    public long integerAmount() {
        return Codec.getLongBE(buffer, offset + INTEGER_AMOUNT_OFFSET);
    }

    /**
     * Decimal amount of Circulation field
     *
     * @return the value
     */
    public int decimalAmount() {
        return Codec.getIntBE(buffer, offset + DECIMAL_AMOUNT_OFFSET);
    }

    /**
     * Benchmark value at calculation date
     *
     * @return the raw integer, the value times ten to the power of BENCHMARK_VALUE_DECIMALS
     */
    public long benchmarkValue() {
        return Codec.getLongBE(buffer, offset + BENCHMARK_VALUE_OFFSET);
    }

    /**
     * Benchmark value 24 hours at calculation date
     *
     * @return the raw integer, the value times ten to the power of INDICES_DECIMALS
     */
    public long indices() {
        return Codec.getLongBE(buffer, offset + INDICES_OFFSET);
    }

    /**
     * "R" if benchmark was rebalanced in this calculation date, "N" otherwise
     *
     * @return the value, or null when the protocol declares none for {@link #rebalanceRaw()}
     */
    public Rebalance rebalance() {
        return Rebalance.get(rebalanceRaw());
    }

    /**
     * "R" if benchmark was rebalanced in this calculation date, "N" otherwise
     *
     * @return the value as it was sent
     */
    public char rebalanceRaw() {
        return (char) (buffer.getByte(offset + REBALANCE_OFFSET) & 0xFF);
    }

    /**
     * Daily Performance
     *
     * @return the raw integer, the value times ten to the power of DAILY_PERFORMANCE_DECIMALS
     */
    public long dailyPerformance() {
        return Codec.getLongBE(buffer, offset + DAILY_PERFORMANCE_OFFSET);
    }

    /**
     * Annual Performance
     *
     * @return the raw integer, the value times ten to the power of ANNUAL_PERFORMANCE_DECIMALS
     */
    public long annualPerformance() {
        return Codec.getLongBE(buffer, offset + ANNUAL_PERFORMANCE_OFFSET);
    }

    /**
     * Monthly Performance
     *
     * @return the raw integer, the value times ten to the power of MONTHLY_PERFORMANCE_DECIMALS
     */
    public long monthlyPerformance() {
        return Codec.getLongBE(buffer, offset + MONTHLY_PERFORMANCE_OFFSET);
    }

    /**
     * Last 12 Months Performance
     *
     * @return the raw integer, the value times ten to the power of LAST_12_MONTHS_PERFORMANCE_DECIMALS
     */
    public long last12MonthsPerformance() {
        return Codec.getLongBE(buffer, offset + LAST_12_MONTHS_PERFORMANCE_OFFSET);
    }

    /**
     * 24 Hours Daily Performance
     *
     * @return the raw integer, the value times ten to the power of _24_HOURS_DAILY_PERFORMANCE_DECIMALS
     */
    public long _24HoursDailyPerformance() {
        return Codec.getLongBE(buffer, offset + _24_HOURS_DAILY_PERFORMANCE_OFFSET);
    }

    /**
     * 24 Hours Annual Performance
     *
     * @return the raw integer, the value times ten to the power of _24_HOURS_ANNUAL_PERFORMANCE_DECIMALS
     */
    public long _24HoursAnnualPerformance() {
        return Codec.getLongBE(buffer, offset + _24_HOURS_ANNUAL_PERFORMANCE_OFFSET);
    }

    /**
     * 24 Hours Monthly Performance
     *
     * @return the raw integer, the value times ten to the power of _24_HOURS_MONTHLY_PERFORMANCE_DECIMALS
     */
    public long _24HoursMonthlyPerformance() {
        return Codec.getLongBE(buffer, offset + _24_HOURS_MONTHLY_PERFORMANCE_OFFSET);
    }

    /**
     * Last 12 Months 24 Hours Performance
     *
     * @return the raw integer, the value times ten to the power of LAST_12_MONTHS_24_HOURS_PERFORMANCE_DECIMALS
     */
    public long last12Months24HoursPerformance() {
        return Codec.getLongBE(buffer, offset + LAST_12_MONTHS_24_HOURS_PERFORMANCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("benchmarkName=").append(benchmarkName());
        builder.append(", benchmarkDate=").append(benchmarkDate());
        builder.append(", outstanding=").append(outstanding());
        builder.append(", integerAmount=").append(integerAmount());
        builder.append(", decimalAmount=").append(decimalAmount());
        builder.append(", benchmarkValue=").append(benchmarkValue());
        builder.append(", indices=").append(indices());
        Rebalance rebalance = rebalance();
        if (rebalance == null) {
            builder.append(", rebalance=").append(rebalanceRaw());
        }
        else {
            builder.append(", rebalance=").append(rebalance.name());
        }
        builder.append(", dailyPerformance=").append(dailyPerformance());
        builder.append(", annualPerformance=").append(annualPerformance());
        builder.append(", monthlyPerformance=").append(monthlyPerformance());
        builder.append(", last12MonthsPerformance=").append(last12MonthsPerformance());
        builder.append(", _24HoursDailyPerformance=").append(_24HoursDailyPerformance());
        builder.append(", _24HoursAnnualPerformance=").append(_24HoursAnnualPerformance());
        builder.append(", _24HoursMonthlyPerformance=").append(_24HoursMonthlyPerformance());
        builder.append(", last12Months24HoursPerformance=").append(last12Months24HoursPerformance());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
