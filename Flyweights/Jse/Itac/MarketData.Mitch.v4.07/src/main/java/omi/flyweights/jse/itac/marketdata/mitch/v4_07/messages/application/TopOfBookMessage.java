package omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums.Action;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums.Side;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Codec;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Flyweight;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;

/**
 * Represents the TopOfBookMessage message from the MarketData protocol.
 *
 * <p>
 * Disseminates the best price on one side of an instrument for recipients that do not maintain an order by order book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopOfBookMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Top Of Book Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #reserveField()} starts, from the message's start.
     */
    public static final int RESERVE_FIELD_OFFSET = 8;

    /**
     * Where {@link #subBookFlags()} starts, from the message's start.
     */
    public static final int SUB_BOOK_FLAGS_OFFSET = 10;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 11;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 21;

    /**
     * Where {@link #marketOrderQuantity()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_QUANTITY_OFFSET = 25;

    /**
     * Where {@link #splits()} starts, from the message's start.
     */
    public static final int SPLITS_OFFSET = 31;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopOfBookMessage() {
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
     * Instrument the request relates to. Contains only spaces if it does not relate to an instrument and the Segment field is populated.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reserved for future use.
     *
     * @return the value
     */
    public int reserveField() {
        return Codec.getShortLE(buffer, offset + RESERVE_FIELD_OFFSET) & 0xFFFF;
    }

    /**
     * Order books a message relates to, as a bitmask. The document labels this field Sub Book, the same label it gives the single valued order book code on the trade and statistics messages; the two are different encodings. Bit 0 is the rightmost bit of the byte.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte subBookFlags() {
        return buffer.getByte(offset + SUB_BOOK_FLAGS_OFFSET);
    }

    /**
     * Regular
     *
     * @return bit 0 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsRegular() {
        return (subBookFlags() & 1L) != 0L;
    }

    /**
     * Off Book
     *
     * @return bit 1 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsOffBook() {
        return ((subBookFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 2 through 4 of {@link #subBookFlags()}
     */
    public int subBookFlagsUnused() {
        return (int) ((subBookFlags() >>> 2) & 0x7L);
    }

    /**
     * Bulletin Board
     *
     * @return bit 5 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsBulletinBoard() {
        return ((subBookFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Negotiated Trades
     *
     * @return bit 6 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsNegotiatedTrades() {
        return ((subBookFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * FX Auction
     *
     * @return bit 7 of {@link #subBookFlags()}
     */
    public boolean subBookFlagsFxAuction() {
        return ((subBookFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * Whether the update revises or removes the price level.
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * Whether the update revises or removes the price level.
     *
     * @return the value as it was sent
     */
    public char actionRaw() {
        return (char) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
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
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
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
     * Cumulative visible size of market orders.
     *
     * @return the value
     */
    public long marketOrderQuantity() {
        return Codec.getIntLE(buffer, offset + MARKET_ORDER_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cumulative visible orders at the best price, including all market orders during auctions. Zero on a delete action.
     *
     * @return the value
     */
    public long splits() {
        return Codec.getIntLE(buffer, offset + SPLITS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", reserveField=").append(reserveField());
        builder.append(", subBookFlags=").append(subBookFlags());
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        builder.append(", marketOrderQuantity=").append(marketOrderQuantity());
        builder.append(", splits=").append(splits());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
