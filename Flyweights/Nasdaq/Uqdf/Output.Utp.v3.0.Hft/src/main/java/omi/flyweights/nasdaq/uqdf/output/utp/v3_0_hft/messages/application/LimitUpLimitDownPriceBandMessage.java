package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.messages.application;

import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.enums.LuldPriceBandIndicator;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.types.Codec;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.types.Flyweight;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.types.Message;
import omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.types.TextView;

/**
 * Represents the LimitUpLimitDownPriceBandMessage message from the Output protocol.
 *
 * <p>
 * LULD Price Band Message containing the Limit Up-Limit Down price bands for a NASDAQ-listed security
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LimitUpLimitDownPriceBandMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Limit Up Limit Down Price Band Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 0;

    /**
     * Where {@link #luldPriceBandIndicator()} starts, from the message's start.
     */
    public static final int LULD_PRICE_BAND_INDICATOR_OFFSET = 11;

    /**
     * Where {@link #luldPriceBandEffectiveTime()} starts, from the message's start.
     */
    public static final int LULD_PRICE_BAND_EFFECTIVE_TIME_OFFSET = 12;

    /**
     * Where {@link #limitDownPrice()} starts, from the message's start.
     */
    public static final int LIMIT_DOWN_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #limitDownPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_DOWN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #limitUpPrice()} starts, from the message's start.
     */
    public static final int LIMIT_UP_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #limitUpPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_UP_PRICE_DECIMALS = 6;

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LimitUpLimitDownPriceBandMessage() {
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
     * Security symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * LULD Price Band Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #luldPriceBandIndicatorRaw()}
     */
    public LuldPriceBandIndicator luldPriceBandIndicator() {
        return LuldPriceBandIndicator.get(luldPriceBandIndicatorRaw());
    }

    /**
     * LULD Price Band Indicator
     *
     * @return the value as it was sent
     */
    public char luldPriceBandIndicatorRaw() {
        return (char) (buffer.getByte(offset + LULD_PRICE_BAND_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * LULD Price Band Effective Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long luldPriceBandEffectiveTime() {
        return Codec.getLongBE(buffer, offset + LULD_PRICE_BAND_EFFECTIVE_TIME_OFFSET);
    }

    /**
     * Limit Down Price, 6 implied decimal places
     *
     * @return the raw integer, the value times ten to the power of LIMIT_DOWN_PRICE_DECIMALS
     */
    public long limitDownPrice() {
        return Codec.getLongBE(buffer, offset + LIMIT_DOWN_PRICE_OFFSET);
    }

    /**
     * Limit Up Price, 6 implied decimal places
     *
     * @return the raw integer, the value times ten to the power of LIMIT_UP_PRICE_DECIMALS
     */
    public long limitUpPrice() {
        return Codec.getLongBE(buffer, offset + LIMIT_UP_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolLong=").append(symbolLong());
        LuldPriceBandIndicator luldPriceBandIndicator = luldPriceBandIndicator();
        if (luldPriceBandIndicator == null) {
            builder.append(", luldPriceBandIndicator=").append(luldPriceBandIndicatorRaw());
        }
        else {
            builder.append(", luldPriceBandIndicator=").append(luldPriceBandIndicator.name());
        }
        builder.append(", luldPriceBandEffectiveTime=").append(luldPriceBandEffectiveTime());
        builder.append(", limitDownPrice=").append(Long.toUnsignedString(limitDownPrice()));
        builder.append(", limitUpPrice=").append(Long.toUnsignedString(limitUpPrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
