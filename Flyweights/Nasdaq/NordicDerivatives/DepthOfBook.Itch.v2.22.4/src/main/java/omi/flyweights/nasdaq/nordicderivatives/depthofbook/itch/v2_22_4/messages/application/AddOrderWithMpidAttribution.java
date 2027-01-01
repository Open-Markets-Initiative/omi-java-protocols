package omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums.LotType;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums.Side;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Message;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.TextView;

/**
 * Represents the AddOrderWithMpidAttribution message from the DepthOfBook protocol.
 *
 * <p>
 * Add Order Message. Indicates that a new order has been accepted by the Genium INET Trading system and was added to the displayable book. Generated for attributed orders and quotations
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
     * Timestamp - Nanoseconds. Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The identifier assigned to the new order. NOTE: The number is only unique per Order book and side
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The type of order. Values: B = buy order, S = sell order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The type of order. Values: B = buy order, S = sell order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Rank within order book. See Appendix A, How to Build an Order Book View
     *
     * @return the value
     */
    public long orderBookPosition() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_POSITION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The visible quantity of the order. NOTE: Orders with an undisclosed quantity will have this field set to 0
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * The display price of the new order. See Data Types for field processing notes
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Additional order attributes. Applicable types may be defined by the marketplace. The field is a bit map, multiple values may be set simultaneously; 0 = Not applicable
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderAttributes() {
        return Codec.getShortBE(buffer, offset + ORDER_ATTRIBUTES_OFFSET);
    }

    /**
     * Force (value 1)
     *
     * @return bit 0 of {@link #orderAttributes()}
     */
    public boolean orderAttributesForce() {
        return (orderAttributes() & 1L) != 0L;
    }

    /**
     * Short Sell (value 2)
     *
     * @return bit 1 of {@link #orderAttributes()}
     */
    public boolean orderAttributesShortSell() {
        return ((orderAttributes() >>> 1) & 1L) != 0L;
    }

    /**
     * Market Bid (value 4)
     *
     * @return bit 2 of {@link #orderAttributes()}
     */
    public boolean orderAttributesMarketBid() {
        return ((orderAttributes() >>> 2) & 1L) != 0L;
    }

    /**
     * Price Stabilization (value 8)
     *
     * @return bit 3 of {@link #orderAttributes()}
     */
    public boolean orderAttributesPriceStabilization() {
        return ((orderAttributes() >>> 3) & 1L) != 0L;
    }

    /**
     * Override Crossing (value 16)
     *
     * @return bit 4 of {@link #orderAttributes()}
     */
    public boolean orderAttributesOverrideCrossing() {
        return ((orderAttributes() >>> 4) & 1L) != 0L;
    }

    /**
     * Undisclosed (value 32)
     *
     * @return bit 5 of {@link #orderAttributes()}
     */
    public boolean orderAttributesUndisclosed() {
        return ((orderAttributes() >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved, values 64 through 512 are not stated
     *
     * @return bits 6 through 9 of {@link #orderAttributes()}
     */
    public int orderAttributesReservedBits7To() {
        return (int) ((orderAttributes() >>> 6) & 0xFL);
    }

    /**
     * Fill-and-kill immediately (value 1024)
     *
     * @return bit 10 of {@link #orderAttributes()}
     */
    public boolean orderAttributesFillAndKillImmediately() {
        return ((orderAttributes() >>> 10) & 1L) != 0L;
    }

    /**
     * Firm color disabled (value 2048)
     *
     * @return bit 11 of {@link #orderAttributes()}
     */
    public boolean orderAttributesFirmColorDisabled() {
        return ((orderAttributes() >>> 11) & 1L) != 0L;
    }

    /**
     * Convert to aggressive, if locked market (value 4096)
     *
     * @return bit 12 of {@link #orderAttributes()}
     */
    public boolean orderAttributesConvertToAggressive() {
        return ((orderAttributes() >>> 12) & 1L) != 0L;
    }

    /**
     * Bait/implied order (value 8192)
     *
     * @return bit 13 of {@link #orderAttributes()}
     */
    public boolean orderAttributesBaitImpliedOrder() {
        return ((orderAttributes() >>> 13) & 1L) != 0L;
    }

    /**
     * Reserved, values 16384 and above are not stated
     *
     * @return bits 14 through 15 of {@link #orderAttributes()}
     */
    public int orderAttributesReservedBits15To() {
        return (int) ((orderAttributes() >>> 14) & 0x3L);
    }

    /**
     * Lot Type. Values: 0 = Undefined, 1 = Odd Lot, 2 = Round Lot, 3 = Block Lot, 4 = All or None Lot
     *
     * @return the value, or null when the protocol declares none for {@link #lotTypeRaw()}
     */
    public LotType lotType() {
        return LotType.get(lotTypeRaw());
    }

    /**
     * Lot Type. Values: 0 = Undefined, 1 = Odd Lot, 2 = Round Lot, 3 = Block Lot, 4 = All or None Lot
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
