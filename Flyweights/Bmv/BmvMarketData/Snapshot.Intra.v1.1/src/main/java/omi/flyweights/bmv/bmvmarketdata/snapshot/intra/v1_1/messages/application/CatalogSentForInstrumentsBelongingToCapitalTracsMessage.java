package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the CatalogSentForInstrumentsBelongingToCapitalTracsMessage message from the Snapshot protocol.
 *
 * <p>
 * Catalogue sent for instruments pertaining to the equities TRACS.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CatalogSentForInstrumentsBelongingToCapitalTracsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Catalog Sent For Instruments Belonging To Capital Tracs Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 82;

    /**
     * Where {@link #numberOfTheTrac()} starts, from the message's start.
     */
    public static final int NUMBER_OF_THE_TRAC_OFFSET = 0;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 4;

    /**
     * Where {@link #nameOfTheTrac()} starts, from the message's start.
     */
    public static final int NAME_OF_THE_TRAC_OFFSET = 5;

    /**
     * Where {@link #underlyingIssuingCompany()} starts, from the message's start.
     */
    public static final int UNDERLYING_ISSUING_COMPANY_OFFSET = 13;

    /**
     * Where {@link #underlyingSeries()} starts, from the message's start.
     */
    public static final int UNDERLYING_SERIES_OFFSET = 20;

    /**
     * Where {@link #securities()} starts, from the message's start.
     */
    public static final int SECURITIES_OFFSET = 26;

    /**
     * The decimal places of {@link #securities()}: its raw integer is the value times ten to this power.
     */
    public static final int SECURITIES_DECIMALS = 8;

    /**
     * Where {@link #excludedSecurities()} starts, from the message's start.
     */
    public static final int EXCLUDED_SECURITIES_OFFSET = 34;

    /**
     * The decimal places of {@link #excludedSecurities()}: its raw integer is the value times ten to this power.
     */
    public static final int EXCLUDED_SECURITIES_DECIMALS = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 42;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #componentInCash()} starts, from the message's start.
     */
    public static final int COMPONENT_IN_CASH_OFFSET = 50;

    /**
     * The decimal places of {@link #componentInCash()}: its raw integer is the value times ten to this power.
     */
    public static final int COMPONENT_IN_CASH_DECIMALS = 8;

    /**
     * Where {@link #excludedValue()} starts, from the message's start.
     */
    public static final int EXCLUDED_VALUE_OFFSET = 58;

    /**
     * The decimal places of {@link #excludedValue()}: its raw integer is the value times ten to this power.
     */
    public static final int EXCLUDED_VALUE_DECIMALS = 8;

    /**
     * Where {@link #numberOfCertificates()} starts, from the message's start.
     */
    public static final int NUMBER_OF_CERTIFICATES_OFFSET = 66;

    /**
     * Where {@link #theoreticalPrice()} starts, from the message's start.
     */
    public static final int THEORETICAL_PRICE_OFFSET = 74;

    /**
     * The decimal places of {@link #theoreticalPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int THEORETICAL_PRICE_DECIMALS = 8;

    private final TextView nameOfTheTracView = new TextView(8, (byte) ' ', false, true);

    private final TextView underlyingIssuingCompanyView = new TextView(7, (byte) ' ', false, true);

    private final TextView underlyingSeriesView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CatalogSentForInstrumentsBelongingToCapitalTracsMessage() {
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
    public int numberOfTheTrac() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_THE_TRAC_OFFSET);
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
     * Identifies the name of the Trac
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nameOfTheTrac() {
        return nameOfTheTracView.wrap(buffer, offset + NAME_OF_THE_TRAC_OFFSET);
    }

    /**
     * Identifies the name of the Trac
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long nameOfTheTracRaw() {
        return Codec.getLongBE(buffer, offset + NAME_OF_THE_TRAC_OFFSET);
    }

    /**
     * Code of the issuing company of the underlying value
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIssuingCompany() {
        return underlyingIssuingCompanyView.wrap(buffer, offset + UNDERLYING_ISSUING_COMPANY_OFFSET);
    }

    /**
     * Code of the issuing company of the underlying value
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingIssuingCompanyRaw() {
        return Codec.getUnsigned7BE(buffer, offset + UNDERLYING_ISSUING_COMPANY_OFFSET);
    }

    /**
     * Code of the series of the underlying value
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSeries() {
        return underlyingSeriesView.wrap(buffer, offset + UNDERLYING_SERIES_OFFSET);
    }

    /**
     * Code of the series of the underlying value
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingSeriesRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UNDERLYING_SERIES_OFFSET);
    }

    /**
     * Number of Securities of the underlying value
     *
     * @return the raw integer, the value times ten to the power of SECURITIES_DECIMALS
     */
    public long securities() {
        return Codec.getLongBE(buffer, offset + SECURITIES_OFFSET);
    }

    /**
     * Number of securities excluded from the underlying value
     *
     * @return the raw integer, the value times ten to the power of EXCLUDED_SECURITIES_DECIMALS
     */
    public long excludedSecurities() {
        return Codec.getLongBE(buffer, offset + EXCLUDED_SECURITIES_OFFSET);
    }

    /**
     * Operation price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Cash component per unit
     *
     * @return the raw integer, the value times ten to the power of COMPONENT_IN_CASH_DECIMALS
     */
    public long componentInCash() {
        return Codec.getLongBE(buffer, offset + COMPONENT_IN_CASH_OFFSET);
    }

    /**
     * Estimated value of excluded assets by unit
     *
     * @return the raw integer, the value times ten to the power of EXCLUDED_VALUE_DECIMALS
     */
    public long excludedValue() {
        return Codec.getLongBE(buffer, offset + EXCLUDED_VALUE_OFFSET);
    }

    /**
     * Estimated value of the excluded assets per unit (Document label: Excluded Value)
     *
     * @return the value
     */
    public long numberOfCertificates() {
        return Codec.getLongBE(buffer, offset + NUMBER_OF_CERTIFICATES_OFFSET);
    }

    /**
     * Theoretical Price
     *
     * @return the raw integer, the value times ten to the power of THEORETICAL_PRICE_DECIMALS
     */
    public long theoreticalPrice() {
        return Codec.getLongBE(buffer, offset + THEORETICAL_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("numberOfTheTrac=").append(numberOfTheTrac());
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        builder.append(", nameOfTheTrac=").append(nameOfTheTrac());
        builder.append(", underlyingIssuingCompany=").append(underlyingIssuingCompany());
        builder.append(", underlyingSeries=").append(underlyingSeries());
        builder.append(", securities=").append(securities());
        builder.append(", excludedSecurities=").append(excludedSecurities());
        builder.append(", price=").append(price());
        builder.append(", componentInCash=").append(componentInCash());
        builder.append(", excludedValue=").append(excludedValue());
        builder.append(", numberOfCertificates=").append(numberOfCertificates());
        builder.append(", theoreticalPrice=").append(theoreticalPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
