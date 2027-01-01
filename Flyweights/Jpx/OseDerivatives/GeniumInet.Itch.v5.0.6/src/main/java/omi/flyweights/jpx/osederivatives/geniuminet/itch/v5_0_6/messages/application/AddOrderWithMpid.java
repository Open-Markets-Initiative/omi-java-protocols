package omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.enums.LotType;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.enums.Side;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Codec;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Message;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.TextView;

/**
 * Represents the AddOrderWithMpid message from the GeniumInet protocol.
 *
 * <p>
 * New order accepted (attributed).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderWithMpid extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order With Mpid";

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
     * Where {@link #orderBookPosition()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_POSITION_OFFSET = 17;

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
    public AddOrderWithMpid() {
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
     * Nanoseconds portion
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier assigned to the new order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Primary identifier of an order book
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * B=Buy, S=Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * B=Buy, S=Sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Rank within orderbook
     *
     * @return the value
     */
    public long orderBookPosition() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_POSITION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Visible quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Display price
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Additional order attributes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderAttributes() {
        return Codec.getShortBE(buffer, offset + ORDER_ATTRIBUTES_OFFSET);
    }

    /**
     * Force
     *
     * @return bit 0 of {@link #orderAttributes()}
     */
    public boolean orderAttributesForce() {
        return (orderAttributes() & 1L) != 0L;
    }

    /**
     * Short Sell
     *
     * @return bit 1 of {@link #orderAttributes()}
     */
    public boolean orderAttributesShortSell() {
        return ((orderAttributes() >>> 1) & 1L) != 0L;
    }

    /**
     * Market Bid
     *
     * @return bit 2 of {@link #orderAttributes()}
     */
    public boolean orderAttributesMarketBid() {
        return ((orderAttributes() >>> 2) & 1L) != 0L;
    }

    /**
     * Price Stabilization
     *
     * @return bit 3 of {@link #orderAttributes()}
     */
    public boolean orderAttributesPriceStabilization() {
        return ((orderAttributes() >>> 3) & 1L) != 0L;
    }

    /**
     * Override Crossing
     *
     * @return bit 4 of {@link #orderAttributes()}
     */
    public boolean orderAttributesOverrideCrossing() {
        return ((orderAttributes() >>> 4) & 1L) != 0L;
    }

    /**
     * Undisclosed
     *
     * @return bit 5 of {@link #orderAttributes()}
     */
    public boolean orderAttributesUndisclosed() {
        return ((orderAttributes() >>> 5) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 6 through 15 of {@link #orderAttributes()}
     */
    public int orderAttributesUnused() {
        return (int) ((orderAttributes() >>> 6) & 0x3FFL);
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
     * Market participant identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantId() {
        return participantIdView.wrap(buffer, offset + PARTICIPANT_ID_OFFSET);
    }

    /**
     * Market participant identifier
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
        builder.append(", orderBookPosition=").append(orderBookPosition());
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
