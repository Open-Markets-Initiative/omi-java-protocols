package omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.messages.application;

import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums.OrderBookType;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums.Side;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums.SourceVenue;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.types.Codec;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.types.Flyweight;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.types.Message;

/**
 * Represents the OrderModifyMessage message from the Level2IncrementalReplay protocol.
 *
 * <p>
 * Sent to instruct recipients to update an order's price and/or size on the retrospective order book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modify Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 77;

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
     * Where {@link #orderModifyFlags()} starts, from the message's start.
     */
    public static final int ORDER_MODIFY_FLAGS_OFFSET = 25;

    /**
     * Where {@link #orderBookType()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_TYPE_OFFSET = 26;

    /**
     * Where {@link #newQuantity()} starts, from the message's start.
     */
    public static final int NEW_QUANTITY_OFFSET = 27;

    /**
     * The decimal places of {@link #newQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int NEW_QUANTITY_DECIMALS = 8;

    /**
     * Where {@link #newPrice()} starts, from the message's start.
     */
    public static final int NEW_PRICE_OFFSET = 35;

    /**
     * The decimal places of {@link #newPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEW_PRICE_DECIMALS = 8;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 51;

    /**
     * Where {@link #previousPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_PRICE_OFFSET = 53;

    /**
     * The decimal places of {@link #previousPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_PRICE_DECIMALS = 8;

    /**
     * Where {@link #previousQuantity()} starts, from the message's start.
     */
    public static final int PREVIOUS_QUANTITY_OFFSET = 61;

    /**
     * The decimal places of {@link #previousQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_QUANTITY_DECIMALS = 8;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 69;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifyMessage() {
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
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order Modify Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte orderModifyFlags() {
        return buffer.getByte(offset + ORDER_MODIFY_FLAGS_OFFSET);
    }

    /**
     * Priority Flag
     *
     * @return bit 0 of {@link #orderModifyFlags()}
     */
    public boolean orderModifyFlagsPriorityFlag() {
        return (orderModifyFlags() & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 1 through 7 of {@link #orderModifyFlags()}
     */
    public int orderModifyFlagsUnused() {
        return (int) ((orderModifyFlags() >>> 1) & 0x7FL);
    }

    /**
     * Order book the status applies to.
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookTypeRaw()}
     */
    public OrderBookType orderBookType() {
        return OrderBookType.get(orderBookTypeRaw());
    }

    /**
     * Order book the status applies to.
     *
     * @return the value as it was sent
     */
    public short orderBookTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * New displayed quantity of the order.
     *
     * @return the raw integer, the value times ten to the power of NEW_QUANTITY_DECIMALS
     */
    public long newQuantity() {
        return Codec.getLongLE(buffer, offset + NEW_QUANTITY_OFFSET);
    }

    /**
     * New price of the order.
     *
     * @return the raw integer, the value times ten to the power of NEW_PRICE_DECIMALS
     */
    public long newPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + NEW_PRICE_OFFSET, 8);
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
     * Previous price of the order.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_PRICE_DECIMALS
     */
    public long previousPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + PREVIOUS_PRICE_OFFSET, 8);
    }

    /**
     * Previous displayed quantity of the order.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_QUANTITY_DECIMALS
     */
    public long previousQuantity() {
        return Codec.getLongLE(buffer, offset + PREVIOUS_QUANTITY_OFFSET);
    }

    /**
     * Transaction execution timestamp as reported by the upstream system.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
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
        builder.append(", orderModifyFlags=").append(orderModifyFlags());
        OrderBookType orderBookType = orderBookType();
        if (orderBookType == null) {
            builder.append(", orderBookType=").append(orderBookTypeRaw());
        }
        else {
            builder.append(", orderBookType=").append(orderBookType.name());
        }
        builder.append(", newQuantity=").append(Long.toUnsignedString(newQuantity()));
        builder.append(", newPrice=").append(newPrice());
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", previousPrice=").append(previousPrice());
        builder.append(", previousQuantity=").append(Long.toUnsignedString(previousQuantity()));
        builder.append(", transactionTime=").append(transactionTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
