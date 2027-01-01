package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application;

import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.Side;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.TargetBook;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Codec;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Flyweight;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Message;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.TextView;

/**
 * Represents the OrderCancelRequestMessage message from the NativeTradingGateway protocol.
 *
 * <p>
 * Allows the Participant to cancel a live order.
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
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #originalClientOrderId()} starts, from the message's start.
     */
    public static final int ORIGINAL_CLIENT_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 40;

    /**
     * Where {@link #commonSymbol()} starts, from the message's start.
     */
    public static final int COMMON_SYMBOL_OFFSET = 52;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 60;

    /**
     * Where {@link #targetBook()} starts, from the message's start.
     */
    public static final int TARGET_BOOK_OFFSET = 61;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView originalClientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView orderIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView commonSymbolView = new TextView(8, (byte) '\u0000', false, true);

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
     * Participant specified identifier of the rejected message if it is available.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Participant Order ID of the order being amended.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalClientOrderId() {
        return originalClientOrderIdView.wrap(buffer, offset + ORIGINAL_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Unique identifier of the order assigned by the matching system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView commonSymbol() {
        return commonSymbolView.wrap(buffer, offset + COMMON_SYMBOL_OFFSET);
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long commonSymbolRaw() {
        return Codec.getLongBE(buffer, offset + COMMON_SYMBOL_OFFSET);
    }

    /**
     * Side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order.
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * Indicates the target book for the order.
     *
     * @return the value, or null when the protocol declares none for {@link #targetBookRaw()}
     */
    public TargetBook targetBook() {
        return TargetBook.get(targetBookRaw());
    }

    /**
     * Indicates the target book for the order.
     *
     * @return the value as it was sent
     */
    public short targetBookRaw() {
        return (short) (buffer.getByte(offset + TARGET_BOOK_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        builder.append(", originalClientOrderId=").append(originalClientOrderId());
        builder.append(", orderId=").append(orderId());
        builder.append(", commonSymbol=").append(commonSymbol());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        TargetBook targetBook = targetBook();
        if (targetBook == null) {
            builder.append(", targetBook=").append(targetBookRaw());
        }
        else {
            builder.append(", targetBook=").append(targetBook.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
