package omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.messages.application;

import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.enums.AssetType;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Codec;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Flyweight;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.Message;
import omi.flyweights.nsxaustralia.nets.marketdatafeed.itch.v4_2_55.types.TextView;

/**
 * Represents the OrderbookDirectoryMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * Orderbook Directory Messages are transmitted during the reference data spin. Static data messages are sent at the beginning of the feed and contain exchange reference information.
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
    public static final int BYTE_LENGTH = 320;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 8;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 20;

    /**
     * Where {@link #securityName()} starts, from the message's start.
     */
    public static final int SECURITY_NAME_OFFSET = 120;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 220;

    /**
     * Where {@link #board()} starts, from the message's start.
     */
    public static final int BOARD_OFFSET = 223;

    /**
     * Where {@link #product()} starts, from the message's start.
     */
    public static final int PRODUCT_OFFSET = 243;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 255;

    /**
     * Where {@link #quantityTickSizeTableId()} starts, from the message's start.
     */
    public static final int QUANTITY_TICK_SIZE_TABLE_ID_OFFSET = 263;

    /**
     * Where {@link #quantityDecimals()} starts, from the message's start.
     */
    public static final int QUANTITY_DECIMALS_OFFSET = 267;

    /**
     * Where {@link #priceTickSizeTableId()} starts, from the message's start.
     */
    public static final int PRICE_TICK_SIZE_TABLE_ID_OFFSET = 271;

    /**
     * Where {@link #priceDecimals()} starts, from the message's start.
     */
    public static final int PRICE_DECIMALS_OFFSET = 275;

    /**
     * Where {@link #listing()} starts, from the message's start.
     */
    public static final int LISTING_OFFSET = 279;

    /**
     * Where {@link #expiry()} starts, from the message's start.
     */
    public static final int EXPIRY_OFFSET = 287;

    /**
     * Where {@link #assetType()} starts, from the message's start.
     */
    public static final int ASSET_TYPE_OFFSET = 295;

    /**
     * Where {@link #settleDate()} starts, from the message's start.
     */
    public static final int SETTLE_DATE_OFFSET = 296;

    /**
     * Where {@link #referenceAlpha()} starts, from the message's start.
     */
    public static final int REFERENCE_ALPHA_OFFSET = 300;

    /**
     * Where {@link #remarks()} starts, from the message's start.
     */
    public static final int REMARKS_OFFSET = 312;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView securityCodeView = new TextView(100, (byte) ' ', false, true);

    private final TextView securityNameView = new TextView(100, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView boardView = new TextView(20, (byte) ' ', false, true);

    private final TextView productView = new TextView(12, (byte) ' ', false, true);

    private final TextView referenceAlphaView = new TextView(12, (byte) ' ', false, true);

    private final TextView remarksView = new TextView(8, (byte) ' ', false, true);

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
     * Nanoseconds since last ITCH Timestamp "T" message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the Orderbook for which this event applies. Set to 0 if not at Orderbook level.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ISIN Code. Left blank if not applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Unique text identifier for the security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityCode() {
        return securityCodeView.wrap(buffer, offset + SECURITY_CODE_OFFSET);
    }

    /**
     * Descriptive name for the security.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityName() {
        return securityNameView.wrap(buffer, offset + SECURITY_NAME_OFFSET);
    }

    /**
     * Trading currency.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Trading currency.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Identifies the Board this orderbook trades on.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView board() {
        return boardView.wrap(buffer, offset + BOARD_OFFSET);
    }

    /**
     * Identifies the Product for which this event applies. Left blank if not at Product level.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView product() {
        return productView.wrap(buffer, offset + PRODUCT_OFFSET);
    }

    /**
     * Minimum order quantity. Maximum value indicates non-tradeable.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minimumQuantity() {
        return Codec.getLongBE(buffer, offset + MINIMUM_QUANTITY_OFFSET);
    }

    /**
     * Cross-reference to Quantity Tick Size [M] messages.
     *
     * @return the value
     */
    public long quantityTickSizeTableId() {
        return Codec.getIntBE(buffer, offset + QUANTITY_TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Decimals for quantity field decoding. Quantity = Integer / 10^QuantityDecimals.
     *
     * @return the value
     */
    public long quantityDecimals() {
        return Codec.getIntBE(buffer, offset + QUANTITY_DECIMALS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cross-reference to Price Tick Size [L] messages.
     *
     * @return the value
     */
    public long priceTickSizeTableId() {
        return Codec.getIntBE(buffer, offset + PRICE_TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Decimals for price field decoding. Price = Integer / 10^PriceDecimals.
     *
     * @return the value
     */
    public long priceDecimals() {
        return Codec.getIntBE(buffer, offset + PRICE_DECIMALS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Listing date/time in YYYYMMDDHHMMSS format. Zero indicates none.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long listing() {
        return Codec.getLongBE(buffer, offset + LISTING_OFFSET);
    }

    /**
     * Expiry/delist date/time in YYYYMMDDHHMMSS format. Zero indicates none.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long expiry() {
        return Codec.getLongBE(buffer, offset + EXPIRY_OFFSET);
    }

    /**
     * Asset type code. Blank if not applicable.
     *
     * @return the value, or null when the protocol declares none for {@link #assetTypeRaw()}
     */
    public AssetType assetType() {
        return AssetType.get(assetTypeRaw());
    }

    /**
     * Asset type code. Blank if not applicable.
     *
     * @return the value as it was sent
     */
    public char assetTypeRaw() {
        return (char) (buffer.getByte(offset + ASSET_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Settlement date in YYYYMMDD format.
     *
     * @return the value
     */
    public long settleDate() {
        return Codec.getIntBE(buffer, offset + SETTLE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reserved for future use.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceAlpha() {
        return referenceAlphaView.wrap(buffer, offset + REFERENCE_ALPHA_OFFSET);
    }

    /**
     * Security board remarks for conditional markets.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView remarks() {
        return remarksView.wrap(buffer, offset + REMARKS_OFFSET);
    }

    /**
     * Security board remarks for conditional markets.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long remarksRaw() {
        return Codec.getLongBE(buffer, offset + REMARKS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderbook=").append(orderbook());
        builder.append(", isin=").append(isin());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", securityName=").append(securityName());
        builder.append(", currency=").append(currency());
        builder.append(", board=").append(board());
        builder.append(", product=").append(product());
        builder.append(", minimumQuantity=").append(Long.toUnsignedString(minimumQuantity()));
        builder.append(", quantityTickSizeTableId=").append(quantityTickSizeTableId());
        builder.append(", quantityDecimals=").append(quantityDecimals());
        builder.append(", priceTickSizeTableId=").append(priceTickSizeTableId());
        builder.append(", priceDecimals=").append(priceDecimals());
        builder.append(", listing=").append(Long.toUnsignedString(listing()));
        builder.append(", expiry=").append(Long.toUnsignedString(expiry()));
        AssetType assetType = assetType();
        if (assetType == null) {
            builder.append(", assetType=").append(assetTypeRaw());
        }
        else {
            builder.append(", assetType=").append(assetType.name());
        }
        builder.append(", settleDate=").append(settleDate());
        builder.append(", referenceAlpha=").append(referenceAlpha());
        builder.append(", remarks=").append(remarks());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
