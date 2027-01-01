package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.TextView;

/**
 * Represents the CatalogSentForInstrumentsBelongingToCapitalTracsMessage message from the Product40 protocol.
 *
 * <p>
 * Catalog sent for instruments belonging to capital TRACS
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
    public static final int BYTE_LENGTH = 101;

    /**
     * Where {@link #tracNumber()} starts, from the message's start.
     */
    public static final int TRAC_NUMBER_OFFSET = 0;

    /**
     * Where {@link #tracName()} starts, from the message's start.
     */
    public static final int TRAC_NAME_OFFSET = 4;

    /**
     * Where {@link #underlyingIssuer()} starts, from the message's start.
     */
    public static final int UNDERLYING_ISSUER_OFFSET = 12;

    /**
     * Where {@link #underlyingSeries()} starts, from the message's start.
     */
    public static final int UNDERLYING_SERIES_OFFSET = 19;

    /**
     * Where {@link #securities()} starts, from the message's start.
     */
    public static final int SECURITIES_OFFSET = 25;

    /**
     * The decimal places of {@link #securities()}: its raw integer is the value times ten to this power.
     */
    public static final int SECURITIES_DECIMALS = 8;

    /**
     * Where {@link #excludedSecurities()} starts, from the message's start.
     */
    public static final int EXCLUDED_SECURITIES_OFFSET = 33;

    /**
     * The decimal places of {@link #excludedSecurities()}: its raw integer is the value times ten to this power.
     */
    public static final int EXCLUDED_SECURITIES_DECIMALS = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #cashComponent()} starts, from the message's start.
     */
    public static final int CASH_COMPONENT_OFFSET = 49;

    /**
     * The decimal places of {@link #cashComponent()}: its raw integer is the value times ten to this power.
     */
    public static final int CASH_COMPONENT_DECIMALS = 8;

    /**
     * Where {@link #excludedValue()} starts, from the message's start.
     */
    public static final int EXCLUDED_VALUE_OFFSET = 57;

    /**
     * The decimal places of {@link #excludedValue()}: its raw integer is the value times ten to this power.
     */
    public static final int EXCLUDED_VALUE_DECIMALS = 8;

    /**
     * Where {@link #numberOfCertificates()} starts, from the message's start.
     */
    public static final int NUMBER_OF_CERTIFICATES_OFFSET = 65;

    /**
     * Where {@link #theoreticalPrice()} starts, from the message's start.
     */
    public static final int THEORETICAL_PRICE_OFFSET = 73;

    /**
     * The decimal places of {@link #theoreticalPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int THEORETICAL_PRICE_DECIMALS = 8;

    private final TextView tracNameView = new TextView(8, (byte) ' ', false, true);

    private final TextView underlyingIssuerView = new TextView(7, (byte) ' ', false, true);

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
     * Unique code during instruments life
     *
     * @return the value
     */
    public int tracNumber() {
        return Codec.getIntBE(buffer, offset + TRAC_NUMBER_OFFSET);
    }

    /**
     * Identifies trac name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tracName() {
        return tracNameView.wrap(buffer, offset + TRAC_NAME_OFFSET);
    }

    /**
     * Identifies trac name
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tracNameRaw() {
        return Codec.getLongBE(buffer, offset + TRAC_NAME_OFFSET);
    }

    /**
     * Underlying value issuer code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIssuer() {
        return underlyingIssuerView.wrap(buffer, offset + UNDERLYING_ISSUER_OFFSET);
    }

    /**
     * Underlying value issuer code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingIssuerRaw() {
        return Codec.getUnsigned7BE(buffer, offset + UNDERLYING_ISSUER_OFFSET);
    }

    /**
     * Underlying value series code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSeries() {
        return underlyingSeriesView.wrap(buffer, offset + UNDERLYING_SERIES_OFFSET);
    }

    /**
     * Underlying value series code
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
     * Number of underlying value certificates
     *
     * @return the raw integer, the value times ten to the power of SECURITIES_DECIMALS
     */
    public long securities() {
        return Codec.getLongBE(buffer, offset + SECURITIES_OFFSET);
    }

    /**
     * Number of excluded underlying value securities
     *
     * @return the raw integer, the value times ten to the power of EXCLUDED_SECURITIES_DECIMALS
     */
    public long excludedSecurities() {
        return Codec.getLongBE(buffer, offset + EXCLUDED_SECURITIES_OFFSET);
    }

    /**
     * Underlying value price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Cash component by unit
     *
     * @return the raw integer, the value times ten to the power of CASH_COMPONENT_DECIMALS
     */
    public long cashComponent() {
        return Codec.getLongBE(buffer, offset + CASH_COMPONENT_OFFSET);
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
     * Number of Certificates by unit
     *
     * @return the value
     */
    public long numberOfCertificates() {
        return Codec.getLongBE(buffer, offset + NUMBER_OF_CERTIFICATES_OFFSET);
    }

    /**
     * Theoretical Price by certificate
     *
     * @return the raw integer, the value times ten to the power of THEORETICAL_PRICE_DECIMALS
     */
    public long theoreticalPrice() {
        return Codec.getLongBE(buffer, offset + THEORETICAL_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tracNumber=").append(tracNumber());
        builder.append(", tracName=").append(tracName());
        builder.append(", underlyingIssuer=").append(underlyingIssuer());
        builder.append(", underlyingSeries=").append(underlyingSeries());
        builder.append(", securities=").append(securities());
        builder.append(", excludedSecurities=").append(excludedSecurities());
        builder.append(", price=").append(price());
        builder.append(", cashComponent=").append(cashComponent());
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
