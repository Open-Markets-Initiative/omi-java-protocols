package omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.messages.application;

import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.enums.PutCall;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Codec;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Flyweight;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.Message;
import omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.types.TextView;

/**
 * Represents the OrderbookDirectoryMessage message from the Basic protocol.
 *
 * <p>
 * Reference data for an Orderbook.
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
    public static final int BYTE_LENGTH = 214;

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
    public static final int CURRENCY_OFFSET = 120;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 123;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 143;

    /**
     * Where {@link #quantityTickSizeTableId()} starts, from the message's start.
     */
    public static final int QUANTITY_TICK_SIZE_TABLE_ID_OFFSET = 151;

    /**
     * Where {@link #priceTickSizeTableId()} starts, from the message's start.
     */
    public static final int PRICE_TICK_SIZE_TABLE_ID_OFFSET = 155;

    /**
     * Where {@link #priceDecimals()} starts, from the message's start.
     */
    public static final int PRICE_DECIMALS_OFFSET = 159;

    /**
     * Where {@link #delistingOrMaturityDate()} starts, from the message's start.
     */
    public static final int DELISTING_OR_MATURITY_DATE_OFFSET = 163;

    /**
     * Where {@link #quotationBasis()} starts, from the message's start.
     */
    public static final int QUOTATION_BASIS_OFFSET = 167;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 177;

    /**
     * Where {@link #underlyingOrderbook()} starts, from the message's start.
     */
    public static final int UNDERLYING_ORDERBOOK_OFFSET = 189;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 193;

    /**
     * Where {@link #strikeInterval()} starts, from the message's start.
     */
    public static final int STRIKE_INTERVAL_OFFSET = 197;

    /**
     * Where {@link #strikePriceDecimal()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_DECIMAL_OFFSET = 201;

    /**
     * Where {@link #putCall()} starts, from the message's start.
     */
    public static final int PUT_CALL_OFFSET = 205;

    /**
     * Where {@link #yieldDecimals()} starts, from the message's start.
     */
    public static final int YIELD_DECIMALS_OFFSET = 206;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 210;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView secCodeView = new TextView(100, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView groupView = new TextView(20, (byte) ' ', false, true);

    private final TextView quotationBasisView = new TextView(10, (byte) ' ', false, true);

    private final TextView instrumentView = new TextView(12, (byte) ' ', false, true);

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
     * Nanoseconds since last Time Stamp seconds message (see section 5.1).
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used to identify if the event applies to a single orderbook within the Group. Set to 0 if the event does not apply at Orderbook level.
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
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
     * ID for symbol grouping (i.e. Board). Will be blank (i.e. padded with spaces) if the event applies at system level (i.e. it does not apply to a Group).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Minimum Quantity.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minimumQuantity() {
        return Codec.getLongBE(buffer, offset + MINIMUM_QUANTITY_OFFSET);
    }

    /**
     * Indicates the Tick Size Table id. Referenced by Orderbook Directory [R] messages.
     *
     * @return the value
     */
    public long quantityTickSizeTableId() {
        return Codec.getIntBE(buffer, offset + QUANTITY_TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the Tick Size Table id. Referenced by Orderbook Directory [R] messages.
     *
     * @return the value
     */
    public long priceTickSizeTableId() {
        return Codec.getIntBE(buffer, offset + PRICE_TICK_SIZE_TABLE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of decimals for Price values in subsequent messages for this Orderbook.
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
    public long delistingOrMaturityDate() {
        return Codec.getIntBE(buffer, offset + DELISTING_OR_MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quotation Basis indicator. Blank if not set.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quotationBasis() {
        return quotationBasisView.wrap(buffer, offset + QUOTATION_BASIS_OFFSET);
    }

    /**
     * The instrument type code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Unique orderbook for underlying market identifier.
     *
     * @return the value
     */
    public long underlyingOrderbook() {
        return Codec.getIntBE(buffer, offset + UNDERLYING_ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The strike price for the Option. This field uses the StrikePriceDecimal field for decoding (Refer to section 2.1).
     *
     * @return the value
     */
    public long strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The strike price interval for the Option. A strike price interval describes the minimum price step for strike price. A value of 0.05 means a strike price of 1.05 or 1.10 is valid, not 1.01. This field uses the StrikePriceDecimal field for decoding (Refer to section 2.1).
     *
     * @return the value
     */
    public long strikeInterval() {
        return Codec.getIntBE(buffer, offset + STRIKE_INTERVAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The number of decimals for the StrikePrice and StrikeInterval fields in this message.
     *
     * @return the value
     */
    public long strikePriceDecimal() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_DECIMAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 'P' for put, 'C' for call options. '&lt;space&gt;' for no put or call.
     *
     * @return the value, or null when the protocol declares none for {@link #putCallRaw()}
     */
    public PutCall putCall() {
        return PutCall.get(putCallRaw());
    }

    /**
     * 'P' for put, 'C' for call options. '&lt;space&gt;' for no put or call.
     *
     * @return the value as it was sent
     */
    public char putCallRaw() {
        return (char) (buffer.getByte(offset + PUT_CALL_OFFSET) & 0xFF);
    }

    /**
     * The number of decimals for Yield values in subsequent messages for this Orderbook.
     *
     * @return the value
     */
    public long yieldDecimals() {
        return Codec.getIntBE(buffer, offset + YIELD_DECIMALS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The level of Open Interest for the security.
     *
     * @return the value
     */
    public long openInterest() {
        return Codec.getIntBE(buffer, offset + OPEN_INTEREST_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", priceTickSizeTableId=").append(priceTickSizeTableId());
        builder.append(", priceDecimals=").append(priceDecimals());
        builder.append(", delistingOrMaturityDate=").append(delistingOrMaturityDate());
        builder.append(", quotationBasis=").append(quotationBasis());
        builder.append(", instrument=").append(instrument());
        builder.append(", underlyingOrderbook=").append(underlyingOrderbook());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", strikeInterval=").append(strikeInterval());
        builder.append(", strikePriceDecimal=").append(strikePriceDecimal());
        PutCall putCall = putCall();
        if (putCall == null) {
            builder.append(", putCall=").append(putCallRaw());
        }
        else {
            builder.append(", putCall=").append(putCall.name());
        }
        builder.append(", yieldDecimals=").append(yieldDecimals());
        builder.append(", openInterest=").append(openInterest());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
