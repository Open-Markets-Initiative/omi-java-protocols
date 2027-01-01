package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_15.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_15.enums.MarketCenter;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_15.enums.RetailPriceImprovement;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_15.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_15.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_15.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_15.types.TextView;

/**
 * Represents the RpiMessage message from the MulticastOneEquities protocol.
 *
 * <p>
 * The Retail Price Improvement (RPI) message is a retail liquidity indicator that includes symbol and side, but not price and size.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RpiMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rpi Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #marketCenter()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_OFFSET = 16;

    /**
     * Where {@link #retailPriceImprovement()} starts, from the message's start.
     */
    public static final int RETAIL_PRICE_IMPROVEMENT_OFFSET = 17;

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RpiMessage() {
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
     * Timestamp of when the Market Status changed for the specified Market Center. Encoded as the number of nanoseconds since midnight (effective 11/02/26, since epoch).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * * = All Cboe Markets for this feed Y=BYX Z=BZX A=EDGA X=EDGX
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterRaw()}
     */
    public MarketCenter marketCenter() {
        return MarketCenter.get(marketCenterRaw());
    }

    /**
     * * = All Cboe Markets for this feed Y=BYX Z=BZX A=EDGA X=EDGX
     *
     * @return the value as it was sent
     */
    public char marketCenterRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_OFFSET) & 0xFF);
    }

    /**
     * B=Buy Side RPI S=Sell Side RPI A=Buy &amp; Sell RPI N=No RPI
     *
     * @return the value, or null when the protocol declares none for {@link #retailPriceImprovementRaw()}
     */
    public RetailPriceImprovement retailPriceImprovement() {
        return RetailPriceImprovement.get(retailPriceImprovementRaw());
    }

    /**
     * B=Buy Side RPI S=Sell Side RPI A=Buy &amp; Sell RPI N=No RPI
     *
     * @return the value as it was sent
     */
    public char retailPriceImprovementRaw() {
        return (char) (buffer.getByte(offset + RETAIL_PRICE_IMPROVEMENT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        MarketCenter marketCenter = marketCenter();
        if (marketCenter == null) {
            builder.append(", marketCenter=").append(marketCenterRaw());
        }
        else {
            builder.append(", marketCenter=").append(marketCenter.name());
        }
        RetailPriceImprovement retailPriceImprovement = retailPriceImprovement();
        if (retailPriceImprovement == null) {
            builder.append(", retailPriceImprovement=").append(retailPriceImprovementRaw());
        }
        else {
            builder.append(", retailPriceImprovement=").append(retailPriceImprovement.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
