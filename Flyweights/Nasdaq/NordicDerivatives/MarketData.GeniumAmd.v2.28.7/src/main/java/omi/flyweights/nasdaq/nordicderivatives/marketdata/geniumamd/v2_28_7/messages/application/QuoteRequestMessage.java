package omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums.Side;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Message;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.TextView;

/**
 * Represents the QuoteRequestMessage message from the MarketData protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #reservedAlpha7()} starts, from the message's start.
     */
    public static final int RESERVED_ALPHA_7_OFFSET = 8;

    /**
     * Where {@link #reservedAlpha5()} starts, from the message's start.
     */
    public static final int RESERVED_ALPHA_5_OFFSET = 15;

    /**
     * Where {@link #reservedAlpha1()} starts, from the message's start.
     */
    public static final int RESERVED_ALPHA_1_OFFSET = 20;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 21;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 22;

    private final TextView reservedAlpha7View = new TextView(7, (byte) ' ', false, true);

    private final TextView reservedAlpha5View = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteRequestMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reserved Alpha 7
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reservedAlpha7() {
        return reservedAlpha7View.wrap(buffer, offset + RESERVED_ALPHA_7_OFFSET);
    }

    /**
     * Reserved Alpha 7
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedAlpha7Raw() {
        return Codec.getUnsigned7BE(buffer, offset + RESERVED_ALPHA_7_OFFSET);
    }

    /**
     * Reserved Alpha 5
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reservedAlpha5() {
        return reservedAlpha5View.wrap(buffer, offset + RESERVED_ALPHA_5_OFFSET);
    }

    /**
     * Reserved Alpha 5
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedAlpha5Raw() {
        return Codec.getUnsigned5BE(buffer, offset + RESERVED_ALPHA_5_OFFSET);
    }

    /**
     * Reserved Alpha 1
     *
     * @return the character
     */
    public char reservedAlpha1() {
        return (char) (buffer.getByte(offset + RESERVED_ALPHA_1_OFFSET) & 0xFF);
    }

    /**
     * The side of quote being requested. Values: “B” = buy quote requested. “S” = sell quote requested. “C” = request for cross “ ” (Space) = Double-sided quote requested
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The side of quote being requested. Values: “B” = buy quote requested. “S” = sell quote requested. “C” = request for cross “ ” (Space) = Double-sided quote requested
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Requested Quote quantity. Zero means any quanti- ty.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", reservedAlpha7=").append(reservedAlpha7());
        builder.append(", reservedAlpha5=").append(reservedAlpha5());
        builder.append(", reservedAlpha1=").append(reservedAlpha1());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
