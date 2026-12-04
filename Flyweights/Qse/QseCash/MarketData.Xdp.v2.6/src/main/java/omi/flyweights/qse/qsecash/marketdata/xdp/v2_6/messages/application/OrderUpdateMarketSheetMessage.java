package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.ActionType;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.OrderType;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;

/**
 * Represents the OrderUpdateMarketSheetMessage message from the MarketData protocol.
 *
 * <p>
 * An Order Update message carries a single order of the market sheet, so that the order book of an instrument may be rebuilt and maintained.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderUpdateMarketSheetMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Update Market Sheet Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 60;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * Where {@link #aggregatedVolume()} starts, from the message's start.
     */
    public static final int AGGREGATED_VOLUME_OFFSET = 16;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 20;

    /**
     * Where {@link #linkId()} starts, from the message's start.
     */
    public static final int LINK_ID_OFFSET = 24;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 28;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 32;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 36;

    /**
     * Where {@link #numberOrders()} starts, from the message's start.
     */
    public static final int NUMBER_ORDERS_OFFSET = 38;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 40;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 41;

    /**
     * Where {@link #actionType()} starts, from the message's start.
     */
    public static final int ACTION_TYPE_OFFSET = 42;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 43;

    /**
     * Where {@link #orderDate()} starts, from the message's start.
     */
    public static final int ORDER_DATE_OFFSET = 44;

    /**
     * Where {@link #orderPriorityDate()} starts, from the message's start.
     */
    public static final int ORDER_PRIORITY_DATE_OFFSET = 48;

    /**
     * Where {@link #orderPriorityTime()} starts, from the message's start.
     */
    public static final int ORDER_PRIORITY_TIME_OFFSET = 52;

    /**
     * Where {@link #orderPriorityMicroSecs()} starts, from the message's start.
     */
    public static final int ORDER_PRIORITY_MICRO_SECS_OFFSET = 56;

    /**
     * Where {@link #orderOrigin()} starts, from the message's start.
     */
    public static final int ORDER_ORIGIN_OFFSET = 58;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderUpdateMarketSheetMessage() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the trade (To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity at the price of the current order
     *
     * @return the value
     */
    public long aggregatedVolume() {
        return Codec.getIntBE(buffer, offset + AGGREGATED_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of shares transacted in this trade
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The LinkID identifies a unique transaction in the matching and allows you to correlate execution reports and quotes to the last sale
     *
     * @return the value
     */
    public long linkId() {
        return Codec.getIntBE(buffer, offset + LINK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the uniqueness of the order, when combined with OrderDate
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntBE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Number of orders in the Book at the price of the current order
     *
     * @return the value
     */
    public int numberOrders() {
        return Codec.getShortBE(buffer, offset + NUMBER_ORDERS_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the side of the order
     *
     * @return the character
     */
    public char side() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Type of Order
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Type of Order
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * This field identifies why the volume (size) at the (current order) price was modified
     *
     * @return the value, or null when the protocol declares none for {@link #actionTypeRaw()}
     */
    public ActionType actionType() {
        return ActionType.get(actionTypeRaw());
    }

    /**
     * This field identifies why the volume (size) at the (current order) price was modified
     *
     * @return the value as it was sent
     */
    public char actionTypeRaw() {
        return (char) (buffer.getByte(offset + ACTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with IMPrice
     *
     * @return the value
     */
    public short priceScaleCode() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Date of order (YYYYMMDD)
     *
     * @return the value
     */
    public long orderDate() {
        return Codec.getIntBE(buffer, offset + ORDER_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Date giving the priority of the order (YYYYMMDD)
     *
     * @return the value
     */
    public long orderPriorityDate() {
        return Codec.getIntBE(buffer, offset + ORDER_PRIORITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time giving the priority of the order (HHMMSSsss)
     *
     * @return the value
     */
    public long orderPriorityTime() {
        return Codec.getIntBE(buffer, offset + ORDER_PRIORITY_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds in the current millisecond
     *
     * @return the value
     */
    public int orderPriorityMicroSecs() {
        return Codec.getShortBE(buffer, offset + ORDER_PRIORITY_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * QATAR EXCHANGE ONLY: Order Origin (so that the FIFO-Origin priority can be determined)
     *
     * @return the character
     */
    public char orderOrigin() {
        return (char) (buffer.getByte(offset + ORDER_ORIGIN_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", price=").append(price());
        builder.append(", aggregatedVolume=").append(aggregatedVolume());
        builder.append(", volume=").append(volume());
        builder.append(", linkId=").append(linkId());
        builder.append(", orderId=").append(orderId());
        builder.append(", systemId=").append(systemId());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", numberOrders=").append(numberOrders());
        builder.append(", side=").append(side());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        ActionType actionType = actionType();
        if (actionType == null) {
            builder.append(", actionType=").append(actionTypeRaw());
        }
        else {
            builder.append(", actionType=").append(actionType.name());
        }
        builder.append(", priceScaleCode=").append(priceScaleCode());
        builder.append(", orderDate=").append(orderDate());
        builder.append(", orderPriorityDate=").append(orderPriorityDate());
        builder.append(", orderPriorityTime=").append(orderPriorityTime());
        builder.append(", orderPriorityMicroSecs=").append(orderPriorityMicroSecs());
        builder.append(", orderOrigin=").append(orderOrigin());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
