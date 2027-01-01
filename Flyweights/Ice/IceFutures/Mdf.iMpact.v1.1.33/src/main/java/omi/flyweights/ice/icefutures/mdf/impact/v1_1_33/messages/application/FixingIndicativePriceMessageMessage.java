package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Message;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.TextView;

/**
 * Represents the FixingIndicativePriceMessageMessage message from the Mdf protocol.
 *
 * <p>
 * This message supports ICE Benchmark Administration’s (IBA) electronic Gold and Silver Auction and is disseminated at the end of the final auction when the final price is published
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FixingIndicativePriceMessageMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fixing Indicative Price Message Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #ibaCurrency()} starts, from the message's start.
     */
    public static final int IBA_CURRENCY_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 7;

    /**
     * Where {@link #priceInGram()} starts, from the message's start.
     */
    public static final int PRICE_IN_GRAM_OFFSET = 15;

    /**
     * Where {@link #numDecimalsPrice()} starts, from the message's start.
     */
    public static final int NUM_DECIMALS_PRICE_OFFSET = 23;

    /**
     * Where {@link #numDecimalsPriceInGram()} starts, from the message's start.
     */
    public static final int NUM_DECIMALS_PRICE_IN_GRAM_OFFSET = 24;

    private final TextView ibaCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FixingIndicativePriceMessageMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Currency Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ibaCurrency() {
        return ibaCurrencyView.wrap(buffer, offset + IBA_CURRENCY_OFFSET);
    }

    /**
     * Currency Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ibaCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + IBA_CURRENCY_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Auctioneers price in gram for the round in specified currency
     *
     * @return the value
     */
    public long priceInGram() {
        return Codec.getLongBE(buffer, offset + PRICE_IN_GRAM_OFFSET);
    }

    /**
     * Number of decimals to use for Prices
     *
     * @return the value
     */
    public byte numDecimalsPrice() {
        return buffer.getByte(offset + NUM_DECIMALS_PRICE_OFFSET);
    }

    /**
     * Number of decimals to use for PriceInGram
     *
     * @return the value
     */
    public byte numDecimalsPriceInGram() {
        return buffer.getByte(offset + NUM_DECIMALS_PRICE_IN_GRAM_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", ibaCurrency=").append(ibaCurrency());
        builder.append(", price=").append(price());
        builder.append(", priceInGram=").append(priceInGram());
        builder.append(", numDecimalsPrice=").append(numDecimalsPrice());
        builder.append(", numDecimalsPriceInGram=").append(numDecimalsPriceInGram());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
