package omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application;

import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums.MassCancelRequestType;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums.OrderBook;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums.OrderSubType;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Codec;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Flyweight;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Message;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.TextView;

/**
 * Represents the OrderMassCancelRequestMessage message from the EnhancedNativeTrading protocol.
 *
 * <p>
 * Allows the client to mass cancel orders.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Cancel Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #massCancelRequestType()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REQUEST_TYPE_OFFSET = 20;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 21;

    /**
     * Where {@link #segment()} starts, from the message's start.
     */
    public static final int SEGMENT_OFFSET = 25;

    /**
     * Where {@link #orderSubType()} starts, from the message's start.
     */
    public static final int ORDER_SUB_TYPE_OFFSET = 31;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 32;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView segmentView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassCancelRequestMessage() {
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
     * Scope of the mass cancel request
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRequestTypeRaw()}
     */
    public MassCancelRequestType massCancelRequestType() {
        return MassCancelRequestType.get(massCancelRequestTypeRaw());
    }

    /**
     * Scope of the mass cancel request
     *
     * @return the value as it was sent
     */
    public short massCancelRequestTypeRaw() {
        return (short) (buffer.getByte(offset + MASS_CANCEL_REQUEST_TYPE_OFFSET) & 0xFF);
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
     * Identifier of the segment for which orders will be cancelled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView segment() {
        return segmentView.wrap(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Identifier of the segment for which orders will be cancelled
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long segmentRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Whether orders or quotes are cancelled
     *
     * @return the value, or null when the protocol declares none for {@link #orderSubTypeRaw()}
     */
    public OrderSubType orderSubType() {
        return OrderSubType.get(orderSubTypeRaw());
    }

    /**
     * Whether orders or quotes are cancelled
     *
     * @return the value as it was sent
     */
    public short orderSubTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_SUB_TYPE_OFFSET) & 0xFF);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        MassCancelRequestType massCancelRequestType = massCancelRequestType();
        if (massCancelRequestType == null) {
            builder.append(", massCancelRequestType=").append(massCancelRequestTypeRaw());
        }
        else {
            builder.append(", massCancelRequestType=").append(massCancelRequestType.name());
        }
        builder.append(", securityId=").append(securityId());
        builder.append(", segment=").append(segment());
        OrderSubType orderSubType = orderSubType();
        if (orderSubType == null) {
            builder.append(", orderSubType=").append(orderSubTypeRaw());
        }
        else {
            builder.append(", orderSubType=").append(orderSubType.name());
        }
        OrderBook orderBook = orderBook();
        if (orderBook == null) {
            builder.append(", orderBook=").append(orderBookRaw());
        }
        else {
            builder.append(", orderBook=").append(orderBook.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
