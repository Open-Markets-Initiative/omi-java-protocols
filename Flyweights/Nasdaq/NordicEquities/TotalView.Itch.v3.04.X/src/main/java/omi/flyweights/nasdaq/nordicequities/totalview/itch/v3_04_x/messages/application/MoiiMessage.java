package omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.messages.application;

import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.enums.CrossLevel;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.enums.CrossType;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.types.Codec;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.types.Message;

/**
 * Represents the MoiiMessage message from the TotalView protocol.
 *
 * <p>
 * Auction on demand order imbalance indicator
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MoiiMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Moii Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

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
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 18;

    /**
     * Where {@link #equilibriumPrice()} starts, from the message's start.
     */
    public static final int EQUILIBRIUM_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #equilibriumPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EQUILIBRIUM_PRICE_DECIMALS = 4;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 26;

    /**
     * Where {@link #crossLevel()} starts, from the message's start.
     */
    public static final int CROSS_LEVEL_OFFSET = 27;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MoiiMessage() {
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
     * The level the cross is being generated for
     *
     * @return the value, or null when the protocol declares none for {@link #crossLevelRaw()}
     */
    public CrossLevel crossLevel() {
        return CrossLevel.get(crossLevelRaw());
    }

    /**
     * The level the cross is being generated for
     *
     * @return the value as it was sent
     */
    public char crossLevelRaw() {
        return (char) (buffer.getByte(offset + CROSS_LEVEL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", pairedQuantity=").append(Long.toUnsignedString(pairedQuantity()));
        builder.append(", orderBook=").append(orderBook());
        builder.append(", equilibriumPrice=").append(equilibriumPrice());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        CrossLevel crossLevel = crossLevel();
        if (crossLevel == null) {
            builder.append(", crossLevel=").append(crossLevelRaw());
        }
        else {
            builder.append(", crossLevel=").append(crossLevel.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
