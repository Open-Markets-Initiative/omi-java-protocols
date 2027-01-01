package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.enums.EffectiveTomorrow;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.enums.InstrumentGroup;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.enums.Market;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.enums.PriceMethod;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.enums.SeriesStatus;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Message;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.TextView;

/**
 * Represents the SeriesDefinitionExtendedMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * Describes series static data
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SeriesDefinitionExtendedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Series Definition Extended Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 100;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #country()} starts, from the message's start.
     */
    public static final int COUNTRY_OFFSET = 36;

    /**
     * Where {@link #market()} starts, from the message's start.
     */
    public static final int MARKET_OFFSET = 37;

    /**
     * Where {@link #instrumentGroup()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_OFFSET = 38;

    /**
     * Where {@link #modifier()} starts, from the message's start.
     */
    public static final int MODIFIER_OFFSET = 39;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 40;

    /**
     * Where {@link #expiryDate()} starts, from the message's start.
     */
    public static final int EXPIRY_DATE_OFFSET = 42;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 44;

    /**
     * Where {@link #contractSizeExtended()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_EXTENDED_OFFSET = 48;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 56;

    /**
     * Where {@link #seriesStatus()} starts, from the message's start.
     */
    public static final int SERIES_STATUS_OFFSET = 68;

    /**
     * Where {@link #effectiveTomorrow()} starts, from the message's start.
     */
    public static final int EFFECTIVE_TOMORROW_OFFSET = 69;

    /**
     * Where {@link #priceQuotationFactor()} starts, from the message's start.
     */
    public static final int PRICE_QUOTATION_FACTOR_OFFSET = 70;

    /**
     * Where {@link #priceMethod()} starts, from the message's start.
     */
    public static final int PRICE_METHOD_OFFSET = 74;

    /**
     * Where {@link #effectiveExpDate()} starts, from the message's start.
     */
    public static final int EFFECTIVE_EXP_DATE_OFFSET = 76;

    /**
     * Where {@link #dateTimeLastTrading()} starts, from the message's start.
     */
    public static final int DATE_TIME_LAST_TRADING_OFFSET = 84;

    /**
     * Where {@link #dateTimeFirstTrading()} starts, from the message's start.
     */
    public static final int DATE_TIME_FIRST_TRADING_OFFSET = 92;

    private final TextView symbolView = new TextView(32, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SeriesDefinitionExtendedMessage() {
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
     * Uniquely identifies a series
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Short Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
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
     * Expiry date of the series
     *
     * @return the value
     */
    public int expiryDate() {
        return Codec.getShortLE(buffer, offset + EXPIRY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * In general, it is the price at which a
     *
     * @return the value
     */
    public int strikePrice() {
        return Codec.getIntLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Number of Underlying entities per contract
     *
     * @return the value
     */
    public long contractSizeExtended() {
        return Codec.getLongLE(buffer, offset + CONTRACT_SIZE_EXTENDED_OFFSET);
    }

    /**
     * A code which uniquely identifies a specific
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * The actual status of the series
     *
     * @return the value, or null when the protocol declares none for {@link #seriesStatusRaw()}
     */
    public SeriesStatus seriesStatus() {
        return SeriesStatus.get(seriesStatusRaw());
    }

    /**
     * The actual status of the series
     *
     * @return the value as it was sent
     */
    public short seriesStatusRaw() {
        return (short) (buffer.getByte(offset + SERIES_STATUS_OFFSET) & 0xFF);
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
     * Implies the contracted value
     *
     * @return the value
     */
    public int priceQuotationFactor() {
        return Codec.getIntLE(buffer, offset + PRICE_QUOTATION_FACTOR_OFFSET);
    }

    /**
     * Specifics the pricing method used for the combo series
     *
     * @return the value, or null when the protocol declares none for {@link #priceMethodRaw()}
     */
    public PriceMethod priceMethod() {
        return PriceMethod.get(priceMethodRaw());
    }

    /**
     * Specifics the pricing method used for the combo series
     *
     * @return the value as it was sent
     */
    public short priceMethodRaw() {
        return (short) (buffer.getByte(offset + PRICE_METHOD_OFFSET) & 0xFF);
    }

    /**
     * The effective expiration date is the
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long effectiveExpDate() {
        return Codec.getClock(buffer, offset + EFFECTIVE_EXP_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The last trading date/time of the Series in UTC timestamp (nanoseconds since 1970), precision to the nearest second. 0 = Not Applicable.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long dateTimeLastTrading() {
        return Codec.getLongLE(buffer, offset + DATE_TIME_LAST_TRADING_OFFSET);
    }

    /**
     * The first trading date/time of the Series in UTC timestamp (nanoseconds since 1970), precision to the nearest second. 0 = Not Applicable.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long dateTimeFirstTrading() {
        return Codec.getLongLE(buffer, offset + DATE_TIME_FIRST_TRADING_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", symbol=").append(symbol());
        builder.append(", country=").append(country());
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
        builder.append(", expiryDate=").append(expiryDate());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", contractSizeExtended=").append(contractSizeExtended());
        builder.append(", isinCode=").append(isinCode());
        SeriesStatus seriesStatus = seriesStatus();
        if (seriesStatus == null) {
            builder.append(", seriesStatus=").append(seriesStatusRaw());
        }
        else {
            builder.append(", seriesStatus=").append(seriesStatus.name());
        }
        EffectiveTomorrow effectiveTomorrow = effectiveTomorrow();
        if (effectiveTomorrow == null) {
            builder.append(", effectiveTomorrow=").append(effectiveTomorrowRaw());
        }
        else {
            builder.append(", effectiveTomorrow=").append(effectiveTomorrow.name());
        }
        builder.append(", priceQuotationFactor=").append(priceQuotationFactor());
        PriceMethod priceMethod = priceMethod();
        if (priceMethod == null) {
            builder.append(", priceMethod=").append(priceMethodRaw());
        }
        else {
            builder.append(", priceMethod=").append(priceMethod.name());
        }
        builder.append(", effectiveExpDate=");
        Codec.appendText(builder, buffer, offset + EFFECTIVE_EXP_DATE_OFFSET, 8);
        builder.append(", dateTimeLastTrading=").append(dateTimeLastTrading());
        builder.append(", dateTimeFirstTrading=").append(dateTimeFirstTrading());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
