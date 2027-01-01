package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.ContractTradingType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.ContractType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.DerivativesMarketModel;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.ExchangeCode;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.ExerStyle;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.InstUnitExp;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.OptiqSegment;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.PricingAlgorithm;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.ReferencePriceOriginInContinuous;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.ReferencePriceOriginInOpeningCall;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.ReferencePriceOriginInTradingInterruption;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.TradingPolicy;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.UnderlyingSubtype;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.UnderlyingType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.groups.ContractEmmPropertiesGroupEntry;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.groups.ContractEmmPropertiesGroupList;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.types.DecodeException;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.types.Message;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.types.TextView;

/**
 * Represents the ContractStandingDataMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * ContractStandingDataMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ContractStandingDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Contract Standing Data Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 193;

    /**
     * Where {@link #mdSeqNum()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 9;

    /**
     * Where {@link #optiqSegment()} starts, from the message's start.
     */
    public static final int OPTIQ_SEGMENT_OFFSET = 13;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 14;

    /**
     * Where {@link #contractEventDate()} starts, from the message's start.
     */
    public static final int CONTRACT_EVENT_DATE_OFFSET = 16;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 18;

    /**
     * Where {@link #exerStyle()} starts, from the message's start.
     */
    public static final int EXER_STYLE_OFFSET = 19;

    /**
     * Where {@link #contractName()} starts, from the message's start.
     */
    public static final int CONTRACT_NAME_OFFSET = 20;

    /**
     * Where {@link #contractType()} starts, from the message's start.
     */
    public static final int CONTRACT_TYPE_OFFSET = 80;

    /**
     * Where {@link #underlyingType()} starts, from the message's start.
     */
    public static final int UNDERLYING_TYPE_OFFSET = 81;

    /**
     * Where {@link #priceDecimalsOptional()} starts, from the message's start.
     */
    public static final int PRICE_DECIMALS_OPTIONAL_OFFSET = 82;

    /**
     * Where {@link #quantityDecimals()} starts, from the message's start.
     */
    public static final int QUANTITY_DECIMALS_OFFSET = 83;

    /**
     * Where {@link #amountDecimals()} starts, from the message's start.
     */
    public static final int AMOUNT_DECIMALS_OFFSET = 84;

    /**
     * Where {@link #ratioDecimalsOptional()} starts, from the message's start.
     */
    public static final int RATIO_DECIMALS_OPTIONAL_OFFSET = 85;

    /**
     * Where {@link #mainDepositary()} starts, from the message's start.
     */
    public static final int MAIN_DEPOSITARY_OFFSET = 86;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 91;

    /**
     * Where {@link #countryOfExchange()} starts, from the message's start.
     */
    public static final int COUNTRY_OF_EXCHANGE_OFFSET = 95;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 98;

    /**
     * Where {@link #underlyingMic()} starts, from the message's start.
     */
    public static final int UNDERLYING_MIC_OFFSET = 102;

    /**
     * Where {@link #underlyingIsinCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_ISIN_CODE_OFFSET = 106;

    /**
     * Where {@link #underlyingExpiry()} starts, from the message's start.
     */
    public static final int UNDERLYING_EXPIRY_OFFSET = 118;

    /**
     * Where {@link #orderTypeRules()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_RULES_OFFSET = 122;

    /**
     * Where {@link #settlementMethod()} starts, from the message's start.
     */
    public static final int SETTLEMENT_METHOD_OFFSET = 124;

    /**
     * Where {@link #tradingCurrency()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OFFSET = 125;

    /**
     * Where {@link #strikePriceDecimalsRatio()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_DECIMALS_RATIO_OFFSET = 128;

    /**
     * Where {@link #mmProtections()} starts, from the message's start.
     */
    public static final int MM_PROTECTIONS_OFFSET = 129;

    /**
     * Where {@link #contractTradingType()} starts, from the message's start.
     */
    public static final int CONTRACT_TRADING_TYPE_OFFSET = 130;

    /**
     * Where {@link #instUnitExp()} starts, from the message's start.
     */
    public static final int INST_UNIT_EXP_OFFSET = 131;

    /**
     * Where {@link #underlyingSubtype()} starts, from the message's start.
     */
    public static final int UNDERLYING_SUBTYPE_OFFSET = 132;

    /**
     * Where {@link #motherStockIsin()} starts, from the message's start.
     */
    public static final int MOTHER_STOCK_ISIN_OFFSET = 133;

    /**
     * Where {@link #settlementTickSize()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TICK_SIZE_OFFSET = 145;

    /**
     * Where {@link #edspTickSize()} starts, from the message's start.
     */
    public static final int EDSP_TICK_SIZE_OFFSET = 153;

    /**
     * Where {@link #underlyingSymbolIndex()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_INDEX_OFFSET = 161;

    /**
     * Where {@link #tradingPolicy()} starts, from the message's start.
     */
    public static final int TRADING_POLICY_OFFSET = 165;

    /**
     * Where {@link #referenceSpreadTableId()} starts, from the message's start.
     */
    public static final int REFERENCE_SPREAD_TABLE_ID_OFFSET = 166;

    /**
     * Where {@link #derivativesMarketModel()} starts, from the message's start.
     */
    public static final int DERIVATIVES_MARKET_MODEL_OFFSET = 168;

    /**
     * Where {@link #tradingUnit()} starts, from the message's start.
     */
    public static final int TRADING_UNIT_OFFSET = 169;

    /**
     * Where {@link #referencePriceOriginInOpeningCall()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_ORIGIN_IN_OPENING_CALL_OFFSET = 177;

    /**
     * Where {@link #referencePriceOriginInContinuous()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_ORIGIN_IN_CONTINUOUS_OFFSET = 178;

    /**
     * Where {@link #referencePriceOriginInTradingInterruption()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_ORIGIN_IN_TRADING_INTERRUPTION_OFFSET = 179;

    /**
     * Where {@link #collarExpansionFactor()} starts, from the message's start.
     */
    public static final int COLLAR_EXPANSION_FACTOR_OFFSET = 180;

    /**
     * Where {@link #mifidiiLiquidFlag()} starts, from the message's start.
     */
    public static final int MIFIDII_LIQUID_FLAG_OFFSET = 181;

    /**
     * Where {@link #pricingAlgorithm()} starts, from the message's start.
     */
    public static final int PRICING_ALGORITHM_OFFSET = 182;

    /**
     * Where {@link #lotMultiplier()} starts, from the message's start.
     */
    public static final int LOT_MULTIPLIER_OFFSET = 183;

    /**
     * Where {@link #contractEmmPropertiesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int CONTRACT_EMM_PROPERTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 191;

    /**
     * Where {@link #contractEmmPropertiesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int CONTRACT_EMM_PROPERTIES_GROUPS_NUM_IN_GROUP_OFFSET = 192;

    /**
     * Where {@link #contractEmmPropertiesGroup()} starts, from the message's start.
     */
    public static final int CONTRACT_EMM_PROPERTIES_GROUP_OFFSET = 193;

    private final TextView contractNameView = new TextView(60, (byte) '\u0000', false, true);

    private final TextView mainDepositaryView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView micView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView countryOfExchangeView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView productCodeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView underlyingMicView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView underlyingIsinCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView tradingCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView motherStockIsinView = new TextView(12, (byte) '\u0000', false, true);

    private final ContractEmmPropertiesGroupList contractEmmPropertiesGroupList = new ContractEmmPropertiesGroupList();

    private int contractEmmPropertiesGroupStart;

    private int contractEmmPropertiesGroupCount;

    private int contractEmmPropertiesGroupStride;

    private int contractEmmPropertiesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ContractStandingDataMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = CONTRACT_EMM_PROPERTIES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = contractEmmPropertiesGroupsNumInGroup();
        stride = contractEmmPropertiesGroupsBlockLengthShort();
        if (stride < ContractEmmPropertiesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Contract Standing Data Message states its Contract Emm Properties Group entries are " + stride + " bytes, fewer than the " + ContractEmmPropertiesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        contractEmmPropertiesGroupStart = (int) at;
        contractEmmPropertiesGroupCount = (int) count;
        contractEmmPropertiesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        contractEmmPropertiesGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNum() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OFFSET);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * optiqSegment
     *
     * @return the value, or null when the protocol declares none for {@link #optiqSegmentRaw()}
     */
    public OptiqSegment optiqSegment() {
        return OptiqSegment.get(optiqSegmentRaw());
    }

    /**
     * optiqSegment
     *
     * @return the value as it was sent
     */
    public short optiqSegmentRaw() {
        return (short) (buffer.getByte(offset + OPTIQ_SEGMENT_OFFSET) & 0xFF);
    }

    /**
     * partitionID
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * contractEventDate
     *
     * @return the value
     */
    public int contractEventDate() {
        return Codec.getShortLE(buffer, offset + CONTRACT_EVENT_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * exchangeCode
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeCodeRaw()}
     */
    public ExchangeCode exchangeCode() {
        return ExchangeCode.get(exchangeCodeRaw());
    }

    /**
     * exchangeCode
     *
     * @return the value as it was sent
     */
    public char exchangeCodeRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_CODE_OFFSET) & 0xFF);
    }

    /**
     * exerStyle
     *
     * @return the value, or null when the protocol declares none for {@link #exerStyleRaw()}
     */
    public ExerStyle exerStyle() {
        return ExerStyle.get(exerStyleRaw());
    }

    /**
     * exerStyle
     *
     * @return the value as it was sent
     */
    public short exerStyleRaw() {
        return (short) (buffer.getByte(offset + EXER_STYLE_OFFSET) & 0xFF);
    }

    /**
     * contractName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contractName() {
        return contractNameView.wrap(buffer, offset + CONTRACT_NAME_OFFSET);
    }

    /**
     * contractType
     *
     * @return the value, or null when the protocol declares none for {@link #contractTypeRaw()}
     */
    public ContractType contractType() {
        return ContractType.get(contractTypeRaw());
    }

    /**
     * contractType
     *
     * @return the value as it was sent
     */
    public char contractTypeRaw() {
        return (char) (buffer.getByte(offset + CONTRACT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * underlyingType
     *
     * @return the value, or null when the protocol declares none for {@link #underlyingTypeRaw()}
     */
    public UnderlyingType underlyingType() {
        return UnderlyingType.get(underlyingTypeRaw());
    }

    /**
     * underlyingType
     *
     * @return the value as it was sent
     */
    public char underlyingTypeRaw() {
        return (char) (buffer.getByte(offset + UNDERLYING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * priceDecimals
     *
     * @return the value
     */
    public short priceDecimalsOptional() {
        return (short) (buffer.getByte(offset + PRICE_DECIMALS_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * quantityDecimals
     *
     * @return the value
     */
    public short quantityDecimals() {
        return (short) (buffer.getByte(offset + QUANTITY_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * amountDecimals
     *
     * @return the value
     */
    public short amountDecimals() {
        return (short) (buffer.getByte(offset + AMOUNT_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * ratioDecimals
     *
     * @return the value
     */
    public short ratioDecimalsOptional() {
        return (short) (buffer.getByte(offset + RATIO_DECIMALS_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * mainDepositary
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mainDepositary() {
        return mainDepositaryView.wrap(buffer, offset + MAIN_DEPOSITARY_OFFSET);
    }

    /**
     * mainDepositary
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mainDepositaryRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MAIN_DEPOSITARY_OFFSET);
    }

    /**
     * mIC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * mIC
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
     * countryOfExchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView countryOfExchange() {
        return countryOfExchangeView.wrap(buffer, offset + COUNTRY_OF_EXCHANGE_OFFSET);
    }

    /**
     * countryOfExchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long countryOfExchangeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + COUNTRY_OF_EXCHANGE_OFFSET);
    }

    /**
     * productCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * productCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productCodeRaw() {
        return (Codec.getIntBE(buffer, offset + PRODUCT_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * underlyingMIC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingMic() {
        return underlyingMicView.wrap(buffer, offset + UNDERLYING_MIC_OFFSET);
    }

    /**
     * underlyingMIC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingMicRaw() {
        return (Codec.getIntBE(buffer, offset + UNDERLYING_MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * underlyingISINCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIsinCode() {
        return underlyingIsinCodeView.wrap(buffer, offset + UNDERLYING_ISIN_CODE_OFFSET);
    }

    /**
     * underlyingExpiry
     *
     * @return the value
     */
    public long underlyingExpiry() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_EXPIRY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * OrderTypeRules_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderTypeRules() {
        return Codec.getShortLE(buffer, offset + ORDER_TYPE_RULES_OFFSET);
    }

    /**
     * Market
     *
     * @return bit 0 of {@link #orderTypeRules()}
     */
    public boolean orderTypeRulesMarket() {
        return (orderTypeRules() & 1L) != 0L;
    }

    /**
     * Limit
     *
     * @return bit 1 of {@link #orderTypeRules()}
     */
    public boolean orderTypeRulesLimit() {
        return ((orderTypeRules() >>> 1) & 1L) != 0L;
    }

    /**
     * StopStopLoss
     *
     * @return bit 2 of {@link #orderTypeRules()}
     */
    public boolean orderTypeRulesStopStopLoss() {
        return ((orderTypeRules() >>> 2) & 1L) != 0L;
    }

    /**
     * StopLimit
     *
     * @return bit 3 of {@link #orderTypeRules()}
     */
    public boolean orderTypeRulesStopLimit() {
        return ((orderTypeRules() >>> 3) & 1L) != 0L;
    }

    /**
     * MarketOnOpenMOO
     *
     * @return bit 4 of {@link #orderTypeRules()}
     */
    public boolean orderTypeRulesMarketOnOpenMoo() {
        return ((orderTypeRules() >>> 4) & 1L) != 0L;
    }

    /**
     * TradeAtSettlement
     *
     * @return bit 5 of {@link #orderTypeRules()}
     */
    public boolean orderTypeRulesTradeAtSettlement() {
        return ((orderTypeRules() >>> 5) & 1L) != 0L;
    }

    /**
     * 10 reserved bits
     *
     * @return bits 6 through 15 of {@link #orderTypeRules()}
     */
    public int orderTypeRulesReserved7To() {
        return (int) ((orderTypeRules() >>> 6) & 0x3FFL);
    }

    /**
     * settlementMethod
     *
     * @return the character
     */
    public char settlementMethod() {
        return (char) (buffer.getByte(offset + SETTLEMENT_METHOD_OFFSET) & 0xFF);
    }

    /**
     * tradingCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingCurrency() {
        return tradingCurrencyView.wrap(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * tradingCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TRADING_CURRENCY_OFFSET);
    }

    /**
     * strikePriceDecimalsRatio
     *
     * @return the value
     */
    public short strikePriceDecimalsRatio() {
        return (short) (buffer.getByte(offset + STRIKE_PRICE_DECIMALS_RATIO_OFFSET) & 0xFF);
    }

    /**
     * MMProtections_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte mmProtections() {
        return buffer.getByte(offset + MM_PROTECTIONS_OFFSET);
    }

    /**
     * Delta
     *
     * @return bit 0 of {@link #mmProtections()}
     */
    public boolean mmProtectionsDelta() {
        return (mmProtections() & 1L) != 0L;
    }

    /**
     * Volume
     *
     * @return bit 1 of {@link #mmProtections()}
     */
    public boolean mmProtectionsVolume() {
        return ((mmProtections() >>> 1) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 2 through 7 of {@link #mmProtections()}
     */
    public int mmProtectionsReserved3To() {
        return (int) ((mmProtections() >>> 2) & 0x3FL);
    }

    /**
     * contractTradingType
     *
     * @return the value, or null when the protocol declares none for {@link #contractTradingTypeRaw()}
     */
    public ContractTradingType contractTradingType() {
        return ContractTradingType.get(contractTradingTypeRaw());
    }

    /**
     * contractTradingType
     *
     * @return the value as it was sent
     */
    public short contractTradingTypeRaw() {
        return (short) (buffer.getByte(offset + CONTRACT_TRADING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * instUnitExp
     *
     * @return the value, or null when the protocol declares none for {@link #instUnitExpRaw()}
     */
    public InstUnitExp instUnitExp() {
        return InstUnitExp.get(instUnitExpRaw());
    }

    /**
     * instUnitExp
     *
     * @return the value as it was sent
     */
    public short instUnitExpRaw() {
        return (short) (buffer.getByte(offset + INST_UNIT_EXP_OFFSET) & 0xFF);
    }

    /**
     * underlyingSubtype
     *
     * @return the value, or null when the protocol declares none for {@link #underlyingSubtypeRaw()}
     */
    public UnderlyingSubtype underlyingSubtype() {
        return UnderlyingSubtype.get(underlyingSubtypeRaw());
    }

    /**
     * underlyingSubtype
     *
     * @return the value as it was sent
     */
    public short underlyingSubtypeRaw() {
        return (short) (buffer.getByte(offset + UNDERLYING_SUBTYPE_OFFSET) & 0xFF);
    }

    /**
     * motherStockISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView motherStockIsin() {
        return motherStockIsinView.wrap(buffer, offset + MOTHER_STOCK_ISIN_OFFSET);
    }

    /**
     * settlementTickSize
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long settlementTickSize() {
        return Codec.getLongLE(buffer, offset + SETTLEMENT_TICK_SIZE_OFFSET);
    }

    /**
     * eDSPTickSize
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long edspTickSize() {
        return Codec.getLongLE(buffer, offset + EDSP_TICK_SIZE_OFFSET);
    }

    /**
     * underlyingSymbolIndex
     *
     * @return the value
     */
    public long underlyingSymbolIndex() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tradingPolicy
     *
     * @return the value, or null when the protocol declares none for {@link #tradingPolicyRaw()}
     */
    public TradingPolicy tradingPolicy() {
        return TradingPolicy.get(tradingPolicyRaw());
    }

    /**
     * tradingPolicy
     *
     * @return the value as it was sent
     */
    public short tradingPolicyRaw() {
        return (short) (buffer.getByte(offset + TRADING_POLICY_OFFSET) & 0xFF);
    }

    /**
     * referenceSpreadTableID
     *
     * @return the value
     */
    public int referenceSpreadTableId() {
        return Codec.getShortLE(buffer, offset + REFERENCE_SPREAD_TABLE_ID_OFFSET) & 0xFFFF;
    }

    /**
     * derivativesMarketModel
     *
     * @return the value, or null when the protocol declares none for {@link #derivativesMarketModelRaw()}
     */
    public DerivativesMarketModel derivativesMarketModel() {
        return DerivativesMarketModel.get(derivativesMarketModelRaw());
    }

    /**
     * derivativesMarketModel
     *
     * @return the value as it was sent
     */
    public short derivativesMarketModelRaw() {
        return (short) (buffer.getByte(offset + DERIVATIVES_MARKET_MODEL_OFFSET) & 0xFF);
    }

    /**
     * tradingUnit
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradingUnit() {
        return Codec.getLongLE(buffer, offset + TRADING_UNIT_OFFSET);
    }

    /**
     * referencePriceOriginInOpeningCall
     *
     * @return the value, or null when the protocol declares none for {@link #referencePriceOriginInOpeningCallRaw()}
     */
    public ReferencePriceOriginInOpeningCall referencePriceOriginInOpeningCall() {
        return ReferencePriceOriginInOpeningCall.get(referencePriceOriginInOpeningCallRaw());
    }

    /**
     * referencePriceOriginInOpeningCall
     *
     * @return the value as it was sent
     */
    public short referencePriceOriginInOpeningCallRaw() {
        return (short) (buffer.getByte(offset + REFERENCE_PRICE_ORIGIN_IN_OPENING_CALL_OFFSET) & 0xFF);
    }

    /**
     * referencePriceOriginInContinuous
     *
     * @return the value, or null when the protocol declares none for {@link #referencePriceOriginInContinuousRaw()}
     */
    public ReferencePriceOriginInContinuous referencePriceOriginInContinuous() {
        return ReferencePriceOriginInContinuous.get(referencePriceOriginInContinuousRaw());
    }

    /**
     * referencePriceOriginInContinuous
     *
     * @return the value as it was sent
     */
    public short referencePriceOriginInContinuousRaw() {
        return (short) (buffer.getByte(offset + REFERENCE_PRICE_ORIGIN_IN_CONTINUOUS_OFFSET) & 0xFF);
    }

    /**
     * referencePriceOriginInTradingInterruption
     *
     * @return the value, or null when the protocol declares none for {@link #referencePriceOriginInTradingInterruptionRaw()}
     */
    public ReferencePriceOriginInTradingInterruption referencePriceOriginInTradingInterruption() {
        return ReferencePriceOriginInTradingInterruption.get(referencePriceOriginInTradingInterruptionRaw());
    }

    /**
     * referencePriceOriginInTradingInterruption
     *
     * @return the value as it was sent
     */
    public short referencePriceOriginInTradingInterruptionRaw() {
        return (short) (buffer.getByte(offset + REFERENCE_PRICE_ORIGIN_IN_TRADING_INTERRUPTION_OFFSET) & 0xFF);
    }

    /**
     * collarExpansionFactor
     *
     * @return the value
     */
    public short collarExpansionFactor() {
        return (short) (buffer.getByte(offset + COLLAR_EXPANSION_FACTOR_OFFSET) & 0xFF);
    }

    /**
     * mIFIDIILiquidFlag
     *
     * @return the value
     */
    public short mifidiiLiquidFlag() {
        return (short) (buffer.getByte(offset + MIFIDII_LIQUID_FLAG_OFFSET) & 0xFF);
    }

    /**
     * pricingAlgorithm
     *
     * @return the value, or null when the protocol declares none for {@link #pricingAlgorithmRaw()}
     */
    public PricingAlgorithm pricingAlgorithm() {
        return PricingAlgorithm.get(pricingAlgorithmRaw());
    }

    /**
     * pricingAlgorithm
     *
     * @return the value as it was sent
     */
    public short pricingAlgorithmRaw() {
        return (short) (buffer.getByte(offset + PRICING_ALGORITHM_OFFSET) & 0xFF);
    }

    /**
     * lotMultiplier
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lotMultiplier() {
        return Codec.getLongLE(buffer, offset + LOT_MULTIPLIER_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short contractEmmPropertiesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + CONTRACT_EMM_PROPERTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short contractEmmPropertiesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + CONTRACT_EMM_PROPERTIES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * ContractEMMProperties
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #contractEmmPropertiesGroupsNumInGroup()} counts
     */
    public ContractEmmPropertiesGroupList contractEmmPropertiesGroup() {
        return contractEmmPropertiesGroupList.wrap(buffer, offset + contractEmmPropertiesGroupStart, contractEmmPropertiesGroupCount, contractEmmPropertiesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNum=").append(Long.toUnsignedString(mdSeqNum()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        builder.append(", symbolIndex=").append(symbolIndex());
        OptiqSegment optiqSegment = optiqSegment();
        if (optiqSegment == null) {
            builder.append(", optiqSegment=").append(optiqSegmentRaw());
        }
        else {
            builder.append(", optiqSegment=").append(optiqSegment.name());
        }
        builder.append(", partitionId=").append(partitionId());
        builder.append(", contractEventDate=").append(contractEventDate());
        ExchangeCode exchangeCode = exchangeCode();
        if (exchangeCode == null) {
            builder.append(", exchangeCode=").append(exchangeCodeRaw());
        }
        else {
            builder.append(", exchangeCode=").append(exchangeCode.name());
        }
        ExerStyle exerStyle = exerStyle();
        if (exerStyle == null) {
            builder.append(", exerStyle=").append(exerStyleRaw());
        }
        else {
            builder.append(", exerStyle=").append(exerStyle.name());
        }
        builder.append(", contractName=").append(contractName());
        ContractType contractType = contractType();
        if (contractType == null) {
            builder.append(", contractType=").append(contractTypeRaw());
        }
        else {
            builder.append(", contractType=").append(contractType.name());
        }
        UnderlyingType underlyingType = underlyingType();
        if (underlyingType == null) {
            builder.append(", underlyingType=").append(underlyingTypeRaw());
        }
        else {
            builder.append(", underlyingType=").append(underlyingType.name());
        }
        builder.append(", priceDecimalsOptional=").append(priceDecimalsOptional());
        builder.append(", quantityDecimals=").append(quantityDecimals());
        builder.append(", amountDecimals=").append(amountDecimals());
        builder.append(", ratioDecimalsOptional=").append(ratioDecimalsOptional());
        builder.append(", mainDepositary=").append(mainDepositary());
        builder.append(", mic=").append(mic());
        builder.append(", countryOfExchange=").append(countryOfExchange());
        builder.append(", productCode=").append(productCode());
        builder.append(", underlyingMic=").append(underlyingMic());
        builder.append(", underlyingIsinCode=").append(underlyingIsinCode());
        builder.append(", underlyingExpiry=").append(underlyingExpiry());
        builder.append(", orderTypeRules=").append(orderTypeRules());
        builder.append(", settlementMethod=").append(settlementMethod());
        builder.append(", tradingCurrency=").append(tradingCurrency());
        builder.append(", strikePriceDecimalsRatio=").append(strikePriceDecimalsRatio());
        builder.append(", mmProtections=").append(mmProtections());
        ContractTradingType contractTradingType = contractTradingType();
        if (contractTradingType == null) {
            builder.append(", contractTradingType=").append(contractTradingTypeRaw());
        }
        else {
            builder.append(", contractTradingType=").append(contractTradingType.name());
        }
        InstUnitExp instUnitExp = instUnitExp();
        if (instUnitExp == null) {
            builder.append(", instUnitExp=").append(instUnitExpRaw());
        }
        else {
            builder.append(", instUnitExp=").append(instUnitExp.name());
        }
        UnderlyingSubtype underlyingSubtype = underlyingSubtype();
        if (underlyingSubtype == null) {
            builder.append(", underlyingSubtype=").append(underlyingSubtypeRaw());
        }
        else {
            builder.append(", underlyingSubtype=").append(underlyingSubtype.name());
        }
        builder.append(", motherStockIsin=").append(motherStockIsin());
        builder.append(", settlementTickSize=").append(Long.toUnsignedString(settlementTickSize()));
        builder.append(", edspTickSize=").append(Long.toUnsignedString(edspTickSize()));
        builder.append(", underlyingSymbolIndex=").append(underlyingSymbolIndex());
        TradingPolicy tradingPolicy = tradingPolicy();
        if (tradingPolicy == null) {
            builder.append(", tradingPolicy=").append(tradingPolicyRaw());
        }
        else {
            builder.append(", tradingPolicy=").append(tradingPolicy.name());
        }
        builder.append(", referenceSpreadTableId=").append(referenceSpreadTableId());
        DerivativesMarketModel derivativesMarketModel = derivativesMarketModel();
        if (derivativesMarketModel == null) {
            builder.append(", derivativesMarketModel=").append(derivativesMarketModelRaw());
        }
        else {
            builder.append(", derivativesMarketModel=").append(derivativesMarketModel.name());
        }
        builder.append(", tradingUnit=").append(Long.toUnsignedString(tradingUnit()));
        ReferencePriceOriginInOpeningCall referencePriceOriginInOpeningCall = referencePriceOriginInOpeningCall();
        if (referencePriceOriginInOpeningCall == null) {
            builder.append(", referencePriceOriginInOpeningCall=").append(referencePriceOriginInOpeningCallRaw());
        }
        else {
            builder.append(", referencePriceOriginInOpeningCall=").append(referencePriceOriginInOpeningCall.name());
        }
        ReferencePriceOriginInContinuous referencePriceOriginInContinuous = referencePriceOriginInContinuous();
        if (referencePriceOriginInContinuous == null) {
            builder.append(", referencePriceOriginInContinuous=").append(referencePriceOriginInContinuousRaw());
        }
        else {
            builder.append(", referencePriceOriginInContinuous=").append(referencePriceOriginInContinuous.name());
        }
        ReferencePriceOriginInTradingInterruption referencePriceOriginInTradingInterruption = referencePriceOriginInTradingInterruption();
        if (referencePriceOriginInTradingInterruption == null) {
            builder.append(", referencePriceOriginInTradingInterruption=").append(referencePriceOriginInTradingInterruptionRaw());
        }
        else {
            builder.append(", referencePriceOriginInTradingInterruption=").append(referencePriceOriginInTradingInterruption.name());
        }
        builder.append(", collarExpansionFactor=").append(collarExpansionFactor());
        builder.append(", mifidiiLiquidFlag=").append(mifidiiLiquidFlag());
        PricingAlgorithm pricingAlgorithm = pricingAlgorithm();
        if (pricingAlgorithm == null) {
            builder.append(", pricingAlgorithm=").append(pricingAlgorithmRaw());
        }
        else {
            builder.append(", pricingAlgorithm=").append(pricingAlgorithm.name());
        }
        builder.append(", lotMultiplier=").append(Long.toUnsignedString(lotMultiplier()));
        builder.append(", contractEmmPropertiesGroupsBlockLengthShort=").append(contractEmmPropertiesGroupsBlockLengthShort());
        builder.append(", contractEmmPropertiesGroupsNumInGroup=").append(contractEmmPropertiesGroupsNumInGroup());
        builder.append(", contractEmmPropertiesGroup=[");
        ContractEmmPropertiesGroupList entries = contractEmmPropertiesGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
