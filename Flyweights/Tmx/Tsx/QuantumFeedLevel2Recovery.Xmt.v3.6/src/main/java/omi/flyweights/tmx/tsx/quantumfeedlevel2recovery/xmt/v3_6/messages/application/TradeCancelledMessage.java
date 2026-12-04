package omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application;

import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.ListingMarket;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.enums.ProductType;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Codec;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Flyweight;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Message;
import omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.TextView;

/**
 * Represents the TradeCancelledMessage message from the QuantumFeedLevel2Recovery protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCancelledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cancelled Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 12;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 16;

    /**
     * Where {@link #listingMarket()} starts, from the message's start.
     */
    public static final int LISTING_MARKET_OFFSET = 24;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 25;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 26;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCancelledMessage() {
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
     * Unique Identifier Assigned To Each Trade On A Per Stock Basis
     *
     * @return the value
     */
    public long tradeNumber() {
        return Codec.getIntLE(buffer, offset + TRADE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradingSystemTimeStamp() {
        return Codec.getLongLE(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET);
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
     * The Product Type For A Symbol
     *
     * @return the value, or null when the protocol declares none for {@link #productTypeRaw()}
     */
    public ProductType productType() {
        return ProductType.get(productTypeRaw());
    }

    /**
     * The Product Type For A Symbol
     *
     * @return the value as it was sent
     */
    public char productTypeRaw() {
        return (char) (buffer.getByte(offset + PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Effective Date Of The Trade Will Only Be Filled When The Effective Date Is Different From The Current Date
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", tradeNumber=").append(tradeNumber());
        builder.append(", tradingSystemTimeStamp=").append(tradingSystemTimeStamp());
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
        builder.append(", tradeDate=").append(tradeDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
