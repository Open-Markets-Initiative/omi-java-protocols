package omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.enums.OfferDirection;
import omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.enums.OperationType;
import omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.types.Message;

/**
 * Represents the BestOfferMessage message from the Product17 protocol.
 *
 * <p>
 * Message sent by instrument when best offer changes in the electronic book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Offer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 4;

    /**
     * Where {@link #priceRate()} starts, from the message's start.
     */
    public static final int PRICE_RATE_OFFSET = 8;

    /**
     * The decimal places of {@link #priceRate()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_RATE_DECIMALS = 8;

    /**
     * Where {@link #offerDirection()} starts, from the message's start.
     */
    public static final int OFFER_DIRECTION_OFFSET = 16;

    /**
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 17;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestOfferMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Traded stocks
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Operation registry price
     *
     * @return the raw integer, the value times ten to the power of PRICE_RATE_DECIMALS
     */
    public long priceRate() {
        return Codec.getLongBE(buffer, offset + PRICE_RATE_OFFSET);
    }

    /**
     * C-Buy V-Sell
     *
     * @return the value, or null when the protocol declares none for {@link #offerDirectionRaw()}
     */
    public OfferDirection offerDirection() {
        return OfferDirection.get(offerDirectionRaw());
    }

    /**
     * C-Buy V-Sell
     *
     * @return the value as it was sent
     */
    public char offerDirectionRaw() {
        return (char) (buffer.getByte(offset + OFFER_DIRECTION_OFFSET) & 0xFF);
    }

    /**
     * See the table of Type of Operation Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #operationTypeRaw()}
     */
    public OperationType operationType() {
        return OperationType.get(operationTypeRaw());
    }

    /**
     * See the table of Type of Operation Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char operationTypeRaw() {
        return (char) (buffer.getByte(offset + OPERATION_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", volume=").append(volume());
        builder.append(", priceRate=").append(priceRate());
        OfferDirection offerDirection = offerDirection();
        if (offerDirection == null) {
            builder.append(", offerDirection=").append(offerDirectionRaw());
        }
        else {
            builder.append(", offerDirection=").append(offerDirection.name());
        }
        OperationType operationType = operationType();
        if (operationType == null) {
            builder.append(", operationType=").append(operationTypeRaw());
        }
        else {
            builder.append(", operationType=").append(operationType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
