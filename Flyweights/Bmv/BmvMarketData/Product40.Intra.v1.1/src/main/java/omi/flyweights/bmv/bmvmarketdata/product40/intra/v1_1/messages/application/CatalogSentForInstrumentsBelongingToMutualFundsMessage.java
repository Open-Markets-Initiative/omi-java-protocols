package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.TextView;

/**
 * Represents the CatalogSentForInstrumentsBelongingToMutualFundsMessage message from the Product40 protocol.
 *
 * <p>
 * Catalog sent for instruments belonging to mutual funds
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CatalogSentForInstrumentsBelongingToMutualFundsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Catalog Sent For Instruments Belonging To Mutual Funds Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 98;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #valueType()} starts, from the message's start.
     */
    public static final int VALUE_TYPE_OFFSET = 4;

    /**
     * Where {@link #issuer()} starts, from the message's start.
     */
    public static final int ISSUER_OFFSET = 6;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 13;

    /**
     * Where {@link #sector()} starts, from the message's start.
     */
    public static final int SECTOR_OFFSET = 19;

    /**
     * Where {@link #subsector()} starts, from the message's start.
     */
    public static final int SUBSECTOR_OFFSET = 20;

    /**
     * Where {@link #businessLine()} starts, from the message's start.
     */
    public static final int BUSINESS_LINE_OFFSET = 21;

    /**
     * Where {@link #subLine()} starts, from the message's start.
     */
    public static final int SUB_LINE_OFFSET = 22;

    /**
     * Where {@link #operatingCompany()} starts, from the message's start.
     */
    public static final int OPERATING_COMPANY_OFFSET = 23;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #referenceDate()} starts, from the message's start.
     */
    public static final int REFERENCE_DATE_OFFSET = 41;

    /**
     * Where {@link #reference()} starts, from the message's start.
     */
    public static final int REFERENCE_OFFSET = 49;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 51;

    /**
     * Where {@link #rating()} starts, from the message's start.
     */
    public static final int RATING_OFFSET = 63;

    private final TextView valueTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView issuerView = new TextView(7, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(6, (byte) ' ', false, true);

    private final TextView operatingCompanyView = new TextView(10, (byte) ' ', false, true);

    private final TextView referenceView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView ratingView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CatalogSentForInstrumentsBelongingToMutualFundsMessage() {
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
     * Unique code during instruments life
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Value type code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView valueType() {
        return valueTypeView.wrap(buffer, offset + VALUE_TYPE_OFFSET);
    }

    /**
     * Value type code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long valueTypeRaw() {
        return (Codec.getShortBE(buffer, offset + VALUE_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Issuer code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuer() {
        return issuerView.wrap(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Issuer code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issuerRaw() {
        return Codec.getUnsigned7BE(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Series code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Series code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SERIES_OFFSET);
    }

    /**
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the value
     */
    public byte sector() {
        return buffer.getByte(offset + SECTOR_OFFSET);
    }

    /**
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the value
     */
    public byte subsector() {
        return buffer.getByte(offset + SUBSECTOR_OFFSET);
    }

    /**
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the value
     */
    public byte businessLine() {
        return buffer.getByte(offset + BUSINESS_LINE_OFFSET);
    }

    /**
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the value
     */
    public byte subLine() {
        return buffer.getByte(offset + SUB_LINE_OFFSET);
    }

    /**
     * Mutual fund operating company code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView operatingCompany() {
        return operatingCompanyView.wrap(buffer, offset + OPERATING_COMPANY_OFFSET);
    }

    /**
     * Last reference price
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongBE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * Last reference date
     *
     * @return the value
     */
    public long referenceDate() {
        return Codec.getLongBE(buffer, offset + REFERENCE_DATE_OFFSET);
    }

    /**
     * See Reference Catalog
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reference() {
        return referenceView.wrap(buffer, offset + REFERENCE_OFFSET);
    }

    /**
     * See Reference Catalog
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long referenceRaw() {
        return (Codec.getShortBE(buffer, offset + REFERENCE_OFFSET) & 0xFFFFL);
    }

    /**
     * ISIN instrument code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Rating
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rating() {
        return ratingView.wrap(buffer, offset + RATING_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", valueType=").append(valueType());
        builder.append(", issuer=").append(issuer());
        builder.append(", series=").append(series());
        builder.append(", sector=").append(sector());
        builder.append(", subsector=").append(subsector());
        builder.append(", businessLine=").append(businessLine());
        builder.append(", subLine=").append(subLine());
        builder.append(", operatingCompany=").append(operatingCompany());
        builder.append(", referencePrice=").append(referencePrice());
        builder.append(", referenceDate=").append(referenceDate());
        builder.append(", reference=").append(reference());
        builder.append(", isin=").append(isin());
        builder.append(", rating=").append(rating());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
