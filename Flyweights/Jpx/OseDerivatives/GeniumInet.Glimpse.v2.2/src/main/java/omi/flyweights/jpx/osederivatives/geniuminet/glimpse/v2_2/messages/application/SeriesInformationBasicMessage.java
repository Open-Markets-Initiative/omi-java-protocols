package omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.enums.FinancialProduct;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.enums.NumberOfDecimalsInNominalValue;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.enums.NumberOfDecimalsInStrikePrice;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.enums.PutOrCall;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Codec;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Message;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.TextView;

/**
 * Represents the SeriesInformationBasicMessage message from the GeniumInet protocol.
 *
 * <p>
 * Provides detailed data about the series that can be traded on a given business day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SeriesInformationBasicMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Series Information Basic Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 128;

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

    private final TextView symbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView longNameView = new TextView(32, (byte) ' ', false, true);

    private final TextView tradingCurrencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SeriesInformationBasicMessage() {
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
     * A timestamp is set in nanoseconds
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A series ID is set
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A series name is set
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * A 9-digit code is set
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longName() {
        return longNameView.wrap(buffer, offset + LONG_NAME_OFFSET);
    }

    /**
     * A product type is set
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductRaw()}
     */
    public FinancialProduct financialProduct() {
        return FinancialProduct.get(financialProductRaw());
    }

    /**
     * A product type is set
     *
     * @return the value as it was sent
     */
    public short financialProductRaw() {
        return (short) (buffer.getByte(offset + FINANCIAL_PRODUCT_OFFSET) & 0xFF);
    }

    /**
     * A trading currency is set, fixed at JPY
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCurrency() {
        return tradingCurrencyView.wrap(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * A trading currency is set, fixed at JPY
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
     * The decimal value for a trading instrument is set
     *
     * @return the value
     */
    public int numberOfDecimalsInPrice() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Fixed at 0
     *
     * @return the value, or null when the protocol declares none for {@link #numberOfDecimalsInNominalValueRaw()}
     */
    public NumberOfDecimalsInNominalValue numberOfDecimalsInNominalValue() {
        return NumberOfDecimalsInNominalValue.get(numberOfDecimalsInNominalValueRaw());
    }

    /**
     * Fixed at 0
     *
     * @return the value as it was sent
     */
    public int numberOfDecimalsInNominalValueRaw() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_NOMINAL_VALUE_OFFSET) & 0xFFFF;
    }

    /**
     * Fixed at 0
     *
     * @return the value
     */
    public long oddLotSize() {
        return Codec.getIntBE(buffer, offset + ODD_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Fixed at 1
     *
     * @return the value
     */
    public long roundLotSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Fixed at 0
     *
     * @return the value
     */
    public long blockLotSize() {
        return Codec.getIntBE(buffer, offset + BLOCK_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Fixed at 0
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nominalValue() {
        return Codec.getLongBE(buffer, offset + NOMINAL_VALUE_OFFSET);
    }

    /**
     * 0 is set for Normal Series; number of legs is set for combination series
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * The underlying code is set; 0 is set for combination series
     *
     * @return the value
     */
    public long underlyingOrderBookId() {
        return Codec.getIntBE(buffer, offset + UNDERLYING_ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Strike Price is set; if the case is futures, 0 is set
     *
     * @return the value
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Expiration date is set
     *
     * @return the value
     */
    public long expirationDate() {
        return Codec.getIntBE(buffer, offset + EXPIRATION_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of decimals in strike price is set
     *
     * @return the value, or null when the protocol declares none for {@link #numberOfDecimalsInStrikePriceRaw()}
     */
    public NumberOfDecimalsInStrikePrice numberOfDecimalsInStrikePrice() {
        return NumberOfDecimalsInStrikePrice.get(numberOfDecimalsInStrikePriceRaw());
    }

    /**
     * Number of decimals in strike price is set
     *
     * @return the value as it was sent
     */
    public int numberOfDecimalsInStrikePriceRaw() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_DECIMALS_IN_STRIKE_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Distinction of Put or Call is set; if the case is futures or combination series, 0 is set
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Distinction of Put or Call is set; if the case is futures or combination series, 0 is set
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", symbol=").append(symbol());
        builder.append(", longName=").append(longName());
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
        builder.append(", numberOfLegs=").append(numberOfLegs());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
