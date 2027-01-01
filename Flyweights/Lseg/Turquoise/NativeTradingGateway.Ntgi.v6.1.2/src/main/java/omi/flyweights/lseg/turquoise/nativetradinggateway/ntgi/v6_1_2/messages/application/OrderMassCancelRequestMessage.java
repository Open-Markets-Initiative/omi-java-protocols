package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application;

import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.MassCancelType;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums.TargetBook;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Codec;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Flyweight;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Message;
import omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.TextView;

/**
 * Represents the OrderMassCancelRequestMessage message from the NativeTradingGateway protocol.
 *
 * <p>
 * Allows the Participant to mass cancel all live orders, those for an instrument or those for a segment.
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
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #massCancelType()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_TYPE_OFFSET = 20;

    /**
     * Where {@link #commonSymbol()} starts, from the message's start.
     */
    public static final int COMMON_SYMBOL_OFFSET = 21;

    /**
     * Where {@link #segment()} starts, from the message's start.
     */
    public static final int SEGMENT_OFFSET = 29;

    /**
     * Where {@link #targetBook()} starts, from the message's start.
     */
    public static final int TARGET_BOOK_OFFSET = 34;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView commonSymbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView segmentView = new TextView(4, (byte) '\u0000', false, true);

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
     * Type of Mass Cancellation.
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelTypeRaw()}
     */
    public MassCancelType massCancelType() {
        return MassCancelType.get(massCancelTypeRaw());
    }

    /**
     * Type of Mass Cancellation.
     *
     * @return the value as it was sent
     */
    public byte massCancelTypeRaw() {
        return buffer.getByte(offset + MASS_CANCEL_TYPE_OFFSET);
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
     * The segment for which the orders will be cancelled. Required if MassCancelType = 4 or 15.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView segment() {
        return segmentView.wrap(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * The segment for which the orders will be cancelled. Required if MassCancelType = 4 or 15.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long segmentRaw() {
        return (Codec.getIntBE(buffer, offset + SEGMENT_OFFSET) & 0xFFFFFFFFL);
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
        MassCancelType massCancelType = massCancelType();
        if (massCancelType == null) {
            builder.append(", massCancelType=").append(massCancelTypeRaw());
        }
        else {
            builder.append(", massCancelType=").append(massCancelType.name());
        }
        builder.append(", commonSymbol=").append(commonSymbol());
        builder.append(", segment=").append(segment());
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
