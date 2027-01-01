package omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application;

import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.enums.LotType;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.enums.Side;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Codec;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Flyweight;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Message;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.TextView;

/**
 * Represents the AddOrderWithMpidAttribution message from the GeniumInet protocol.
 *
 * <p>
 * Note: This message is not used, it remains in the ITCH specification for future reference and is not applicable for BIST markets. Would be generated for attributed orders and quotations entered into the Genium INET Trading system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderWithMpidAttribution extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order With Mpid Attribution";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 21;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 29;

    /**
     * Where {@link #orderAttributes()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTES_OFFSET = 33;

    /**
     * Where {@link #lotType()} starts, from the message's start.
     */
    public static final int LOT_TYPE_OFFSET = 35;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 36;

    private final TextView participantIdView = new TextView(7, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderWithMpidAttribution() {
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
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The identifier assigned to the new order. Only unique per order book and side
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Denotes the primary identifier of an order book. Expired Order book IDs may be reused for new instruments.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Buy or sell order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Buy or sell order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The visible quantity of the order. Orders with an undisclosed quantity will have this field set to 0
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * The display price of the new order. If bit 31 is set (MIN_INT), this represents a market order
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Additional order attributes. Applicable types may be defined by the marketplace
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderAttributes() {
        return Codec.getShortBE(buffer, offset + ORDER_ATTRIBUTES_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 12 of {@link #orderAttributes()}
     */
    public int orderAttributesReserved13() {
        return (int) (orderAttributes() & 0x1FFFL);
    }

    /**
     * Bait/implied order
     *
     * @return bit 13 of {@link #orderAttributes()}
     */
    public boolean orderAttributesBaitImpliedOrder() {
        return ((orderAttributes() >>> 13) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 14 through 15 of {@link #orderAttributes()}
     */
    public int orderAttributesReserved2() {
        return (int) ((orderAttributes() >>> 14) & 0x3L);
    }

    /**
     * Lot Type
     *
     * @return the value, or null when the protocol declares none for {@link #lotTypeRaw()}
     */
    public LotType lotType() {
        return LotType.get(lotTypeRaw());
    }

    /**
     * Lot Type
     *
     * @return the value as it was sent
     */
    public short lotTypeRaw() {
        return (short) (buffer.getByte(offset + LOT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Market participant identifier associated with the entered order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantId() {
        return participantIdView.wrap(buffer, offset + PARTICIPANT_ID_OFFSET);
    }

    /**
     * Market participant identifier associated with the entered order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdRaw() {
        return Codec.getUnsigned7BE(buffer, offset + PARTICIPANT_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", orderBookId=").append(orderBookId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", price=").append(price());
        builder.append(", orderAttributes=").append(orderAttributes());
        LotType lotType = lotType();
        if (lotType == null) {
            builder.append(", lotType=").append(lotTypeRaw());
        }
        else {
            builder.append(", lotType=").append(lotType.name());
        }
        builder.append(", participantId=").append(participantId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
