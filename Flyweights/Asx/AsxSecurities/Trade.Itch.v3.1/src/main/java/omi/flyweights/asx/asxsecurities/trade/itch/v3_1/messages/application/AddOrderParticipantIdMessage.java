package omi.flyweights.asx.asxsecurities.trade.itch.v3_1.messages.application;

import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.enums.LotType;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.enums.Side;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.types.Codec;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.types.Flyweight;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.types.Message;
import omi.flyweights.asx.asxsecurities.trade.itch.v3_1.types.TextView;

/**
 * Represents the AddOrderParticipantIdMessage message from the Trade protocol.
 *
 * <p>
 * This message will be generated for non-anonymous instruments in ASX Trade
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderParticipantIdMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Participant Id Message";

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
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Where {@link #exchangeOrderType()} starts, from the message's start.
     */
    public static final int EXCHANGE_ORDER_TYPE_OFFSET = 33;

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
    public AddOrderParticipantIdMessage() {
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
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The identifier assigned to the new order. Note that the number is only unique per order book and side.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Denotes the primary identifier of an order book (instrument).
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The type of order being added.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The type of order being added.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Rank within the order book. See Building an Order Book View for details.
     *
     * @return the value
     */
    public long orderBookPosition() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_POSITION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The visible quantity of the order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * The price of the new order. Refer to Data Types for field processing notes.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Order Attributes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short exchangeOrderType() {
        return Codec.getShortBE(buffer, offset + EXCHANGE_ORDER_TYPE_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 1 of {@link #exchangeOrderType()}
     */
    public int exchangeOrderTypeReserved2Bits() {
        return (int) (exchangeOrderType() & 0x3L);
    }

    /**
     * Market Bid
     *
     * @return bit 2 of {@link #exchangeOrderType()}
     */
    public boolean exchangeOrderTypeMarketBid() {
        return ((exchangeOrderType() >>> 2) & 1L) != 0L;
    }

    /**
     * Price Stabilisation
     *
     * @return bit 3 of {@link #exchangeOrderType()}
     */
    public boolean exchangeOrderTypePriceStabilisation() {
        return ((exchangeOrderType() >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved bit
     *
     * @return bit 4 of {@link #exchangeOrderType()}
     */
    public boolean exchangeOrderTypeReservedBit() {
        return ((exchangeOrderType() >>> 4) & 1L) != 0L;
    }

    /**
     * Undisclosed
     *
     * @return bit 5 of {@link #exchangeOrderType()}
     */
    public boolean exchangeOrderTypeUndisclosed() {
        return ((exchangeOrderType() >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved bit
     *
     * @return bits 6 through 12 of {@link #exchangeOrderType()}
     */
    public int exchangeOrderTypeReserved7Bits() {
        return (int) ((exchangeOrderType() >>> 6) & 0x7FL);
    }

    /**
     * Implied order
     *
     * @return bit 13 of {@link #exchangeOrderType()}
     */
    public boolean exchangeOrderTypeImpliedOrder() {
        return ((exchangeOrderType() >>> 13) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 14 through 15 of {@link #exchangeOrderType()}
     */
    public int exchangeOrderTypeUnusedReserved2Bits() {
        return (int) ((exchangeOrderType() >>> 14) & 0x3L);
    }

    /**
     * Lot Type value
     *
     * @return the value, or null when the protocol declares none for {@link #lotTypeRaw()}
     */
    public LotType lotType() {
        return LotType.get(lotTypeRaw());
    }

    /**
     * Lot Type value
     *
     * @return the value as it was sent
     */
    public short lotTypeRaw() {
        return (short) (buffer.getByte(offset + LOT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Participant identifier associated with the entered order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantId() {
        return participantIdView.wrap(buffer, offset + PARTICIPANT_ID_OFFSET);
    }

    /**
     * Participant identifier associated with the entered order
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
        builder.append(", exchangeOrderType=").append(exchangeOrderType());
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
