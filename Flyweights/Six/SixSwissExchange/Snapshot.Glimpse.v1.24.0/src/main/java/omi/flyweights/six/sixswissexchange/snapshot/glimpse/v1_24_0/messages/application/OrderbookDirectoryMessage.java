package omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.messages.application;

import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.enums.PriceType;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Codec;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Flyweight;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.Message;
import omi.flyweights.six.sixswissexchange.snapshot.glimpse.v1_24_0.types.TextView;

/**
 * Represents the OrderbookDirectoryMessage message from the Snapshot protocol.
 *
 * <p>
 * Provides the basic reference data for the active Orderbooks for a specific OBM partition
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
    public static final int BYTE_LENGTH = 68;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 8;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 9;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 21;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 24;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 32;

    /**
     * Where {@link #quantityTickTableId()} starts, from the message's start.
     */
    public static final int QUANTITY_TICK_TABLE_ID_OFFSET = 36;

    /**
     * Where {@link #priceTickTableId()} starts, from the message's start.
     */
    public static final int PRICE_TICK_TABLE_ID_OFFSET = 40;

    /**
     * Where {@link #priceDecimals()} starts, from the message's start.
     */
    public static final int PRICE_DECIMALS_OFFSET = 44;

    /**
     * Where {@link #delistingDate()} starts, from the message's start.
     */
    public static final int DELISTING_DATE_OFFSET = 48;

    /**
     * Where {@link #delistingTime()} starts, from the message's start.
     */
    public static final int DELISTING_TIME_OFFSET = 52;

    /**
     * Where {@link #qodPriceDecimals()} starts, from the message's start.
     */
    public static final int QOD_PRICE_DECIMALS_OFFSET = 56;

    /**
     * Where {@link #securityExchange()} starts, from the message's start.
     */
    public static final int SECURITY_EXCHANGE_OFFSET = 60;

    /**
     * Where {@link #referenceExchange()} starts, from the message's start.
     */
    public static final int REFERENCE_EXCHANGE_OFFSET = 64;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView groupView = new TextView(8, (byte) ' ', false, true);

    private final TextView securityExchangeView = new TextView(4, (byte) ' ', false, true);

    private final TextView referenceExchangeView = new TextView(4, (byte) ' ', false, true);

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
     * Nanoseconds since last Time Stamp Seconds Message
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies whether the event applies to a single Orderbook within the Group; 0 if the event applies at Group level
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates U ('per unit' price type) or P (price as percentage)
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Indicates U ('per unit' price type) or P (price as percentage)
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * ISIN code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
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
     * Id for symbol grouping (board level only); left blank if at system level
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Id for symbol grouping (board level only); left blank if at system level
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
     * Minimum Quantity
     *
     * @return the value
     */
    public long minimumQuantity() {
        return Codec.getIntBE(buffer, offset + MINIMUM_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the Tick Size Table Id
     *
     * @return the value
     */
    public long quantityTickTableId() {
        return Codec.getIntBE(buffer, offset + QUANTITY_TICK_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the Tick Size Table Id
     *
     * @return the value
     */
    public long priceTickTableId() {
        return Codec.getIntBE(buffer, offset + PRICE_TICK_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price Decimals
     *
     * @return the value
     */
    public long priceDecimals() {
        return Codec.getIntBE(buffer, offset + PRICE_DECIMALS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * YYYYMMDD; 0 represents no delisting date
     *
     * @return the value
     */
    public long delistingDate() {
        return Codec.getIntBE(buffer, offset + DELISTING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * HHMMSS; ignore if delisting date is 0
     *
     * @return the value
     */
    public long delistingTime() {
        return Codec.getIntBE(buffer, offset + DELISTING_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price Decimals for QOD book; 0x7FFFFFFF if the security has no QOD book
     *
     * @return the value
     */
    public long qodPriceDecimals() {
        return Codec.getIntBE(buffer, offset + QOD_PRICE_DECIMALS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MIC of the SIX trading venue of the security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityExchange() {
        return securityExchangeView.wrap(buffer, offset + SECURITY_EXCHANGE_OFFSET);
    }

    /**
     * MIC of the SIX trading venue of the security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityExchangeRaw() {
        return (Codec.getIntBE(buffer, offset + SECURITY_EXCHANGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * MIC of the primary listing venue of the security; spaces unless an ETF multi-currency security trades in QOD
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referenceExchange() {
        return referenceExchangeView.wrap(buffer, offset + REFERENCE_EXCHANGE_OFFSET);
    }

    /**
     * MIC of the primary listing venue of the security; spaces unless an ETF multi-currency security trades in QOD
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long referenceExchangeRaw() {
        return (Codec.getIntBE(buffer, offset + REFERENCE_EXCHANGE_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderbook=").append(orderbook());
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        builder.append(", isin=").append(isin());
        builder.append(", currency=").append(currency());
        builder.append(", group=").append(group());
        builder.append(", minimumQuantity=").append(minimumQuantity());
        builder.append(", quantityTickTableId=").append(quantityTickTableId());
        builder.append(", priceTickTableId=").append(priceTickTableId());
        builder.append(", priceDecimals=").append(priceDecimals());
        builder.append(", delistingDate=").append(delistingDate());
        builder.append(", delistingTime=").append(delistingTime());
        builder.append(", qodPriceDecimals=").append(qodPriceDecimals());
        builder.append(", securityExchange=").append(securityExchange());
        builder.append(", referenceExchange=").append(referenceExchange());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
