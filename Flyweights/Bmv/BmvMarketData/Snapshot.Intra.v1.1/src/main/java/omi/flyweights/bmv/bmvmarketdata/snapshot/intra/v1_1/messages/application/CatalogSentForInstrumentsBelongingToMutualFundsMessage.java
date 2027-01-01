package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Reference;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the CatalogSentForInstrumentsBelongingToMutualFundsMessage message from the Snapshot protocol.
 *
 * <p>
 * Catalogue sent for instrument pertaining to the investment companies.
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
    public static final int BYTE_LENGTH = 78;

    /**
     * Where {@link #numberOfTheInstrument()} starts, from the message's start.
     */
    public static final int NUMBER_OF_THE_INSTRUMENT_OFFSET = 0;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 4;

    /**
     * Where {@link #typeOfValue()} starts, from the message's start.
     */
    public static final int TYPE_OF_VALUE_OFFSET = 5;

    /**
     * Where {@link #issuingCompany()} starts, from the message's start.
     */
    public static final int ISSUING_COMPANY_OFFSET = 7;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 14;

    /**
     * Where {@link #sector()} starts, from the message's start.
     */
    public static final int SECTOR_OFFSET = 20;

    /**
     * Where {@link #subsector()} starts, from the message's start.
     */
    public static final int SUBSECTOR_OFFSET = 21;

    /**
     * Where {@link #industry()} starts, from the message's start.
     */
    public static final int INDUSTRY_OFFSET = 22;

    /**
     * Where {@link #subIndustry()} starts, from the message's start.
     */
    public static final int SUB_INDUSTRY_OFFSET = 23;

    /**
     * Where {@link #tradingCompany()} starts, from the message's start.
     */
    public static final int TRADING_COMPANY_OFFSET = 24;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #referenceDate()} starts, from the message's start.
     */
    public static final int REFERENCE_DATE_OFFSET = 42;

    /**
     * Where {@link #reference()} starts, from the message's start.
     */
    public static final int REFERENCE_OFFSET = 50;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 51;

    /**
     * Where {@link #rating()} starts, from the message's start.
     */
    public static final int RATING_OFFSET = 63;

    private final TextView typeOfValueView = new TextView(2, (byte) ' ', false, true);

    private final TextView issuingCompanyView = new TextView(7, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(6, (byte) ' ', false, true);

    private final TextView tradingCompanyView = new TextView(10, (byte) ' ', false, true);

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
     * Sole code throughout the life of the instrument
     *
     * @return the value
     */
    public int numberOfTheInstrument() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_THE_INSTRUMENT_OFFSET);
    }

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Code of the Type Value
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView typeOfValue() {
        return typeOfValueView.wrap(buffer, offset + TYPE_OF_VALUE_OFFSET);
    }

    /**
     * Code of the Type Value
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long typeOfValueRaw() {
        return (Codec.getShortBE(buffer, offset + TYPE_OF_VALUE_OFFSET) & 0xFFFFL);
    }

    /**
     * Code of the issuing Company
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuingCompany() {
        return issuingCompanyView.wrap(buffer, offset + ISSUING_COMPANY_OFFSET);
    }

    /**
     * Code of the issuing Company
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issuingCompanyRaw() {
        return Codec.getUnsigned7BE(buffer, offset + ISSUING_COMPANY_OFFSET);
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
     * Subsector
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
    public byte industry() {
        return buffer.getByte(offset + INDUSTRY_OFFSET);
    }

    /**
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the value
     */
    public byte subIndustry() {
        return buffer.getByte(offset + SUB_INDUSTRY_OFFSET);
    }

    /**
     * Code of the trading company of the investment fund
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCompany() {
        return tradingCompanyView.wrap(buffer, offset + TRADING_COMPANY_OFFSET);
    }

    /**
     * Last reference price or rate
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
     * N – Prior, “ ” – W/O Price, V – Adjusted Nominal Value
     *
     * @return the value, or null when the protocol declares none for {@link #referenceRaw()}
     */
    public Reference reference() {
        return Reference.get(referenceRaw());
    }

    /**
     * N – Prior, “ ” – W/O Price, V – Adjusted Nominal Value
     *
     * @return the value as it was sent
     */
    public char referenceRaw() {
        return (char) (buffer.getByte(offset + REFERENCE_OFFSET) & 0xFF);
    }

    /**
     * ISIN Code of the instrument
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
        builder.append("numberOfTheInstrument=").append(numberOfTheInstrument());
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        builder.append(", typeOfValue=").append(typeOfValue());
        builder.append(", issuingCompany=").append(issuingCompany());
        builder.append(", series=").append(series());
        builder.append(", sector=").append(sector());
        builder.append(", subsector=").append(subsector());
        builder.append(", industry=").append(industry());
        builder.append(", subIndustry=").append(subIndustry());
        builder.append(", tradingCompany=").append(tradingCompany());
        builder.append(", referencePrice=").append(referencePrice());
        builder.append(", referenceDate=").append(referenceDate());
        Reference reference = reference();
        if (reference == null) {
            builder.append(", reference=").append(referenceRaw());
        }
        else {
            builder.append(", reference=").append(reference.name());
        }
        builder.append(", isin=").append(isin());
        builder.append(", rating=").append(rating());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
