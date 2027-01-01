package omi.flyweights.cboe.cboeeurope.latencyfeed.pitch.v1_4.messages.application;

import omi.flyweights.cboe.cboeeurope.latencyfeed.pitch.v1_4.enums.MeasurementType;
import omi.flyweights.cboe.cboeeurope.latencyfeed.pitch.v1_4.types.Codec;
import omi.flyweights.cboe.cboeeurope.latencyfeed.pitch.v1_4.types.Flyweight;
import omi.flyweights.cboe.cboeeurope.latencyfeed.pitch.v1_4.types.Message;

/**
 * Represents the LatencyStatMessage message from the LatencyFeed protocol.
 *
 * <p>
 * A Latency Stat Message demonstrates performance for a specific Matching Engine unit for a specific timeframe
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LatencyStatMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Latency Stat Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 110;

    /**
     * Where {@link #measurementType()} starts, from the message's start.
     */
    public static final int MEASUREMENT_TYPE_OFFSET = 0;

    /**
     * Where {@link #matchingUnit()} starts, from the message's start.
     */
    public static final int MATCHING_UNIT_OFFSET = 1;

    /**
     * Where {@link #beginTime()} starts, from the message's start.
     */
    public static final int BEGIN_TIME_OFFSET = 2;

    /**
     * Where {@link #endTime()} starts, from the message's start.
     */
    public static final int END_TIME_OFFSET = 6;

    /**
     * Where {@link #count()} starts, from the message's start.
     */
    public static final int COUNT_OFFSET = 10;

    /**
     * Where {@link #minimum()} starts, from the message's start.
     */
    public static final int MINIMUM_OFFSET = 14;

    /**
     * Where {@link #maximum()} starts, from the message's start.
     */
    public static final int MAXIMUM_OFFSET = 22;

    /**
     * Where {@link #average()} starts, from the message's start.
     */
    public static final int AVERAGE_OFFSET = 30;

    /**
     * Where {@link #standardDeviation()} starts, from the message's start.
     */
    public static final int STANDARD_DEVIATION_OFFSET = 38;

    /**
     * Where {@link #mode()} starts, from the message's start.
     */
    public static final int MODE_OFFSET = 46;

    /**
     * Where {@link #percentile99Point()} starts, from the message's start.
     */
    public static final int PERCENTILE_99_POINT_OFFSET = 54;

    /**
     * Where {@link #percentile99()} starts, from the message's start.
     */
    public static final int PERCENTILE_99_OFFSET = 62;

    /**
     * Where {@link #percentile95()} starts, from the message's start.
     */
    public static final int PERCENTILE_95_OFFSET = 70;

    /**
     * Where {@link #percentile90()} starts, from the message's start.
     */
    public static final int PERCENTILE_90_OFFSET = 78;

    /**
     * Where {@link #percentile75()} starts, from the message's start.
     */
    public static final int PERCENTILE_75_OFFSET = 86;

    /**
     * Where {@link #percentile50()} starts, from the message's start.
     */
    public static final int PERCENTILE_50_OFFSET = 94;

    /**
     * Where {@link #percentile25()} starts, from the message's start.
     */
    public static final int PERCENTILE_25_OFFSET = 102;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LatencyStatMessage() {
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
     * 0 (zero) = Order to Quote
     *
     * @return the value, or null when the protocol declares none for {@link #measurementTypeRaw()}
     */
    public MeasurementType measurementType() {
        return MeasurementType.get(measurementTypeRaw());
    }

    /**
     * 0 (zero) = Order to Quote
     *
     * @return the value as it was sent
     */
    public short measurementTypeRaw() {
        return (short) (buffer.getByte(offset + MEASUREMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Refer to the Multicast PITCH specification for Matching Unit mappings
     *
     * @return the value
     */
    public short matchingUnit() {
        return (short) (buffer.getByte(offset + MATCHING_UNIT_OFFSET) & 0xFF);
    }

    /**
     * Number of milliseconds from midnight (London time)
     *
     * @return the value
     */
    public long beginTime() {
        return Codec.getIntLE(buffer, offset + BEGIN_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of milliseconds from midnight (London time)
     *
     * @return the value
     */
    public long endTime() {
        return Codec.getIntLE(buffer, offset + END_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Count of orders used in calculation of all other metrics from Begin Time to End Time
     *
     * @return the value
     */
    public long count() {
        return Codec.getIntLE(buffer, offset + COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum order processing latency (seconds) from Begin Time to End Time
     *
     * @return the value
     */
    public double minimum() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + MINIMUM_OFFSET));
    }

    /**
     * Maximum order processing latency (seconds) from Begin Time to End Time
     *
     * @return the value
     */
    public double maximum() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + MAXIMUM_OFFSET));
    }

    /**
     * Average order processing latency (seconds) from Begin Time to End Time
     *
     * @return the value
     */
    public double average() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + AVERAGE_OFFSET));
    }

    /**
     * Standard deviation
     *
     * @return the value
     */
    public double standardDeviation() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + STANDARD_DEVIATION_OFFSET));
    }

    /**
     * Mode of order processing latency (seconds) from Begin Time to End Time
     *
     * @return the value
     */
    public double mode() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + MODE_OFFSET));
    }

    /**
     * 99.9 percentile of order processing latency (seconds) from Begin Time to End Time
     *
     * @return the value
     */
    public double percentile99Point() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + PERCENTILE_99_POINT_OFFSET));
    }

    /**
     * 99 percentile of order processing latency (seconds) from Begin Time to End Time
     *
     * @return the value
     */
    public double percentile99() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + PERCENTILE_99_OFFSET));
    }

    /**
     * 95 percentile of order processing latency (seconds) from Begin Time to End Time
     *
     * @return the value
     */
    public double percentile95() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + PERCENTILE_95_OFFSET));
    }

    /**
     * 90 percentile of order processing latency (seconds) from Begin Time to End Time
     *
     * @return the value
     */
    public double percentile90() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + PERCENTILE_90_OFFSET));
    }

    /**
     * 75 percentile of order processing latency (seconds) from Begin Time to End Time
     *
     * @return the value
     */
    public double percentile75() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + PERCENTILE_75_OFFSET));
    }

    /**
     * 50 percentile of order processing latency (seconds) from Begin Time to End Time
     *
     * @return the value
     */
    public double percentile50() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + PERCENTILE_50_OFFSET));
    }

    /**
     * 25 percentile of order processing latency (seconds) from Begin Time to End Time
     *
     * @return the value
     */
    public double percentile25() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + PERCENTILE_25_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MeasurementType measurementType = measurementType();
        if (measurementType == null) {
            builder.append("measurementType=").append(measurementTypeRaw());
        }
        else {
            builder.append("measurementType=").append(measurementType.name());
        }
        builder.append(", matchingUnit=").append(matchingUnit());
        builder.append(", beginTime=").append(beginTime());
        builder.append(", endTime=").append(endTime());
        builder.append(", count=").append(count());
        builder.append(", minimum=").append(minimum());
        builder.append(", maximum=").append(maximum());
        builder.append(", average=").append(average());
        builder.append(", standardDeviation=").append(standardDeviation());
        builder.append(", mode=").append(mode());
        builder.append(", percentile99Point=").append(percentile99Point());
        builder.append(", percentile99=").append(percentile99());
        builder.append(", percentile95=").append(percentile95());
        builder.append(", percentile90=").append(percentile90());
        builder.append(", percentile75=").append(percentile75());
        builder.append(", percentile50=").append(percentile50());
        builder.append(", percentile25=").append(percentile25());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
