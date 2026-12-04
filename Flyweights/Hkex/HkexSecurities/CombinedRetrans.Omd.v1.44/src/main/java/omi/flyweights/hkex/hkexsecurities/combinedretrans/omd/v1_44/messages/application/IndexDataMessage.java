package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.Exception;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums.IndexStatus;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.types.Message;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_44.types.TextView;

/**
 * Represents the IndexDataMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * The Index Data message contains all the real-time data for a given index. Fields may be populated with null values to indicate when an update is not provided.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 108;

    /**
     * Where {@link #indexCode()} starts, from the message's start.
     */
    public static final int INDEX_CODE_OFFSET = 0;

    /**
     * Where {@link #indexStatus()} starts, from the message's start.
     */
    public static final int INDEX_STATUS_OFFSET = 11;

    /**
     * Where {@link #indexTime()} starts, from the message's start.
     */
    public static final int INDEX_TIME_OFFSET = 12;

    /**
     * Where {@link #indexValue()} starts, from the message's start.
     */
    public static final int INDEX_VALUE_OFFSET = 20;

    /**
     * The decimal places of {@link #indexValue()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_VALUE_DECIMALS = 4;

    /**
     * Where {@link #netChgPrevDay()} starts, from the message's start.
     */
    public static final int NET_CHG_PREV_DAY_OFFSET = 28;

    /**
     * The decimal places of {@link #netChgPrevDay()}: its raw integer is the value times ten to this power.
     */
    public static final int NET_CHG_PREV_DAY_DECIMALS = 4;

    /**
     * Where {@link #highValue()} starts, from the message's start.
     */
    public static final int HIGH_VALUE_OFFSET = 36;

    /**
     * The decimal places of {@link #highValue()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_VALUE_DECIMALS = 4;

    /**
     * Where {@link #lowValue()} starts, from the message's start.
     */
    public static final int LOW_VALUE_OFFSET = 44;

    /**
     * The decimal places of {@link #lowValue()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_VALUE_DECIMALS = 4;

    /**
     * Where {@link #easValue()} starts, from the message's start.
     */
    public static final int EAS_VALUE_OFFSET = 52;

    /**
     * The decimal places of {@link #easValue()}: its raw integer is the value times ten to this power.
     */
    public static final int EAS_VALUE_DECIMALS = 2;

    /**
     * Where {@link #indexTurnover()} starts, from the message's start.
     */
    public static final int INDEX_TURNOVER_OFFSET = 60;

    /**
     * The decimal places of {@link #indexTurnover()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_TURNOVER_DECIMALS = 4;

    /**
     * Where {@link #openingValue()} starts, from the message's start.
     */
    public static final int OPENING_VALUE_OFFSET = 68;

    /**
     * The decimal places of {@link #openingValue()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_VALUE_DECIMALS = 4;

    /**
     * Where {@link #closingValue()} starts, from the message's start.
     */
    public static final int CLOSING_VALUE_OFFSET = 76;

    /**
     * The decimal places of {@link #closingValue()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_VALUE_DECIMALS = 4;

    /**
     * Where {@link #previousSesClose()} starts, from the message's start.
     */
    public static final int PREVIOUS_SES_CLOSE_OFFSET = 84;

    /**
     * The decimal places of {@link #previousSesClose()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_SES_CLOSE_DECIMALS = 4;

    /**
     * Where {@link #indexVolume()} starts, from the message's start.
     */
    public static final int INDEX_VOLUME_OFFSET = 92;

    /**
     * Where {@link #netChgPrevDayPct()} starts, from the message's start.
     */
    public static final int NET_CHG_PREV_DAY_PCT_OFFSET = 100;

    /**
     * The decimal places of {@link #netChgPrevDayPct()}: its raw integer is the value times ten to this power.
     */
    public static final int NET_CHG_PREV_DAY_PCT_DECIMALS = 4;

    /**
     * Where {@link #exception()} starts, from the message's start.
     */
    public static final int EXCEPTION_OFFSET = 104;

    private final TextView indexCodeView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexDataMessage() {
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
     * Upstream source's index code or market information identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexCode() {
        return indexCodeView.wrap(buffer, offset + INDEX_CODE_OFFSET);
    }

    /**
     * Index status. Can be blank if not defined by third party index compilers.
     *
     * @return the value, or null when the protocol declares none for {@link #indexStatusRaw()}
     */
    public IndexStatus indexStatus() {
        return IndexStatus.get(indexStatusRaw());
    }

    /**
     * Index status. Can be blank if not defined by third party index compilers.
     *
     * @return the value as it was sent
     */
    public char indexStatusRaw() {
        return (char) (buffer.getByte(offset + INDEX_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Publisher timestamp. Nanoseconds since Unix epoch UTC, precision to the nearest second.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long indexTime() {
        return Codec.getLongLE(buffer, offset + INDEX_TIME_OFFSET);
    }

    /**
     * Current value of the index. 4 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of INDEX_VALUE_DECIMALS
     */
    public long indexValue() {
        return Codec.getLongLE(buffer, offset + INDEX_VALUE_OFFSET);
    }

    /**
     * Net change of IndexValue from the previous close, as provided in index source. 4 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of NET_CHG_PREV_DAY_DECIMALS
     */
    public long netChgPrevDay() {
        return Codec.getLongLE(buffer, offset + NET_CHG_PREV_DAY_OFFSET);
    }

    /**
     * Highest value for an index. 4 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of HIGH_VALUE_DECIMALS
     */
    public long highValue() {
        return Codec.getLongLE(buffer, offset + HIGH_VALUE_OFFSET);
    }

    /**
     * Lowest value for an index. 4 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of LOW_VALUE_DECIMALS
     */
    public long lowValue() {
        return Codec.getLongLE(buffer, offset + LOW_VALUE_OFFSET);
    }

    /**
     * Estimated Average Settlement Value. 2 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of EAS_VALUE_DECIMALS
     */
    public long easValue() {
        return Codec.getLongLE(buffer, offset + EAS_VALUE_OFFSET);
    }

    /**
     * Current turnover of underlying constituents. 4 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of INDEX_TURNOVER_DECIMALS
     */
    public long indexTurnover() {
        return Codec.getLongLE(buffer, offset + INDEX_TURNOVER_OFFSET);
    }

    /**
     * First value for an index. 4 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of OPENING_VALUE_DECIMALS
     */
    public long openingValue() {
        return Codec.getLongLE(buffer, offset + OPENING_VALUE_OFFSET);
    }

    /**
     * Last value for an index. 4 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of CLOSING_VALUE_DECIMALS
     */
    public long closingValue() {
        return Codec.getLongLE(buffer, offset + CLOSING_VALUE_OFFSET);
    }

    /**
     * Previous session closing value (previous day for CSI, CES, S&amp;P; previous session for HSI and TR). 4 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_SES_CLOSE_DECIMALS
     */
    public long previousSesClose() {
        return Codec.getLongLE(buffer, offset + PREVIOUS_SES_CLOSE_OFFSET);
    }

    /**
     * Index volume of underlying constituents. Only applicable for CSI and CES.
     *
     * @return the value
     */
    public long indexVolume() {
        return Codec.getLongLE(buffer, offset + INDEX_VOLUME_OFFSET);
    }

    /**
     * Percentage change of IndexValue from the previous close. 4 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of NET_CHG_PREV_DAY_PCT_DECIMALS
     */
    public int netChgPrevDayPct() {
        return Codec.getIntLE(buffer, offset + NET_CHG_PREV_DAY_PCT_OFFSET);
    }

    /**
     * Exception indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #exceptionRaw()}
     */
    public Exception exception() {
        return Exception.get(exceptionRaw());
    }

    /**
     * Exception indicator.
     *
     * @return the value as it was sent
     */
    public char exceptionRaw() {
        return (char) (buffer.getByte(offset + EXCEPTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("indexCode=").append(indexCode());
        IndexStatus indexStatus = indexStatus();
        if (indexStatus == null) {
            builder.append(", indexStatus=").append(indexStatusRaw());
        }
        else {
            builder.append(", indexStatus=").append(indexStatus.name());
        }
        builder.append(", indexTime=").append(indexTime());
        builder.append(", indexValue=").append(indexValue());
        builder.append(", netChgPrevDay=").append(netChgPrevDay());
        builder.append(", highValue=").append(highValue());
        builder.append(", lowValue=").append(lowValue());
        builder.append(", easValue=").append(easValue());
        builder.append(", indexTurnover=").append(indexTurnover());
        builder.append(", openingValue=").append(openingValue());
        builder.append(", closingValue=").append(closingValue());
        builder.append(", previousSesClose=").append(previousSesClose());
        builder.append(", indexVolume=").append(indexVolume());
        builder.append(", netChgPrevDayPct=").append(netChgPrevDayPct());
        Exception exception = exception();
        if (exception == null) {
            builder.append(", exception=").append(exceptionRaw());
        }
        else {
            builder.append(", exception=").append(exception.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
