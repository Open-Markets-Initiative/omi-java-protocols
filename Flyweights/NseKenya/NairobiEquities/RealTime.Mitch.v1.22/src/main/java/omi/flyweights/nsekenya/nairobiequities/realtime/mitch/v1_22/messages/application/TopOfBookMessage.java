package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.Side;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.TopOfBookAction;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.TextView;

/**
 * Represents the TopOfBookMessage message from the RealTime protocol.
 *
 * <p>
 * Communicates the best price and cumulative visible size of a side of an order book.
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
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #pricePointSubBookFlags()} starts, from the message's start.
     */
    public static final int PRICE_POINT_SUB_BOOK_FLAGS_OFFSET = 16;

    /**
     * Where {@link #topOfBookAction()} starts, from the message's start.
     */
    public static final int TOP_OF_BOOK_ACTION_OFFSET = 17;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 18;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 23;

    /**
     * Where {@link #marketOrderQuantity()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_QUANTITY_OFFSET = 27;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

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
     * Nanoseconds offset from the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument's symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Order books of an Update Price Point, Delete Price Point or Top of Book message, one bit per book. The document labels this field Sub book or Sub Book; it defines no bit 1 or bit 7, and its bit 6 is Default Auction.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte pricePointSubBookFlags() {
        return buffer.getByte(offset + PRICE_POINT_SUB_BOOK_FLAGS_OFFSET);
    }

    /**
     * Regular order book
     *
     * @return bit 0 of {@link #pricePointSubBookFlags()}
     */
    public boolean pricePointSubBookFlagsRegular() {
        return (pricePointSubBookFlags() & 1L) != 0L;
    }

    /**
     * Not defined
     *
     * @return bit 1 of {@link #pricePointSubBookFlags()}
     */
    public boolean pricePointSubBookFlagsReserved11() {
        return ((pricePointSubBookFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Block Trade order book
     *
     * @return bit 2 of {@link #pricePointSubBookFlags()}
     */
    public boolean pricePointSubBookFlagsBlockTrade() {
        return ((pricePointSubBookFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Odd Lot order book
     *
     * @return bit 3 of {@link #pricePointSubBookFlags()}
     */
    public boolean pricePointSubBookFlagsOddLot() {
        return ((pricePointSubBookFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Early Settlement order book
     *
     * @return bit 4 of {@link #pricePointSubBookFlags()}
     */
    public boolean pricePointSubBookFlagsEarlySettlement() {
        return ((pricePointSubBookFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Bulletin Board order book
     *
     * @return bit 5 of {@link #pricePointSubBookFlags()}
     */
    public boolean pricePointSubBookFlagsBulletinBoard() {
        return ((pricePointSubBookFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Default Auction order book
     *
     * @return bit 6 of {@link #pricePointSubBookFlags()}
     */
    public boolean pricePointSubBookFlagsDefaultAuction() {
        return ((pricePointSubBookFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Not defined
     *
     * @return bit 7 of {@link #pricePointSubBookFlags()}
     */
    public boolean pricePointSubBookFlagsReserved7() {
        return ((pricePointSubBookFlags() >>> 7) & 1L) != 0L;
    }

    /**
     * Action on the top of book. The document names this field Action.
     *
     * @return the value, or null when the protocol declares none for {@link #topOfBookActionRaw()}
     */
    public TopOfBookAction topOfBookAction() {
        return TopOfBookAction.get(topOfBookActionRaw());
    }

    /**
     * Action on the top of book. The document names this field Action.
     *
     * @return the value as it was sent
     */
    public char topOfBookActionRaw() {
        return (char) (buffer.getByte(offset + TOP_OF_BOOK_ACTION_OFFSET) & 0xFF);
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
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", symbol=").append(symbol());
        builder.append(", pricePointSubBookFlags=").append(pricePointSubBookFlags());
        TopOfBookAction topOfBookAction = topOfBookAction();
        if (topOfBookAction == null) {
            builder.append(", topOfBookAction=").append(topOfBookActionRaw());
        }
        else {
            builder.append(", topOfBookAction=").append(topOfBookAction.name());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
