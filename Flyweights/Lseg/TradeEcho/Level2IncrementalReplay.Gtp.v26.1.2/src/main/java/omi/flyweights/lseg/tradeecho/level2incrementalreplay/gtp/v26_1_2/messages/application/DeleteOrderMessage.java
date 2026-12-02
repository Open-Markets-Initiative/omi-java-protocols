package omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.messages.application;

import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.enums.OrderBookType;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.enums.Side;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.enums.SourceVenue;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.types.Codec;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.types.Flyweight;
import omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v26_1_2.types.Message;

/**
 * Represents the DeleteOrderMessage message from the Level2IncrementalReplay protocol.
 *
 * <p>
 * Sent to instruct recipients to delete a quote
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeleteOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Delete Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 16;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 24;

    /**
     * Where {@link #orderBookType()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_TYPE_OFFSET = 25;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 26;

    /**
     * Where {@link #previousPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #previousPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_PRICE_DECIMALS = 8;

    /**
     * Where {@link #previousQuantity()} starts, from the message's start.
     */
    public static final int PREVIOUS_QUANTITY_OFFSET = 36;

    /**
     * The decimal places of {@link #previousQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_QUANTITY_DECIMALS = 8;

    /**
     * Where {@link #internalId()} starts, from the message's start.
     */
    public static final int INTERNAL_ID_OFFSET = 44;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeleteOrderMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Unique identifier of the order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * GTP Instrument identifier.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Side of the order that was deleted.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order that was deleted.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order book type the status applies to.
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookTypeRaw()}
     */
    public OrderBookType orderBookType() {
        return OrderBookType.get(orderBookTypeRaw());
    }

    /**
     * Order book type the status applies to.
     *
     * @return the value as it was sent
     */
    public short orderBookTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * Price of the order that was deleted from the book.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_PRICE_DECIMALS
     */
    public long previousPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + PREVIOUS_PRICE_OFFSET, 8);
    }

    /**
     * Quantity of the order that was deleted from the book.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_QUANTITY_DECIMALS
     */
    public long previousQuantity() {
        return Codec.getLongLE(buffer, offset + PREVIOUS_QUANTITY_OFFSET);
    }

    /**
     * Internal ID for system use. This field should be ignored by consumers.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long internalId() {
        return Codec.getLongLE(buffer, offset + INTERNAL_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrderBookType orderBookType = orderBookType();
        if (orderBookType == null) {
            builder.append(", orderBookType=").append(orderBookTypeRaw());
        }
        else {
            builder.append(", orderBookType=").append(orderBookType.name());
        }
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", previousPrice=").append(previousPrice());
        builder.append(", previousQuantity=").append(Long.toUnsignedString(previousQuantity()));
        builder.append(", internalId=").append(Long.toUnsignedString(internalId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
