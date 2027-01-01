package omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums.FinancialProduct;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums.OptionStyle;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums.PhysicalDelivery;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.enums.PutOrCall;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.Message;
import omi.flyweights.nasdaq.nordicderivatives.marketdata.geniumamd.v2_28_7.types.TextView;

/**
 * Represents the OrderBookDirectory message from the MarketData protocol.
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
    public static final int BYTE_LENGTH = 153;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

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
     * Where {@link #numberOfDecimalsInStrikePrice()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_IN_STRIKE_PRICE_OFFSET = 125;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 127;

    /**
     * Where {@link #notationDate()} starts, from the message's start.
     */
    public static final int NOTATION_DATE_OFFSET = 128;

    /**
     * Where {@link #firstTradingDateAndTime()} starts, from the message's start.
     */
    public static final int FIRST_TRADING_DATE_AND_TIME_OFFSET = 132;

    /**
     * Where {@link #lastTradingDateAndTime()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DATE_AND_TIME_OFFSET = 140;

    /**
     * Where {@link #countryId()} starts, from the message's start.
     */
    public static final int COUNTRY_ID_OFFSET = 148;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 149;

    /**
     * Where {@link #physicalDelivery()} starts, from the message's start.
     */
    public static final int PHYSICAL_DELIVERY_OFFSET = 150;

    /**
     * Where {@link #optionStyle()} starts, from the message's start.
     */
    public static final int OPTION_STYLE_OFFSET = 151;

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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments.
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
     * Values: 0 = Not applicable 1 = Option 2 = Forward 3 = Future 4 = FRA 5 = Cash 6 = Payment 7 = Exchange Rate 8 = Interest Rate Swap 9 = REPO 10 = Synthetic Box Leg/Reference 11 = Standard Combination 12 = Guarantee 13 = OTC General 14 = Equity Warrant 15 = Security Lending 16 = Non deliverable rolling spot 17 = Strip
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductRaw()}
     */
    public FinancialProduct financialProduct() {
        return FinancialProduct.get(financialProductRaw());
    }

    /**
     * Values: 0 = Not applicable 1 = Option 2 = Forward 3 = Future 4 = FRA 5 = Cash 6 = Payment 7 = Exchange Rate 8 = Interest Rate Swap 9 = REPO 10 = Synthetic Box Leg/Reference 11 = Standard Combination 12 = Guarantee 13 = OTC General 14 = Equity Warrant 15 = Security Lending 16 = Non deliverable rolling spot 17 = Strip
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
     * This value defines the number of decimals used in price for this order book. NOTE: A value of 256 means that the instrument is traded in fractions (each fraction is 1/256).
     *
     * @return the value
     */
    public int numberOfDecimalsInPrice() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * This value defines the number of decimals in Nom- inal Value.
     *
     * @return the value
     */
    public int numberOfDecimalsInNominalValue() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_NOMINAL_VALUE_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the number of securities that represent an odd lot for the order book. NOTE: A value of 0 indicates that this lot type is undefined for the order book. The document states no data type for this field. Numeric is taken from the Nasdaq Nordic Equities TotalView Itch specification, which types Round Lot Size as Integer.
     *
     * @return the value
     */
    public long oddLotSize() {
        return Codec.getIntBE(buffer, offset + ODD_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the quantity that represent a round lot for the issue The document states no data type for this field. Numeric is taken from the Nasdaq Nordic Equities TotalView Itch specification, which types Round Lot Size as Integer.
     *
     * @return the value
     */
    public long roundLotSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the number of securities that represent a block lot for the order book. NOTE: A value of 0 indicates that this lot type is undefined for the order book. The document states no data type for this field. Numeric is taken from the Nasdaq Nordic Equities TotalView Itch specification, which types Round Lot Size as Integer.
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
     * Number of legs. NOTE: Only applicable for combination instruments.
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Order book ID of underlying instrument. NOTE: Only applicable for underlying instruments.
     *
     * @return the value
     */
    public long underlyingOrderBookId() {
        return Codec.getIntBE(buffer, offset + UNDERLYING_ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * NOTE: Only applicable for derivative instruments.
     *
     * @return the value
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Date of expiration. NOTE: Only applicable for derivative instruments.
     *
     * @return the value
     */
    public long expirationDate() {
        return Codec.getIntBE(buffer, offset + EXPIRATION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This value defines the number of decimals used in Strike Price for this order book. NOTE: Only applicable for derivative instruments.
     *
     * @return the value
     */
    public int numberOfDecimalsInStrikePrice() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_STRIKE_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Option type. Values: 1 = Call 2 = Put NOTE: A value of 0 indicates that Put or Call is un- defined for the order book.
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Option type. Values: 1 = Call 2 = Put NOTE: A value of 0 indicates that Put or Call is un- defined for the order book.
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Notation Date.
     *
     * @return the value
     */
    public long notationDate() {
        return Codec.getIntBE(buffer, offset + NOTATION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * First Trading Date and Time.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long firstTradingDateAndTime() {
        return Codec.getLongBE(buffer, offset + FIRST_TRADING_DATE_AND_TIME_OFFSET);
    }

    /**
     * Last Trading Date and Time.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastTradingDateAndTime() {
        return Codec.getLongBE(buffer, offset + LAST_TRADING_DATE_AND_TIME_OFFSET);
    }

    /**
     * Country Code
     *
     * @return the value
     */
    public short countryId() {
        return (short) (buffer.getByte(offset + COUNTRY_ID_OFFSET) & 0xFF);
    }

    /**
     * Market Code.
     *
     * @return the value
     */
    public short marketId() {
        return (short) (buffer.getByte(offset + MARKET_ID_OFFSET) & 0xFF);
    }

    /**
     * Defines if the order book is physically delivered. 0 = Not applicable 1 = Yes 2 = No
     *
     * @return the value, or null when the protocol declares none for {@link #physicalDeliveryRaw()}
     */
    public PhysicalDelivery physicalDelivery() {
        return PhysicalDelivery.get(physicalDeliveryRaw());
    }

    /**
     * Defines if the order book is physically delivered. 0 = Not applicable 1 = Yes 2 = No
     *
     * @return the value as it was sent
     */
    public short physicalDeliveryRaw() {
        return (short) (buffer.getByte(offset + PHYSICAL_DELIVERY_OFFSET) & 0xFF);
    }

    /**
     * Defines the style of option. 0 = Not applicable 1 = American 2 = European 3 = Asian
     *
     * @return the value, or null when the protocol declares none for {@link #optionStyleRaw()}
     */
    public OptionStyle optionStyle() {
        return OptionStyle.get(optionStyleRaw());
    }

    /**
     * Defines the style of option. 0 = Not applicable 1 = American 2 = European 3 = Asian
     *
     * @return the value as it was sent
     */
    public int optionStyleRaw() {
        return Codec.getShortBE(buffer, offset + OPTION_STYLE_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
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
        builder.append(", numberOfDecimalsInNominalValue=").append(numberOfDecimalsInNominalValue());
        builder.append(", oddLotSize=").append(oddLotSize());
        builder.append(", roundLotSize=").append(roundLotSize());
        builder.append(", blockLotSize=").append(blockLotSize());
        builder.append(", nominalValue=").append(Long.toUnsignedString(nominalValue()));
        builder.append(", numberOfLegs=").append(numberOfLegs());
        builder.append(", underlyingOrderBookId=").append(underlyingOrderBookId());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", expirationDate=").append(expirationDate());
        builder.append(", numberOfDecimalsInStrikePrice=").append(numberOfDecimalsInStrikePrice());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", notationDate=").append(notationDate());
        builder.append(", firstTradingDateAndTime=").append(Long.toUnsignedString(firstTradingDateAndTime()));
        builder.append(", lastTradingDateAndTime=").append(Long.toUnsignedString(lastTradingDateAndTime()));
        builder.append(", countryId=").append(countryId());
        builder.append(", marketId=").append(marketId());
        PhysicalDelivery physicalDelivery = physicalDelivery();
        if (physicalDelivery == null) {
            builder.append(", physicalDelivery=").append(physicalDeliveryRaw());
        }
        else {
            builder.append(", physicalDelivery=").append(physicalDelivery.name());
        }
        OptionStyle optionStyle = optionStyle();
        if (optionStyle == null) {
            builder.append(", optionStyle=").append(optionStyleRaw());
        }
        else {
            builder.append(", optionStyle=").append(optionStyle.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
