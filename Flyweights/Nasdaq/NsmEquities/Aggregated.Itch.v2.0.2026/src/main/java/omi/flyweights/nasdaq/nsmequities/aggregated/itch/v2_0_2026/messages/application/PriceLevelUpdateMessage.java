package omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.messages.application;

import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.enums.MarketSide;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.types.Codec;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.types.Message;
import omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.types.TextView;

/**
 * Represents the PriceLevelUpdateMessage message from the Aggregated protocol.
 *
 * <p>
 * Disseminated whenever the aggregated position at a price level changes
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceLevelUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Level Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #marketSide()} starts, from the message's start.
     */
    public static final int MARKET_SIDE_OFFSET = 8;

    /**
     * Where {@link #participantShares()} starts, from the message's start.
     */
    public static final int PARTICIPANT_SHARES_OFFSET = 9;

    /**
     * Where {@link #aggregateShares()} starts, from the message's start.
     */
    public static final int AGGREGATE_SHARES_OFFSET = 13;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 17;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 29;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceLevelUpdateMessage() {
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
     * Nasdaq internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Denotes the side of the market associated with the price level update
     *
     * @return the value, or null when the protocol declares none for {@link #marketSideRaw()}
     */
    public MarketSide marketSide() {
        return MarketSide.get(marketSideRaw());
    }

    /**
     * Denotes the side of the market associated with the price level update
     *
     * @return the value as it was sent
     */
    public char marketSideRaw() {
        return (char) (buffer.getByte(offset + MARKET_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Reflects the current number of shares displayed by this participant at this price level
     *
     * @return the value
     */
    public long participantShares() {
        return Codec.getIntBE(buffer, offset + PARTICIPANT_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reflects the total number of shares displayed in the Nasdaq execution system for ALL participants at this price level
     *
     * @return the value
     */
    public long aggregateShares() {
        return Codec.getIntBE(buffer, offset + AGGREGATE_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the security symbol for the issue in the Nasdaq execution system
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the Nasdaq execution system
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Reflects the price associated with the update
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the market participant identifier for which the position message is being generated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Denotes the market participant identifier for which the position message is being generated
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        MarketSide marketSide = marketSide();
        if (marketSide == null) {
            builder.append(", marketSide=").append(marketSideRaw());
        }
        else {
            builder.append(", marketSide=").append(marketSide.name());
        }
        builder.append(", participantShares=").append(participantShares());
        builder.append(", aggregateShares=").append(aggregateShares());
        builder.append(", stock=").append(stock());
        builder.append(", price=").append(price());
        builder.append(", mpid=").append(mpid());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
