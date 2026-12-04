package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.groups.StatisticsRepeatingGroupEntry;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.groups.StatisticsRepeatingGroupList;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the StatisticsMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message sent by the server to inform about closing prices and other statistics
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Statistics Message";

    /**
     * The least length of the message in bytes, with no Statistics Repeating Group entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 17;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 4;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 8;

    /**
     * Where {@link #dataCount()} starts, from the message's start.
     */
    public static final int DATA_COUNT_OFFSET = 16;

    /**
     * Where {@link #statisticsRepeatingGroup()} starts, from the message's start.
     */
    public static final int STATISTICS_REPEATING_GROUP_OFFSET = 17;

    private final StatisticsRepeatingGroupList statisticsRepeatingGroupList = new StatisticsRepeatingGroupList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatisticsMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Statistics Repeating Group entries as {@link #dataCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = STATISTICS_REPEATING_GROUP_OFFSET + (long) dataCount() * StatisticsRepeatingGroupEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionDateAndTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_DATE_AND_TIME_OFFSET);
    }

    /**
     * Number of data values
     *
     * @return the value
     */
    public short dataCount() {
        return (short) (buffer.getByte(offset + DATA_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Repeating group of the Statistics message, one entry per data value, DataCount entries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #dataCount()} counts
     */
    public StatisticsRepeatingGroupList statisticsRepeatingGroup() {
        return statisticsRepeatingGroupList.wrap(buffer, offset + STATISTICS_REPEATING_GROUP_OFFSET, (int) dataCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", dataCount=").append(dataCount());
        builder.append(", statisticsRepeatingGroup=[");
        StatisticsRepeatingGroupList entries = statisticsRepeatingGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
