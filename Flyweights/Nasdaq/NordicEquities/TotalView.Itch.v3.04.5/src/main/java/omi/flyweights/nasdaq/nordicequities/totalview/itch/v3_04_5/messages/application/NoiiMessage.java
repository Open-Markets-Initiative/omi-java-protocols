package omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.messages.application;

import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.enums.CrossType;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.enums.ImbalanceDirection;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.types.Codec;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_5.types.Message;

/**
 * Represents the NoiiMessage message from the TotalView protocol.
 *
 * <p>
 * Net order imbalance indicator disseminated during a cross auction
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NoiiMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Noii Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 60;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 8;

    /**
     * Where {@link #pairedQuantity()} starts, from the message's start.
     */
    public static final int PAIRED_QUANTITY_OFFSET = 10;

    /**
     * Where {@link #imbalanceQuantity()} starts, from the message's start.
     */
    public static final int IMBALANCE_QUANTITY_OFFSET = 18;

    /**
     * Where {@link #imbalanceDirection()} starts, from the message's start.
     */
    public static final int IMBALANCE_DIRECTION_OFFSET = 26;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 27;

    /**
     * Where {@link #equilibriumPrice()} starts, from the message's start.
     */
    public static final int EQUILIBRIUM_PRICE_OFFSET = 31;

    /**
     * The decimal places of {@link #equilibriumPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EQUILIBRIUM_PRICE_DECIMALS = 4;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 35;

    /**
     * Where {@link #bestBidPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_PRICE_OFFSET = 36;

    /**
     * The decimal places of {@link #bestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestBidQuantity()} starts, from the message's start.
     */
    public static final int BEST_BID_QUANTITY_OFFSET = 40;

    /**
     * Where {@link #bestAskPrice()} starts, from the message's start.
     */
    public static final int BEST_ASK_PRICE_OFFSET = 48;

    /**
     * The decimal places of {@link #bestAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_ASK_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestAskQuantity()} starts, from the message's start.
     */
    public static final int BEST_ASK_QUANTITY_OFFSET = 52;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NoiiMessage() {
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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Nasdaq Nordic internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Shares eligible to match at the reference price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long pairedQuantity() {
        return Codec.getLongBE(buffer, offset + PAIRED_QUANTITY_OFFSET);
    }

    /**
     * Shares not paired at the reference price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long imbalanceQuantity() {
        return Codec.getLongBE(buffer, offset + IMBALANCE_QUANTITY_OFFSET);
    }

    /**
     * The market side of the order imbalance
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceDirectionRaw()}
     */
    public ImbalanceDirection imbalanceDirection() {
        return ImbalanceDirection.get(imbalanceDirectionRaw());
    }

    /**
     * The market side of the order imbalance
     *
     * @return the value as it was sent
     */
    public char imbalanceDirectionRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Order book id
     *
     * @return the value
     */
    public long orderBook() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Equilibrium price if the order book is crossed
     *
     * @return the raw integer, the value times ten to the power of EQUILIBRIUM_PRICE_DECIMALS
     */
    public long equilibriumPrice() {
        return Codec.getIntBE(buffer, offset + EQUILIBRIUM_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The cross session the message is generated for
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * The cross session the message is generated for
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Best bid price, or zero if the book is crossed
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_PRICE_DECIMALS
     */
    public long bestBidPrice() {
        return Codec.getIntBE(buffer, offset + BEST_BID_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bid volume at top of book
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestBidQuantity() {
        return Codec.getLongBE(buffer, offset + BEST_BID_QUANTITY_OFFSET);
    }

    /**
     * Best ask price, or zero if the book is crossed
     *
     * @return the raw integer, the value times ten to the power of BEST_ASK_PRICE_DECIMALS
     */
    public long bestAskPrice() {
        return Codec.getIntBE(buffer, offset + BEST_ASK_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ask volume at top of book
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestAskQuantity() {
        return Codec.getLongBE(buffer, offset + BEST_ASK_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", pairedQuantity=").append(Long.toUnsignedString(pairedQuantity()));
        builder.append(", imbalanceQuantity=").append(Long.toUnsignedString(imbalanceQuantity()));
        ImbalanceDirection imbalanceDirection = imbalanceDirection();
        if (imbalanceDirection == null) {
            builder.append(", imbalanceDirection=").append(imbalanceDirectionRaw());
        }
        else {
            builder.append(", imbalanceDirection=").append(imbalanceDirection.name());
        }
        builder.append(", orderBook=").append(orderBook());
        builder.append(", equilibriumPrice=").append(equilibriumPrice());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        builder.append(", bestBidPrice=").append(bestBidPrice());
        builder.append(", bestBidQuantity=").append(Long.toUnsignedString(bestBidQuantity()));
        builder.append(", bestAskPrice=").append(bestAskPrice());
        builder.append(", bestAskQuantity=").append(Long.toUnsignedString(bestAskQuantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
