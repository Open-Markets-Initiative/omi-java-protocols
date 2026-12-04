package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums.MarketCenter;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums.OpenCloseIndicator;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.TextView;

/**
 * Represents the ExpandedOpeningClosingPriceMessage message from the MulticastOneEquities protocol.
 *
 * <p>
 * The Expanded Opening/Closing Price message is identical to the Opening/Closing Price message described previously, except for the length of the Symbol field which is expanded from 8 to 14. Canada Only.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExpandedOpeningClosingPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Expanded Opening Closing Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 8;

    /**
     * Where {@link #marketCenter()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_OFFSET = 22;

    /**
     * Where {@link #openCloseIndicator()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_INDICATOR_OFFSET = 23;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 24;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    private final TextView symbolLongView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExpandedOpeningClosingPriceMessage() {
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
     * Timestamp of when the Market Status changed for the specified Market Center. Encoded as the number of nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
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
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * All Cboe Markets for this feed
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterRaw()}
     */
    public MarketCenter marketCenter() {
        return MarketCenter.get(marketCenterRaw());
    }

    /**
     * All Cboe Markets for this feed
     *
     * @return the value as it was sent
     */
    public char marketCenterRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_OFFSET) & 0xFF);
    }

    /**
     * Open/Close indicator
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseIndicatorRaw()}
     */
    public OpenCloseIndicator openCloseIndicator() {
        return OpenCloseIndicator.get(openCloseIndicatorRaw());
    }

    /**
     * Open/Close indicator
     *
     * @return the value as it was sent
     */
    public char openCloseIndicatorRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Opening/Closing Price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public long priceLong() {
        return Codec.getLongLE(buffer, offset + PRICE_LONG_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", symbolLong=").append(symbolLong());
        MarketCenter marketCenter = marketCenter();
        if (marketCenter == null) {
            builder.append(", marketCenter=").append(marketCenterRaw());
        }
        else {
            builder.append(", marketCenter=").append(marketCenter.name());
        }
        OpenCloseIndicator openCloseIndicator = openCloseIndicator();
        if (openCloseIndicator == null) {
            builder.append(", openCloseIndicator=").append(openCloseIndicatorRaw());
        }
        else {
            builder.append(", openCloseIndicator=").append(openCloseIndicator.name());
        }
        builder.append(", priceLong=").append(Long.toUnsignedString(priceLong()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
