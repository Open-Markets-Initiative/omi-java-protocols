package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.Side;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.TextView;

/**
 * Represents the DeletePricePointMessage message from the RealTime protocol.
 *
 * <p>
 * Communicates the removal of a price point.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DeletePricePointMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Delete Price Point Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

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
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 17;

    /**
     * Where {@link #priceLevel()} starts, from the message's start.
     */
    public static final int PRICE_LEVEL_OFFSET = 18;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DeletePricePointMessage() {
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
     * Price Level of the order. A smaller number will denote a more marketable price point. A Price Level of 0 will denote market orders.
     *
     * @return the value
     */
    public short priceLevel() {
        return (short) (buffer.getByte(offset + PRICE_LEVEL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", symbol=").append(symbol());
        builder.append(", pricePointSubBookFlags=").append(pricePointSubBookFlags());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", priceLevel=").append(priceLevel());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
