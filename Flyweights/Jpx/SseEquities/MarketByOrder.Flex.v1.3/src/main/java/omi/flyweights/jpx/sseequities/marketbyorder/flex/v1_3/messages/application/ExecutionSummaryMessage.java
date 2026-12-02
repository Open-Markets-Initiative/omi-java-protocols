package omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_3.messages.application;

import omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_3.enums.PriceDirection;
import omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_3.enums.TriggeredSide;
import omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_3.types.Codec;
import omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_3.types.Flyweight;
import omi.flyweights.jpx.sseequities.marketbyorder.flex.v1_3.types.Message;

/**
 * Represents the ExecutionSummaryMessage message from the MarketByOrder protocol.
 *
 * <p>
 * Provides summary information about execution. Delivered when an execution occurs.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * Where {@link #timeMicroseconds()} starts, from the message's start.
     */
    public static final int TIME_MICROSECONDS_OFFSET = 0;

    /**
     * Where {@link #triggeredSide()} starts, from the message's start.
     */
    public static final int TRIGGERED_SIDE_OFFSET = 4;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 5;

    /**
     * Where {@link #totalInvalidation()} starts, from the message's start.
     */
    public static final int TOTAL_INVALIDATION_OFFSET = 11;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 4;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 25;

    /**
     * Where {@link #bestOffer()} starts, from the message's start.
     */
    public static final int BEST_OFFER_OFFSET = 29;

    /**
     * The decimal places of {@link #bestOffer()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_OFFER_DECIMALS = 4;

    /**
     * Where {@link #bestBid()} starts, from the message's start.
     */
    public static final int BEST_BID_OFFSET = 37;

    /**
     * The decimal places of {@link #bestBid()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_DECIMALS = 4;

    /**
     * Where {@link #priceDirection()} starts, from the message's start.
     */
    public static final int PRICE_DIRECTION_OFFSET = 45;

    /**
     * Where {@link #stqReferencePrice()} starts, from the message's start.
     */
    public static final int STQ_REFERENCE_PRICE_OFFSET = 46;

    /**
     * The decimal places of {@link #stqReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STQ_REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionSummaryMessage() {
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
     * Time to the nearest microsecond
     *
     * @return the value
     */
    public long timeMicroseconds() {
        return Codec.getIntBE(buffer, offset + TIME_MICROSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the side whose order triggered the execution
     *
     * @return the value, or null when the protocol declares none for {@link #triggeredSideRaw()}
     */
    public TriggeredSide triggeredSide() {
        return TriggeredSide.get(triggeredSideRaw());
    }

    /**
     * Indicates the side whose order triggered the execution
     *
     * @return the value as it was sent
     */
    public char triggeredSideRaw() {
        return (char) (buffer.getByte(offset + TRIGGERED_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Total volume of executed orders in number of shares
     *
     * @return the value
     */
    public long totalVolume() {
        return Codec.getUnsignedBE(buffer, offset + TOTAL_VOLUME_OFFSET, 6);
    }

    /**
     * Total volume of invalidated orders in number of shares
     *
     * @return the value
     */
    public long totalInvalidation() {
        return Codec.getUnsignedBE(buffer, offset + TOTAL_INVALIDATION_OFFSET, 6);
    }

    /**
     * Last price at the time the execution was processed
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Identifier assigned per issue on an execution basis, unique and sequential each business day
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getIntBE(buffer, offset + MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best offer at the time the execution processing finishes; set to 0 at market close
     *
     * @return the raw integer, the value times ten to the power of BEST_OFFER_DECIMALS
     */
    public long bestOffer() {
        return Codec.getLongBE(buffer, offset + BEST_OFFER_OFFSET);
    }

    /**
     * Best bid at the time the execution processing finishes; set to 0 at market close
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_DECIMALS
     */
    public long bestBid() {
        return Codec.getLongBE(buffer, offset + BEST_BID_OFFSET);
    }

    /**
     * Price change compared to the most recent price
     *
     * @return the value, or null when the protocol declares none for {@link #priceDirectionRaw()}
     */
    public PriceDirection priceDirection() {
        return PriceDirection.get(priceDirectionRaw());
    }

    /**
     * Price change compared to the most recent price
     *
     * @return the value as it was sent
     */
    public short priceDirectionRaw() {
        return (short) (buffer.getByte(offset + PRICE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Reference execution price of Sequential Trade Quote when that execution occurs; otherwise set to 0
     *
     * @return the raw integer, the value times ten to the power of STQ_REFERENCE_PRICE_DECIMALS
     */
    public long stqReferencePrice() {
        return Codec.getLongBE(buffer, offset + STQ_REFERENCE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeMicroseconds=").append(timeMicroseconds());
        TriggeredSide triggeredSide = triggeredSide();
        if (triggeredSide == null) {
            builder.append(", triggeredSide=").append(triggeredSideRaw());
        }
        else {
            builder.append(", triggeredSide=").append(triggeredSide.name());
        }
        builder.append(", totalVolume=").append(totalVolume());
        builder.append(", totalInvalidation=").append(totalInvalidation());
        builder.append(", lastPrice=").append(Long.toUnsignedString(lastPrice()));
        builder.append(", matchId=").append(matchId());
        builder.append(", bestOffer=").append(Long.toUnsignedString(bestOffer()));
        builder.append(", bestBid=").append(Long.toUnsignedString(bestBid()));
        PriceDirection priceDirection = priceDirection();
        if (priceDirection == null) {
            builder.append(", priceDirection=").append(priceDirectionRaw());
        }
        else {
            builder.append(", priceDirection=").append(priceDirection.name());
        }
        builder.append(", stqReferencePrice=").append(Long.toUnsignedString(stqReferencePrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
