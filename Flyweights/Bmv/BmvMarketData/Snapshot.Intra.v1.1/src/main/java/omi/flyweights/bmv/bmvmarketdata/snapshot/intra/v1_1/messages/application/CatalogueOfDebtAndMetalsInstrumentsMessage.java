package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Reference;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.TradesRatePrice;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the CatalogueOfDebtAndMetalsInstrumentsMessage message from the Snapshot protocol.
 *
 * <p>
 * Catalogue sent for instruments pertaining to the Local Fixed rate, Global Fixed rate and metals markets.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CatalogueOfDebtAndMetalsInstrumentsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Catalogue Of Debt And Metals Instruments Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 103;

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
     * Where {@link #issuance()} starts, from the message's start.
     */
    public static final int ISSUANCE_OFFSET = 14;

    /**
     * Where {@link #dateOfIssuance()} starts, from the message's start.
     */
    public static final int DATE_OF_ISSUANCE_OFFSET = 20;

    /**
     * Where {@link #dateOfMaturity()} starts, from the message's start.
     */
    public static final int DATE_OF_MATURITY_OFFSET = 28;

    /**
     * Where {@link #priceRateOfReference()} starts, from the message's start.
     */
    public static final int PRICE_RATE_OF_REFERENCE_OFFSET = 36;

    /**
     * The decimal places of {@link #priceRateOfReference()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_RATE_OF_REFERENCE_DECIMALS = 8;

    /**
     * Where {@link #dateOfReference()} starts, from the message's start.
     */
    public static final int DATE_OF_REFERENCE_OFFSET = 44;

    /**
     * Where {@link #reference()} starts, from the message's start.
     */
    public static final int REFERENCE_OFFSET = 52;

    /**
     * Where {@link #termDays()} starts, from the message's start.
     */
    public static final int TERM_DAYS_OFFSET = 53;

    /**
     * Where {@link #couponPeriod()} starts, from the message's start.
     */
    public static final int COUPON_PERIOD_OFFSET = 55;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 57;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 69;

    /**
     * Where {@link #currentNominalValue()} starts, from the message's start.
     */
    public static final int CURRENT_NOMINAL_VALUE_OFFSET = 70;

    /**
     * The decimal places of {@link #currentNominalValue()}: its raw integer is the value times ten to this power.
     */
    public static final int CURRENT_NOMINAL_VALUE_DECIMALS = 8;

    /**
     * Where {@link #originalNominalValue()} starts, from the message's start.
     */
    public static final int ORIGINAL_NOMINAL_VALUE_OFFSET = 78;

    /**
     * The decimal places of {@link #originalNominalValue()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_NOMINAL_VALUE_DECIMALS = 8;

    /**
     * Where {@link #outstandingShares()} starts, from the message's start.
     */
    public static final int OUTSTANDING_SHARES_OFFSET = 86;

    /**
     * Where {@link #amountPlaced()} starts, from the message's start.
     */
    public static final int AMOUNT_PLACED_OFFSET = 94;

    /**
     * Where {@link #tradesRatePrice()} starts, from the message's start.
     */
    public static final int TRADES_RATE_PRICE_OFFSET = 102;

    private final TextView typeOfValueView = new TextView(2, (byte) ' ', false, true);

    private final TextView issuingCompanyView = new TextView(7, (byte) ' ', false, true);

    private final TextView issuanceView = new TextView(6, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CatalogueOfDebtAndMetalsInstrumentsMessage() {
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
     * Code of the issuance
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuance() {
        return issuanceView.wrap(buffer, offset + ISSUANCE_OFFSET);
    }

    /**
     * Code of the issuance
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issuanceRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ISSUANCE_OFFSET);
    }

    /**
     * Date of issuance and placement
     *
     * @return the value
     */
    public long dateOfIssuance() {
        return Codec.getLongBE(buffer, offset + DATE_OF_ISSUANCE_OFFSET);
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
     * Last reference price or rate
     *
     * @return the raw integer, the value times ten to the power of PRICE_RATE_OF_REFERENCE_DECIMALS
     */
    public long priceRateOfReference() {
        return Codec.getLongBE(buffer, offset + PRICE_RATE_OF_REFERENCE_OFFSET);
    }

    /**
     * Last reference date
     *
     * @return the value
     */
    public long dateOfReference() {
        return Codec.getLongBE(buffer, offset + DATE_OF_REFERENCE_OFFSET);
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
     * Term Days
     *
     * @return the value
     */
    public short termDays() {
        return Codec.getShortBE(buffer, offset + TERM_DAYS_OFFSET);
    }

    /**
     * Coupon number in effect or period number
     *
     * @return the value
     */
    public short couponPeriod() {
        return Codec.getShortBE(buffer, offset + COUPON_PERIOD_OFFSET);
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
     * See the table of Markets Catalog (only used when there is an official recess) on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #marketRaw()}
     */
    public Market market() {
        return Market.get(marketRaw());
    }

    /**
     * See the table of Markets Catalog (only used when there is an official recess) on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char marketRaw() {
        return (char) (buffer.getByte(offset + MARKET_OFFSET) & 0xFF);
    }

    /**
     * Current nominal value
     *
     * @return the raw integer, the value times ten to the power of CURRENT_NOMINAL_VALUE_DECIMALS
     */
    public long currentNominalValue() {
        return Codec.getLongBE(buffer, offset + CURRENT_NOMINAL_VALUE_OFFSET);
    }

    /**
     * Original nominal value
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_NOMINAL_VALUE_DECIMALS
     */
    public long originalNominalValue() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_NOMINAL_VALUE_OFFSET);
    }

    /**
     * Outstanding Shares
     *
     * @return the value
     */
    public long outstandingShares() {
        return Codec.getLongBE(buffer, offset + OUTSTANDING_SHARES_OFFSET);
    }

    /**
     * Amount Placed
     *
     * @return the value
     */
    public long amountPlaced() {
        return Codec.getLongBE(buffer, offset + AMOUNT_PLACED_OFFSET);
    }

    /**
     * T - Rate P - Price " "- By default
     *
     * @return the value, or null when the protocol declares none for {@link #tradesRatePriceRaw()}
     */
    public TradesRatePrice tradesRatePrice() {
        return TradesRatePrice.get(tradesRatePriceRaw());
    }

    /**
     * T - Rate P - Price " "- By default
     *
     * @return the value as it was sent
     */
    public char tradesRatePriceRaw() {
        return (char) (buffer.getByte(offset + TRADES_RATE_PRICE_OFFSET) & 0xFF);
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
        builder.append(", issuance=").append(issuance());
        builder.append(", dateOfIssuance=").append(dateOfIssuance());
        builder.append(", dateOfMaturity=").append(dateOfMaturity());
        builder.append(", priceRateOfReference=").append(priceRateOfReference());
        builder.append(", dateOfReference=").append(dateOfReference());
        Reference reference = reference();
        if (reference == null) {
            builder.append(", reference=").append(referenceRaw());
        }
        else {
            builder.append(", reference=").append(reference.name());
        }
        builder.append(", termDays=").append(termDays());
        builder.append(", couponPeriod=").append(couponPeriod());
        builder.append(", isin=").append(isin());
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        builder.append(", currentNominalValue=").append(currentNominalValue());
        builder.append(", originalNominalValue=").append(originalNominalValue());
        builder.append(", outstandingShares=").append(outstandingShares());
        builder.append(", amountPlaced=").append(amountPlaced());
        TradesRatePrice tradesRatePrice = tradesRatePrice();
        if (tradesRatePrice == null) {
            builder.append(", tradesRatePrice=").append(tradesRatePriceRaw());
        }
        else {
            builder.append(", tradesRatePrice=").append(tradesRatePrice.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
