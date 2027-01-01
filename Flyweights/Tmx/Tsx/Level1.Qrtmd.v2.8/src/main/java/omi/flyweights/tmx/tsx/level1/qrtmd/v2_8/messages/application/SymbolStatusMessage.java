package omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.messages.application;

import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.ListingMarket;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.MocEligible;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.ProductType;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.enums.TestSymbol;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Codec;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Flyweight;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.Message;
import omi.flyweights.tmx.tsx.level1.qrtmd.v2_8.types.TextView;

/**
 * Represents the SymbolStatusMessage message from the Level1 protocol.
 *
 * <p>
 * Reference information for a symbol trading on the current day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 164;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 12;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 35;

    /**
     * Where {@link #cusip()} starts, from the message's start.
     */
    public static final int CUSIP_OFFSET = 38;

    /**
     * Where {@link #boardLot()} starts, from the message's start.
     */
    public static final int BOARD_LOT_OFFSET = 50;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 59;

    /**
     * Where {@link #faceValue()} starts, from the message's start.
     */
    public static final int FACE_VALUE_OFFSET = 60;

    /**
     * The decimal places of {@link #faceValue()}: its raw integer is the value times ten to this power.
     */
    public static final int FACE_VALUE_DECIMALS = 3;

    /**
     * Where {@link #lastSale()} starts, from the message's start.
     */
    public static final int LAST_SALE_OFFSET = 69;

    /**
     * The decimal places of {@link #lastSale()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_SALE_DECIMALS = 5;

    /**
     * Where {@link #mocEligible()} starts, from the message's start.
     */
    public static final int MOC_ELIGIBLE_OFFSET = 80;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 81;

    /**
     * Where {@link #symbolName()} starts, from the message's start.
     */
    public static final int SYMBOL_NAME_OFFSET = 82;

    /**
     * Where {@link #stockGroup()} starts, from the message's start.
     */
    public static final int STOCK_GROUP_OFFSET = 122;

    /**
     * Where {@link #stockState()} starts, from the message's start.
     */
    public static final int STOCK_STATE_OFFSET = 124;

    /**
     * Where {@link #listingMarket()} starts, from the message's start.
     */
    public static final int LISTING_MARKET_OFFSET = 126;

    /**
     * Where {@link #buyMaximumQuantity()} starts, from the message's start.
     */
    public static final int BUY_MAXIMUM_QUANTITY_OFFSET = 127;

    /**
     * Where {@link #buyMinimumQuantity()} starts, from the message's start.
     */
    public static final int BUY_MINIMUM_QUANTITY_OFFSET = 136;

    /**
     * Where {@link #sellMaximumQuantity()} starts, from the message's start.
     */
    public static final int SELL_MAXIMUM_QUANTITY_OFFSET = 145;

    /**
     * Where {@link #sellMinimumQuantity()} starts, from the message's start.
     */
    public static final int SELL_MINIMUM_QUANTITY_OFFSET = 154;

    /**
     * Where {@link #testSymbol()} starts, from the message's start.
     */
    public static final int TEST_SYMBOL_OFFSET = 163;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView exchangeIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView cusipView = new TextView(12, (byte) ' ', false, true);

    private final TextView symbolNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView stockStateView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolStatusMessage() {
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
     * Stock symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The time at which the business action occurred.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingSystemTimeStamp() {
        return Codec.getClock(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23, "yyyyooddhhiissfffffffff");
    }

    /**
     * Identifies the exchange from which the message originated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeId() {
        return exchangeIdView.wrap(buffer, offset + EXCHANGE_ID_OFFSET);
    }

    /**
     * Identifies the exchange from which the message originated.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exchangeIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + EXCHANGE_ID_OFFSET);
    }

    /**
     * Clearing and settlement registration number.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusip() {
        return cusipView.wrap(buffer, offset + CUSIP_OFFSET);
    }

    /**
     * Board lot volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long boardLot() {
        return Codec.getDigits(buffer, offset + BOARD_LOT_OFFSET, 9);
    }

    /**
     * The currency of a price.
     *
     * @return the character
     */
    public char currency() {
        return (char) (buffer.getByte(offset + CURRENCY_OFFSET) & 0xFF);
    }

    /**
     * The face value of a debenture.
     *
     * @return the raw integer, the value times ten to the power of FACE_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long faceValue() {
        return Codec.getTextDecimal(buffer, offset + FACE_VALUE_OFFSET, 9, 3, false);
    }

    /**
     * Last sale price of the symbol.
     *
     * @return the raw integer, the value times ten to the power of LAST_SALE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long lastSale() {
        return Codec.getTextDecimal(buffer, offset + LAST_SALE_OFFSET, 11, 5, false);
    }

    /**
     * Identifies whether the stock is eligible to participate in the Market On Close session each day.
     *
     * @return the value, or null when the protocol declares none for {@link #mocEligibleRaw()}
     */
    public MocEligible mocEligible() {
        return MocEligible.get(mocEligibleRaw());
    }

    /**
     * Identifies whether the stock is eligible to participate in the Market On Close session each day.
     *
     * @return the value as it was sent
     */
    public char mocEligibleRaw() {
        return (char) (buffer.getByte(offset + MOC_ELIGIBLE_OFFSET) & 0xFF);
    }

    /**
     * The product type for a symbol.
     *
     * @return the value, or null when the protocol declares none for {@link #productTypeRaw()}
     */
    public ProductType productType() {
        return ProductType.get(productTypeRaw());
    }

    /**
     * The product type for a symbol.
     *
     * @return the value as it was sent
     */
    public char productTypeRaw() {
        return (char) (buffer.getByte(offset + PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The security or issue symbol's complete company name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolName() {
        return symbolNameView.wrap(buffer, offset + SYMBOL_NAME_OFFSET);
    }

    /**
     * An indicator of stock group.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long stockGroup() {
        return Codec.getDigits(buffer, offset + STOCK_GROUP_OFFSET, 2);
    }

    /**
     * The state of the stock.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockState() {
        return stockStateView.wrap(buffer, offset + STOCK_STATE_OFFSET);
    }

    /**
     * The state of the stock.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockStateRaw() {
        return (Codec.getShortBE(buffer, offset + STOCK_STATE_OFFSET) & 0xFFFFL);
    }

    /**
     * The market on which a security is listed.
     *
     * @return the value, or null when the protocol declares none for {@link #listingMarketRaw()}
     */
    public ListingMarket listingMarket() {
        return ListingMarket.get(listingMarketRaw());
    }

    /**
     * The market on which a security is listed.
     *
     * @return the value as it was sent
     */
    public char listingMarketRaw() {
        return (char) (buffer.getByte(offset + LISTING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * The maximum quantity of a mutual fund allowed to buy.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buyMaximumQuantity() {
        return Codec.getDigits(buffer, offset + BUY_MAXIMUM_QUANTITY_OFFSET, 9);
    }

    /**
     * The minimum quantity of a mutual fund required to buy.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buyMinimumQuantity() {
        return Codec.getDigits(buffer, offset + BUY_MINIMUM_QUANTITY_OFFSET, 9);
    }

    /**
     * The maximum quantity of a mutual fund allowed to sell.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sellMaximumQuantity() {
        return Codec.getDigits(buffer, offset + SELL_MAXIMUM_QUANTITY_OFFSET, 9);
    }

    /**
     * The minimum quantity of a mutual fund required to sell.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sellMinimumQuantity() {
        return Codec.getDigits(buffer, offset + SELL_MINIMUM_QUANTITY_OFFSET, 9);
    }

    /**
     * Indicates the symbol is a test symbol.
     *
     * @return the value, or null when the protocol declares none for {@link #testSymbolRaw()}
     */
    public TestSymbol testSymbol() {
        return TestSymbol.get(testSymbolRaw());
    }

    /**
     * Indicates the symbol is a test symbol.
     *
     * @return the value as it was sent
     */
    public char testSymbolRaw() {
        return (char) (buffer.getByte(offset + TEST_SYMBOL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", tradingSystemTimeStamp=");
        Codec.appendText(builder, buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23);
        builder.append(", exchangeId=").append(exchangeId());
        builder.append(", cusip=").append(cusip());
        builder.append(", boardLot=");
        Codec.appendText(builder, buffer, offset + BOARD_LOT_OFFSET, 9);
        builder.append(", currency=").append(currency());
        builder.append(", faceValue=");
        Codec.appendText(builder, buffer, offset + FACE_VALUE_OFFSET, 9);
        builder.append(", lastSale=");
        Codec.appendText(builder, buffer, offset + LAST_SALE_OFFSET, 11);
        MocEligible mocEligible = mocEligible();
        if (mocEligible == null) {
            builder.append(", mocEligible=").append(mocEligibleRaw());
        }
        else {
            builder.append(", mocEligible=").append(mocEligible.name());
        }
        ProductType productType = productType();
        if (productType == null) {
            builder.append(", productType=").append(productTypeRaw());
        }
        else {
            builder.append(", productType=").append(productType.name());
        }
        builder.append(", symbolName=").append(symbolName());
        builder.append(", stockGroup=");
        Codec.appendText(builder, buffer, offset + STOCK_GROUP_OFFSET, 2);
        builder.append(", stockState=").append(stockState());
        ListingMarket listingMarket = listingMarket();
        if (listingMarket == null) {
            builder.append(", listingMarket=").append(listingMarketRaw());
        }
        else {
            builder.append(", listingMarket=").append(listingMarket.name());
        }
        builder.append(", buyMaximumQuantity=");
        Codec.appendText(builder, buffer, offset + BUY_MAXIMUM_QUANTITY_OFFSET, 9);
        builder.append(", buyMinimumQuantity=");
        Codec.appendText(builder, buffer, offset + BUY_MINIMUM_QUANTITY_OFFSET, 9);
        builder.append(", sellMaximumQuantity=");
        Codec.appendText(builder, buffer, offset + SELL_MAXIMUM_QUANTITY_OFFSET, 9);
        builder.append(", sellMinimumQuantity=");
        Codec.appendText(builder, buffer, offset + SELL_MINIMUM_QUANTITY_OFFSET, 9);
        TestSymbol testSymbol = testSymbol();
        if (testSymbol == null) {
            builder.append(", testSymbol=").append(testSymbolRaw());
        }
        else {
            builder.append(", testSymbol=").append(testSymbol.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
