package omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.messages.application;

import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.enums.InstrumentType;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.enums.PriceType;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.Codec;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.Flyweight;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.Message;
import omi.flyweights.pse.pseequities.basicwithlastsale.itch.v2_3.types.TextView;

/**
 * Represents the OrderbookDirectoryMessage message from the BasicWithLastSale protocol.
 *
 * <p>
 * Orderbook Directory Message.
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
    public static final int BYTE_LENGTH = 89;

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
     * Where {@link #secCode()} starts, from the message's start.
     */
    public static final int SEC_CODE_OFFSET = 21;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 33;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 36;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 44;

    /**
     * Where {@link #quantityTickSizeTableId()} starts, from the message's start.
     */
    public static final int QUANTITY_TICK_SIZE_TABLE_ID_OFFSET = 52;

    /**
     * Where {@link #priceTickSizeTableId()} starts, from the message's start.
     */
    public static final int PRICE_TICK_SIZE_TABLE_ID_OFFSET = 56;

    /**
     * Where {@link #priceDecimals()} starts, from the message's start.
     */
    public static final int PRICE_DECIMALS_OFFSET = 60;

    /**
     * Where {@link #delistingDate()} starts, from the message's start.
     */
    public static final int DELISTING_DATE_OFFSET = 64;

    /**
     * Where {@link #delistingTime()} starts, from the message's start.
     */
    public static final int DELISTING_TIME_OFFSET = 68;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 72;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 73;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 81;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView secCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView groupView = new TextView(8, (byte) ' ', false, true);

    private final TextView productCodeView = new TextView(8, (byte) ' ', false, true);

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
     * Nanoseconds since last Time Stamp seconds message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used to identify if the event applies to a single orderbook within the Group.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates 'per unit' price type or price as percentage.
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * Indicates 'per unit' price type or price as percentage.
     *
     * @return the value as it was sent
     */
    public char priceTypeRaw() {
        return (char) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * ISIN code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Security code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secCode() {
        return secCodeView.wrap(buffer, offset + SEC_CODE_OFFSET);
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
     * Id for symbol grouping (Board level only).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Id for symbol grouping (Board level only).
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
     * Lot size for the orderbook.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lotSize() {
        return Codec.getLongBE(buffer, offset + LOT_SIZE_OFFSET);
    }

    /**
     * Quantity Tick Size Table.
     *
     * @return the value
     */
    public long quantityTickSizeTableId() {
        return Codec.getIntBE(buffer, offset + QUANTITY_TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price Tick Size Table Id.
     *
     * @return the value
     */
    public long priceTickSizeTableId() {
        return Codec.getIntBE(buffer, offset + PRICE_TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Decimals for price fields across all messages for this orderbook.
     *
     * @return the value
     */
    public long priceDecimals() {
        return Codec.getIntBE(buffer, offset + PRICE_DECIMALS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * YYYYMMDD.
     *
     * @return the value
     */
    public long delistingDate() {
        return Codec.getIntBE(buffer, offset + DELISTING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * HHMMSS.
     *
     * @return the value
     */
    public long delistingTime() {
        return Codec.getIntBE(buffer, offset + DELISTING_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument Type.
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Instrument Type.
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The number of shares outstanding.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long shares() {
        return Codec.getLongBE(buffer, offset + SHARES_OFFSET);
    }

    /**
     * The product code for the orderbook.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * The product code for the orderbook.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productCodeRaw() {
        return Codec.getLongBE(buffer, offset + PRODUCT_CODE_OFFSET);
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
        builder.append(", secCode=").append(secCode());
        builder.append(", currency=").append(currency());
        builder.append(", group=").append(group());
        builder.append(", lotSize=").append(Long.toUnsignedString(lotSize()));
        builder.append(", quantityTickSizeTableId=").append(quantityTickSizeTableId());
        builder.append(", priceTickSizeTableId=").append(priceTickSizeTableId());
        builder.append(", priceDecimals=").append(priceDecimals());
        builder.append(", delistingDate=").append(delistingDate());
        builder.append(", delistingTime=").append(delistingTime());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", shares=").append(Long.toUnsignedString(shares()));
        builder.append(", productCode=").append(productCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
