package omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.messages.application;

import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.enums.CrossType;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.types.Codec;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.types.Message;

/**
 * Represents the CrossTradeMessage message from the TotalView protocol.
 *
 * <p>
 * The cross process has completed for a specific security
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cross Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 8;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 10;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 14;

    /**
     * Where {@link #crossPrice()} starts, from the message's start.
     */
    public static final int CROSS_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #crossPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CROSS_PRICE_DECIMALS = 4;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 22;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 26;

    /**
     * Where {@link #numberOfTrades()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TRADES_OFFSET = 27;

    /**
     * Where {@link #avdQuantity()} starts, from the message's start.
     */
    public static final int AVD_QUANTITY_OFFSET = 31;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossTradeMessage() {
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
     * Total number of shares in the order
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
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
     * The price at which the cross occurred
     *
     * @return the raw integer, the value times ten to the power of CROSS_PRICE_DECIMALS
     */
    public long crossPrice() {
        return Codec.getIntBE(buffer, offset + CROSS_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day unique match number of this execution
     *
     * @return the value
     */
    public long matchNumber() {
        return Codec.getIntBE(buffer, offset + MATCH_NUMBER_OFFSET) & 0xFFFFFFFFL;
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
     * Number of trades in the cross
     *
     * @return the value
     */
    public long numberOfTrades() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Shares matched in the cross with an auction volume discovery order per side
     *
     * @return the value
     */
    public long avdQuantity() {
        return Codec.getIntBE(buffer, offset + AVD_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", quantity=").append(quantity());
        builder.append(", orderBook=").append(orderBook());
        builder.append(", crossPrice=").append(crossPrice());
        builder.append(", matchNumber=").append(matchNumber());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        builder.append(", numberOfTrades=").append(numberOfTrades());
        builder.append(", avdQuantity=").append(avdQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
