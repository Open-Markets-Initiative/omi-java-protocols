package omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.messages.application;

import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.enums.AttentionFlag;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.enums.RestrictionOfMarketOrder;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.enums.TerminationFlag;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.types.Codec;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.types.Flyweight;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.types.Message;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.types.TextView;

/**
 * Represents the OrderbookDirectoryMessage message from the Pts protocol.
 *
 * <p>
 * The Orderbook Directory Message is used to disseminate orderbook information for all active orderbooks.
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
    public static final int BYTE_LENGTH = 59;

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
     * Where {@link #exchangeSymbol()} starts, from the message's start.
     */
    public static final int EXCHANGE_SYMBOL_OFFSET = 20;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 32;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 36;

    /**
     * Where {@link #priceTickSizeTableId()} starts, from the message's start.
     */
    public static final int PRICE_TICK_SIZE_TABLE_ID_OFFSET = 40;

    /**
     * Where {@link #priceDecimals()} starts, from the message's start.
     */
    public static final int PRICE_DECIMALS_OFFSET = 44;

    /**
     * Where {@link #upperPriceLimit()} starts, from the message's start.
     */
    public static final int UPPER_PRICE_LIMIT_OFFSET = 48;

    /**
     * The decimal places of {@link #upperPriceLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_PRICE_LIMIT_DECIMALS = 2;

    /**
     * Where {@link #lowerPriceLimit()} starts, from the message's start.
     */
    public static final int LOWER_PRICE_LIMIT_OFFSET = 52;

    /**
     * The decimal places of {@link #lowerPriceLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_PRICE_LIMIT_DECIMALS = 2;

    /**
     * Where {@link #restrictionOfMarketOrder()} starts, from the message's start.
     */
    public static final int RESTRICTION_OF_MARKET_ORDER_OFFSET = 56;

    /**
     * Where {@link #attentionFlag()} starts, from the message's start.
     */
    public static final int ATTENTION_FLAG_OFFSET = 57;

    /**
     * Where {@link #terminationFlag()} starts, from the message's start.
     */
    public static final int TERMINATION_FLAG_OFFSET = 58;

    private final TextView orderbookIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView orderbookCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView exchangeSymbolView = new TextView(12, (byte) ' ', false, true);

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
     * Number of nanoseconds since last Timestamp Seconds Message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Orderbook ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderbookId() {
        return orderbookIdView.wrap(buffer, offset + ORDERBOOK_ID_OFFSET);
    }

    /**
     * Orderbook ID.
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
     * Exchange Symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeSymbol() {
        return exchangeSymbolView.wrap(buffer, offset + EXCHANGE_SYMBOL_OFFSET);
    }

    /**
     * Orderbook group identifier. Blank if system wide event.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Orderbook group identifier. Blank if system wide event.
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
     * Number of decimal places in price fields. Value is 2.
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

    /**
     * Restriction of Market Order.
     *
     * @return the value, or null when the protocol declares none for {@link #restrictionOfMarketOrderRaw()}
     */
    public RestrictionOfMarketOrder restrictionOfMarketOrder() {
        return RestrictionOfMarketOrder.get(restrictionOfMarketOrderRaw());
    }

    /**
     * Restriction of Market Order.
     *
     * @return the value as it was sent
     */
    public char restrictionOfMarketOrderRaw() {
        return (char) (buffer.getByte(offset + RESTRICTION_OF_MARKET_ORDER_OFFSET) & 0xFF);
    }

    /**
     * Security under supervision.
     *
     * @return the value, or null when the protocol declares none for {@link #attentionFlagRaw()}
     */
    public AttentionFlag attentionFlag() {
        return AttentionFlag.get(attentionFlagRaw());
    }

    /**
     * Security under supervision.
     *
     * @return the value as it was sent
     */
    public char attentionFlagRaw() {
        return (char) (buffer.getByte(offset + ATTENTION_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Security to be delisted.
     *
     * @return the value, or null when the protocol declares none for {@link #terminationFlagRaw()}
     */
    public TerminationFlag terminationFlag() {
        return TerminationFlag.get(terminationFlagRaw());
    }

    /**
     * Security to be delisted.
     *
     * @return the value as it was sent
     */
    public char terminationFlagRaw() {
        return (char) (buffer.getByte(offset + TERMINATION_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderbookId=").append(orderbookId());
        builder.append(", orderbookCode=").append(orderbookCode());
        builder.append(", exchangeSymbol=").append(exchangeSymbol());
        builder.append(", group=").append(group());
        builder.append(", roundLotSize=").append(roundLotSize());
        builder.append(", priceTickSizeTableId=").append(priceTickSizeTableId());
        builder.append(", priceDecimals=").append(priceDecimals());
        builder.append(", upperPriceLimit=").append(upperPriceLimit());
        builder.append(", lowerPriceLimit=").append(lowerPriceLimit());
        RestrictionOfMarketOrder restrictionOfMarketOrder = restrictionOfMarketOrder();
        if (restrictionOfMarketOrder == null) {
            builder.append(", restrictionOfMarketOrder=").append(restrictionOfMarketOrderRaw());
        }
        else {
            builder.append(", restrictionOfMarketOrder=").append(restrictionOfMarketOrder.name());
        }
        AttentionFlag attentionFlag = attentionFlag();
        if (attentionFlag == null) {
            builder.append(", attentionFlag=").append(attentionFlagRaw());
        }
        else {
            builder.append(", attentionFlag=").append(attentionFlag.name());
        }
        TerminationFlag terminationFlag = terminationFlag();
        if (terminationFlag == null) {
            builder.append(", terminationFlag=").append(terminationFlagRaw());
        }
        else {
            builder.append(", terminationFlag=").append(terminationFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
