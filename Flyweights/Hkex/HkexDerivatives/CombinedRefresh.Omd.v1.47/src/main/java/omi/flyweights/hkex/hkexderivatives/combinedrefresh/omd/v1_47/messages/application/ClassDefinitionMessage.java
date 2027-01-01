package omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums.EffectiveTomorrow;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums.InstrumentGroup;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums.IsFractions;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums.Market;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums.PremiumUnit4Price;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums.RankingType;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.enums.Tradable;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.Message;
import omi.flyweights.hkex.hkexderivatives.combinedrefresh.omd.v1_47.types.TextView;

/**
 * Represents the ClassDefinitionMessage message from the CombinedRefresh protocol.
 *
 * <p>
 * Describes individual instrument classes available from the OMD-D system
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClassDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Class Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 114;

    /**
     * Where {@link #country()} starts, from the message's start.
     */
    public static final int COUNTRY_OFFSET = 0;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 1;

    /**
     * Where {@link #instrumentGroup()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_OFFSET = 2;

    /**
     * Where {@link #modifier()} starts, from the message's start.
     */
    public static final int MODIFIER_OFFSET = 3;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 4;

    /**
     * Where {@link #priceQuotationFactor()} starts, from the message's start.
     */
    public static final int PRICE_QUOTATION_FACTOR_OFFSET = 8;

    /**
     * Where {@link #contractSize()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_OFFSET = 12;

    /**
     * Where {@link #decimalInStrikePrice()} starts, from the message's start.
     */
    public static final int DECIMAL_IN_STRIKE_PRICE_OFFSET = 16;

    /**
     * Where {@link #decimalInContractSize()} starts, from the message's start.
     */
    public static final int DECIMAL_IN_CONTRACT_SIZE_OFFSET = 18;

    /**
     * Where {@link #decimalInPremium()} starts, from the message's start.
     */
    public static final int DECIMAL_IN_PREMIUM_OFFSET = 20;

    /**
     * Where {@link #rankingType()} starts, from the message's start.
     */
    public static final int RANKING_TYPE_OFFSET = 22;

    /**
     * Where {@link #tradable()} starts, from the message's start.
     */
    public static final int TRADABLE_OFFSET = 24;

    /**
     * Where {@link #premiumUnit4Price()} starts, from the message's start.
     */
    public static final int PREMIUM_UNIT_4_PRICE_OFFSET = 25;

    /**
     * Where {@link #baseCurrency()} starts, from the message's start.
     */
    public static final int BASE_CURRENCY_OFFSET = 26;

    /**
     * Where {@link #instrumentClassId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASS_ID_OFFSET = 29;

    /**
     * Where {@link #instrumentClassName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_CLASS_NAME_OFFSET = 43;

    /**
     * Where {@link #isFractions()} starts, from the message's start.
     */
    public static final int IS_FRACTIONS_OFFSET = 75;

    /**
     * Where {@link #settlementCurrencyId()} starts, from the message's start.
     */
    public static final int SETTLEMENT_CURRENCY_ID_OFFSET = 76;

    /**
     * Where {@link #effectiveTomorrow()} starts, from the message's start.
     */
    public static final int EFFECTIVE_TOMORROW_OFFSET = 108;

    /**
     * Where {@link #tickStepSize()} starts, from the message's start.
     */
    public static final int TICK_STEP_SIZE_OFFSET = 109;

    private final TextView baseCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView instrumentClassIdView = new TextView(14, (byte) ' ', false, true);

    private final TextView instrumentClassNameView = new TextView(32, (byte) ' ', false, true);

    private final TextView settlementCurrencyIdView = new TextView(32, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClassDefinitionMessage() {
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
     * Country Identifier
     *
     * @return the value
     */
    public short country() {
        return (short) (buffer.getByte(offset + COUNTRY_OFFSET) & 0xFF);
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
    public short marketRaw() {
        return (short) (buffer.getByte(offset + MARKET_OFFSET) & 0xFF);
    }

    /**
     * Instrument Group This field
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentGroupRaw()}
     */
    public InstrumentGroup instrumentGroup() {
        return InstrumentGroup.get(instrumentGroupRaw());
    }

    /**
     * Instrument Group This field
     *
     * @return the value as it was sent
     */
    public short instrumentGroupRaw() {
        return (short) (buffer.getByte(offset + INSTRUMENT_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Expiration date modified
     *
     * @return the value
     */
    public short modifier() {
        return (short) (buffer.getByte(offset + MODIFIER_OFFSET) & 0xFF);
    }

    /**
     * Numerical identifier of the Underlying This
     *
     * @return the value
     */
    public int commodityCode() {
        return Codec.getShortLE(buffer, offset + COMMODITY_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Implies the contracted value
     *
     * @return the value
     */
    public int priceQuotationFactor() {
        return Codec.getIntLE(buffer, offset + PRICE_QUOTATION_FACTOR_OFFSET);
    }

    /**
     * Number of Underlying
     *
     * @return the value
     */
    public long contractSize() {
        return Codec.getIntLE(buffer, offset + CONTRACT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of implicit decimals
     *
     * @return the value
     */
    public int decimalInStrikePrice() {
        return Codec.getShortLE(buffer, offset + DECIMAL_IN_STRIKE_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * in the Contract Size and the
     *
     * @return the value
     */
    public int decimalInContractSize() {
        return Codec.getShortLE(buffer, offset + DECIMAL_IN_CONTRACT_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * The number of decimals
     *
     * @return the value
     */
    public int decimalInPremium() {
        return Codec.getShortLE(buffer, offset + DECIMAL_IN_PREMIUM_OFFSET) & 0xFFFF;
    }

    /**
     * This identifies how the instrument is ranked
     *
     * @return the value, or null when the protocol declares none for {@link #rankingTypeRaw()}
     */
    public RankingType rankingType() {
        return RankingType.get(rankingTypeRaw());
    }

    /**
     * This identifies how the instrument is ranked
     *
     * @return the value as it was sent
     */
    public int rankingTypeRaw() {
        return Codec.getShortLE(buffer, offset + RANKING_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Defines if the instrument is a
     *
     * @return the value, or null when the protocol declares none for {@link #tradableRaw()}
     */
    public Tradable tradable() {
        return Tradable.get(tradableRaw());
    }

    /**
     * Defines if the instrument is a
     *
     * @return the value as it was sent
     */
    public short tradableRaw() {
        return (short) (buffer.getByte(offset + TRADABLE_OFFSET) & 0xFF);
    }

    /**
     * The premium unit that describes the price unit in the order
     *
     * @return the value, or null when the protocol declares none for {@link #premiumUnit4PriceRaw()}
     */
    public PremiumUnit4Price premiumUnit4Price() {
        return PremiumUnit4Price.get(premiumUnit4PriceRaw());
    }

    /**
     * The premium unit that describes the price unit in the order
     *
     * @return the value as it was sent
     */
    public short premiumUnit4PriceRaw() {
        return (short) (buffer.getByte(offset + PREMIUM_UNIT_4_PRICE_OFFSET) & 0xFF);
    }

    /**
     * underlying The representation of the
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView baseCurrency() {
        return baseCurrencyView.wrap(buffer, offset + BASE_CURRENCY_OFFSET);
    }

    /**
     * underlying The representation of the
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
     * The ASCII representation of
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentClassId() {
        return instrumentClassIdView.wrap(buffer, offset + INSTRUMENT_CLASS_ID_OFFSET);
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
     * Is the premium internally
     *
     * @return the value, or null when the protocol declares none for {@link #isFractionsRaw()}
     */
    public IsFractions isFractions() {
        return IsFractions.get(isFractionsRaw());
    }

    /**
     * Is the premium internally
     *
     * @return the value as it was sent
     */
    public char isFractionsRaw() {
        return (char) (buffer.getByte(offset + IS_FRACTIONS_OFFSET) & 0xFF);
    }

    /**
     * Full descriptive name of the
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlementCurrencyId() {
        return settlementCurrencyIdView.wrap(buffer, offset + SETTLEMENT_CURRENCY_ID_OFFSET);
    }

    /**
     * This declaration is for series to be traded the
     *
     * @return the value, or null when the protocol declares none for {@link #effectiveTomorrowRaw()}
     */
    public EffectiveTomorrow effectiveTomorrow() {
        return EffectiveTomorrow.get(effectiveTomorrowRaw());
    }

    /**
     * This declaration is for series to be traded the
     *
     * @return the value as it was sent
     */
    public short effectiveTomorrowRaw() {
        return (short) (buffer.getByte(offset + EFFECTIVE_TOMORROW_OFFSET) & 0xFF);
    }

    /**
     * Minimum Fluctuation of the
     *
     * @return the value
     */
    public int tickStepSize() {
        return Codec.getIntLE(buffer, offset + TICK_STEP_SIZE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("country=").append(country());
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
        builder.append(", priceQuotationFactor=").append(priceQuotationFactor());
        builder.append(", contractSize=").append(contractSize());
        builder.append(", decimalInStrikePrice=").append(decimalInStrikePrice());
        builder.append(", decimalInContractSize=").append(decimalInContractSize());
        builder.append(", decimalInPremium=").append(decimalInPremium());
        RankingType rankingType = rankingType();
        if (rankingType == null) {
            builder.append(", rankingType=").append(rankingTypeRaw());
        }
        else {
            builder.append(", rankingType=").append(rankingType.name());
        }
        Tradable tradable = tradable();
        if (tradable == null) {
            builder.append(", tradable=").append(tradableRaw());
        }
        else {
            builder.append(", tradable=").append(tradable.name());
        }
        PremiumUnit4Price premiumUnit4Price = premiumUnit4Price();
        if (premiumUnit4Price == null) {
            builder.append(", premiumUnit4Price=").append(premiumUnit4PriceRaw());
        }
        else {
            builder.append(", premiumUnit4Price=").append(premiumUnit4Price.name());
        }
        builder.append(", baseCurrency=").append(baseCurrency());
        builder.append(", instrumentClassId=").append(instrumentClassId());
        builder.append(", instrumentClassName=").append(instrumentClassName());
        IsFractions isFractions = isFractions();
        if (isFractions == null) {
            builder.append(", isFractions=").append(isFractionsRaw());
        }
        else {
            builder.append(", isFractions=").append(isFractions.name());
        }
        builder.append(", settlementCurrencyId=").append(settlementCurrencyId());
        EffectiveTomorrow effectiveTomorrow = effectiveTomorrow();
        if (effectiveTomorrow == null) {
            builder.append(", effectiveTomorrow=").append(effectiveTomorrowRaw());
        }
        else {
            builder.append(", effectiveTomorrow=").append(effectiveTomorrow.name());
        }
        builder.append(", tickStepSize=").append(tickStepSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
