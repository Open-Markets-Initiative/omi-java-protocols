package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.AuctionType;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.ImbalanceDirection;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.TextView;

/**
 * Represents the AuctionInfoMessage message from the RealTime protocol.
 *
 * <p>
 * Indicative auction information for an instrument; the document labels the message type Indicative Auction Info.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionInfoMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Info Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #pairedQuantity()} starts, from the message's start.
     */
    public static final int PAIRED_QUANTITY_OFFSET = 4;

    /**
     * Where {@link #imbalanceQuantity()} starts, from the message's start.
     */
    public static final int IMBALANCE_QUANTITY_OFFSET = 8;

    /**
     * Where {@link #imbalanceDirection()} starts, from the message's start.
     */
    public static final int IMBALANCE_DIRECTION_OFFSET = 12;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 13;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 29;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionInfoMessage() {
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
     * Nanoseconds offset from the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity that will be matched at the indicative price.
     *
     * @return the value
     */
    public long pairedQuantity() {
        return Codec.getIntLE(buffer, offset + PAIRED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity that is eligible to be matched at the indicative price but will not be matched.
     *
     * @return the value
     */
    public long imbalanceQuantity() {
        return Codec.getIntLE(buffer, offset + IMBALANCE_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Direction of the imbalance.
     *
     * @return the value, or null when the protocol declares none for {@link #imbalanceDirectionRaw()}
     */
    public ImbalanceDirection imbalanceDirection() {
        return ImbalanceDirection.get(imbalanceDirectionRaw());
    }

    /**
     * Direction of the imbalance.
     *
     * @return the value as it was sent
     */
    public char imbalanceDirectionRaw() {
        return (char) (buffer.getByte(offset + IMBALANCE_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * Instrument's symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Limit price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Type of auction.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * Type of auction.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", pairedQuantity=").append(pairedQuantity());
        builder.append(", imbalanceQuantity=").append(imbalanceQuantity());
        ImbalanceDirection imbalanceDirection = imbalanceDirection();
        if (imbalanceDirection == null) {
            builder.append(", imbalanceDirection=").append(imbalanceDirectionRaw());
        }
        else {
            builder.append(", imbalanceDirection=").append(imbalanceDirection.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", price=").append(price());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
