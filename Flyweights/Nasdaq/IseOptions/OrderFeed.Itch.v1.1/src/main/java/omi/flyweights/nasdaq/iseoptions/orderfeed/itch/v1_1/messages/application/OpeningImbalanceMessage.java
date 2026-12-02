package omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.messages.application;

import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.enums.ImbalanceDirection;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Codec;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Flyweight;
import omi.flyweights.nasdaq.iseoptions.orderfeed.itch.v1_1.types.Message;

/**
 * Represents the OpeningImbalanceMessage message from the OrderFeed protocol.
 *
 * <p>
 * Nasdaq disseminates Opening Imbalance information at regular intervals in the time leading up to the Nasdaq Opening Auction events.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpeningImbalanceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Opening Imbalance Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 6;

    /**
     * Where {@link #pairedContracts()} starts, from the message's start.
     */
    public static final int PAIRED_CONTRACTS_OFFSET = 10;

    /**
     * Where {@link #imbalanceDirection()} starts, from the message's start.
     */
    public static final int IMBALANCE_DIRECTION_OFFSET = 14;

    /**
     * Where {@link #imbalancePrice()} starts, from the message's start.
     */
    public static final int IMBALANCE_PRICE_OFFSET = 15;

    /**
     * The decimal places of {@link #imbalancePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int IMBALANCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #imbalanceVolume()} starts, from the message's start.
     */
    public static final int IMBALANCE_VOLUME_OFFSET = 19;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpeningImbalanceMessage() {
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
     * The time, expressed as the number of nanoseconds after midnight.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsignedBE(buffer, offset + TIMESTAMP_OFFSET, 6);
    }

    /**
     * Option ID for this option, assigned daily, valid for trading day.
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total number of contracts that are eligible to be matched at the Current Reference Price.
     *
     * @return the value
     */
    public long pairedContracts() {
        return Codec.getIntBE(buffer, offset + PAIRED_CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the market side of the imbalance
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceDirectionRaw()}
     */
    public ImbalanceDirection imbalanceDirection() {
        return ImbalanceDirection.get(imbalanceDirectionRaw());
    }

    /**
     * Indicates the market side of the imbalance
     *
     * @return the value as it was sent
     */
    public char imbalanceDirectionRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * The imbalance price in fixed point format with 6 whole number places followed by 4 decimal digits.
     *
     * @return the raw integer, the value times ten to the power of IMBALANCE_PRICE_DECIMALS
     */
    public long imbalancePrice() {
        return Codec.getIntBE(buffer, offset + IMBALANCE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The imbalance volume.
     *
     * @return the value
     */
    public long imbalanceVolume() {
        return Codec.getIntBE(buffer, offset + IMBALANCE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", optionId=").append(optionId());
        builder.append(", pairedContracts=").append(pairedContracts());
        ImbalanceDirection imbalanceDirection = imbalanceDirection();
        if (imbalanceDirection == null) {
            builder.append(", imbalanceDirection=").append(imbalanceDirectionRaw());
        }
        else {
            builder.append(", imbalanceDirection=").append(imbalanceDirection.name());
        }
        builder.append(", imbalancePrice=").append(imbalancePrice());
        builder.append(", imbalanceVolume=").append(imbalanceVolume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
