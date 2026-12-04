package omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.enums.EffectiveTomorrow;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.enums.InstrumentGroup;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.enums.InstrumentStatusCode;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.enums.Market;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.enums.VcmFlag;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.types.Message;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_0.types.TextView;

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
    public static final int BYTE_LENGTH = 116;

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
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 40;

    /**
     * Where {@link #instrumentGroup()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_OFFSET = 42;

    /**
     * Where {@link #modifier()} starts, from the message's start.
     */
    public static final int MODIFIER_OFFSET = 44;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 46;

    /**
     * Where {@link #lastTradingDate()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DATE_OFFSET = 50;

    /**
     * Where {@link #lastTradingTime()} starts, from the message's start.
     */
    public static final int LAST_TRADING_TIME_OFFSET = 54;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 62;

    /**
     * Where {@link #effectiveLastTradingDate()} starts, from the message's start.
     */
    public static final int EFFECTIVE_LAST_TRADING_DATE_OFFSET = 70;

    /**
     * Where {@link #firstTradingDate()} starts, from the message's start.
     */
    public static final int FIRST_TRADING_DATE_OFFSET = 74;

    /**
     * Where {@link #firstTradingTime()} starts, from the message's start.
     */
    public static final int FIRST_TRADING_TIME_OFFSET = 78;

    /**
     * Where {@link #instrumentStatusCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_STATUS_CODE_OFFSET = 89;

    /**
     * Where {@link #instrumentContractSize()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CONTRACT_SIZE_OFFSET = 90;

    /**
     * Where {@link #instrumentPriceQuotationFactor()} starts, from the message's start.
     */
    public static final int INSTRUMENT_PRICE_QUOTATION_FACTOR_OFFSET = 94;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 98;

    /**
     * Where {@link #vcmFlag()} starts, from the message's start.
     */
    public static final int VCM_FLAG_OFFSET = 99;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 100;

    /**
     * Where {@link #effectiveTomorrow()} starts, from the message's start.
     */
    public static final int EFFECTIVE_TOMORROW_OFFSET = 112;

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
     * Value is incremented by one each time the instrument is involved in an issue
     *
     * @return the value
     */
    public int modifier() {
        return Codec.getShortLE(buffer, offset + MODIFIER_OFFSET) & 0xFFFF;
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
     * The last trading time of the instrument
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lastTradingTime() {
        return Codec.getLongLE(buffer, offset + LAST_TRADING_TIME_OFFSET);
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
     * Sets the effective last trading date
     *
     * @return the value
     */
    public long effectiveLastTradingDate() {
        return Codec.getIntLE(buffer, offset + EFFECTIVE_LAST_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The first trading date
     *
     * @return the value
     */
    public long firstTradingDate() {
        return Codec.getIntLE(buffer, offset + FIRST_TRADING_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The first trading time (UTC timestamp)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long firstTradingTime() {
        return Codec.getLongLE(buffer, offset + FIRST_TRADING_TIME_OFFSET);
    }

    /**
     * The actual status of the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentStatusCodeRaw()}
     */
    public InstrumentStatusCode instrumentStatusCode() {
        return InstrumentStatusCode.get(instrumentStatusCodeRaw());
    }

    /**
     * The actual status of the instrument
     *
     * @return the value as it was sent
     */
    public short instrumentStatusCodeRaw() {
        return (short) (buffer.getByte(offset + INSTRUMENT_STATUS_CODE_OFFSET) & 0xFF);
    }

    /**
     * Number of Underlying entities per contract
     *
     * @return the value
     */
    public int instrumentContractSize() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_CONTRACT_SIZE_OFFSET);
    }

    /**
     * Implies the contracted value of the product
     *
     * @return the value
     */
    public int instrumentPriceQuotationFactor() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_PRICE_QUOTATION_FACTOR_OFFSET);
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
     * International Securities Identification Number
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
        builder.append(", lastTradingTime=").append(lastTradingTime());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", effectiveLastTradingDate=").append(effectiveLastTradingDate());
        builder.append(", firstTradingDate=").append(firstTradingDate());
        builder.append(", firstTradingTime=").append(firstTradingTime());
        InstrumentStatusCode instrumentStatusCode = instrumentStatusCode();
        if (instrumentStatusCode == null) {
            builder.append(", instrumentStatusCode=").append(instrumentStatusCodeRaw());
        }
        else {
            builder.append(", instrumentStatusCode=").append(instrumentStatusCode.name());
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
