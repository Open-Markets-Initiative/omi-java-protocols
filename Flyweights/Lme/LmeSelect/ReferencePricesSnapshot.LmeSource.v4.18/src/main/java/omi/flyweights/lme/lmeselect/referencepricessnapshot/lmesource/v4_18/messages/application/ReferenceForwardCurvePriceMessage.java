package omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.groups.CurvePricesEntry;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.groups.CurvePricesList;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the ReferenceForwardCurvePriceMessage message from the ReferencePricesSnapshot protocol.
 *
 * <p>
 * Indicative and closing prices for Carries and indicative prices for the Aluminium Premiums.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReferenceForwardCurvePriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reference Forward Curve Price Message";

    /**
     * The least length of the message in bytes, with no Curve Prices entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 33;

    /**
     * Where {@link #timeOfEvent()} starts, from the message's start.
     */
    public static final int TIME_OF_EVENT_OFFSET = 0;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 8;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 12;

    /**
     * Where {@link #priceStatus()} starts, from the message's start.
     */
    public static final int PRICE_STATUS_OFFSET = 14;

    /**
     * Where {@link #currencyCode()} starts, from the message's start.
     */
    public static final int CURRENCY_CODE_OFFSET = 26;

    /**
     * Where {@link #remainingRecords()} starts, from the message's start.
     */
    public static final int REMAINING_RECORDS_OFFSET = 29;

    /**
     * Where {@link #recordCount()} starts, from the message's start.
     */
    public static final int RECORD_COUNT_OFFSET = 31;

    /**
     * Where {@link #curvePrices()} starts, from the message's start.
     */
    public static final int CURVE_PRICES_OFFSET = 33;

    private final TextView productCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView priceStatusView = new TextView(12, (byte) ' ', false, true);

    private final TextView currencyCodeView = new TextView(3, (byte) ' ', false, true);

    private final CurvePricesList curvePricesList = new CurvePricesList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReferenceForwardCurvePriceMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Curve Prices entries as {@link #recordCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = CURVE_PRICES_OFFSET + (long) recordCount() * CurvePricesEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * The business date on which the price was established, as YYYYMMDD.
     *
     * @return the value
     */
    public long businessDate() {
        return Codec.getIntLE(buffer, offset + BUSINESS_DATE_OFFSET) & 0xFFFFFFFFL;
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
     * Number of remaining prices to be published for a product. When the value of RemainingRecords equals RecordCount this is the last message for the product.
     *
     * @return the value
     */
    public int remainingRecords() {
        return Codec.getShortLE(buffer, offset + REMAINING_RECORDS_OFFSET) & 0xFFFF;
    }

    /**
     * The number of reference prices in this message.
     *
     * @return the value
     */
    public int recordCount() {
        return Codec.getShortLE(buffer, offset + RECORD_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * One forward curve reference price and the prompt date or dates it relates to. The specification's length formula names the repeat NumPrices, a field no table of this message declares; RecordCount is the count it gives, as the number of reference prices in this message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #recordCount()} counts
     */
    public CurvePricesList curvePrices() {
        return curvePricesList.wrap(buffer, offset + CURVE_PRICES_OFFSET, recordCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOfEvent=").append(timeOfEvent());
        builder.append(", businessDate=").append(businessDate());
        builder.append(", productCode=").append(productCode());
        builder.append(", priceStatus=").append(priceStatus());
        builder.append(", currencyCode=").append(currencyCode());
        builder.append(", remainingRecords=").append(remainingRecords());
        builder.append(", recordCount=").append(recordCount());
        builder.append(", curvePrices=[");
        CurvePricesList entries = curvePrices();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
