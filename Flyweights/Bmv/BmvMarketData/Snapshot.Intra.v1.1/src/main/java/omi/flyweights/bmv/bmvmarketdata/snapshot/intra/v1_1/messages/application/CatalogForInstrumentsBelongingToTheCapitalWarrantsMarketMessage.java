package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Reference;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.TypeOfWarrant;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage message from the Snapshot protocol.
 *
 * <p>
 * Catalogue for instruments pertaining to the Equities Warrants market.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Catalog For Instruments Belonging To The Capital Warrants Market Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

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
     * Where {@link #typeOfWarrant()} starts, from the message's start.
     */
    public static final int TYPE_OF_WARRANT_OFFSET = 20;

    /**
     * Where {@link #dateOfMaturity()} starts, from the message's start.
     */
    public static final int DATE_OF_MATURITY_OFFSET = 21;

    /**
     * Where {@link #priceOfExercise()} starts, from the message's start.
     */
    public static final int PRICE_OF_EXERCISE_OFFSET = 29;

    /**
     * The decimal places of {@link #priceOfExercise()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OF_EXERCISE_DECIMALS = 8;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #referenceDate()} starts, from the message's start.
     */
    public static final int REFERENCE_DATE_OFFSET = 45;

    /**
     * Where {@link #reference()} starts, from the message's start.
     */
    public static final int REFERENCE_OFFSET = 53;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 54;

    private final TextView typeOfValueView = new TextView(2, (byte) ' ', false, true);

    private final TextView issuingCompanyView = new TextView(7, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(6, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage() {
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
     * "C"- Purchase "V"- Sale
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfWarrantRaw()}
     */
    public TypeOfWarrant typeOfWarrant() {
        return TypeOfWarrant.get(typeOfWarrantRaw());
    }

    /**
     * "C"- Purchase "V"- Sale
     *
     * @return the value as it was sent
     */
    public char typeOfWarrantRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_WARRANT_OFFSET) & 0xFF);
    }

    /**
     * Date of maturity
     *
     * @return the value
     */
    public long dateOfMaturity() {
        return Codec.getLongBE(buffer, offset + DATE_OF_MATURITY_OFFSET);
    }

    /**
     * Price to exercise the Warrant
     *
     * @return the raw integer, the value times ten to the power of PRICE_OF_EXERCISE_DECIMALS
     */
    public long priceOfExercise() {
        return Codec.getLongBE(buffer, offset + PRICE_OF_EXERCISE_OFFSET);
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
        TypeOfWarrant typeOfWarrant = typeOfWarrant();
        if (typeOfWarrant == null) {
            builder.append(", typeOfWarrant=").append(typeOfWarrantRaw());
        }
        else {
            builder.append(", typeOfWarrant=").append(typeOfWarrant.name());
        }
        builder.append(", dateOfMaturity=").append(dateOfMaturity());
        builder.append(", priceOfExercise=").append(priceOfExercise());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
