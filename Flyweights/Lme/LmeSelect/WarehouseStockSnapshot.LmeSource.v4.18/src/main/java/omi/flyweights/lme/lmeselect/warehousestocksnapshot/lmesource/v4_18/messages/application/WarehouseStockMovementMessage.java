package omi.flyweights.lme.lmeselect.warehousestocksnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.warehousestocksnapshot.lmesource.v4_18.groups.StockRecordsEntry;
import omi.flyweights.lme.lmeselect.warehousestocksnapshot.lmesource.v4_18.groups.StockRecordsList;
import omi.flyweights.lme.lmeselect.warehousestocksnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.warehousestocksnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.warehousestocksnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.warehousestocksnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the WarehouseStockMovementMessage message from the WarehouseStockSnapshot protocol.
 *
 * <p>
 * Provides stock movement data from LME approved warehouses by product, grade, stock status and location in tonnes. Stock figures for one location, or port, are the aggregate of all the stocks in all the warehouses in that one location.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WarehouseStockMovementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Warehouse Stock Movement Message";

    /**
     * The least length of the message in bytes, with no Stock Records entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 20;

    /**
     * Where {@link #reportDate()} starts, from the message's start.
     */
    public static final int REPORT_DATE_OFFSET = 0;

    /**
     * Where {@link #reportLevel()} starts, from the message's start.
     */
    public static final int REPORT_LEVEL_OFFSET = 4;

    /**
     * Where {@link #remainingRecords()} starts, from the message's start.
     */
    public static final int REMAINING_RECORDS_OFFSET = 16;

    /**
     * Where {@link #recordCount()} starts, from the message's start.
     */
    public static final int RECORD_COUNT_OFFSET = 18;

    /**
     * Where {@link #stockRecords()} starts, from the message's start.
     */
    public static final int STOCK_RECORDS_OFFSET = 20;

    private final TextView reportLevelView = new TextView(12, (byte) ' ', false, true);

    private final StockRecordsList stockRecordsList = new StockRecordsList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WarehouseStockMovementMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Stock Records entries as {@link #recordCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = STOCK_RECORDS_OFFSET + (long) recordCount() * StockRecordsEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The business date for which the stock movement is being reported, as YYYYMMDD.
     *
     * @return the value
     */
    public long reportDate() {
        return Codec.getIntLE(buffer, offset + REPORT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the level at which the stock movement quantity is being reported.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reportLevel() {
        return reportLevelView.wrap(buffer, offset + REPORT_LEVEL_OFFSET);
    }

    /**
     * Number of remaining records to be published for a product. When the value of RemainingRecords equals RecordCount this is the last message for the report level.
     *
     * @return the value
     */
    public int remainingRecords() {
        return Codec.getShortLE(buffer, offset + REMAINING_RECORDS_OFFSET) & 0xFFFF;
    }

    /**
     * Number of repeating records in this message.
     *
     * @return the value
     */
    public int recordCount() {
        return Codec.getShortLE(buffer, offset + RECORD_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * One warehouse stock movement record. The specification's length formula names the repeat NoOfRecords, a field no table of this message declares; RecordCount is the count it gives, as the number of repeating records in this message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #recordCount()} counts
     */
    public StockRecordsList stockRecords() {
        return stockRecordsList.wrap(buffer, offset + STOCK_RECORDS_OFFSET, recordCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reportDate=").append(reportDate());
        builder.append(", reportLevel=").append(reportLevel());
        builder.append(", remainingRecords=").append(remainingRecords());
        builder.append(", recordCount=").append(recordCount());
        builder.append(", stockRecords=[");
        StockRecordsList entries = stockRecords();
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
