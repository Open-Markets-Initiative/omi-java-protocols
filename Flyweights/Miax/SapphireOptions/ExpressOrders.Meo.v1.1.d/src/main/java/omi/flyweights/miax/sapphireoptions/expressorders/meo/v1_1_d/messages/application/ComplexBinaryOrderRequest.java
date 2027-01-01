package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.messages.application;

import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.enums.Side;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.enums.StockSellShortIndicator;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.enums.TimeInForce;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.types.Codec;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.types.Message;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_d.types.TextView;

/**
 * Represents the ComplexBinaryOrderRequest message from the ExpressOrders protocol.
 *
 * <p>
 * This is the format for a Complex Binary Order message that can be sent to match with a resting Complex orders on the complex book
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexBinaryOrderRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Binary Order Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #clientSendTime()} starts, from the message's start.
     */
    public static final int CLIENT_SEND_TIME_OFFSET = 8;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 16;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 20;

    /**
     * Where {@link #netPrice()} starts, from the message's start.
     */
    public static final int NET_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #netPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NET_PRICE_DECIMALS = 4;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 29;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 33;

    /**
     * Where {@link #stockSellShortIndicator()} starts, from the message's start.
     */
    public static final int STOCK_SELL_SHORT_INDICATOR_OFFSET = 34;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexBinaryOrderRequest() {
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
     * Unique message ID assigned by the firm
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sapphire assigned ID of the Member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Sapphire assigned ID of the Member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Firm's send time for the Liquidities. Nanoseconds since Epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long clientSendTime() {
        return Codec.getLongLE(buffer, offset + CLIENT_SEND_TIME_OFFSET);
    }

    /**
     * Sapphire Strategy ID is assigned per trading day and is valid only for that day. ID is not unique between Series Product ID
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time in Force for complex binary order
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time in Force for complex binary order
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * The net limit price for the strategy. If Side is B, a positive number represents net debit and a negative number net credit; if Side is A, a positive number represents net credit and a negative number a net debit. Price of zero is net neutral transaction for either side
     *
     * @return the raw integer, the value times ten to the power of NET_PRICE_DECIMALS
     */
    public long netPrice() {
        return Codec.getLongLE(buffer, offset + NET_PRICE_OFFSET);
    }

    /**
     * Number of times to execute the specified strategy
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of complex binary order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of complex binary order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Sell Short indicator if this complex binary order sells the stock leg of the strategy
     *
     * @return the value, or null when the protocol declares none for {@link #stockSellShortIndicatorRaw()}
     */
    public StockSellShortIndicator stockSellShortIndicator() {
        return StockSellShortIndicator.get(stockSellShortIndicatorRaw());
    }

    /**
     * Sell Short indicator if this complex binary order sells the stock leg of the strategy
     *
     * @return the value as it was sent
     */
    public char stockSellShortIndicatorRaw() {
        return (char) (buffer.getByte(offset + STOCK_SELL_SHORT_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        builder.append(", clientSendTime=").append(clientSendTime());
        builder.append(", strategyId=").append(strategyId());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", netPrice=").append(netPrice());
        builder.append(", size=").append(size());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        StockSellShortIndicator stockSellShortIndicator = stockSellShortIndicator();
        if (stockSellShortIndicator == null) {
            builder.append(", stockSellShortIndicator=").append(stockSellShortIndicatorRaw());
        }
        else {
            builder.append(", stockSellShortIndicator=").append(stockSellShortIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
