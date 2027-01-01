package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Exchange;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Marketability;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Reference;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage message from the Snapshot protocol.
 *
 * <p>
 * Catalog of instruments from the local and global stock markets.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Catalog For Instruments Belonging To The Local And Global Stock Market Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 73;

    /**
     * Where {@link #mseInstrumentNumber()} starts, from the message's start.
     */
    public static final int MSE_INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #valueOfType()} starts, from the message's start.
     */
    public static final int VALUE_OF_TYPE_OFFSET = 4;

    /**
     * Where {@link #issuingCompany()} starts, from the message's start.
     */
    public static final int ISSUING_COMPANY_OFFSET = 6;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 13;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 8;

    /**
     * Where {@link #pppWeightedAveragePrice()} starts, from the message's start.
     */
    public static final int PPP_WEIGHTED_AVERAGE_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #pppWeightedAveragePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PPP_WEIGHTED_AVERAGE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #referenceDate()} starts, from the message's start.
     */
    public static final int REFERENCE_DATE_OFFSET = 35;

    /**
     * Where {@link #reference()} starts, from the message's start.
     */
    public static final int REFERENCE_OFFSET = 43;

    /**
     * Where {@link #couponInEffect()} starts, from the message's start.
     */
    public static final int COUPON_IN_EFFECT_OFFSET = 44;

    /**
     * Where {@link #marketability()} starts, from the message's start.
     */
    public static final int MARKETABILITY_OFFSET = 46;

    /**
     * Where {@link #numericalMarketability()} starts, from the message's start.
     */
    public static final int NUMERICAL_MARKETABILITY_OFFSET = 47;

    /**
     * The decimal places of {@link #numericalMarketability()}: its raw integer is the value times ten to this power.
     */
    public static final int NUMERICAL_MARKETABILITY_DECIMALS = 4;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 51;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 63;

    /**
     * Where {@link #registeredValues()} starts, from the message's start.
     */
    public static final int REGISTERED_VALUES_OFFSET = 64;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 72;

    private final TextView valueOfTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView issuingCompanyView = new TextView(7, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(6, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage() {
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
    public int mseInstrumentNumber() {
        return Codec.getIntBE(buffer, offset + MSE_INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Code of the Type of Value
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView valueOfType() {
        return valueOfTypeView.wrap(buffer, offset + VALUE_OF_TYPE_OFFSET);
    }

    /**
     * Code of the Type of Value
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long valueOfTypeRaw() {
        return (Codec.getShortBE(buffer, offset + VALUE_OF_TYPE_OFFSET) & 0xFFFFL);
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
     * Last price
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Weighted average price
     *
     * @return the raw integer, the value times ten to the power of PPP_WEIGHTED_AVERAGE_PRICE_DECIMALS
     */
    public long pppWeightedAveragePrice() {
        return Codec.getLongBE(buffer, offset + PPP_WEIGHTED_AVERAGE_PRICE_OFFSET);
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
     * Coupon number in effect
     *
     * @return the value
     */
    public short couponInEffect() {
        return Codec.getShortBE(buffer, offset + COUPON_IN_EFFECT_OFFSET);
    }

    /**
     * See Marketability Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #marketabilityRaw()}
     */
    public Marketability marketability() {
        return Marketability.get(marketabilityRaw());
    }

    /**
     * See Marketability Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char marketabilityRaw() {
        return (char) (buffer.getByte(offset + MARKETABILITY_OFFSET) & 0xFF);
    }

    /**
     * Refer to the BMV Marketability Indices Methodology
     *
     * @return the raw integer, the value times ten to the power of NUMERICAL_MARKETABILITY_DECIMALS
     */
    public int numericalMarketability() {
        return Codec.getIntBE(buffer, offset + NUMERICAL_MARKETABILITY_OFFSET);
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
     * Outstanding shares
     *
     * @return the value
     */
    public long registeredValues() {
        return Codec.getLongBE(buffer, offset + REGISTERED_VALUES_OFFSET);
    }

    /**
     * Exchange where the value was listed. M-BMV I-BIVA (Document label: Registered Values)
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeRaw()}
     */
    public Exchange exchange() {
        return Exchange.get(exchangeRaw());
    }

    /**
     * Exchange where the value was listed. M-BMV I-BIVA (Document label: Registered Values)
     *
     * @return the value as it was sent
     */
    public char exchangeRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mseInstrumentNumber=").append(mseInstrumentNumber());
        builder.append(", valueOfType=").append(valueOfType());
        builder.append(", issuingCompany=").append(issuingCompany());
        builder.append(", series=").append(series());
        builder.append(", lastPrice=").append(lastPrice());
        builder.append(", pppWeightedAveragePrice=").append(pppWeightedAveragePrice());
        builder.append(", referenceDate=").append(referenceDate());
        Reference reference = reference();
        if (reference == null) {
            builder.append(", reference=").append(referenceRaw());
        }
        else {
            builder.append(", reference=").append(reference.name());
        }
        builder.append(", couponInEffect=").append(couponInEffect());
        Marketability marketability = marketability();
        if (marketability == null) {
            builder.append(", marketability=").append(marketabilityRaw());
        }
        else {
            builder.append(", marketability=").append(marketability.name());
        }
        builder.append(", numericalMarketability=").append(numericalMarketability());
        builder.append(", isin=").append(isin());
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        builder.append(", registeredValues=").append(registeredValues());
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
