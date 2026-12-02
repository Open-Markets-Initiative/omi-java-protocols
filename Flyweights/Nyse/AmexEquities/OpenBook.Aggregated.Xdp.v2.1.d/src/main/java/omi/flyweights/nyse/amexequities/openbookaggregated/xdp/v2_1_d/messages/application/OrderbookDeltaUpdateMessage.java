package omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.messages.application;

import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.enums.TradingStatus;
import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.groups.DeltaPricePointEntry;
import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.groups.DeltaPricePointList;
import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.types.Codec;
import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.types.Flyweight;
import omi.flyweights.nyse.amexequities.openbookaggregated.xdp.v2_1_d.types.Message;

/**
 * Represents the OrderbookDeltaUpdateMessage message from the OpenBook.Aggregated protocol.
 *
 * <p>
 * A Delta Update message provides information about price updates for symbol.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderbookDeltaUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Orderbook Delta Update Message";

    /**
     * The least length of the message in bytes, with no Delta Price Point entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 20;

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
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 16;

    /**
     * Where {@link #remainingCount()} starts, from the message's start.
     */
    public static final int REMAINING_COUNT_OFFSET = 17;

    /**
     * Where {@link #updateCount()} starts, from the message's start.
     */
    public static final int UPDATE_COUNT_OFFSET = 19;

    /**
     * Where {@link #deltaPricePoint()} starts, from the message's start.
     */
    public static final int DELTA_PRICE_POINT_OFFSET = 20;

    private final DeltaPricePointList deltaPricePointList = new DeltaPricePointList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderbookDeltaUpdateMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Delta Price Point entries as {@link #updateCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = DELTA_PRICE_POINT_OFFSET + (long) updateCount() * DeltaPricePointEntry.BYTE_LENGTH;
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
     * Number of updates. Indicates number of times the following group of fields (Price, Volume, Side, NumOrders) will be repeated in the message. Default value is 1
     *
     * @return the value
     */
    public short updateCount() {
        return (short) (buffer.getByte(offset + UPDATE_COUNT_OFFSET) & 0xFF);
    }

    /**
     * Delta Message Price Point
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #updateCount()} counts
     */
    public DeltaPricePointList deltaPricePoint() {
        return deltaPricePointList.wrap(buffer, offset + DELTA_PRICE_POINT_OFFSET, (int) updateCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", ultraLastSeqNum=").append(ultraLastSeqNum());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", remainingCount=").append(remainingCount());
        builder.append(", updateCount=").append(updateCount());
        builder.append(", deltaPricePoint=[");
        DeltaPricePointList entries = deltaPricePoint();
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
