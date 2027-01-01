package omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.messages.application;

import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.enums.FinancialProduct;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.enums.NumberOfDecimalsInNominalValue;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.enums.NumberOfDecimalsInStrikePrice;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.enums.PutOrCall;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.enums.RankingType;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.Codec;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.Flyweight;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.Message;
import omi.flyweights.aix.aixmarket.geniuminet.glimpse.v1_0.types.TextView;

/**
 * Represents the OrderBookDirectoryMessage message from the GeniumInet protocol.
 *
 * <p>
 * Order book directory messages are disseminated for all active securities, including halted securities, in the AIX Trading system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Directory Message";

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
     * Where {@link #numberOfDecimalsInPrice()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_IN_PRICE_OFFSET = 88;

    /**
     * Where {@link #numberOfDecimalsInNominalValue()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_IN_NOMINAL_VALUE_OFFSET = 90;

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
     * Where {@link #numberOfDecimalsInStrikePrice()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_IN_STRIKE_PRICE_OFFSET = 125;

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
    public OrderBookDirectoryMessage() {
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
     * Denotes the primary identifier of an order book.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security short name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Human-readable long name of security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longName() {
        return longNameView.wrap(buffer, offset + LONG_NAME_OFFSET);
    }

    /**
     * ISIN code identifying security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Financial product type.
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductRaw()}
     */
    public FinancialProduct financialProduct() {
        return FinancialProduct.get(financialProductRaw());
    }

    /**
     * Financial product type.
     *
     * @return the value as it was sent
     */
    public short financialProductRaw() {
        return (short) (buffer.getByte(offset + FINANCIAL_PRODUCT_OFFSET) & 0xFF);
    }

    /**
     * Trading currency.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCurrency() {
        return tradingCurrencyView.wrap(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * Trading currency.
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
     * This value defines the number of decimals used in price for this order book.
     *
     * @return the value
     */
    public int numberOfDecimalsInPrice() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * This value defines the number of decimals in Nominal Value.
     *
     * @return the value, or null when the protocol declares none for {@link #numberOfDecimalsInNominalValueRaw()}
     */
    public NumberOfDecimalsInNominalValue numberOfDecimalsInNominalValue() {
        return NumberOfDecimalsInNominalValue.get(numberOfDecimalsInNominalValueRaw());
    }

    /**
     * This value defines the number of decimals in Nominal Value.
     *
     * @return the value as it was sent
     */
    public int numberOfDecimalsInNominalValueRaw() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_NOMINAL_VALUE_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the number of securities that represents an odd lot for the order book.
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
     * Indicates the number of securities that represents an odd lot for the order book.
     *
     * @return the value
     */
    public long blockLotSize() {
        return Codec.getIntBE(buffer, offset + BLOCK_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nominal value.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nominalValue() {
        return Codec.getLongBE(buffer, offset + NOMINAL_VALUE_OFFSET);
    }

    /**
     * Order book ID of underlying instrument.
     *
     * @return the value
     */
    public long underlyingOrderBookId() {
        return Codec.getIntBE(buffer, offset + UNDERLYING_ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Strike Price
     *
     * @return the value
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Date of expiration.
     *
     * @return the value
     */
    public long expirationDate() {
        return Codec.getIntBE(buffer, offset + EXPIRATION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of decimals used in Strike Price for this order book.
     *
     * @return the value, or null when the protocol declares none for {@link #numberOfDecimalsInStrikePriceRaw()}
     */
    public NumberOfDecimalsInStrikePrice numberOfDecimalsInStrikePrice() {
        return NumberOfDecimalsInStrikePrice.get(numberOfDecimalsInStrikePriceRaw());
    }

    /**
     * Number of decimals used in Strike Price for this order book.
     *
     * @return the value as it was sent
     */
    public int numberOfDecimalsInStrikePriceRaw() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_STRIKE_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Option type.
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Option type.
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Specify what ranking type should be used.
     *
     * @return the value, or null when the protocol declares none for {@link #rankingTypeRaw()}
     */
    public RankingType rankingType() {
        return RankingType.get(rankingTypeRaw());
    }

    /**
     * Specify what ranking type should be used.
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
        builder.append(", numberOfDecimalsInPrice=").append(numberOfDecimalsInPrice());
        NumberOfDecimalsInNominalValue numberOfDecimalsInNominalValue = numberOfDecimalsInNominalValue();
        if (numberOfDecimalsInNominalValue == null) {
            builder.append(", numberOfDecimalsInNominalValue=").append(numberOfDecimalsInNominalValueRaw());
        }
        else {
            builder.append(", numberOfDecimalsInNominalValue=").append(numberOfDecimalsInNominalValue.name());
        }
        builder.append(", oddLotSize=").append(oddLotSize());
        builder.append(", roundLotSize=").append(roundLotSize());
        builder.append(", blockLotSize=").append(blockLotSize());
        builder.append(", nominalValue=").append(Long.toUnsignedString(nominalValue()));
        builder.append(", underlyingOrderBookId=").append(underlyingOrderBookId());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", expirationDate=").append(expirationDate());
        NumberOfDecimalsInStrikePrice numberOfDecimalsInStrikePrice = numberOfDecimalsInStrikePrice();
        if (numberOfDecimalsInStrikePrice == null) {
            builder.append(", numberOfDecimalsInStrikePrice=").append(numberOfDecimalsInStrikePriceRaw());
        }
        else {
            builder.append(", numberOfDecimalsInStrikePrice=").append(numberOfDecimalsInStrikePrice.name());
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
