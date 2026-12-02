package omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.groups.VolatilityPointsEntry;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.groups.VolatilityPointsList;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the ReferenceVolatilityPriceMessage message from the ReferencePricesSnapshot protocol.
 *
 * <p>
 * Provides raw strikes. LME volatilities are quoted in Delta space, and the strikes for which LME provide volatilities correspond to plus or minus 5, 10 and 25, the 50 delta, the at the money strike and the tradable strikes for the instrument. The calculated Call Premium and Put Premium are provided for each volatility and strike price for both Traded Options and TAPOs.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReferenceVolatilityPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reference Volatility Price Message";

    /**
     * The least length of the message in bytes, with no Volatility Points entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 32;

    /**
     * Where {@link #timeOfEvent()} starts, from the message's start.
     */
    public static final int TIME_OF_EVENT_OFFSET = 0;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 8;

    /**
     * Where {@link #contractCode()} starts, from the message's start.
     */
    public static final int CONTRACT_CODE_OFFSET = 12;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 24;

    /**
     * Where {@link #remainingRecords()} starts, from the message's start.
     */
    public static final int REMAINING_RECORDS_OFFSET = 28;

    /**
     * Where {@link #recordCount()} starts, from the message's start.
     */
    public static final int RECORD_COUNT_OFFSET = 30;

    /**
     * Where {@link #volatilityPoints()} starts, from the message's start.
     */
    public static final int VOLATILITY_POINTS_OFFSET = 32;

    private final TextView contractCodeView = new TextView(12, (byte) ' ', false, true);

    private final VolatilityPointsList volatilityPointsList = new VolatilityPointsList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReferenceVolatilityPriceMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Volatility Points entries as {@link #recordCount()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = VOLATILITY_POINTS_OFFSET + (long) recordCount() * VolatilityPointsEntry.BYTE_LENGTH;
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
     * Contract code of the Option or TAPO.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contractCode() {
        return contractCodeView.wrap(buffer, offset + CONTRACT_CODE_OFFSET);
    }

    /**
     * Option expiry date, as YYYYMMDD.
     *
     * @return the value
     */
    public long expiryDate() {
        return Codec.getIntLE(buffer, offset + EXPIRY_DATE_OFFSET) & 0xFFFFFFFFL;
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
     * One point of the reference volatility curve. The specification's length formula names the repeat NumVolatilityRecords, a field no table of this message declares; RecordCount is the count it gives, as the number of reference volatility points in this message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #recordCount()} counts
     */
    public VolatilityPointsList volatilityPoints() {
        return volatilityPointsList.wrap(buffer, offset + VOLATILITY_POINTS_OFFSET, recordCount());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOfEvent=").append(timeOfEvent());
        builder.append(", businessDate=").append(businessDate());
        builder.append(", contractCode=").append(contractCode());
        builder.append(", expiryDate=").append(expiryDate());
        builder.append(", remainingRecords=").append(remainingRecords());
        builder.append(", recordCount=").append(recordCount());
        builder.append(", volatilityPoints=[");
        VolatilityPointsList entries = volatilityPoints();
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
