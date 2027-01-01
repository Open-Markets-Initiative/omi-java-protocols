package omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application;

import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.enums.DecimalsInNominalValue;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.enums.DecimalsInStrikePrice;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.enums.FinancialProduct;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.enums.PutOrCall;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.enums.RankingType;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Codec;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Flyweight;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Message;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.TextView;

/**
 * Represents the OrderBookDirectory message from the GeniumInet protocol.
 *
 * <p>
 * At the start of each trading day, Order book directory messages are disseminated for all active securities, including halted securities. Intra-day transmissions may occur when new order books are added or updates to existing order books occur.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookDirectory extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Directory";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 129;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #longName()} starts, from the message's start.
     */
    public static final int LONG_NAME_OFFSET = 40;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 72;

    /**
     * Where {@link #financialProduct()} starts, from the message's start.
     */
    public static final int FINANCIAL_PRODUCT_OFFSET = 84;

    /**
     * Where {@link #tradingCurrency()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OFFSET = 85;

    /**
     * Where {@link #decimalsInPrice()} starts, from the message's start.
     */
    public static final int DECIMALS_IN_PRICE_OFFSET = 88;

    /**
     * Where {@link #decimalsInNominalValue()} starts, from the message's start.
     */
    public static final int DECIMALS_IN_NOMINAL_VALUE_OFFSET = 90;

    /**
     * Where {@link #oddLotSize()} starts, from the message's start.
     */
    public static final int ODD_LOT_SIZE_OFFSET = 92;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 96;

    /**
     * Where {@link #blockLotSize()} starts, from the message's start.
     */
    public static final int BLOCK_LOT_SIZE_OFFSET = 100;

    /**
     * Where {@link #nominalValue()} starts, from the message's start.
     */
    public static final int NOMINAL_VALUE_OFFSET = 104;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 112;

    /**
     * Where {@link #underlyingOrderBookId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ORDER_BOOK_ID_OFFSET = 113;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 117;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 121;

    /**
     * Where {@link #decimalsInStrikePrice()} starts, from the message's start.
     */
    public static final int DECIMALS_IN_STRIKE_PRICE_OFFSET = 125;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 127;

    /**
     * Where {@link #rankingType()} starts, from the message's start.
     */
    public static final int RANKING_TYPE_OFFSET = 128;

    private final TextView symbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView longNameView = new TextView(32, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView tradingCurrencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookDirectory() {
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
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book. Expired Order book IDs may be reused for new instruments.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security short name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Human-readable long name of security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longName() {
        return longNameView.wrap(buffer, offset + LONG_NAME_OFFSET);
    }

    /**
     * ISIN code identifying security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Financial product type of the order book
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductRaw()}
     */
    public FinancialProduct financialProduct() {
        return FinancialProduct.get(financialProductRaw());
    }

    /**
     * Financial product type of the order book
     *
     * @return the value as it was sent
     */
    public short financialProductRaw() {
        return (short) (buffer.getByte(offset + FINANCIAL_PRODUCT_OFFSET) & 0xFF);
    }

    /**
     * Trading currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCurrency() {
        return tradingCurrencyView.wrap(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * Trading currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * Number of decimals used in price for this order book. A value of 256 means that the instrument is traded in fractions (each fraction is 1/256)
     *
     * @return the value
     */
    public int decimalsInPrice() {
        return Codec.getShortBE(buffer, offset + DECIMALS_IN_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Number of decimals in Nominal Value
     *
     * @return the value, or null when the protocol declares none for {@link #decimalsInNominalValueRaw()}
     */
    public DecimalsInNominalValue decimalsInNominalValue() {
        return DecimalsInNominalValue.get(decimalsInNominalValueRaw());
    }

    /**
     * Number of decimals in Nominal Value
     *
     * @return the value as it was sent
     */
    public int decimalsInNominalValueRaw() {
        return Codec.getShortBE(buffer, offset + DECIMALS_IN_NOMINAL_VALUE_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the number of securities that represents an odd lot for the order book. A value of 0 indicates that this lot type is undefined for the order book
     *
     * @return the value
     */
    public long oddLotSize() {
        return Codec.getIntBE(buffer, offset + ODD_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the quantity that represents a round lot for the issue
     *
     * @return the value
     */
    public long roundLotSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the number of securities that represents a block lot for the order book. A value of 0 indicates that this lot type is undefined for the order book
     *
     * @return the value
     */
    public long blockLotSize() {
        return Codec.getIntBE(buffer, offset + BLOCK_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nominal value
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nominalValue() {
        return Codec.getLongBE(buffer, offset + NOMINAL_VALUE_OFFSET);
    }

    /**
     * Number of legs. Only applicable for combination instruments
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Order book ID of underlying instrument. Only applicable for derivative instruments except for combinations
     *
     * @return the value
     */
    public long underlyingOrderBookId() {
        return Codec.getIntBE(buffer, offset + UNDERLYING_ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Only applicable for derivative instruments
     *
     * @return the value
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Date of order expiration. Only applicable for derivative instruments. Valid format is YYYYMMDD
     *
     * @return the value
     */
    public long expirationDate() {
        return Codec.getIntBE(buffer, offset + EXPIRATION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of decimals used in Strike Price for this order book. Only applicable for derivative instruments
     *
     * @return the value, or null when the protocol declares none for {@link #decimalsInStrikePriceRaw()}
     */
    public DecimalsInStrikePrice decimalsInStrikePrice() {
        return DecimalsInStrikePrice.get(decimalsInStrikePriceRaw());
    }

    /**
     * Number of decimals used in Strike Price for this order book. Only applicable for derivative instruments
     *
     * @return the value as it was sent
     */
    public int decimalsInStrikePriceRaw() {
        return Codec.getShortBE(buffer, offset + DECIMALS_IN_STRIKE_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Option type. A value of 0 indicates that Put or Call is undefined for the order book
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Option type. A value of 0 indicates that Put or Call is undefined for the order book
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Specifies what ranking type should be used. 1 = Price Time
     *
     * @return the value, or null when the protocol declares none for {@link #rankingTypeRaw()}
     */
    public RankingType rankingType() {
        return RankingType.get(rankingTypeRaw());
    }

    /**
     * Specifies what ranking type should be used. 1 = Price Time
     *
     * @return the value as it was sent
     */
    public short rankingTypeRaw() {
        return (short) (buffer.getByte(offset + RANKING_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", symbol=").append(symbol());
        builder.append(", longName=").append(longName());
        builder.append(", isin=").append(isin());
        FinancialProduct financialProduct = financialProduct();
        if (financialProduct == null) {
            builder.append(", financialProduct=").append(financialProductRaw());
        }
        else {
            builder.append(", financialProduct=").append(financialProduct.name());
        }
        builder.append(", tradingCurrency=").append(tradingCurrency());
        builder.append(", decimalsInPrice=").append(decimalsInPrice());
        DecimalsInNominalValue decimalsInNominalValue = decimalsInNominalValue();
        if (decimalsInNominalValue == null) {
            builder.append(", decimalsInNominalValue=").append(decimalsInNominalValueRaw());
        }
        else {
            builder.append(", decimalsInNominalValue=").append(decimalsInNominalValue.name());
        }
        builder.append(", oddLotSize=").append(oddLotSize());
        builder.append(", roundLotSize=").append(roundLotSize());
        builder.append(", blockLotSize=").append(blockLotSize());
        builder.append(", nominalValue=").append(Long.toUnsignedString(nominalValue()));
        builder.append(", numberOfLegs=").append(numberOfLegs());
        builder.append(", underlyingOrderBookId=").append(underlyingOrderBookId());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", expirationDate=").append(expirationDate());
        DecimalsInStrikePrice decimalsInStrikePrice = decimalsInStrikePrice();
        if (decimalsInStrikePrice == null) {
            builder.append(", decimalsInStrikePrice=").append(decimalsInStrikePriceRaw());
        }
        else {
            builder.append(", decimalsInStrikePrice=").append(decimalsInStrikePrice.name());
        }
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        RankingType rankingType = rankingType();
        if (rankingType == null) {
            builder.append(", rankingType=").append(rankingTypeRaw());
        }
        else {
            builder.append(", rankingType=").append(rankingType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
