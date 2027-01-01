package omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.Message;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.TextView;

/**
 * Represents the MarketTurnoverMessage message from the CombinedRefresh protocol.
 *
 * <p>
 * The Market Turnover message contains the total turnover (excluding overseas trades) for all securities on a given market segment for a given trading currency. When CurrencyCode is blank, the turnover represents the total for all trading currencies, expressed in HKD. Updates disseminated around every 2 seconds during trading hours.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketTurnoverMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Turnover Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #marketCode()} starts, from the message's start.
     */
    public static final int MARKET_CODE_OFFSET = 0;

    /**
     * Where {@link #currencyCode()} starts, from the message's start.
     */
    public static final int CURRENCY_CODE_OFFSET = 4;

    /**
     * Where {@link #turnover()} starts, from the message's start.
     */
    public static final int TURNOVER_OFFSET = 8;

    /**
     * The decimal places of {@link #turnover()}: its raw integer is the value times ten to this power.
     */
    public static final int TURNOVER_DECIMALS = 3;

    private final TextView marketCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView currencyCodeView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketTurnoverMessage() {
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
     * Market segment identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketCode() {
        return marketCodeView.wrap(buffer, offset + MARKET_CODE_OFFSET);
    }

    /**
     * Market segment identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketCodeRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_CODE_OFFSET) & 0xFFFFFFFFL);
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
     * Current turnover. 3 implied decimal places.
     *
     * @return the raw integer, the value times ten to the power of TURNOVER_DECIMALS
     */
    public long turnover() {
        return Codec.getLongLE(buffer, offset + TURNOVER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketCode=").append(marketCode());
        builder.append(", currencyCode=").append(currencyCode());
        builder.append(", turnover=").append(turnover());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
