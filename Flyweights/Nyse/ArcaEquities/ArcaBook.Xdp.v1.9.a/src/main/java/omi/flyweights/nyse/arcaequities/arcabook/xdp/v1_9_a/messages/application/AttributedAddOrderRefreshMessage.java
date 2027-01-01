package omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application;

import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums.OrderIdgtcIndicator;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums.Side;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums.TradeSession;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Codec;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Flyweight;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Message;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.TextView;

/**
 * Represents the AttributedAddOrderRefreshMessage message from the ArcaBook protocol.
 *
 * <p>
 * Sent by NYSE Arca only during a refresh or after a symbol clear which will result in a book refresh. Size of the message: NYSE 35 bytes, NYSE MKT 35 bytes, NYSE Arca 40 bytes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AttributedAddOrderRefreshMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Attributed Add Order Refresh Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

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
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 24;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 28;

    /**
     * Where {@link #orderIdgtcIndicator()} starts, from the message's start.
     */
    public static final int ORDER_IDGTC_INDICATOR_OFFSET = 29;

    /**
     * Where {@link #tradeSession()} starts, from the message's start.
     */
    public static final int TRADE_SESSION_OFFSET = 30;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 31;

    private final TextView firmIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AttributedAddOrderRefreshMessage() {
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
     * This field specifies the time when the msg was generated in the order book. The number represents the number of seconds in UTC time (EPOCH)
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field represents the nanosecond offset from the time reference second in UTC time (EPOCH)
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
     * This field contains the symbol sequence number
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Order ID identifies a unique order.
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the price point. Use the Price scale from the symbol-mapping index.
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the order quantity in shares.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field indicates the side of the order Buy/Sell.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * This field indicates the side of the order Buy/Sell.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * This field specifies if Trade Order ID is a GTC order
     *
     * @return the value, or null when the protocol declares none for {@link #orderIdgtcIndicatorRaw()}
     */
    public OrderIdgtcIndicator orderIdgtcIndicator() {
        return OrderIdgtcIndicator.get(orderIdgtcIndicatorRaw());
    }

    /**
     * This field specifies if Trade Order ID is a GTC order
     *
     * @return the value as it was sent
     */
    public short orderIdgtcIndicatorRaw() {
        return (short) (buffer.getByte(offset + ORDER_IDGTC_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Trading sessions the order is eligible for. For NYSE and NYSE MKT, only 2 is applicable.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeSessionRaw()}
     */
    public TradeSession tradeSession() {
        return TradeSession.get(tradeSessionRaw());
    }

    /**
     * Trading sessions the order is eligible for. For NYSE and NYSE MKT, only 2 is applicable.
     *
     * @return the value as it was sent
     */
    public short tradeSessionRaw() {
        return (short) (buffer.getByte(offset + TRADE_SESSION_OFFSET) & 0xFF);
    }

    /**
     * This field provides market participant's firm ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * This field provides market participant's firm ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + FIRM_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTime=").append(sourceTime());
        builder.append(", sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        builder.append(", orderId=").append(orderId());
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrderIdgtcIndicator orderIdgtcIndicator = orderIdgtcIndicator();
        if (orderIdgtcIndicator == null) {
            builder.append(", orderIdgtcIndicator=").append(orderIdgtcIndicatorRaw());
        }
        else {
            builder.append(", orderIdgtcIndicator=").append(orderIdgtcIndicator.name());
        }
        TradeSession tradeSession = tradeSession();
        if (tradeSession == null) {
            builder.append(", tradeSession=").append(tradeSessionRaw());
        }
        else {
            builder.append(", tradeSession=").append(tradeSession.name());
        }
        builder.append(", firmId=").append(firmId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
