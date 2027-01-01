package omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.messages.application;

import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.enums.Currency;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.enums.ListingMarket;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.enums.ProductType;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.enums.TestSymbol;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Codec;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Flyweight;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Message;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.TextView;

/**
 * Represents the SymbolStatusMessage message from the QuantumFeedLevel2Recovery protocol.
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
    public static final int BYTE_LENGTH = 53;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #stockGroup()} starts, from the message's start.
     */
    public static final int STOCK_GROUP_OFFSET = 12;

    /**
     * Where {@link #listingMarket()} starts, from the message's start.
     */
    public static final int LISTING_MARKET_OFFSET = 13;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 14;

    /**
     * Where {@link #cusip()} starts, from the message's start.
     */
    public static final int CUSIP_OFFSET = 15;

    /**
     * Where {@link #boardLot()} starts, from the message's start.
     */
    public static final int BOARD_LOT_OFFSET = 27;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 29;

    /**
     * Where {@link #faceValue()} starts, from the message's start.
     */
    public static final int FACE_VALUE_OFFSET = 30;

    /**
     * The decimal places of {@link #faceValue()}: its raw integer is the value times ten to this power.
     */
    public static final int FACE_VALUE_DECIMALS = 6;

    /**
     * Where {@link #lastSale()} starts, from the message's start.
     */
    public static final int LAST_SALE_OFFSET = 38;

    /**
     * The decimal places of {@link #lastSale()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_SALE_DECIMALS = 6;

    /**
     * Where {@link #minPoQty()} starts, from the message's start.
     */
    public static final int MIN_PO_QTY_OFFSET = 46;

    /**
     * Where {@link #stockState()} starts, from the message's start.
     */
    public static final int STOCK_STATE_OFFSET = 50;

    /**
     * Where {@link #testSymbol()} starts, from the message's start.
     */
    public static final int TEST_SYMBOL_OFFSET = 52;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final TextView cusipView = new TextView(12, (byte) ' ', false, true);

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
     * A Unique Alphanumeric Identifier For A Security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * An Identifier Of The Stock Group
     *
     * @return the value
     */
    public short stockGroup() {
        return (short) (buffer.getByte(offset + STOCK_GROUP_OFFSET) & 0xFF);
    }

    /**
     * The Market On Which A Security Is Listed
     *
     * @return the value, or null when the protocol declares none for {@link #listingMarketRaw()}
     */
    public ListingMarket listingMarket() {
        return ListingMarket.get(listingMarketRaw());
    }

    /**
     * The Market On Which A Security Is Listed
     *
     * @return the value as it was sent
     */
    public char listingMarketRaw() {
        return (char) (buffer.getByte(offset + LISTING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * The Product Type Of The Symbol
     *
     * @return the value, or null when the protocol declares none for {@link #productTypeRaw()}
     */
    public ProductType productType() {
        return ProductType.get(productTypeRaw());
    }

    /**
     * The Product Type Of The Symbol
     *
     * @return the value as it was sent
     */
    public char productTypeRaw() {
        return (char) (buffer.getByte(offset + PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Clearing And Settlement Registration Number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cusip() {
        return cusipView.wrap(buffer, offset + CUSIP_OFFSET);
    }

    /**
     * Contains The Board Lot Size
     *
     * @return the value
     */
    public int boardLot() {
        return Codec.getShortLE(buffer, offset + BOARD_LOT_OFFSET) & 0xFFFF;
    }

    /**
     * The Currency Associated With A Reported Price
     *
     * @return the value, or null when the protocol declares none for {@link #currencyRaw()}
     */
    public Currency currency() {
        return Currency.get(currencyRaw());
    }

    /**
     * The Currency Associated With A Reported Price
     *
     * @return the value as it was sent
     */
    public char currencyRaw() {
        return (char) (buffer.getByte(offset + CURRENCY_OFFSET) & 0xFF);
    }

    /**
     * The Face Value Of A Debenture
     *
     * @return the raw integer, the value times ten to the power of FACE_VALUE_DECIMALS
     */
    public long faceValue() {
        return Codec.getLongLE(buffer, offset + FACE_VALUE_OFFSET);
    }

    /**
     * Last Sale Price Of A Stock
     *
     * @return the raw integer, the value times ten to the power of LAST_SALE_DECIMALS
     */
    public long lastSale() {
        return Codec.getLongLE(buffer, offset + LAST_SALE_OFFSET);
    }

    /**
     * The Minimum Volume Required For Post Only Orders
     *
     * @return the value
     */
    public long minPoQty() {
        return Codec.getIntLE(buffer, offset + MIN_PO_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The State Of The Stock
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockState() {
        return stockStateView.wrap(buffer, offset + STOCK_STATE_OFFSET);
    }

    /**
     * The State Of The Stock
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
     * Indicates The Symbol Is A Test Symbol
     *
     * @return the value, or null when the protocol declares none for {@link #testSymbolRaw()}
     */
    public TestSymbol testSymbol() {
        return TestSymbol.get(testSymbolRaw());
    }

    /**
     * Indicates The Symbol Is A Test Symbol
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
        builder.append(", stockGroup=").append(stockGroup());
        ListingMarket listingMarket = listingMarket();
        if (listingMarket == null) {
            builder.append(", listingMarket=").append(listingMarketRaw());
        }
        else {
            builder.append(", listingMarket=").append(listingMarket.name());
        }
        ProductType productType = productType();
        if (productType == null) {
            builder.append(", productType=").append(productTypeRaw());
        }
        else {
            builder.append(", productType=").append(productType.name());
        }
        builder.append(", cusip=").append(cusip());
        builder.append(", boardLot=").append(boardLot());
        Currency currency = currency();
        if (currency == null) {
            builder.append(", currency=").append(currencyRaw());
        }
        else {
            builder.append(", currency=").append(currency.name());
        }
        builder.append(", faceValue=").append(Long.toUnsignedString(faceValue()));
        builder.append(", lastSale=").append(Long.toUnsignedString(lastSale()));
        builder.append(", minPoQty=").append(minPoQty());
        builder.append(", stockState=").append(stockState());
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
