package omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_1_g.messages.application;

import omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_1_g.enums.PositionChange;
import omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_1_g.types.Codec;
import omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_1_g.types.Flyweight;
import omi.flyweights.nyse.nyseequities.integratedfeed.xdp.v2_1_g.types.Message;

/**
 * Represents the ModifyOrderMessage message from the IntegratedFeed protocol.
 *
 * <p>
 * A Modify Order message is sent when the price or volume of an order is changed due to an event other than a cancel-replace, or full or partial execution. The content of the price and volume fields represent the new values after modification.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ModifyOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Modify Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 0;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 4;

    /**
     * Where {@link #symbolSeqNum()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 24;

    /**
     * Where {@link #positionChange()} starts, from the message's start.
     */
    public static final int POSITION_CHANGE_OFFSET = 28;

    /**
     * Where {@link #prevPriceParitySplits()} starts, from the message's start.
     */
    public static final int PREV_PRICE_PARITY_SPLITS_OFFSET = 29;

    /**
     * Where {@link #newPriceParitySplits()} starts, from the message's start.
     */
    public static final int NEW_PRICE_PARITY_SPLITS_OFFSET = 30;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ModifyOrderMessage() {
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
     * The nanosecond offset from the SourceTime
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this symbol for all products within this market. This ID cannot be used to cross reference a security between markets.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reserved for future use. Ignore any content. This usage will become standard across all products in future releases.
     *
     * @return the value
     */
    public long symbolSeqNum() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID assigned by the matching engine to this order . Can be used to match this message to the gateway Order Report.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * The order price. Use with the Price Scale from the symbol-mapping index.
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The order quantity in shares
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Currently defaulted to 0.
     *
     * @return the value, or null when the protocol declares none for {@link #positionChangeRaw()}
     */
    public PositionChange positionChange() {
        return PositionChange.get(positionChangeRaw());
    }

    /**
     * Currently defaulted to 0.
     *
     * @return the value as it was sent
     */
    public short positionChangeRaw() {
        return (short) (buffer.getByte(offset + POSITION_CHANGE_OFFSET) & 0xFF);
    }

    /**
     * Resulting number of splits at the previous price Defaulted to 0. Future use by NYSE only.
     *
     * @return the value
     */
    public short prevPriceParitySplits() {
        return (short) (buffer.getByte(offset + PREV_PRICE_PARITY_SPLITS_OFFSET) & 0xFF);
    }

    /**
     * Resulting number of splits at the new price. Defaulted to 0. Future use by NYSE only.
     *
     * @return the value
     */
    public short newPriceParitySplits() {
        return (short) (buffer.getByte(offset + NEW_PRICE_PARITY_SPLITS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTimeNs=").append(sourceTimeNs());
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNum=").append(symbolSeqNum());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        PositionChange positionChange = positionChange();
        if (positionChange == null) {
            builder.append(", positionChange=").append(positionChangeRaw());
        }
        else {
            builder.append(", positionChange=").append(positionChange.name());
        }
        builder.append(", prevPriceParitySplits=").append(prevPriceParitySplits());
        builder.append(", newPriceParitySplits=").append(newPriceParitySplits());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
