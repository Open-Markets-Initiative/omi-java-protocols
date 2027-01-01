package omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.messages.application;

import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.enums.ListingType;
import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.Codec;
import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.Flyweight;
import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.Message;
import omi.flyweights.biva.bivaequities.totalview.glimpse.v1_12.types.TextView;

/**
 * Represents the OrderbookDirectoryMessage message from the TotalView protocol.
 *
 * <p>
 * Orderbook directory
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
    public static final int BYTE_LENGTH = 99;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 8;

    /**
     * Where {@link #secCode()} starts, from the message's start.
     */
    public static final int SEC_CODE_OFFSET = 20;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 35;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 38;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 46;

    /**
     * Where {@link #quantityTickSizeTableId()} starts, from the message's start.
     */
    public static final int QUANTITY_TICK_SIZE_TABLE_ID_OFFSET = 54;

    /**
     * Where {@link #quantityDecimals()} starts, from the message's start.
     */
    public static final int QUANTITY_DECIMALS_OFFSET = 58;

    /**
     * Where {@link #priceTickSizeTableId()} starts, from the message's start.
     */
    public static final int PRICE_TICK_SIZE_TABLE_ID_OFFSET = 62;

    /**
     * Where {@link #priceDecimals()} starts, from the message's start.
     */
    public static final int PRICE_DECIMALS_OFFSET = 66;

    /**
     * Where {@link #delistingOrMaturityDate()} starts, from the message's start.
     */
    public static final int DELISTING_OR_MATURITY_DATE_OFFSET = 70;

    /**
     * Where {@link #delistingTime()} starts, from the message's start.
     */
    public static final int DELISTING_TIME_OFFSET = 74;

    /**
     * Where {@link #turnoverRatio()} starts, from the message's start.
     */
    public static final int TURNOVER_RATIO_OFFSET = 78;

    /**
     * Where {@link #quotationBasis()} starts, from the message's start.
     */
    public static final int QUOTATION_BASIS_OFFSET = 79;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 82;

    /**
     * Where {@link #listingType()} starts, from the message's start.
     */
    public static final int LISTING_TYPE_OFFSET = 94;

    /**
     * Where {@link #listingExchange()} starts, from the message's start.
     */
    public static final int LISTING_EXCHANGE_OFFSET = 95;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView secCodeView = new TextView(15, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView groupView = new TextView(8, (byte) ' ', false, true);

    private final TextView quotationBasisView = new TextView(3, (byte) ' ', false, true);

    private final TextView instrumentView = new TextView(12, (byte) ' ', false, true);

    private final TextView listingExchangeView = new TextView(4, (byte) ' ', false, true);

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
     * Nanoseconds since last Time Stamp seconds message
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used to identify if the event applies to a single orderbook within the Group
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Isin code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Security code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secCode() {
        return secCodeView.wrap(buffer, offset + SEC_CODE_OFFSET);
    }

    /**
     * Trading currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Trading currency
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
     * Id for symbol grouping Board level only
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Id for symbol grouping Board level only
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return Codec.getLongBE(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Minimum quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minimumQuantity() {
        return Codec.getLongBE(buffer, offset + MINIMUM_QUANTITY_OFFSET);
    }

    /**
     * Quantity tick size table cross reference
     *
     * @return the value
     */
    public long quantityTickSizeTableId() {
        return Codec.getIntBE(buffer, offset + QUANTITY_TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity decimals
     *
     * @return the value
     */
    public long quantityDecimals() {
        return Codec.getIntBE(buffer, offset + QUANTITY_DECIMALS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price tick size table cross reference
     *
     * @return the value
     */
    public long priceTickSizeTableId() {
        return Codec.getIntBE(buffer, offset + PRICE_TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price decimals
     *
     * @return the value
     */
    public long priceDecimals() {
        return Codec.getIntBE(buffer, offset + PRICE_DECIMALS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Yyyymmdd, 0 represents no delisting date
     *
     * @return the value
     */
    public long delistingOrMaturityDate() {
        return Codec.getIntBE(buffer, offset + DELISTING_OR_MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Hhmmss, ignore if delisting date is 0
     *
     * @return the value
     */
    public long delistingTime() {
        return Codec.getIntBE(buffer, offset + DELISTING_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * High, Medium or Low, blank if Opel-W
     *
     * @return the character
     */
    public char turnoverRatio() {
        return (char) (buffer.getByte(offset + TURNOVER_RATIO_OFFSET) & 0xFF);
    }

    /**
     * Quotation basis indicator, blank if not set
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quotationBasis() {
        return quotationBasisView.wrap(buffer, offset + QUOTATION_BASIS_OFFSET);
    }

    /**
     * Quotation basis indicator, blank if not set
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long quotationBasisRaw() {
        return Codec.getUnsigned3BE(buffer, offset + QUOTATION_BASIS_OFFSET);
    }

    /**
     * The instrument name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Regular or Sub-Rm securities
     *
     * @return the value, or null when the protocol declares none for {@link #listingTypeRaw()}
     */
    public ListingType listingType() {
        return ListingType.get(listingTypeRaw());
    }

    /**
     * Regular or Sub-Rm securities
     *
     * @return the value as it was sent
     */
    public char listingTypeRaw() {
        return (char) (buffer.getByte(offset + LISTING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the security listing exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView listingExchange() {
        return listingExchangeView.wrap(buffer, offset + LISTING_EXCHANGE_OFFSET);
    }

    /**
     * Identifies the security listing exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long listingExchangeRaw() {
        return (Codec.getIntBE(buffer, offset + LISTING_EXCHANGE_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderbook=").append(orderbook());
        builder.append(", isin=").append(isin());
        builder.append(", secCode=").append(secCode());
        builder.append(", currency=").append(currency());
        builder.append(", group=").append(group());
        builder.append(", minimumQuantity=").append(Long.toUnsignedString(minimumQuantity()));
        builder.append(", quantityTickSizeTableId=").append(quantityTickSizeTableId());
        builder.append(", quantityDecimals=").append(quantityDecimals());
        builder.append(", priceTickSizeTableId=").append(priceTickSizeTableId());
        builder.append(", priceDecimals=").append(priceDecimals());
        builder.append(", delistingOrMaturityDate=").append(delistingOrMaturityDate());
        builder.append(", delistingTime=").append(delistingTime());
        builder.append(", turnoverRatio=").append(turnoverRatio());
        builder.append(", quotationBasis=").append(quotationBasis());
        builder.append(", instrument=").append(instrument());
        ListingType listingType = listingType();
        if (listingType == null) {
            builder.append(", listingType=").append(listingTypeRaw());
        }
        else {
            builder.append(", listingType=").append(listingType.name());
        }
        builder.append(", listingExchange=").append(listingExchange());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
