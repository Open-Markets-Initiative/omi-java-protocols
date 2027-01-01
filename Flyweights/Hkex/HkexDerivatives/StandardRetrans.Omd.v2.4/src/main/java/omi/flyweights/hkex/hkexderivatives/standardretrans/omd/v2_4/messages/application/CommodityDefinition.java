package omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.enums.CaCreated;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.enums.EffectiveTomorrow;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.enums.UnderlyingType;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.types.Message;
import omi.flyweights.hkex.hkexderivatives.standardretrans.omd.v2_4.types.TextView;

/**
 * Represents the CommodityDefinition message from the StandardRetrans protocol.
 *
 * <p>
 * Describes individual commodities available from the OMD-D system
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CommodityDefinition extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Commodity Definition";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 89;

    /**
     * Where {@link #commodityCode()} starts, from the message's start.
     */
    public static final int COMMODITY_CODE_OFFSET = 0;

    /**
     * Where {@link #commodityName()} starts, from the message's start.
     */
    public static final int COMMODITY_NAME_OFFSET = 4;

    /**
     * Where {@link #commodityId()} starts, from the message's start.
     */
    public static final int COMMODITY_ID_OFFSET = 44;

    /**
     * Where {@link #underlyingCode()} starts, from the message's start.
     */
    public static final int UNDERLYING_CODE_OFFSET = 50;

    /**
     * Where {@link #underlyingType()} starts, from the message's start.
     */
    public static final int UNDERLYING_TYPE_OFFSET = 70;

    /**
     * Where {@link #decimalInUnderlyingPrice()} starts, from the message's start.
     */
    public static final int DECIMAL_IN_UNDERLYING_PRICE_OFFSET = 71;

    /**
     * Where {@link #baseCurrency()} starts, from the message's start.
     */
    public static final int BASE_CURRENCY_OFFSET = 72;

    /**
     * Where {@link #underlyingSource()} starts, from the message's start.
     */
    public static final int UNDERLYING_SOURCE_OFFSET = 75;

    /**
     * Where {@link #caCreated()} starts, from the message's start.
     */
    public static final int CA_CREATED_OFFSET = 81;

    /**
     * Where {@link #effectiveTomorrow()} starts, from the message's start.
     */
    public static final int EFFECTIVE_TOMORROW_OFFSET = 82;

    private final TextView commodityNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView commodityIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView underlyingCodeView = new TextView(20, (byte) ' ', false, true);

    private final TextView baseCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView underlyingSourceView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CommodityDefinition() {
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
     * Numerical identifier of the Underlying
     *
     * @return the value
     */
    public long commodityCode() {
        return Codec.getIntLE(buffer, offset + COMMODITY_CODE_OFFSET) & 0xFFFFFFFFL;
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
    public char underlyingTypeRaw() {
        return (char) (buffer.getByte(offset + UNDERLYING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Number of implicit decimals in the underlying price
     *
     * @return the value
     */
    public short decimalInUnderlyingPrice() {
        return (short) (buffer.getByte(offset + DECIMAL_IN_UNDERLYING_PRICE_OFFSET) & 0xFF);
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
     * Underlying Code Reference source
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSource() {
        return underlyingSourceView.wrap(buffer, offset + UNDERLYING_SOURCE_OFFSET);
    }

    /**
     * Underlying Code Reference source
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingSourceRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UNDERLYING_SOURCE_OFFSET);
    }

    /**
     * Whether it is created by Capital Adjustment (CA) process
     *
     * @return the value, or null when the protocol declares none for {@link #caCreatedRaw()}
     */
    public CaCreated caCreated() {
        return CaCreated.get(caCreatedRaw());
    }

    /**
     * Whether it is created by Capital Adjustment (CA) process
     *
     * @return the value as it was sent
     */
    public char caCreatedRaw() {
        return (char) (buffer.getByte(offset + CA_CREATED_OFFSET) & 0xFF);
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
        builder.append("commodityCode=").append(commodityCode());
        builder.append(", commodityName=").append(commodityName());
        builder.append(", commodityId=").append(commodityId());
        builder.append(", underlyingCode=").append(underlyingCode());
        UnderlyingType underlyingType = underlyingType();
        if (underlyingType == null) {
            builder.append(", underlyingType=").append(underlyingTypeRaw());
        }
        else {
            builder.append(", underlyingType=").append(underlyingType.name());
        }
        builder.append(", decimalInUnderlyingPrice=").append(decimalInUnderlyingPrice());
        builder.append(", baseCurrency=").append(baseCurrency());
        builder.append(", underlyingSource=").append(underlyingSource());
        CaCreated caCreated = caCreated();
        if (caCreated == null) {
            builder.append(", caCreated=").append(caCreatedRaw());
        }
        else {
            builder.append(", caCreated=").append(caCreated.name());
        }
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
