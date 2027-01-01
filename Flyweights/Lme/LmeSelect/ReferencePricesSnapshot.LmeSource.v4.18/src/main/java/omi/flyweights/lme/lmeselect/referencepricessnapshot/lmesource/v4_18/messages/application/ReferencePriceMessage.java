package omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.enums.ReferencePriceCategory;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the ReferencePriceMessage message from the ReferencePricesSnapshot protocol.
 *
 * <p>
 * Reference prices are published for instruments with an InstrumentID for the Official, Settlement, Closing and Index price types. Instruments are published in the Instrument Definition message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReferencePriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reference Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 94;

    /**
     * Where {@link #timeOfEvent()} starts, from the message's start.
     */
    public static final int TIME_OF_EVENT_OFFSET = 0;

    /**
     * Where {@link #referencePriceCategory()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_CATEGORY_OFFSET = 8;

    /**
     * Where {@link #referencePriceType()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_TYPE_OFFSET = 9;

    /**
     * Where {@link #priceStatus()} starts, from the message's start.
     */
    public static final int PRICE_STATUS_OFFSET = 41;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 53;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 57;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 65;

    /**
     * Where {@link #currencyCode()} starts, from the message's start.
     */
    public static final int CURRENCY_CODE_OFFSET = 67;

    /**
     * Where {@link #bid()} starts, from the message's start.
     */
    public static final int BID_OFFSET = 70;

    /**
     * The decimal places of {@link #bid()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_DECIMALS = 6;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 78;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #ask()} starts, from the message's start.
     */
    public static final int ASK_OFFSET = 86;

    /**
     * The decimal places of {@link #ask()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_DECIMALS = 6;

    private final TextView referencePriceTypeView = new TextView(32, (byte) ' ', false, true);

    private final TextView priceStatusView = new TextView(12, (byte) ' ', false, true);

    private final TextView productCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView currencyCodeView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReferencePriceMessage() {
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
     * The time at which the price was established.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timeOfEvent() {
        return Codec.getLongLE(buffer, offset + TIME_OF_EVENT_OFFSET);
    }

    /**
     * Category of the reference price. The specification names this field Category; it is qualified here because the Reference FX Rate message gives a Category of its own carrying a different set of values.
     *
     * @return the value, or null when the protocol declares none for {@link #referencePriceCategoryRaw()}
     */
    public ReferencePriceCategory referencePriceCategory() {
        return ReferencePriceCategory.get(referencePriceCategoryRaw());
    }

    /**
     * Category of the reference price. The specification names this field Category; it is qualified here because the Reference FX Rate message gives a Category of its own carrying a different set of values.
     *
     * @return the value as it was sent
     */
    public char referencePriceCategoryRaw() {
        return (char) (buffer.getByte(offset + REFERENCE_PRICE_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Reference price type. The specification names this field PriceType; it is qualified here because the Contract Definition message gives a PriceType of its own carrying a different set of values.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView referencePriceType() {
        return referencePriceTypeView.wrap(buffer, offset + REFERENCE_PRICE_TYPE_OFFSET);
    }

    /**
     * The status of reference price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceStatus() {
        return priceStatusView.wrap(buffer, offset + PRICE_STATUS_OFFSET);
    }

    /**
     * The business date on which the price was established, as YYYYMMDD.
     *
     * @return the value
     */
    public long businessDate() {
        return Codec.getIntLE(buffer, offset + BUSINESS_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique Instrument Identifier. Null for PriceType Index.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * The product code. This identifies the metal for the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * The product code. This identifies the metal for the instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productCodeRaw() {
        return (Codec.getShortBE(buffer, offset + PRODUCT_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * The currency code according to ISO 4217.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currencyCode() {
        return currencyCodeView.wrap(buffer, offset + CURRENCY_CODE_OFFSET);
    }

    /**
     * The currency code according to ISO 4217.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_CODE_OFFSET);
    }

    /**
     * A reference bid price, in implicit six decimal place format. Represents the average bid price for a reference price categorised as such.
     *
     * @return the raw integer, the value times ten to the power of BID_DECIMALS
     */
    public long bid() {
        return Codec.getLongLE(buffer, offset + BID_OFFSET);
    }

    /**
     * A reference price, in implicit six decimal place format. For an Average represents the mean of bid ask averages.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * A reference ask price, in implicit six decimal place format. Represents the average ask price for a reference price categorised as such.
     *
     * @return the raw integer, the value times ten to the power of ASK_DECIMALS
     */
    public long ask() {
        return Codec.getLongLE(buffer, offset + ASK_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOfEvent=").append(timeOfEvent());
        ReferencePriceCategory referencePriceCategory = referencePriceCategory();
        if (referencePriceCategory == null) {
            builder.append(", referencePriceCategory=").append(referencePriceCategoryRaw());
        }
        else {
            builder.append(", referencePriceCategory=").append(referencePriceCategory.name());
        }
        builder.append(", referencePriceType=").append(referencePriceType());
        builder.append(", priceStatus=").append(priceStatus());
        builder.append(", businessDate=").append(businessDate());
        builder.append(", instrumentId=").append(Long.toUnsignedString(instrumentId()));
        builder.append(", productCode=").append(productCode());
        builder.append(", currencyCode=").append(currencyCode());
        builder.append(", bid=").append(bid());
        builder.append(", price=").append(price());
        builder.append(", ask=").append(ask());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
