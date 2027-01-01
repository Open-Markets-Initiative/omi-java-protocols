package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums.Exchange;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums.WarrantType;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.TextView;

/**
 * Represents the CatalogForInstrumentsBelongingToTheCapitalWarrantsMarketMessage message from the Product40 protocol.
 *
 * <p>
 * Catalog for instruments belonging to the capital warrants market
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
    public static final int BYTE_LENGTH = 87;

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
     * Where {@link #warrantType()} starts, from the message's start.
     */
    public static final int WARRANT_TYPE_OFFSET = 19;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 20;

    /**
     * Where {@link #exercisePrice()} starts, from the message's start.
     */
    public static final int EXERCISE_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #exercisePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXERCISE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 36;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #referenceDate()} starts, from the message's start.
     */
    public static final int REFERENCE_DATE_OFFSET = 44;

    /**
     * Where {@link #reference()} starts, from the message's start.
     */
    public static final int REFERENCE_OFFSET = 52;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 54;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 66;

    private final TextView valueTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView issuerView = new TextView(7, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(6, (byte) ' ', false, true);

    private final TextView referenceView = new TextView(2, (byte) ' ', false, true);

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
     * Warrant type: "C"-Buy "V"-Sell “Null”-For BIVA’s instruments
     *
     * @return the value, or null when the protocol declares none for {@link #warrantTypeRaw()}
     */
    public WarrantType warrantType() {
        return WarrantType.get(warrantTypeRaw());
    }

    /**
     * Warrant type: "C"-Buy "V"-Sell “Null”-For BIVA’s instruments
     *
     * @return the value as it was sent
     */
    public char warrantTypeRaw() {
        return (char) (buffer.getByte(offset + WARRANT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Maturity date
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getLongBE(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * Warrant exercise price
     *
     * @return the raw integer, the value times ten to the power of EXERCISE_PRICE_DECIMALS
     */
    public long exercisePrice() {
        return Codec.getLongBE(buffer, offset + EXERCISE_PRICE_OFFSET);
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
     * Exchange where the issuer was listed M-BMV I- BIVA
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeRaw()}
     */
    public Exchange exchange() {
        return Exchange.get(exchangeRaw());
    }

    /**
     * Exchange where the issuer was listed M-BMV I- BIVA
     *
     * @return the value as it was sent
     */
    public char exchangeRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", valueType=").append(valueType());
        builder.append(", issuer=").append(issuer());
        builder.append(", series=").append(series());
        WarrantType warrantType = warrantType();
        if (warrantType == null) {
            builder.append(", warrantType=").append(warrantTypeRaw());
        }
        else {
            builder.append(", warrantType=").append(warrantType.name());
        }
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", exercisePrice=").append(exercisePrice());
        builder.append(", referencePrice=").append(referencePrice());
        builder.append(", referenceDate=").append(referenceDate());
        builder.append(", reference=").append(reference());
        builder.append(", isin=").append(isin());
        Exchange exchange = exchange();
        if (exchange == null) {
            builder.append(", exchange=").append(exchangeRaw());
        }
        else {
            builder.append(", exchange=").append(exchange.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
