package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.enums.EffectiveTomorrow;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.enums.InstrumentGroup;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.enums.KeyType;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.enums.Market;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.enums.Tradable;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.Message;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_0.types.TextView;

/**
 * Represents the ClassDefinition message from the StandardRefresh protocol.
 *
 * <p>
 * Describes individual instrument classes available from the OMD-D system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClassDefinition extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Class Definition";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 116;

    /**
     * Where {@link #instrumentClassId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASS_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentClassKey()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASS_KEY_OFFSET = 14;

    /**
     * Where {@link #keyType()} starts, from the message's start.
     */
    public static final int KEY_TYPE_OFFSET = 18;

    /**
     * Where {@link #instrumentClassName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASS_NAME_OFFSET = 19;

    /**
     * Where {@link #exchange()} starts, from the message's start.
     */
    public static final int EXCHANGE_OFFSET = 59;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 61;

    /**
     * Where {@link #instrumentGroup()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_OFFSET = 63;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 65;

    /**
     * Where {@link #instrumentTypeId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_ID_OFFSET = 69;

    /**
     * Where {@link #instrumentTypeKey()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_KEY_OFFSET = 77;

    /**
     * Where {@link #priceQuotationFactor()} starts, from the message's start.
     */
    public static final int PRICE_QUOTATION_FACTOR_OFFSET = 84;

    /**
     * Where {@link #contractSize()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_OFFSET = 88;

    /**
     * Where {@link #decimalInContractSize()} starts, from the message's start.
     */
    public static final int DECIMAL_IN_CONTRACT_SIZE_OFFSET = 92;

    /**
     * Where {@link #decimalInStrikePrice()} starts, from the message's start.
     */
    public static final int DECIMAL_IN_STRIKE_PRICE_OFFSET = 94;

    /**
     * Where {@link #decimalInPrice()} starts, from the message's start.
     */
    public static final int DECIMAL_IN_PRICE_OFFSET = 96;

    /**
     * Where {@link #tickSize()} starts, from the message's start.
     */
    public static final int TICK_SIZE_OFFSET = 98;

    /**
     * Where {@link #tradable()} starts, from the message's start.
     */
    public static final int TRADABLE_OFFSET = 106;

    /**
     * Where {@link #baseCurrency()} starts, from the message's start.
     */
    public static final int BASE_CURRENCY_OFFSET = 107;

    /**
     * Where {@link #settlementCurrencyId()} starts, from the message's start.
     */
    public static final int SETTLEMENT_CURRENCY_ID_OFFSET = 110;

    /**
     * Where {@link #effectiveTomorrow()} starts, from the message's start.
     */
    public static final int EFFECTIVE_TOMORROW_OFFSET = 113;

    private final TextView instrumentClassIdView = new TextView(14, (byte) ' ', false, true);

    private final TextView instrumentClassNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView instrumentTypeIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView baseCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView settlementCurrencyIdView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClassDefinition() {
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
     * The ASCII representation of the instrument class
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentClassId() {
        return instrumentClassIdView.wrap(buffer, offset + INSTRUMENT_CLASS_ID_OFFSET);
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
     * A indicator of the type of the Class
     *
     * @return the value, or null when the protocol declares none for {@link #keyTypeRaw()}
     */
    public KeyType keyType() {
        return KeyType.get(keyTypeRaw());
    }

    /**
     * A indicator of the type of the Class
     *
     * @return the value as it was sent
     */
    public char keyTypeRaw() {
        return (char) (buffer.getByte(offset + KEY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The full ASCII representation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentClassName() {
        return instrumentClassNameView.wrap(buffer, offset + INSTRUMENT_CLASS_NAME_OFFSET);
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
     * Numerical identifier of the Underlying
     *
     * @return the value
     */
    public long commodityCode() {
        return Codec.getIntLE(buffer, offset + COMMODITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This identifies the instrument type ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentTypeId() {
        return instrumentTypeIdView.wrap(buffer, offset + INSTRUMENT_TYPE_ID_OFFSET);
    }

    /**
     * This identifies the instrument type ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentTypeIdRaw() {
        return Codec.getLongBE(buffer, offset + INSTRUMENT_TYPE_ID_OFFSET);
    }

    /**
     * A short-cut key of the Instrument Type
     *
     * @return the value
     */
    public long instrumentTypeKey() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_TYPE_KEY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Implies the contracted value of the product
     *
     * @return the value
     */
    public long priceQuotationFactor() {
        return Codec.getIntLE(buffer, offset + PRICE_QUOTATION_FACTOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of Underlying entities per contract
     *
     * @return the value
     */
    public long contractSize() {
        return Codec.getIntLE(buffer, offset + CONTRACT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Implicit decimals in Contract Size and Price Quotation Factor
     *
     * @return the value
     */
    public int decimalInContractSize() {
        return Codec.getShortLE(buffer, offset + DECIMAL_IN_CONTRACT_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * Number of implicit decimals in the Strike Price
     *
     * @return the value
     */
    public int decimalInStrikePrice() {
        return Codec.getShortLE(buffer, offset + DECIMAL_IN_STRIKE_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Number of implicit decimals in Price fields and Tick Size
     *
     * @return the value
     */
    public int decimalInPrice() {
        return Codec.getShortLE(buffer, offset + DECIMAL_IN_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Minimum Fluctuation of the product
     *
     * @return the value
     */
    public long tickSize() {
        return Codec.getLongLE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * Defines if the instrument is a tradable instrument
     *
     * @return the value, or null when the protocol declares none for {@link #tradableRaw()}
     */
    public Tradable tradable() {
        return Tradable.get(tradableRaw());
    }

    /**
     * Defines if the instrument is a tradable instrument
     *
     * @return the value as it was sent
     */
    public short tradableRaw() {
        return (short) (buffer.getByte(offset + TRADABLE_OFFSET) & 0xFF);
    }

    /**
     * Defines the trading currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView baseCurrency() {
        return baseCurrencyView.wrap(buffer, offset + BASE_CURRENCY_OFFSET);
    }

    /**
     * Defines the trading currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long baseCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BASE_CURRENCY_OFFSET);
    }

    /**
     * Full descriptive name of the Settlement Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementCurrencyId() {
        return settlementCurrencyIdView.wrap(buffer, offset + SETTLEMENT_CURRENCY_ID_OFFSET);
    }

    /**
     * Full descriptive name of the Settlement Currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlementCurrencyIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SETTLEMENT_CURRENCY_ID_OFFSET);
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
        builder.append("instrumentClassId=").append(instrumentClassId());
        builder.append(", instrumentClassKey=").append(instrumentClassKey());
        KeyType keyType = keyType();
        if (keyType == null) {
            builder.append(", keyType=").append(keyTypeRaw());
        }
        else {
            builder.append(", keyType=").append(keyType.name());
        }
        builder.append(", instrumentClassName=").append(instrumentClassName());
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
        builder.append(", commodityCode=").append(commodityCode());
        builder.append(", instrumentTypeId=").append(instrumentTypeId());
        builder.append(", instrumentTypeKey=").append(instrumentTypeKey());
        builder.append(", priceQuotationFactor=").append(priceQuotationFactor());
        builder.append(", contractSize=").append(contractSize());
        builder.append(", decimalInContractSize=").append(decimalInContractSize());
        builder.append(", decimalInStrikePrice=").append(decimalInStrikePrice());
        builder.append(", decimalInPrice=").append(decimalInPrice());
        builder.append(", tickSize=").append(tickSize());
        Tradable tradable = tradable();
        if (tradable == null) {
            builder.append(", tradable=").append(tradableRaw());
        }
        else {
            builder.append(", tradable=").append(tradable.name());
        }
        builder.append(", baseCurrency=").append(baseCurrency());
        builder.append(", settlementCurrencyId=").append(settlementCurrencyId());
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
