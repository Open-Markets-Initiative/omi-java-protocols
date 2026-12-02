package omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.messages.application;

import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.enums.TradingStatus;
import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.groups.SnapshotPricePointEntry;
import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.groups.SnapshotPricePointList;
import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.types.Codec;
import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.types.Flyweight;
import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.types.Message;
import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.types.TextView;

/**
 * Represents the OrderbookSnapshotMessage message from the OpenBook.Aggregated protocol.
 *
 * <p>
 * A Snapshot Update message provides the full depth of book for the symbol.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderbookSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Orderbook Snapshot Message";

    /**
     * The least length of the message in bytes, with no Snapshot Price Point entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 34;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 0;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 4;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 8;

    /**
     * Where {@link #ultraLastSeqNum()} starts, from the message's start.
     */
    public static final int ULTRA_LAST_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 16;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 27;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 28;

    /**
     * Where {@link #remainingCount()} starts, from the message's start.
     */
    public static final int REMAINING_COUNT_OFFSET = 29;

    /**
     * Where {@link #mpv()} starts, from the message's start.
     */
    public static final int MPV_OFFSET = 31;

    /**
     * Where {@link #updateCount()} starts, from the message's start.
     */
    public static final int UPDATE_COUNT_OFFSET = 33;

    /**
     * Where {@link #snapshotPricePoint()} starts, from the message's start.
     */
    public static final int SNAPSHOT_PRICE_POINT_OFFSET = 34;

    private final TextView symbolView = new TextView(11, (byte) '\u0000', false, true);

    private final SnapshotPricePointList snapshotPricePointList = new SnapshotPricePointList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderbookSnapshotMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Snapshot Price Point entries as {@link #updateCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = SNAPSHOT_PRICE_POINT_OFFSET + (long) updateCount() * SnapshotPricePointEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * This field specifies the time when the msg was generated in the order book. The number represents the number of seconds in UTC time (EPOCH)
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field represents the nanosecond portion within the second in UTC time (EPOCH)
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field identifies the numerical representation of the symbol.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * To ease recovery of OpenBook Ultra customers, This field contains the last sequence number of the last message sent out of the OpenBook Ultra feed.
     *
     * @return the value
     */
    public long ultraLastSeqNum() {
        return Codec.getIntLE(buffer, offset + ULTRA_LAST_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the full symbol in NYSE Symbology. A sequence of characters representing the symbol, padded with NULLs.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Price scale for price conversion of the symbol.
     *
     * @return the value
     */
    public short priceScaleCode() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * This field indicates the market condition of the security.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * This field indicates the market condition of the security.
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Number of updates remaining in the event.
     *
     * @return the value
     */
    public int remainingCount() {
        return Codec.getShortLE(buffer, offset + REMAINING_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * This field contains the minimum price variation
     *
     * @return the value
     */
    public int mpv() {
        return Codec.getShortLE(buffer, offset + MPV_OFFSET) & 0xFFFF;
    }

    /**
     * Number of updates. Indicates number of times the following group of fields (Price, Volume, Side, NumOrders) will be repeated in the message. Default value is 1
     *
     * @return the value
     */
    public short updateCount() {
        return (short) (buffer.getByte(offset + UPDATE_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Snapshot Message Price Point
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #updateCount()} counts
     */
    public SnapshotPricePointList snapshotPricePoint() {
        return snapshotPricePointList.wrap(buffer, offset + SNAPSHOT_PRICE_POINT_OFFSET, (int) updateCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", ultraLastSeqNum=").append(ultraLastSeqNum());
        builder.append(", symbol=").append(symbol());
        builder.append(", priceScaleCode=").append(priceScaleCode());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", remainingCount=").append(remainingCount());
        builder.append(", mpv=").append(mpv());
        builder.append(", updateCount=").append(updateCount());
        builder.append(", snapshotPricePoint=[");
        SnapshotPricePointList entries = snapshotPricePoint();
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
