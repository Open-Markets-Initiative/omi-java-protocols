package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.EndexStatus;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Message;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.TextView;

/**
 * Represents the IndexPricesMessage message from the Mdf protocol.
 *
 * <p>
 * The exchange sends out Marker/Index Prices when there is an update
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexPricesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Prices Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 4;

    /**
     * Where {@link #shortName()} starts, from the message's start.
     */
    public static final int SHORT_NAME_OFFSET = 12;

    /**
     * Where {@link #publishedDateTime()} starts, from the message's start.
     */
    public static final int PUBLISHED_DATE_TIME_OFFSET = 42;

    /**
     * Where {@link #valuationDateApplyingDate()} starts, from the message's start.
     */
    public static final int VALUATION_DATE_APPLYING_DATE_OFFSET = 50;

    /**
     * Where {@link #endexStatus()} starts, from the message's start.
     */
    public static final int ENDEX_STATUS_OFFSET = 60;

    /**
     * Where {@link #altMarketId()} starts, from the message's start.
     */
    public static final int ALT_MARKET_ID_OFFSET = 61;

    /**
     * Where {@link #indexPriceDenominator()} starts, from the message's start.
     */
    public static final int INDEX_PRICE_DENOMINATOR_OFFSET = 65;

    private final TextView shortNameView = new TextView(30, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexPricesMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The short name date of the Marker/Index. For example “Morn5Min”
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView shortName() {
        return shortNameView.wrap(buffer, offset + SHORT_NAME_OFFSET);
    }

    /**
     * The date and time the marker was put into
     *
     * @return the value
     */
    public long publishedDateTime() {
        return Codec.getLongBE(buffer, offset + PUBLISHED_DATE_TIME_OFFSET);
    }

    /**
     * The date this price is effective for
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long valuationDateApplyingDate() {
        return Codec.getClock(buffer, offset + VALUATION_DATE_APPLYING_DATE_OFFSET, 10, "yyyy-oo-dd");
    }

    /**
     * Endex Only Values
     *
     * @return the value, or null when the protocol declares none for {@link #endexStatusRaw()}
     */
    public EndexStatus endexStatus() {
        return EndexStatus.get(endexStatusRaw());
    }

    /**
     * Endex Only Values
     *
     * @return the value as it was sent
     */
    public char endexStatusRaw() {
        return (char) (buffer.getByte(offset + ENDEX_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The market id of the marker market, or 0 if none is set
     *
     * @return the value
     */
    public int altMarketId() {
        return Codec.getIntBE(buffer, offset + ALT_MARKET_ID_OFFSET);
    }

    /**
     * This field should be applied to the Price field to get the number of decimals for the Marker/Index.
     *
     * @return the character
     */
    public char indexPriceDenominator() {
        return (char) (buffer.getByte(offset + INDEX_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", price=").append(price());
        builder.append(", shortName=").append(shortName());
        builder.append(", publishedDateTime=").append(publishedDateTime());
        builder.append(", valuationDateApplyingDate=");
        Codec.appendText(builder, buffer, offset + VALUATION_DATE_APPLYING_DATE_OFFSET, 10);
        EndexStatus endexStatus = endexStatus();
        if (endexStatus == null) {
            builder.append(", endexStatus=").append(endexStatusRaw());
        }
        else {
            builder.append(", endexStatus=").append(endexStatus.name());
        }
        builder.append(", altMarketId=").append(altMarketId());
        builder.append(", indexPriceDenominator=").append(indexPriceDenominator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
