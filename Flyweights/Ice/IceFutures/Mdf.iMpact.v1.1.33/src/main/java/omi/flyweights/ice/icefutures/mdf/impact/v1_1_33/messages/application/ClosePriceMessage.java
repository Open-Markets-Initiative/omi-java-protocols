package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Message;

/**
 * Represents the ClosePriceMessage message from the Mdf protocol.
 *
 * <p>
 * Currently IFLX, IFLL and IFLO supports a close price published thru the iMpact Price feed and WebICE when the market closes. For IFLL and IFLO, the close price is an anchor price per market at the time market closes. For IFLX, it is merely a copy of the markets’ settlement price. Beginning 22 February 2016 ICE will no longer publish a close price on the front end systems for IFLX. All exchange web reports will display close price as Last traded price per market, as we do for IFUS Ags. IFLL and IFLO will continue to publish close price as it does today.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClosePriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Close Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #closePrice()} starts, from the message's start.
     */
    public static final int CLOSE_PRICE_OFFSET = 4;

    /**
     * Where {@link #messageDateTime()} starts, from the message's start.
     */
    public static final int MESSAGE_DATE_TIME_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClosePriceMessage() {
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
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long closePrice() {
        return Codec.getLongBE(buffer, offset + CLOSE_PRICE_OFFSET);
    }

    /**
     * Date time the trade was investigated
     *
     * @return the value
     */
    public long messageDateTime() {
        return Codec.getLongBE(buffer, offset + MESSAGE_DATE_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", closePrice=").append(closePrice());
        builder.append(", messageDateTime=").append(messageDateTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
