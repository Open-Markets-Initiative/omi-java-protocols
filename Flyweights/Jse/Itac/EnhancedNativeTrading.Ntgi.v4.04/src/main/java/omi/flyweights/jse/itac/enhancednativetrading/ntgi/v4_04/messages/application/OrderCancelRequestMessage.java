package omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application;

import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums.OrderBook;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums.Side;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Codec;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Flyweight;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Message;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.TextView;

/**
 * Represents the OrderCancelRequestMessage message from the EnhancedNativeTrading protocol.
 *
 * <p>
 * Allows the client to cancel an Open or Parked order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 85;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #origClientOrderId()} starts, from the message's start.
     */
    public static final int ORIG_CLIENT_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #orderIdAlpha()} starts, from the message's start.
     */
    public static final int ORDER_ID_ALPHA_OFFSET = 40;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 52;

    /**
     * Where {@link #traderMnemonic()} starts, from the message's start.
     */
    public static final int TRADER_MNEMONIC_OFFSET = 56;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 73;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 74;

    /**
     * Where {@link #rfqId()} starts, from the message's start.
     */
    public static final int RFQ_ID_OFFSET = 75;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView origClientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView orderIdAlphaView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView traderMnemonicView = new TextView(17, (byte) '\u0000', false, true);

    private final TextView rfqIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelRequestMessage() {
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
     * Client specified identifier of the rejected message if it is available
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Client specified identifier of the order being cancelled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origClientOrderId() {
        return origClientOrderIdView.wrap(buffer, offset + ORIG_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Unique identifier of the order assigned by the matching system
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderIdAlpha() {
        return orderIdAlphaView.wrap(buffer, offset + ORDER_ID_ALPHA_OFFSET);
    }

    /**
     * Numeric Identifier of the instrument for which the order is submitted
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Concatenated identifier of the Trader Group and the JSE Trader ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderMnemonic() {
        return traderMnemonicView.wrap(buffer, offset + TRADER_MNEMONIC_OFFSET);
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order book the order belongs to
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookRaw()}
     */
    public OrderBook orderBook() {
        return OrderBook.get(orderBookRaw());
    }

    /**
     * Order book the order belongs to
     *
     * @return the value as it was sent
     */
    public short orderBookRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Unique system generated identifier assigned to the RFQ
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rfqId() {
        return rfqIdView.wrap(buffer, offset + RFQ_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        builder.append(", origClientOrderId=").append(origClientOrderId());
        builder.append(", orderIdAlpha=").append(orderIdAlpha());
        builder.append(", securityId=").append(securityId());
        builder.append(", traderMnemonic=").append(traderMnemonic());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrderBook orderBook = orderBook();
        if (orderBook == null) {
            builder.append(", orderBook=").append(orderBookRaw());
        }
        else {
            builder.append(", orderBook=").append(orderBook.name());
        }
        builder.append(", rfqId=").append(rfqId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
