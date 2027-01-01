package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.InstrumentSide;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.ProductGroup;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.TradingStatus;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Message;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.TextView;

/**
 * Represents the OutrightInstrumentDefinitionMessage message from the MarketDataApi protocol.
 *
 * <p>
 * OutrightInstrumentDefinitionMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OutrightInstrumentDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Outright Instrument Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 182;

    /**
     * Where {@link #instrumentFlags()} starts, from the message's start.
     */
    public static final int INSTRUMENT_FLAGS_OFFSET = 0;

    /**
     * Where {@link #instrumentSide()} starts, from the message's start.
     */
    public static final int INSTRUMENT_SIDE_OFFSET = 1;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 2;

    /**
     * Where {@link #instrSeqNum()} starts, from the message's start.
     */
    public static final int INSTR_SEQ_NUM_OFFSET = 6;

    /**
     * Where {@link #tradingSessionDate()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_DATE_OFFSET = 10;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 12;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 14;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 22;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 46;

    /**
     * Where {@link #description()} starts, from the message's start.
     */
    public static final int DESCRIPTION_OFFSET = 54;

    /**
     * Where {@link #tickSize()} starts, from the message's start.
     */
    public static final int TICK_SIZE_OFFSET = 86;

    /**
     * The decimal places of {@link #tickSize()}: its raw integer is the value times ten to this power.
     */
    public static final int TICK_SIZE_DECIMALS = 9;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 94;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 102;

    /**
     * Where {@link #firstTradingSessionDate()} starts, from the message's start.
     */
    public static final int FIRST_TRADING_SESSION_DATE_OFFSET = 110;

    /**
     * Where {@link #lastTradingSessionDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_SESSION_DATE_OFFSET = 112;

    /**
     * Where {@link #oldContractSize()} starts, from the message's start.
     */
    public static final int OLD_CONTRACT_SIZE_OFFSET = 114;

    /**
     * Where {@link #priorSettlementPriceOptional()} starts, from the message's start.
     */
    public static final int PRIOR_SETTLEMENT_PRICE_OPTIONAL_OFFSET = 118;

    /**
     * The decimal places of {@link #priorSettlementPriceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRIOR_SETTLEMENT_PRICE_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 126;

    /**
     * The decimal places of {@link #settlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTLEMENT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #limitDownPrice()} starts, from the message's start.
     */
    public static final int LIMIT_DOWN_PRICE_OFFSET = 134;

    /**
     * The decimal places of {@link #limitDownPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_DOWN_PRICE_DECIMALS = 9;

    /**
     * Where {@link #limitUpPrice()} starts, from the message's start.
     */
    public static final int LIMIT_UP_PRICE_OFFSET = 142;

    /**
     * The decimal places of {@link #limitUpPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_UP_PRICE_DECIMALS = 9;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 150;

    /**
     * Where {@link #productGroup()} starts, from the message's start.
     */
    public static final int PRODUCT_GROUP_OFFSET = 154;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 155;

    /**
     * Where {@link #definitionFlags()} starts, from the message's start.
     */
    public static final int DEFINITION_FLAGS_OFFSET = 156;

    /**
     * Where {@link #contractSize()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_OFFSET = 158;

    /**
     * The decimal places of {@link #contractSize()}: its raw integer is the value times ten to this power.
     */
    public static final int CONTRACT_SIZE_DECIMALS = 8;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 166;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 168;

    /**
     * Where {@link #weekOfMonth()} starts, from the message's start.
     */
    public static final int WEEK_OF_MONTH_OFFSET = 170;

    /**
     * Where {@link #dayOfMonth()} starts, from the message's start.
     */
    public static final int DAY_OF_MONTH_OFFSET = 172;

    /**
     * Where {@link #fundingIntervalMinutes()} starts, from the message's start.
     */
    public static final int FUNDING_INTERVAL_MINUTES_OFFSET = 174;

    /**
     * Where {@link #fairValueLimit()} starts, from the message's start.
     */
    public static final int FAIR_VALUE_LIMIT_OFFSET = 178;

    private final TextView symbolView = new TextView(24, (byte) '\u0000', false, true);

    private final TextView productCodeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView descriptionView = new TextView(32, (byte) '\u0000', false, true);

    private final TextView cfiCodeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OutrightInstrumentDefinitionMessage() {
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
     * Bitset marking where the transaction begins and ends: 0x01 start of transaction, 0x02 end of transaction, 0x04 clear book
     *
     * @return the value
     */
    public short instrumentFlags() {
        return (short) (buffer.getByte(offset + INSTRUMENT_FLAGS_OFFSET) & 0xFF);
    }

    /**
     * 1 buy, -1 sell, 0 opening fill, and -128 where side does not apply to the message
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentSideRaw()}
     */
    public InstrumentSide instrumentSide() {
        return InstrumentSide.get(instrumentSideRaw());
    }

    /**
     * 1 buy, -1 sell, 0 opening fill, and -128 where side does not apply to the message
     *
     * @return the value as it was sent
     */
    public byte instrumentSideRaw() {
        return buffer.getByte(offset + INSTRUMENT_SIDE_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * instrSeqNum
     *
     * @return the value
     */
    public long instrSeqNum() {
        return Codec.getIntLE(buffer, offset + INSTR_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tradingSessionDate
     *
     * @return the value
     */
    public int tradingSessionDate() {
        return Codec.getShortLE(buffer, offset + TRADING_SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Two bytes of padding, reserved for future use
     *
     * @return the value
     */
    public short reserved() {
        return Codec.getShortLE(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Instrument name or symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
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
        return Codec.getLongBE(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * Instrument name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView description() {
        return descriptionView.wrap(buffer, offset + DESCRIPTION_OFFSET);
    }

    /**
     * tickSize
     *
     * @return the raw integer, the value times ten to the power of TICK_SIZE_DECIMALS
     */
    public long tickSize() {
        return Codec.getLongLE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * cfiCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * cfiCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiCodeRaw() {
        return Codec.getLongBE(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * Currency used for price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency used for price
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getLongBE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * firstTradingSessionDate
     *
     * @return the value
     */
    public int firstTradingSessionDate() {
        return Codec.getShortLE(buffer, offset + FIRST_TRADING_SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * lastTradingSessionDate
     *
     * @return the value
     */
    public int lastTradingSessionDate() {
        return Codec.getShortLE(buffer, offset + LAST_TRADING_SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * oldContractSize
     *
     * @return the value
     */
    public int oldContractSize() {
        return Codec.getIntLE(buffer, offset + OLD_CONTRACT_SIZE_OFFSET);
    }

    /**
     * priorSettlementPrice
     *
     * @return the raw integer, the value times ten to the power of PRIOR_SETTLEMENT_PRICE_OPTIONAL_DECIMALS
     */
    public long priorSettlementPriceOptional() {
        return Codec.getLongLE(buffer, offset + PRIOR_SETTLEMENT_PRICE_OPTIONAL_OFFSET);
    }

    /**
     * settlementPrice
     *
     * @return the raw integer, the value times ten to the power of SETTLEMENT_PRICE_DECIMALS
     */
    public long settlementPrice() {
        return Codec.getLongLE(buffer, offset + SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * limitDownPrice
     *
     * @return the raw integer, the value times ten to the power of LIMIT_DOWN_PRICE_DECIMALS
     */
    public long limitDownPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_DOWN_PRICE_OFFSET);
    }

    /**
     * limitUpPrice
     *
     * @return the raw integer, the value times ten to the power of LIMIT_UP_PRICE_DECIMALS
     */
    public long limitUpPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_UP_PRICE_OFFSET);
    }

    /**
     * productId
     *
     * @return the value
     */
    public int productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET);
    }

    /**
     * productGroup
     *
     * @return the value, or null when the protocol declares none for {@link #productGroupRaw()}
     */
    public ProductGroup productGroup() {
        return ProductGroup.get(productGroupRaw());
    }

    /**
     * productGroup
     *
     * @return the value as it was sent
     */
    public byte productGroupRaw() {
        return buffer.getByte(offset + PRODUCT_GROUP_OFFSET);
    }

    /**
     * tradingStatus
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * tradingStatus
     *
     * @return the value as it was sent
     */
    public byte tradingStatusRaw() {
        return buffer.getByte(offset + TRADING_STATUS_OFFSET);
    }

    /**
     * InstrumentDefinitionFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short definitionFlags() {
        return Codec.getShortLE(buffer, offset + DEFINITION_FLAGS_OFFSET);
    }

    /**
     * isPriorSettlementTheoretical
     *
     * @return bit 0 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsIsPriorSettlementTheoretical() {
        return (definitionFlags() & 1L) != 0L;
    }

    /**
     * isAnnounced
     *
     * @return bit 1 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsIsAnnounced() {
        return ((definitionFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * isCall
     *
     * @return bit 2 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsIsCall() {
        return ((definitionFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * isStrikeDelisted
     *
     * @return bit 3 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsIsStrikeDelisted() {
        return ((definitionFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * fundingRateApplicable
     *
     * @return bit 4 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsFundingRateApplicable() {
        return ((definitionFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * 11 reserved bits
     *
     * @return bits 5 through 15 of {@link #definitionFlags()}
     */
    public int definitionFlagsReserved6To() {
        return (int) ((definitionFlags() >>> 5) & 0x7FFL);
    }

    /**
     * contractSize
     *
     * @return the raw integer, the value times ten to the power of CONTRACT_SIZE_DECIMALS
     */
    public long contractSize() {
        return Codec.getLongLE(buffer, offset + CONTRACT_SIZE_OFFSET);
    }

    /**
     * year
     *
     * @return the value
     */
    public short year() {
        return Codec.getShortLE(buffer, offset + YEAR_OFFSET);
    }

    /**
     * month
     *
     * @return the value
     */
    public short month() {
        return Codec.getShortLE(buffer, offset + MONTH_OFFSET);
    }

    /**
     * weekOfMonth
     *
     * @return the value
     */
    public short weekOfMonth() {
        return Codec.getShortLE(buffer, offset + WEEK_OF_MONTH_OFFSET);
    }

    /**
     * dayOfMonth
     *
     * @return the value
     */
    public short dayOfMonth() {
        return Codec.getShortLE(buffer, offset + DAY_OF_MONTH_OFFSET);
    }

    /**
     * fundingIntervalMinutes
     *
     * @return the value
     */
    public int fundingIntervalMinutes() {
        return Codec.getIntLE(buffer, offset + FUNDING_INTERVAL_MINUTES_OFFSET);
    }

    /**
     * fairValueLimit
     *
     * @return the value
     */
    public int fairValueLimit() {
        return Codec.getIntLE(buffer, offset + FAIR_VALUE_LIMIT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentFlags=").append(instrumentFlags());
        InstrumentSide instrumentSide = instrumentSide();
        if (instrumentSide == null) {
            builder.append(", instrumentSide=").append(instrumentSideRaw());
        }
        else {
            builder.append(", instrumentSide=").append(instrumentSide.name());
        }
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", instrSeqNum=").append(instrSeqNum());
        builder.append(", tradingSessionDate=").append(tradingSessionDate());
        builder.append(", reserved=").append(reserved());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", symbol=").append(symbol());
        builder.append(", productCode=").append(productCode());
        builder.append(", description=").append(description());
        builder.append(", tickSize=").append(tickSize());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", currency=").append(currency());
        builder.append(", firstTradingSessionDate=").append(firstTradingSessionDate());
        builder.append(", lastTradingSessionDate=").append(lastTradingSessionDate());
        builder.append(", oldContractSize=").append(oldContractSize());
        builder.append(", priorSettlementPriceOptional=").append(priorSettlementPriceOptional());
        builder.append(", settlementPrice=").append(settlementPrice());
        builder.append(", limitDownPrice=").append(limitDownPrice());
        builder.append(", limitUpPrice=").append(limitUpPrice());
        builder.append(", productId=").append(productId());
        ProductGroup productGroup = productGroup();
        if (productGroup == null) {
            builder.append(", productGroup=").append(productGroupRaw());
        }
        else {
            builder.append(", productGroup=").append(productGroup.name());
        }
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", definitionFlags=").append(definitionFlags());
        builder.append(", contractSize=").append(contractSize());
        builder.append(", year=").append(year());
        builder.append(", month=").append(month());
        builder.append(", weekOfMonth=").append(weekOfMonth());
        builder.append(", dayOfMonth=").append(dayOfMonth());
        builder.append(", fundingIntervalMinutes=").append(fundingIntervalMinutes());
        builder.append(", fairValueLimit=").append(fairValueLimit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
