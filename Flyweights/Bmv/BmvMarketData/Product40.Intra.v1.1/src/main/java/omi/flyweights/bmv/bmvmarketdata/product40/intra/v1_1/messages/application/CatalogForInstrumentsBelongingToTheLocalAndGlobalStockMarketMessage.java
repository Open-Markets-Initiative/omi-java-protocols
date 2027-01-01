package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums.Exchange;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.TextView;

/**
 * Represents the CatalogForInstrumentsBelongingToTheLocalAndGlobalStockMarketMessage message from the Product40 protocol.
 *
 * <p>
 * It disseminates information on the local and global stock market.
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
    public static final int BYTE_LENGTH = 111;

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
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 8;

    /**
     * Where {@link #wap()} starts, from the message's start.
     */
    public static final int WAP_OFFSET = 27;

    /**
     * The decimal places of {@link #wap()}: its raw integer is the value times ten to this power.
     */
    public static final int WAP_DECIMALS = 8;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 35;

    /**
     * The decimal places of {@link #closingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #referenceDate()} starts, from the message's start.
     */
    public static final int REFERENCE_DATE_OFFSET = 43;

    /**
     * Where {@link #reference()} starts, from the message's start.
     */
    public static final int REFERENCE_OFFSET = 51;

    /**
     * Where {@link #currentCoupon()} starts, from the message's start.
     */
    public static final int CURRENT_COUPON_OFFSET = 53;

    /**
     * Where {@link #marketability()} starts, from the message's start.
     */
    public static final int MARKETABILITY_OFFSET = 55;

    /**
     * Where {@link #numericMarketability()} starts, from the message's start.
     */
    public static final int NUMERIC_MARKETABILITY_OFFSET = 57;

    /**
     * The decimal places of {@link #numericMarketability()}: its raw integer is the value times ten to this power.
     */
    public static final int NUMERIC_MARKETABILITY_DECIMALS = 4;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 61;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 73;

    /**
     * Where {@link #sharesOutstanding()} starts, from the message's start.
     */
    public static final int SHARES_OUTSTANDING_OFFSET = 74;

    /**
     * Where {@link #blocksAmount()} starts, from the message's start.
     */
    public static final int BLOCKS_AMOUNT_OFFSET = 82;

    /**
     * The decimal places of {@link #blocksAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCKS_AMOUNT_DECIMALS = 8;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 90;

    private final TextView valueTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView issuerView = new TextView(7, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(6, (byte) ' ', false, true);

    private final TextView referenceView = new TextView(2, (byte) ' ', false, true);

    private final TextView marketabilityView = new TextView(2, (byte) ' ', false, true);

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
     * Last reference price
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Weighted Average Price (WAP)
     *
     * @return the raw integer, the value times ten to the power of WAP_DECIMALS
     */
    public long wap() {
        return Codec.getLongBE(buffer, offset + WAP_OFFSET);
    }

    /**
     * Close price of the day
     *
     * @return the raw integer, the value times ten to the power of CLOSING_PRICE_DECIMALS
     */
    public long closingPrice() {
        return Codec.getLongBE(buffer, offset + CLOSING_PRICE_OFFSET);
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
     * Current coupon number
     *
     * @return the value
     */
    public short currentCoupon() {
        return Codec.getShortBE(buffer, offset + CURRENT_COUPON_OFFSET);
    }

    /**
     * See Marketability Catalog on the Connections and Appendix document
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketability() {
        return marketabilityView.wrap(buffer, offset + MARKETABILITY_OFFSET);
    }

    /**
     * See Marketability Catalog on the Connections and Appendix document
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketabilityRaw() {
        return (Codec.getShortBE(buffer, offset + MARKETABILITY_OFFSET) & 0xFFFFL);
    }

    /**
     * View BMV Marketability Index Methodology on the Connections and Appendix document
     *
     * @return the raw integer, the value times ten to the power of NUMERIC_MARKETABILITY_DECIMALS
     */
    public int numericMarketability() {
        return Codec.getIntBE(buffer, offset + NUMERIC_MARKETABILITY_OFFSET);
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
     * See Markets Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #marketRaw()}
     */
    public Market market() {
        return Market.get(marketRaw());
    }

    /**
     * See Markets Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char marketRaw() {
        return (char) (buffer.getByte(offset + MARKET_OFFSET) & 0xFF);
    }

    /**
     * Shares Outstanding
     *
     * @return the value
     */
    public long sharesOutstanding() {
        return Codec.getLongBE(buffer, offset + SHARES_OUTSTANDING_OFFSET);
    }

    /**
     * Minimum amount for block trade
     *
     * @return the raw integer, the value times ten to the power of BLOCKS_AMOUNT_DECIMALS
     */
    public long blocksAmount() {
        return Codec.getLongBE(buffer, offset + BLOCKS_AMOUNT_OFFSET);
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
        builder.append(", lastPrice=").append(lastPrice());
        builder.append(", wap=").append(wap());
        builder.append(", closingPrice=").append(closingPrice());
        builder.append(", referenceDate=").append(referenceDate());
        builder.append(", reference=").append(reference());
        builder.append(", currentCoupon=").append(currentCoupon());
        builder.append(", marketability=").append(marketability());
        builder.append(", numericMarketability=").append(numericMarketability());
        builder.append(", isin=").append(isin());
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        builder.append(", sharesOutstanding=").append(sharesOutstanding());
        builder.append(", blocksAmount=").append(blocksAmount());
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
