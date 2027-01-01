package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtAgencyCrossTradeIndicator;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtAlgorithmicIndicator;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtBenchmarkReferencePriceIndicator;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtMarketMechanism;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtModificationIndicator;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtNegotiationIndicator;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtOffBookAutomatedIndicator;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtOrdinaryTradeIndicator;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtPostTradeDeferralReason;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtPostTradeDeferralType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtSpecialDividendIndicator;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtTradingMode;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.MmtTransactionCategory;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.NominalCurrency;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.PriceCurrency;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.PriceNotation;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.ProductIdentificationType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.TextView;

/**
 * Represents the Trade message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Enriched trade report
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Trade extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 178;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #tradeSettlementValue()} starts, from the message's start.
     */
    public static final int TRADE_SETTLEMENT_VALUE_OFFSET = 4;

    /**
     * The decimal places of {@link #tradeSettlementValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_SETTLEMENT_VALUE_DECIMALS = 2;

    /**
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 12;

    /**
     * Where {@link #tradingTimestamp()} starts, from the message's start.
     */
    public static final int TRADING_TIMESTAMP_OFFSET = 16;

    /**
     * Where {@link #productIdentification()} starts, from the message's start.
     */
    public static final int PRODUCT_IDENTIFICATION_OFFSET = 24;

    /**
     * Where {@link #productIdentificationType()} starts, from the message's start.
     */
    public static final int PRODUCT_IDENTIFICATION_TYPE_OFFSET = 54;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 55;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #priceCurrency()} starts, from the message's start.
     */
    public static final int PRICE_CURRENCY_OFFSET = 63;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 65;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 66;

    /**
     * Where {@link #tradeNominalValue()} starts, from the message's start.
     */
    public static final int TRADE_NOMINAL_VALUE_OFFSET = 74;

    /**
     * The decimal places of {@link #tradeNominalValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_NOMINAL_VALUE_DECIMALS = 2;

    /**
     * Where {@link #nominalCurrency()} starts, from the message's start.
     */
    public static final int NOMINAL_CURRENCY_OFFSET = 82;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 84;

    /**
     * Where {@link #publicationTimestamp()} starts, from the message's start.
     */
    public static final int PUBLICATION_TIMESTAMP_OFFSET = 88;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 96;

    /**
     * Where {@link #tradeToBeCleared()} starts, from the message's start.
     */
    public static final int TRADE_TO_BE_CLEARED_OFFSET = 100;

    /**
     * Where {@link #pctChange()} starts, from the message's start.
     */
    public static final int PCT_CHANGE_OFFSET = 101;

    /**
     * The decimal places of {@link #pctChange()}: its raw integer is the value times ten to this power.
     */
    public static final int PCT_CHANGE_DECIMALS = 8;

    /**
     * Where {@link #vwap()} starts, from the message's start.
     */
    public static final int VWAP_OFFSET = 109;

    /**
     * The decimal places of {@link #vwap()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_DECIMALS = 8;

    /**
     * Where {@link #noTrades()} starts, from the message's start.
     */
    public static final int NO_TRADES_OFFSET = 117;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 125;

    /**
     * Where {@link #totalValue()} starts, from the message's start.
     */
    public static final int TOTAL_VALUE_OFFSET = 133;

    /**
     * The decimal places of {@link #totalValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VALUE_DECIMALS = 2;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 141;

    /**
     * The decimal places of {@link #openingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #maxPrice()} starts, from the message's start.
     */
    public static final int MAX_PRICE_OFFSET = 149;

    /**
     * The decimal places of {@link #maxPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_DECIMALS = 8;

    /**
     * Where {@link #minPrice()} starts, from the message's start.
     */
    public static final int MIN_PRICE_OFFSET = 157;

    /**
     * The decimal places of {@link #minPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_DECIMALS = 8;

    /**
     * Where {@link #mmtMarketMechanism()} starts, from the message's start.
     */
    public static final int MMT_MARKET_MECHANISM_OFFSET = 165;

    /**
     * Where {@link #mmtTradingMode()} starts, from the message's start.
     */
    public static final int MMT_TRADING_MODE_OFFSET = 166;

    /**
     * Where {@link #mmtTransactionCategory()} starts, from the message's start.
     */
    public static final int MMT_TRANSACTION_CATEGORY_OFFSET = 167;

    /**
     * Where {@link #mmtNegotiationIndicator()} starts, from the message's start.
     */
    public static final int MMT_NEGOTIATION_INDICATOR_OFFSET = 168;

    /**
     * Where {@link #mmtAgencyCrossTradeIndicator()} starts, from the message's start.
     */
    public static final int MMT_AGENCY_CROSS_TRADE_INDICATOR_OFFSET = 169;

    /**
     * Where {@link #mmtModificationIndicator()} starts, from the message's start.
     */
    public static final int MMT_MODIFICATION_INDICATOR_OFFSET = 170;

    /**
     * Where {@link #mmtBenchmarkReferencePriceIndicator()} starts, from the message's start.
     */
    public static final int MMT_BENCHMARK_REFERENCE_PRICE_INDICATOR_OFFSET = 171;

    /**
     * Where {@link #mmtSpecialDividendIndicator()} starts, from the message's start.
     */
    public static final int MMT_SPECIAL_DIVIDEND_INDICATOR_OFFSET = 172;

    /**
     * Where {@link #mmtOffBookAutomatedIndicator()} starts, from the message's start.
     */
    public static final int MMT_OFF_BOOK_AUTOMATED_INDICATOR_OFFSET = 173;

    /**
     * Where {@link #mmtOrdinaryTradeIndicator()} starts, from the message's start.
     */
    public static final int MMT_ORDINARY_TRADE_INDICATOR_OFFSET = 174;

    /**
     * Where {@link #mmtAlgorithmicIndicator()} starts, from the message's start.
     */
    public static final int MMT_ALGORITHMIC_INDICATOR_OFFSET = 175;

    /**
     * Where {@link #mmtPostTradeDeferralReason()} starts, from the message's start.
     */
    public static final int MMT_POST_TRADE_DEFERRAL_REASON_OFFSET = 176;

    /**
     * Where {@link #mmtPostTradeDeferralType()} starts, from the message's start.
     */
    public static final int MMT_POST_TRADE_DEFERRAL_TYPE_OFFSET = 177;

    private final TextView productIdentificationView = new TextView(30, (byte) ' ', false, true);

    private final TextView micView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Trade() {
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
     * ID of financial instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Settlement value
     *
     * @return the raw integer, the value times ten to the power of TRADE_SETTLEMENT_VALUE_DECIMALS
     */
    public long tradeSettlementValue() {
        return Codec.getLongLE(buffer, offset + TRADE_SETTLEMENT_VALUE_OFFSET);
    }

    /**
     * Settlement date
     *
     * @return the value
     */
    public long settlementDate() {
        return Codec.getIntLE(buffer, offset + SETTLEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Date and time when the transaction was executed
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradingTimestamp() {
        return Codec.getLongLE(buffer, offset + TRADING_TIMESTAMP_OFFSET);
    }

    /**
     * Product identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productIdentification() {
        return productIdentificationView.wrap(buffer, offset + PRODUCT_IDENTIFICATION_OFFSET);
    }

    /**
     * Product identification type
     *
     * @return the value, or null when the protocol declares none for {@link #productIdentificationTypeRaw()}
     */
    public ProductIdentificationType productIdentificationType() {
        return ProductIdentificationType.get(productIdentificationTypeRaw());
    }

    /**
     * Product identification type
     *
     * @return the value as it was sent
     */
    public short productIdentificationTypeRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_IDENTIFICATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Auction price (final auction price)
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Currency in which the price is expressed (applicable if the price is expressed as monetary value)
     *
     * @return the value, or null when the protocol declares none for {@link #priceCurrencyRaw()}
     */
    public PriceCurrency priceCurrency() {
        return PriceCurrency.get(priceCurrencyRaw());
    }

    /**
     * Currency in which the price is expressed (applicable if the price is expressed as monetary value)
     *
     * @return the value as it was sent
     */
    public int priceCurrencyRaw() {
        return Codec.getShortLE(buffer, offset + PRICE_CURRENCY_OFFSET) & 0xFFFF;
    }

    /**
     * Indication as to whether the price is expressed in monetary value, in percentage or in yield
     *
     * @return the value, or null when the protocol declares none for {@link #priceNotationRaw()}
     */
    public PriceNotation priceNotation() {
        return PriceNotation.get(priceNotationRaw());
    }

    /**
     * Indication as to whether the price is expressed in monetary value, in percentage or in yield
     *
     * @return the value as it was sent
     */
    public short priceNotationRaw() {
        return (short) (buffer.getByte(offset + PRICE_NOTATION_OFFSET) & 0xFF);
    }

    /**
     * Auction quantity (final auction volume)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Nominal value
     *
     * @return the raw integer, the value times ten to the power of TRADE_NOMINAL_VALUE_DECIMALS
     */
    public long tradeNominalValue() {
        return Codec.getLongLE(buffer, offset + TRADE_NOMINAL_VALUE_OFFSET);
    }

    /**
     * Nominal currency
     *
     * @return the value, or null when the protocol declares none for {@link #nominalCurrencyRaw()}
     */
    public NominalCurrency nominalCurrency() {
        return NominalCurrency.get(nominalCurrencyRaw());
    }

    /**
     * Nominal currency
     *
     * @return the value as it was sent
     */
    public int nominalCurrencyRaw() {
        return Codec.getShortLE(buffer, offset + NOMINAL_CURRENCY_OFFSET) & 0xFFFF;
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Date and time when the transaction was published by a trading venue
     *
     * @return nanoseconds since the Unix epoch
     */
    public long publicationTimestamp() {
        return Codec.getLongLE(buffer, offset + PUBLICATION_TIMESTAMP_OFFSET);
    }

    /**
     * ID of the trade
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Code to identify whether the transaction will be cleared
     *
     * @return the value
     */
    public short tradeToBeCleared() {
        return (short) (buffer.getByte(offset + TRADE_TO_BE_CLEARED_OFFSET) & 0xFF);
    }

    /**
     * Percentage change
     *
     * @return the raw integer, the value times ten to the power of PCT_CHANGE_DECIMALS
     */
    public long pctChange() {
        return Codec.getLongLE(buffer, offset + PCT_CHANGE_OFFSET);
    }

    /**
     * Volume-weighted average price
     *
     * @return the raw integer, the value times ten to the power of VWAP_DECIMALS
     */
    public long vwap() {
        return Codec.getLongLE(buffer, offset + VWAP_OFFSET);
    }

    /**
     * Total number of transactions
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long noTrades() {
        return Codec.getLongLE(buffer, offset + NO_TRADES_OFFSET);
    }

    /**
     * Total transaction volume
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long totalVolume() {
        return Codec.getLongLE(buffer, offset + TOTAL_VOLUME_OFFSET);
    }

    /**
     * Total transaction value
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VALUE_DECIMALS
     */
    public long totalValue() {
        return Codec.getLongLE(buffer, offset + TOTAL_VALUE_OFFSET);
    }

    /**
     * The price of the first trade on the current trading day
     *
     * @return the raw integer, the value times ten to the power of OPENING_PRICE_DECIMALS
     */
    public long openingPrice() {
        return Codec.getLongLE(buffer, offset + OPENING_PRICE_OFFSET);
    }

    /**
     * Highest price of the instrument on the current trading day
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_DECIMALS
     */
    public long maxPrice() {
        return Codec.getLongLE(buffer, offset + MAX_PRICE_OFFSET);
    }

    /**
     * Lowest price of the instrument on the current trading day
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_DECIMALS
     */
    public long minPrice() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_OFFSET);
    }

    /**
     * MMT Market Mechanism
     *
     * @return the value, or null when the protocol declares none for {@link #mmtMarketMechanismRaw()}
     */
    public MmtMarketMechanism mmtMarketMechanism() {
        return MmtMarketMechanism.get(mmtMarketMechanismRaw());
    }

    /**
     * MMT Market Mechanism
     *
     * @return the value as it was sent
     */
    public short mmtMarketMechanismRaw() {
        return (short) (buffer.getByte(offset + MMT_MARKET_MECHANISM_OFFSET) & 0xFF);
    }

    /**
     * MMT Trading Mode
     *
     * @return the value, or null when the protocol declares none for {@link #mmtTradingModeRaw()}
     */
    public MmtTradingMode mmtTradingMode() {
        return MmtTradingMode.get(mmtTradingModeRaw());
    }

    /**
     * MMT Trading Mode
     *
     * @return the value as it was sent
     */
    public short mmtTradingModeRaw() {
        return (short) (buffer.getByte(offset + MMT_TRADING_MODE_OFFSET) & 0xFF);
    }

    /**
     * MMT Transaction Category
     *
     * @return the value, or null when the protocol declares none for {@link #mmtTransactionCategoryRaw()}
     */
    public MmtTransactionCategory mmtTransactionCategory() {
        return MmtTransactionCategory.get(mmtTransactionCategoryRaw());
    }

    /**
     * MMT Transaction Category
     *
     * @return the value as it was sent
     */
    public short mmtTransactionCategoryRaw() {
        return (short) (buffer.getByte(offset + MMT_TRANSACTION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * MMT Negotiation Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #mmtNegotiationIndicatorRaw()}
     */
    public MmtNegotiationIndicator mmtNegotiationIndicator() {
        return MmtNegotiationIndicator.get(mmtNegotiationIndicatorRaw());
    }

    /**
     * MMT Negotiation Indicator
     *
     * @return the value as it was sent
     */
    public short mmtNegotiationIndicatorRaw() {
        return (short) (buffer.getByte(offset + MMT_NEGOTIATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Agency Cross Trade Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #mmtAgencyCrossTradeIndicatorRaw()}
     */
    public MmtAgencyCrossTradeIndicator mmtAgencyCrossTradeIndicator() {
        return MmtAgencyCrossTradeIndicator.get(mmtAgencyCrossTradeIndicatorRaw());
    }

    /**
     * MMT Agency Cross Trade Indicator
     *
     * @return the value as it was sent
     */
    public short mmtAgencyCrossTradeIndicatorRaw() {
        return (short) (buffer.getByte(offset + MMT_AGENCY_CROSS_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Modification Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #mmtModificationIndicatorRaw()}
     */
    public MmtModificationIndicator mmtModificationIndicator() {
        return MmtModificationIndicator.get(mmtModificationIndicatorRaw());
    }

    /**
     * MMT Modification Indicator
     *
     * @return the value as it was sent
     */
    public short mmtModificationIndicatorRaw() {
        return (short) (buffer.getByte(offset + MMT_MODIFICATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Benchmark / Reference Price Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #mmtBenchmarkReferencePriceIndicatorRaw()}
     */
    public MmtBenchmarkReferencePriceIndicator mmtBenchmarkReferencePriceIndicator() {
        return MmtBenchmarkReferencePriceIndicator.get(mmtBenchmarkReferencePriceIndicatorRaw());
    }

    /**
     * MMT Benchmark / Reference Price Indicator
     *
     * @return the value as it was sent
     */
    public short mmtBenchmarkReferencePriceIndicatorRaw() {
        return (short) (buffer.getByte(offset + MMT_BENCHMARK_REFERENCE_PRICE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Special Dividend Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #mmtSpecialDividendIndicatorRaw()}
     */
    public MmtSpecialDividendIndicator mmtSpecialDividendIndicator() {
        return MmtSpecialDividendIndicator.get(mmtSpecialDividendIndicatorRaw());
    }

    /**
     * MMT Special Dividend Indicator
     *
     * @return the value as it was sent
     */
    public short mmtSpecialDividendIndicatorRaw() {
        return (short) (buffer.getByte(offset + MMT_SPECIAL_DIVIDEND_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Off Book Automated Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #mmtOffBookAutomatedIndicatorRaw()}
     */
    public MmtOffBookAutomatedIndicator mmtOffBookAutomatedIndicator() {
        return MmtOffBookAutomatedIndicator.get(mmtOffBookAutomatedIndicatorRaw());
    }

    /**
     * MMT Off Book Automated Indicator
     *
     * @return the value as it was sent
     */
    public short mmtOffBookAutomatedIndicatorRaw() {
        return (short) (buffer.getByte(offset + MMT_OFF_BOOK_AUTOMATED_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Ordinary Trade Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #mmtOrdinaryTradeIndicatorRaw()}
     */
    public MmtOrdinaryTradeIndicator mmtOrdinaryTradeIndicator() {
        return MmtOrdinaryTradeIndicator.get(mmtOrdinaryTradeIndicatorRaw());
    }

    /**
     * MMT Ordinary Trade Indicator
     *
     * @return the value as it was sent
     */
    public short mmtOrdinaryTradeIndicatorRaw() {
        return (short) (buffer.getByte(offset + MMT_ORDINARY_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Algorithmic Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #mmtAlgorithmicIndicatorRaw()}
     */
    public MmtAlgorithmicIndicator mmtAlgorithmicIndicator() {
        return MmtAlgorithmicIndicator.get(mmtAlgorithmicIndicatorRaw());
    }

    /**
     * MMT Algorithmic Indicator
     *
     * @return the value as it was sent
     */
    public short mmtAlgorithmicIndicatorRaw() {
        return (short) (buffer.getByte(offset + MMT_ALGORITHMIC_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * MMT Post-Trade Deferral Reason
     *
     * @return the value, or null when the protocol declares none for {@link #mmtPostTradeDeferralReasonRaw()}
     */
    public MmtPostTradeDeferralReason mmtPostTradeDeferralReason() {
        return MmtPostTradeDeferralReason.get(mmtPostTradeDeferralReasonRaw());
    }

    /**
     * MMT Post-Trade Deferral Reason
     *
     * @return the value as it was sent
     */
    public short mmtPostTradeDeferralReasonRaw() {
        return (short) (buffer.getByte(offset + MMT_POST_TRADE_DEFERRAL_REASON_OFFSET) & 0xFF);
    }

    /**
     * MMT Post-Trade Deferral Type
     *
     * @return the value, or null when the protocol declares none for {@link #mmtPostTradeDeferralTypeRaw()}
     */
    public MmtPostTradeDeferralType mmtPostTradeDeferralType() {
        return MmtPostTradeDeferralType.get(mmtPostTradeDeferralTypeRaw());
    }

    /**
     * MMT Post-Trade Deferral Type
     *
     * @return the value as it was sent
     */
    public short mmtPostTradeDeferralTypeRaw() {
        return (short) (buffer.getByte(offset + MMT_POST_TRADE_DEFERRAL_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", tradeSettlementValue=").append(tradeSettlementValue());
        builder.append(", settlementDate=").append(settlementDate());
        builder.append(", tradingTimestamp=").append(tradingTimestamp());
        builder.append(", productIdentification=").append(productIdentification());
        ProductIdentificationType productIdentificationType = productIdentificationType();
        if (productIdentificationType == null) {
            builder.append(", productIdentificationType=").append(productIdentificationTypeRaw());
        }
        else {
            builder.append(", productIdentificationType=").append(productIdentificationType.name());
        }
        builder.append(", price=").append(price());
        PriceCurrency priceCurrency = priceCurrency();
        if (priceCurrency == null) {
            builder.append(", priceCurrency=").append(priceCurrencyRaw());
        }
        else {
            builder.append(", priceCurrency=").append(priceCurrency.name());
        }
        PriceNotation priceNotation = priceNotation();
        if (priceNotation == null) {
            builder.append(", priceNotation=").append(priceNotationRaw());
        }
        else {
            builder.append(", priceNotation=").append(priceNotation.name());
        }
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", tradeNominalValue=").append(tradeNominalValue());
        NominalCurrency nominalCurrency = nominalCurrency();
        if (nominalCurrency == null) {
            builder.append(", nominalCurrency=").append(nominalCurrencyRaw());
        }
        else {
            builder.append(", nominalCurrency=").append(nominalCurrency.name());
        }
        builder.append(", mic=").append(mic());
        builder.append(", publicationTimestamp=").append(publicationTimestamp());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", tradeToBeCleared=").append(tradeToBeCleared());
        builder.append(", pctChange=").append(pctChange());
        builder.append(", vwap=").append(vwap());
        builder.append(", noTrades=").append(Long.toUnsignedString(noTrades()));
        builder.append(", totalVolume=").append(Long.toUnsignedString(totalVolume()));
        builder.append(", totalValue=").append(totalValue());
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", maxPrice=").append(maxPrice());
        builder.append(", minPrice=").append(minPrice());
        MmtMarketMechanism mmtMarketMechanism = mmtMarketMechanism();
        if (mmtMarketMechanism == null) {
            builder.append(", mmtMarketMechanism=").append(mmtMarketMechanismRaw());
        }
        else {
            builder.append(", mmtMarketMechanism=").append(mmtMarketMechanism.name());
        }
        MmtTradingMode mmtTradingMode = mmtTradingMode();
        if (mmtTradingMode == null) {
            builder.append(", mmtTradingMode=").append(mmtTradingModeRaw());
        }
        else {
            builder.append(", mmtTradingMode=").append(mmtTradingMode.name());
        }
        MmtTransactionCategory mmtTransactionCategory = mmtTransactionCategory();
        if (mmtTransactionCategory == null) {
            builder.append(", mmtTransactionCategory=").append(mmtTransactionCategoryRaw());
        }
        else {
            builder.append(", mmtTransactionCategory=").append(mmtTransactionCategory.name());
        }
        MmtNegotiationIndicator mmtNegotiationIndicator = mmtNegotiationIndicator();
        if (mmtNegotiationIndicator == null) {
            builder.append(", mmtNegotiationIndicator=").append(mmtNegotiationIndicatorRaw());
        }
        else {
            builder.append(", mmtNegotiationIndicator=").append(mmtNegotiationIndicator.name());
        }
        MmtAgencyCrossTradeIndicator mmtAgencyCrossTradeIndicator = mmtAgencyCrossTradeIndicator();
        if (mmtAgencyCrossTradeIndicator == null) {
            builder.append(", mmtAgencyCrossTradeIndicator=").append(mmtAgencyCrossTradeIndicatorRaw());
        }
        else {
            builder.append(", mmtAgencyCrossTradeIndicator=").append(mmtAgencyCrossTradeIndicator.name());
        }
        MmtModificationIndicator mmtModificationIndicator = mmtModificationIndicator();
        if (mmtModificationIndicator == null) {
            builder.append(", mmtModificationIndicator=").append(mmtModificationIndicatorRaw());
        }
        else {
            builder.append(", mmtModificationIndicator=").append(mmtModificationIndicator.name());
        }
        MmtBenchmarkReferencePriceIndicator mmtBenchmarkReferencePriceIndicator = mmtBenchmarkReferencePriceIndicator();
        if (mmtBenchmarkReferencePriceIndicator == null) {
            builder.append(", mmtBenchmarkReferencePriceIndicator=").append(mmtBenchmarkReferencePriceIndicatorRaw());
        }
        else {
            builder.append(", mmtBenchmarkReferencePriceIndicator=").append(mmtBenchmarkReferencePriceIndicator.name());
        }
        MmtSpecialDividendIndicator mmtSpecialDividendIndicator = mmtSpecialDividendIndicator();
        if (mmtSpecialDividendIndicator == null) {
            builder.append(", mmtSpecialDividendIndicator=").append(mmtSpecialDividendIndicatorRaw());
        }
        else {
            builder.append(", mmtSpecialDividendIndicator=").append(mmtSpecialDividendIndicator.name());
        }
        MmtOffBookAutomatedIndicator mmtOffBookAutomatedIndicator = mmtOffBookAutomatedIndicator();
        if (mmtOffBookAutomatedIndicator == null) {
            builder.append(", mmtOffBookAutomatedIndicator=").append(mmtOffBookAutomatedIndicatorRaw());
        }
        else {
            builder.append(", mmtOffBookAutomatedIndicator=").append(mmtOffBookAutomatedIndicator.name());
        }
        MmtOrdinaryTradeIndicator mmtOrdinaryTradeIndicator = mmtOrdinaryTradeIndicator();
        if (mmtOrdinaryTradeIndicator == null) {
            builder.append(", mmtOrdinaryTradeIndicator=").append(mmtOrdinaryTradeIndicatorRaw());
        }
        else {
            builder.append(", mmtOrdinaryTradeIndicator=").append(mmtOrdinaryTradeIndicator.name());
        }
        MmtAlgorithmicIndicator mmtAlgorithmicIndicator = mmtAlgorithmicIndicator();
        if (mmtAlgorithmicIndicator == null) {
            builder.append(", mmtAlgorithmicIndicator=").append(mmtAlgorithmicIndicatorRaw());
        }
        else {
            builder.append(", mmtAlgorithmicIndicator=").append(mmtAlgorithmicIndicator.name());
        }
        MmtPostTradeDeferralReason mmtPostTradeDeferralReason = mmtPostTradeDeferralReason();
        if (mmtPostTradeDeferralReason == null) {
            builder.append(", mmtPostTradeDeferralReason=").append(mmtPostTradeDeferralReasonRaw());
        }
        else {
            builder.append(", mmtPostTradeDeferralReason=").append(mmtPostTradeDeferralReason.name());
        }
        MmtPostTradeDeferralType mmtPostTradeDeferralType = mmtPostTradeDeferralType();
        if (mmtPostTradeDeferralType == null) {
            builder.append(", mmtPostTradeDeferralType=").append(mmtPostTradeDeferralTypeRaw());
        }
        else {
            builder.append(", mmtPostTradeDeferralType=").append(mmtPostTradeDeferralType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
