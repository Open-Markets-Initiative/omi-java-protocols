package omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application;

import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Codec;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Flyweight;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Message;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.TextView;

/**
 * Represents the OrderbookDirectoryMessage message from the Pts protocol.
 *
 * <p>
 * Orderbook Directory Messages provide information about order books available in the Japannext PTS execution system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderbookDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Orderbook Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 4;

    /**
     * Where {@link #orderbookCode()} starts, from the message's start.
     */
    public static final int ORDERBOOK_CODE_OFFSET = 8;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 20;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 24;

    /**
     * Where {@link #priceTickSizeTableId()} starts, from the message's start.
     */
    public static final int PRICE_TICK_SIZE_TABLE_ID_OFFSET = 28;

    /**
     * Where {@link #priceDecimals()} starts, from the message's start.
     */
    public static final int PRICE_DECIMALS_OFFSET = 32;

    /**
     * Where {@link #upperPriceLimit()} starts, from the message's start.
     */
    public static final int UPPER_PRICE_LIMIT_OFFSET = 36;

    /**
     * The decimal places of {@link #upperPriceLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_PRICE_LIMIT_DECIMALS = 1;

    /**
     * Where {@link #lowerPriceLimit()} starts, from the message's start.
     */
    public static final int LOWER_PRICE_LIMIT_OFFSET = 40;

    /**
     * The decimal places of {@link #lowerPriceLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_PRICE_LIMIT_DECIMALS = 1;

    private final TextView orderbookIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView orderbookCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView groupView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderbookDirectoryMessage() {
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
     * Number of nanoseconds since last Timestamp – Seconds Message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Securities Identification Code Committee (SICC) code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderbookId() {
        return orderbookIdView.wrap(buffer, offset + ORDERBOOK_ID_OFFSET);
    }

    /**
     * Securities Identification Code Committee (SICC) code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long orderbookIdRaw() {
        return (Codec.getIntBE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * International Securities Identification Number (ISIN).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderbookCode() {
        return orderbookCodeView.wrap(buffer, offset + ORDERBOOK_CODE_OFFSET);
    }

    /**
     * Order book group identifier. Blank if system-wide event.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Order book group identifier. Blank if system-wide event.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getIntBE(buffer, offset + GROUP_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Number of shares that represent a round lot.
     *
     * @return the value
     */
    public long roundLotSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price tick size table identifier.
     *
     * @return the value
     */
    public long priceTickSizeTableId() {
        return Codec.getIntBE(buffer, offset + PRICE_TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of decimal places in price fields. Value is 1.
     *
     * @return the value
     */
    public long priceDecimals() {
        return Codec.getIntBE(buffer, offset + PRICE_DECIMALS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Maximum tradable price.
     *
     * @return the raw integer, the value times ten to the power of UPPER_PRICE_LIMIT_DECIMALS
     */
    public long upperPriceLimit() {
        return Codec.getIntBE(buffer, offset + UPPER_PRICE_LIMIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum tradable price.
     *
     * @return the raw integer, the value times ten to the power of LOWER_PRICE_LIMIT_DECIMALS
     */
    public long lowerPriceLimit() {
        return Codec.getIntBE(buffer, offset + LOWER_PRICE_LIMIT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderbookId=").append(orderbookId());
        builder.append(", orderbookCode=").append(orderbookCode());
        builder.append(", group=").append(group());
        builder.append(", roundLotSize=").append(roundLotSize());
        builder.append(", priceTickSizeTableId=").append(priceTickSizeTableId());
        builder.append(", priceDecimals=").append(priceDecimals());
        builder.append(", upperPriceLimit=").append(upperPriceLimit());
        builder.append(", lowerPriceLimit=").append(lowerPriceLimit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
