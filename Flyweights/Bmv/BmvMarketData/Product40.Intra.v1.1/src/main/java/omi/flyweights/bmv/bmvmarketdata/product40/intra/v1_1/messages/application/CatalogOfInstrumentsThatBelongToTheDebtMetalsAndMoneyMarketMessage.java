package omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums.Exchange;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums.Market;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.enums.OperatePriceRate;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.product40.intra.v1_1.types.TextView;

/**
 * Represents the CatalogOfInstrumentsThatBelongToTheDebtMetalsAndMoneyMarketMessage message from the Product40 protocol.
 *
 * <p>
 * Catalog of instruments that belong to the Debt, Metals and Money market
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CatalogOfInstrumentsThatBelongToTheDebtMetalsAndMoneyMarketMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Catalog Of Instruments That Belong To The Debt Metals And Money Market Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 124;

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
     * Where {@link #issue()} starts, from the message's start.
     */
    public static final int ISSUE_OFFSET = 13;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 19;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 27;

    /**
     * Where {@link #referencePricerate()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICERATE_OFFSET = 35;

    /**
     * The decimal places of {@link #referencePricerate()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICERATE_DECIMALS = 8;

    /**
     * Where {@link #referenceDate()} starts, from the message's start.
     */
    public static final int REFERENCE_DATE_OFFSET = 43;

    /**
     * Where {@link #reference()} starts, from the message's start.
     */
    public static final int REFERENCE_OFFSET = 51;

    /**
     * Where {@link #termDays()} starts, from the message's start.
     */
    public static final int TERM_DAYS_OFFSET = 53;

    /**
     * Where {@link #currentCoupon()} starts, from the message's start.
     */
    public static final int CURRENT_COUPON_OFFSET = 55;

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
     * Where {@link #operatePriceRate()} starts, from the message's start.
     */
    public static final int OPERATE_PRICE_RATE_OFFSET = 102;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 103;

    private final TextView valueTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView issuerView = new TextView(7, (byte) ' ', false, true);

    private final TextView issueView = new TextView(6, (byte) ' ', false, true);

    private final TextView referenceView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CatalogOfInstrumentsThatBelongToTheDebtMetalsAndMoneyMarketMessage() {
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
     * Issue code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issue() {
        return issueView.wrap(buffer, offset + ISSUE_OFFSET);
    }

    /**
     * Issue code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ISSUE_OFFSET);
    }

    /**
     * Placement and issue date
     *
     * @return the value
     */
    public long issueDate() {
        return Codec.getLongBE(buffer, offset + ISSUE_DATE_OFFSET);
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
     * Last reference price or rate
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICERATE_DECIMALS
     */
    public long referencePricerate() {
        return Codec.getLongBE(buffer, offset + REFERENCE_PRICERATE_OFFSET);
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
     * Term days issue
     *
     * @return the value
     */
    public short termDays() {
        return Codec.getShortBE(buffer, offset + TERM_DAYS_OFFSET);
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
     * Current Nominal Value
     *
     * @return the raw integer, the value times ten to the power of CURRENT_NOMINAL_VALUE_DECIMALS
     */
    public long currentNominalValue() {
        return Codec.getLongBE(buffer, offset + CURRENT_NOMINAL_VALUE_OFFSET);
    }

    /**
     * Original Nominal Value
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
     * T - Rate P - Price " " - Default
     *
     * @return the value, or null when the protocol declares none for {@link #operatePriceRateRaw()}
     */
    public OperatePriceRate operatePriceRate() {
        return OperatePriceRate.get(operatePriceRateRaw());
    }

    /**
     * T - Rate P - Price " " - Default
     *
     * @return the value as it was sent
     */
    public char operatePriceRateRaw() {
        return (char) (buffer.getByte(offset + OPERATE_PRICE_RATE_OFFSET) & 0xFF);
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
        builder.append(", issue=").append(issue());
        builder.append(", issueDate=").append(issueDate());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", referencePricerate=").append(referencePricerate());
        builder.append(", referenceDate=").append(referenceDate());
        builder.append(", reference=").append(reference());
        builder.append(", termDays=").append(termDays());
        builder.append(", currentCoupon=").append(currentCoupon());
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
        OperatePriceRate operatePriceRate = operatePriceRate();
        if (operatePriceRate == null) {
            builder.append(", operatePriceRate=").append(operatePriceRateRaw());
        }
        else {
            builder.append(", operatePriceRate=").append(operatePriceRate.name());
        }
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
