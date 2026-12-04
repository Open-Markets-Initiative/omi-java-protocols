package omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums.Side;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Codec;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Flyweight;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.TextView;

/**
 * Represents the AddAttributedOrderMessage message from the MarketData protocol.
 *
 * <p>
 * Sent when an order carrying the identity of the submitting firm is added to the order book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddAttributedOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Attributed Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 13;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 17;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #attribution()} starts, from the message's start.
     */
    public static final int ATTRIBUTION_OFFSET = 29;

    /**
     * Where {@link #addAttributedOrderFlags()} starts, from the message's start.
     */
    public static final int ADD_ATTRIBUTED_ORDER_FLAGS_OFFSET = 40;

    private final TextView attributionView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddAttributedOrderMessage() {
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
     * Nanoseconds since the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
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
     * Whether the order is a buy or a sell.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Whether the order is a buy or a sell.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Displayed quantity of the order.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument the request relates to. Contains only spaces if it does not relate to an instrument and the Segment field is populated.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Identity of the firm that submitted the order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView attribution() {
        return attributionView.wrap(buffer, offset + ATTRIBUTION_OFFSET);
    }

    /**
     * Order level flags carried on the Add Attributed Order message.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte addAttributedOrderFlags() {
        return buffer.getByte(offset + ADD_ATTRIBUTED_ORDER_FLAGS_OFFSET);
    }

    /**
     * Regular
     *
     * @return bit 0 of {@link #addAttributedOrderFlags()}
     */
    public boolean addAttributedOrderFlagsRegular() {
        return (addAttributedOrderFlags() & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 1 through 4 of {@link #addAttributedOrderFlags()}
     */
    public int addAttributedOrderFlagsUnused4() {
        return (int) ((addAttributedOrderFlags() >>> 1) & 0xFL);
    }

    /**
     * Bulletin Board
     *
     * @return bit 5 of {@link #addAttributedOrderFlags()}
     */
    public boolean addAttributedOrderFlagsBulletinBoard() {
        return ((addAttributedOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 6 through 7 of {@link #addAttributedOrderFlags()}
     */
    public int addAttributedOrderFlagsUnused2() {
        return (int) ((addAttributedOrderFlags() >>> 6) & 0x3L);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", price=").append(price());
        builder.append(", attribution=").append(attribution());
        builder.append(", addAttributedOrderFlags=").append(addAttributedOrderFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
