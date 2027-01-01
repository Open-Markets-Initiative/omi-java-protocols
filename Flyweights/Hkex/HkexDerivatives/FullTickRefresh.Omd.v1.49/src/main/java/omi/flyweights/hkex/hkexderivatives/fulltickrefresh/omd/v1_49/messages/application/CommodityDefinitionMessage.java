package omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v1_49.messages.application;

import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v1_49.enums.EffectiveTomorrow;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v1_49.enums.UnderlyingPriceUnit;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v1_49.enums.UnderlyingType;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v1_49.types.Codec;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v1_49.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v1_49.types.Message;
import omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v1_49.types.TextView;

/**
 * Represents the CommodityDefinitionMessage message from the FullTickRefresh protocol.
 *
 * <p>
 * Describes individual commodities available from the OMD-D system
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CommodityDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Commodity Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 90;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 0;

    /**
     * Where {@link #decimalInUnderlyingPrice()} starts, from the message's start.
     */
    public static final int DECIMAL_IN_UNDERLYING_PRICE_OFFSET = 2;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 4;

    /**
     * Where {@link #baseCurrency()} starts, from the message's start.
     */
    public static final int BASE_CURRENCY_OFFSET = 16;

    /**
     * Where {@link #underlyingPriceUnit()} starts, from the message's start.
     */
    public static final int UNDERLYING_PRICE_UNIT_OFFSET = 19;

    /**
     * Where {@link #commodityName()} starts, from the message's start.
     */
    public static final int COMMODITY_NAME_OFFSET = 20;

    /**
     * Where {@link #nominalValue()} starts, from the message's start.
     */
    public static final int NOMINAL_VALUE_OFFSET = 52;

    /**
     * Where {@link #underlyingCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_CODE_OFFSET = 60;

    /**
     * Where {@link #underlyingType()} starts, from the message's start.
     */
    public static final int UNDERLYING_TYPE_OFFSET = 80;

    /**
     * Where {@link #effectiveTomorrow()} starts, from the message's start.
     */
    public static final int EFFECTIVE_TOMORROW_OFFSET = 81;

    /**
     * Where {@link #commodityId()} starts, from the message's start.
     */
    public static final int COMMODITY_ID_OFFSET = 82;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView baseCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView commodityNameView = new TextView(32, (byte) ' ', false, true);

    private final TextView underlyingCodeView = new TextView(20, (byte) ' ', false, true);

    private final TextView commodityIdView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CommodityDefinitionMessage() {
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
     * Numerical identifier of the Underlying This
     *
     * @return the value
     */
    public int commodityCode() {
        return Codec.getShortLE(buffer, offset + COMMODITY_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Number of implicit decimals in the underlying
     *
     * @return the value
     */
    public int decimalInUnderlyingPrice() {
        return Codec.getShortLE(buffer, offset + DECIMAL_IN_UNDERLYING_PRICE_OFFSET) & 0xFFFF;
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
     * The price unit for the underlying
     *
     * @return the value, or null when the protocol declares none for {@link #underlyingPriceUnitRaw()}
     */
    public UnderlyingPriceUnit underlyingPriceUnit() {
        return UnderlyingPriceUnit.get(underlyingPriceUnitRaw());
    }

    /**
     * The price unit for the underlying
     *
     * @return the value as it was sent
     */
    public short underlyingPriceUnitRaw() {
        return (short) (buffer.getByte(offset + UNDERLYING_PRICE_UNIT_OFFSET) & 0xFF);
    }

    /**
     * Descriptive Name of the underlying
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView commodityName() {
        return commodityNameView.wrap(buffer, offset + COMMODITY_NAME_OFFSET);
    }

    /**
     * Nominal Value of the Commodity
     *
     * @return the value
     */
    public long nominalValue() {
        return Codec.getLongLE(buffer, offset + NOMINAL_VALUE_OFFSET);
    }

    /**
     * Underlying Code of the Commodity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingCode() {
        return underlyingCodeView.wrap(buffer, offset + UNDERLYING_CODE_OFFSET);
    }

    /**
     * Type of the underlying
     *
     * @return the value, or null when the protocol declares none for {@link #underlyingTypeRaw()}
     */
    public UnderlyingType underlyingType() {
        return UnderlyingType.get(underlyingTypeRaw());
    }

    /**
     * Type of the underlying
     *
     * @return the value as it was sent
     */
    public short underlyingTypeRaw() {
        return (short) (buffer.getByte(offset + UNDERLYING_TYPE_OFFSET) & 0xFF);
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
     * Commodity ID of the underlying
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView commodityId() {
        return commodityIdView.wrap(buffer, offset + COMMODITY_ID_OFFSET);
    }

    /**
     * Commodity ID of the underlying
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long commodityIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + COMMODITY_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("commodityCode=").append(commodityCode());
        builder.append(", decimalInUnderlyingPrice=").append(decimalInUnderlyingPrice());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", baseCurrency=").append(baseCurrency());
        UnderlyingPriceUnit underlyingPriceUnit = underlyingPriceUnit();
        if (underlyingPriceUnit == null) {
            builder.append(", underlyingPriceUnit=").append(underlyingPriceUnitRaw());
        }
        else {
            builder.append(", underlyingPriceUnit=").append(underlyingPriceUnit.name());
        }
        builder.append(", commodityName=").append(commodityName());
        builder.append(", nominalValue=").append(nominalValue());
        builder.append(", underlyingCode=").append(underlyingCode());
        UnderlyingType underlyingType = underlyingType();
        if (underlyingType == null) {
            builder.append(", underlyingType=").append(underlyingTypeRaw());
        }
        else {
            builder.append(", underlyingType=").append(underlyingType.name());
        }
        EffectiveTomorrow effectiveTomorrow = effectiveTomorrow();
        if (effectiveTomorrow == null) {
            builder.append(", effectiveTomorrow=").append(effectiveTomorrowRaw());
        }
        else {
            builder.append(", effectiveTomorrow=").append(effectiveTomorrow.name());
        }
        builder.append(", commodityId=").append(commodityId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
