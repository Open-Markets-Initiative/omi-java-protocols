package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_45.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_45.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_45.types.Message;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_45.types.TextView;

/**
 * Represents the MarketDefinitionMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * The Market Definition message is generated at the start of the business day for each market segment.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #marketCode()} starts, from the message's start.
     */
    public static final int MARKET_CODE_OFFSET = 0;

    /**
     * Where {@link #marketName()} starts, from the message's start.
     */
    public static final int MARKET_NAME_OFFSET = 4;

    /**
     * Where {@link #currencyCode()} starts, from the message's start.
     */
    public static final int CURRENCY_CODE_OFFSET = 29;

    /**
     * Where {@link #numberOfSecurities()} starts, from the message's start.
     */
    public static final int NUMBER_OF_SECURITIES_OFFSET = 32;

    private final TextView marketCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView marketNameView = new TextView(25, (byte) ' ', false, true);

    private final TextView currencyCodeView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDefinitionMessage() {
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
     * Market segment name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketName() {
        return marketNameView.wrap(buffer, offset + MARKET_NAME_OFFSET);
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
     * Number of securities within the market segment.
     *
     * @return the value
     */
    public long numberOfSecurities() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_SECURITIES_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketCode=").append(marketCode());
        builder.append(", marketName=").append(marketName());
        builder.append(", currencyCode=").append(currencyCode());
        builder.append(", numberOfSecurities=").append(numberOfSecurities());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
