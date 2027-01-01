package omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.enums.EffectiveTomorrow;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.enums.FinancialProduct;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.enums.InstrumentDefinitionStatusCode;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.enums.InstrumentGroup;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.enums.Market;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.enums.PutOrCall;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.enums.VcmFlag;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.types.Message;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.types.TextView;

/**
 * Represents the InstrumentDefinition message from the StandardRetrans protocol.
 *
 * <p>
 * Describes instrument static data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentDefinition extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Definition";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 118;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #instrumentClassKey()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASS_KEY_OFFSET = 36;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 40;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 42;

    /**
     * Where {@link #instrumentGroup()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_OFFSET = 44;

    /**
     * Where {@link #modifier()} starts, from the message's start.
     */
    public static final int MODIFIER_OFFSET = 46;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 47;

    /**
     * Where {@link #lastTradingDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DATE_OFFSET = 51;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 55;

    /**
     * Where {@link #dateTimeLastTrading()} starts, from the message's start.
     */
    public static final int DATE_TIME_LAST_TRADING_OFFSET = 66;

    /**
     * Where {@link #effectiveLastTradingDate()} starts, from the message's start.
     */
    public static final int EFFECTIVE_LAST_TRADING_DATE_OFFSET = 74;

    /**
     * Where {@link #dateTimeFirstTrading()} starts, from the message's start.
     */
    public static final int DATE_TIME_FIRST_TRADING_OFFSET = 78;

    /**
     * Where {@link #instrumentDefinitionStatusCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_DEFINITION_STATUS_CODE_OFFSET = 86;

    /**
     * Where {@link #decimalInStrikePrice()} starts, from the message's start.
     */
    public static final int DECIMAL_IN_STRIKE_PRICE_OFFSET = 87;

    /**
     * Where {@link #decimalInPrice()} starts, from the message's start.
     */
    public static final int DECIMAL_IN_PRICE_OFFSET = 88;

    /**
     * Where {@link #financialProduct()} starts, from the message's start.
     */
    public static final int FINANCIAL_PRODUCT_OFFSET = 89;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 90;

    /**
     * Where {@link #instrumentContractSize()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CONTRACT_SIZE_OFFSET = 91;

    /**
     * Where {@link #instrumentPriceQuotationFactor()} starts, from the message's start.
     */
    public static final int INSTRUMENT_PRICE_QUOTATION_FACTOR_OFFSET = 95;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 99;

    /**
     * Where {@link #vcmFlag()} starts, from the message's start.
     */
    public static final int VCM_FLAG_OFFSET = 100;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 101;

    /**
     * Where {@link #effectiveTomorrow()} starts, from the message's start.
     */
    public static final int EFFECTIVE_TOMORROW_OFFSET = 113;

    private final TextView symbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentDefinition() {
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
     * Uniquely identifies an instrument available for trading
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * A short-cut key of the Instrument Class
     *
     * @return the value
     */
    public long instrumentClassKey() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_CLASS_KEY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Exchange Identifier
     *
     * @return the value
     */
    public int exchange() {
        return Codec.getShortLE(buffer, offset + EXCHANGE_OFFSET) & 0xFFFF;
    }

    /**
     * Market Code
     *
     * @return the value, or null when the protocol declares none for {@link #marketRaw()}
     */
    public Market market() {
        return Market.get(marketRaw());
    }

    /**
     * Market Code
     *
     * @return the value as it was sent
     */
    public int marketRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_OFFSET) & 0xFFFF;
    }

    /**
     * Instrument Group
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentGroupRaw()}
     */
    public InstrumentGroup instrumentGroup() {
        return InstrumentGroup.get(instrumentGroupRaw());
    }

    /**
     * Instrument Group
     *
     * @return the value as it was sent
     */
    public int instrumentGroupRaw() {
        return Codec.getShortLE(buffer, offset + INSTRUMENT_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * Value is incremented by one each time the instrument is involved in an issue, split, etc
     *
     * @return the value
     */
    public short modifier() {
        return (short) (buffer.getByte(offset + MODIFIER_OFFSET) & 0xFF);
    }

    /**
     * Numerical identifier of the Underlying
     *
     * @return the value
     */
    public long commodityCode() {
        return Codec.getIntLE(buffer, offset + COMMODITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last trading date of the instrument
     *
     * @return the value
     */
    public long lastTradingDate() {
        return Codec.getIntLE(buffer, offset + LAST_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price at which a specific options instrument can be exercised
     *
     * @return the value
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * The last trading time of the instrument in UTC timestamp (nanoseconds since 1970)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long dateTimeLastTrading() {
        return Codec.getLongLE(buffer, offset + DATE_TIME_LAST_TRADING_OFFSET);
    }

    /**
     * Sets the effective last trading date
     *
     * @return the value
     */
    public long effectiveLastTradingDate() {
        return Codec.getIntLE(buffer, offset + EFFECTIVE_LAST_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The first trading time of the instrument in UTC timestamp (nanoseconds since 1970)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long dateTimeFirstTrading() {
        return Codec.getLongLE(buffer, offset + DATE_TIME_FIRST_TRADING_OFFSET);
    }

    /**
     * The actual status of the instrument at start of the day
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentDefinitionStatusCodeRaw()}
     */
    public InstrumentDefinitionStatusCode instrumentDefinitionStatusCode() {
        return InstrumentDefinitionStatusCode.get(instrumentDefinitionStatusCodeRaw());
    }

    /**
     * The actual status of the instrument at start of the day
     *
     * @return the value as it was sent
     */
    public short instrumentDefinitionStatusCodeRaw() {
        return (short) (buffer.getByte(offset + INSTRUMENT_DEFINITION_STATUS_CODE_OFFSET) & 0xFF);
    }

    /**
     * Number of implicit decimals in the Strike Price
     *
     * @return the value
     */
    public short decimalInStrikePrice() {
        return (short) (buffer.getByte(offset + DECIMAL_IN_STRIKE_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Number of implicit decimals in Price fields and Tick Size
     *
     * @return the value
     */
    public short decimalInPrice() {
        return (short) (buffer.getByte(offset + DECIMAL_IN_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Financial Product
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductRaw()}
     */
    public FinancialProduct financialProduct() {
        return FinancialProduct.get(financialProductRaw());
    }

    /**
     * Financial Product
     *
     * @return the value as it was sent
     */
    public char financialProductRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_PRODUCT_OFFSET) & 0xFF);
    }

    /**
     * Identifies whether the series is a put or call type
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Identifies whether the series is a put or call type
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Number of Underlying entities per contract
     *
     * @return the value
     */
    public long instrumentContractSize() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_CONTRACT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Implies the contracted value of the product
     *
     * @return the value
     */
    public long instrumentPriceQuotationFactor() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_PRICE_QUOTATION_FACTOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of legs in the instrument
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Indicate whether Volatility Control Mechanism (VCM) is applicable
     *
     * @return the value, or null when the protocol declares none for {@link #vcmFlagRaw()}
     */
    public VcmFlag vcmFlag() {
        return VcmFlag.get(vcmFlagRaw());
    }

    /**
     * Indicate whether Volatility Control Mechanism (VCM) is applicable
     *
     * @return the value as it was sent
     */
    public short vcmFlagRaw() {
        return (short) (buffer.getByte(offset + VCM_FLAG_OFFSET) & 0xFF);
    }

    /**
     * International Securities Identification Number. Null If Not Available
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * Declaration for instrument to be traded the next day
     *
     * @return the value, or null when the protocol declares none for {@link #effectiveTomorrowRaw()}
     */
    public EffectiveTomorrow effectiveTomorrow() {
        return EffectiveTomorrow.get(effectiveTomorrowRaw());
    }

    /**
     * Declaration for instrument to be traded the next day
     *
     * @return the value as it was sent
     */
    public short effectiveTomorrowRaw() {
        return (short) (buffer.getByte(offset + EFFECTIVE_TOMORROW_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", symbol=").append(symbol());
        builder.append(", instrumentClassKey=").append(instrumentClassKey());
        builder.append(", exchange=").append(exchange());
        Market market = market();
        if (market == null) {
            builder.append(", market=").append(marketRaw());
        }
        else {
            builder.append(", market=").append(market.name());
        }
        InstrumentGroup instrumentGroup = instrumentGroup();
        if (instrumentGroup == null) {
            builder.append(", instrumentGroup=").append(instrumentGroupRaw());
        }
        else {
            builder.append(", instrumentGroup=").append(instrumentGroup.name());
        }
        builder.append(", modifier=").append(modifier());
        builder.append(", commodityCode=").append(commodityCode());
        builder.append(", lastTradingDate=").append(lastTradingDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", dateTimeLastTrading=").append(dateTimeLastTrading());
        builder.append(", effectiveLastTradingDate=").append(effectiveLastTradingDate());
        builder.append(", dateTimeFirstTrading=").append(dateTimeFirstTrading());
        InstrumentDefinitionStatusCode instrumentDefinitionStatusCode = instrumentDefinitionStatusCode();
        if (instrumentDefinitionStatusCode == null) {
            builder.append(", instrumentDefinitionStatusCode=").append(instrumentDefinitionStatusCodeRaw());
        }
        else {
            builder.append(", instrumentDefinitionStatusCode=").append(instrumentDefinitionStatusCode.name());
        }
        builder.append(", decimalInStrikePrice=").append(decimalInStrikePrice());
        builder.append(", decimalInPrice=").append(decimalInPrice());
        FinancialProduct financialProduct = financialProduct();
        if (financialProduct == null) {
            builder.append(", financialProduct=").append(financialProductRaw());
        }
        else {
            builder.append(", financialProduct=").append(financialProduct.name());
        }
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", instrumentContractSize=").append(instrumentContractSize());
        builder.append(", instrumentPriceQuotationFactor=").append(instrumentPriceQuotationFactor());
        builder.append(", numberOfLegs=").append(numberOfLegs());
        VcmFlag vcmFlag = vcmFlag();
        if (vcmFlag == null) {
            builder.append(", vcmFlag=").append(vcmFlagRaw());
        }
        else {
            builder.append(", vcmFlag=").append(vcmFlag.name());
        }
        builder.append(", isinCode=").append(isinCode());
        EffectiveTomorrow effectiveTomorrow = effectiveTomorrow();
        if (effectiveTomorrow == null) {
            builder.append(", effectiveTomorrow=").append(effectiveTomorrowRaw());
        }
        else {
            builder.append(", effectiveTomorrow=").append(effectiveTomorrow.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
