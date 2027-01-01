package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_47.types.Message;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_47.types.TextView;

/**
 * Represents the CurrencyRateMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * The Currency Rate message provides the foreign exchange conversion rates between various foreign currencies and the Hong Kong dollar.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CurrencyRateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Currency Rate Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #currencyCode()} starts, from the message's start.
     */
    public static final int CURRENCY_CODE_OFFSET = 0;

    /**
     * Where {@link #currencyFactor()} starts, from the message's start.
     */
    public static final int CURRENCY_FACTOR_OFFSET = 4;

    /**
     * Where {@link #currencyRate()} starts, from the message's start.
     */
    public static final int CURRENCY_RATE_OFFSET = 8;

    /**
     * The decimal places of {@link #currencyRate()}: its raw integer is the value times ten to this power.
     */
    public static final int CURRENCY_RATE_DECIMALS = 4;

    private final TextView currencyCodeView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CurrencyRateMessage() {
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
     * Currency code of Index Turnover. Can be blank if not defined by third party index compilers.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currencyCode() {
        return currencyCodeView.wrap(buffer, offset + CURRENCY_CODE_OFFSET);
    }

    /**
     * Currency code of Index Turnover. Can be blank if not defined by third party index compilers.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_CODE_OFFSET);
    }

    /**
     * Currency factor conversion. A non-zero value n means all price fields for this security should be interpreted as a value equal to the price multiplied by 10^n.
     *
     * @return the value
     */
    public int currencyFactor() {
        return Codec.getShortLE(buffer, offset + CURRENCY_FACTOR_OFFSET) & 0xFFFF;
    }

    /**
     * Rate, expressed in HKD for one foreign currency unit. 4 decimals implied.
     *
     * @return the raw integer, the value times ten to the power of CURRENCY_RATE_DECIMALS
     */
    public long currencyRate() {
        return Codec.getIntLE(buffer, offset + CURRENCY_RATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("currencyCode=").append(currencyCode());
        builder.append(", currencyFactor=").append(currencyFactor());
        builder.append(", currencyRate=").append(currencyRate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
