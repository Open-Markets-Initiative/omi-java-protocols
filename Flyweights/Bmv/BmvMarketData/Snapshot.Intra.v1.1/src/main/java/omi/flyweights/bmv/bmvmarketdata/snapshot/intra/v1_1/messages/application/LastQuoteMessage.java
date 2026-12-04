package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.DirectionOfTheBid;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Origin;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.TypeOfTrading;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Represents the LastQuoteMessage message from the Snapshot protocol.
 *
 * <p>
 * Message sent by instrument when the best bid is modified in the electronic book by the Origin Exchange; denotes the side that is modified, the sale or the purchase.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LastQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Last Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 4;

    /**
     * Where {@link #volumeLong()} starts, from the message's start.
     */
    public static final int VOLUME_LONG_OFFSET = 5;

    /**
     * Where {@link #priceRate()} starts, from the message's start.
     */
    public static final int PRICE_RATE_OFFSET = 13;

    /**
     * The decimal places of {@link #priceRate()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_RATE_DECIMALS = 8;

    /**
     * Where {@link #directionOfTheBid()} starts, from the message's start.
     */
    public static final int DIRECTION_OF_THE_BID_OFFSET = 21;

    /**
     * Where {@link #typeOfTrading()} starts, from the message's start.
     */
    public static final int TYPE_OF_TRADING_OFFSET = 22;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LastQuoteMessage() {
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
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * Origin of the message: M (BMV), I (BIVA), A (Both)
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Traded volume
     *
     * @return the value
     */
    public long volumeLong() {
        return Codec.getLongBE(buffer, offset + VOLUME_LONG_OFFSET);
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
     * C- Purchase V-Sale
     *
     * @return the value, or null when the protocol declares none for {@link #directionOfTheBidRaw()}
     */
    public DirectionOfTheBid directionOfTheBid() {
        return DirectionOfTheBid.get(directionOfTheBidRaw());
    }

    /**
     * C- Purchase V-Sale
     *
     * @return the value as it was sent
     */
    public char directionOfTheBidRaw() {
        return (char) (buffer.getByte(offset + DIRECTION_OF_THE_BID_OFFSET) & 0xFF);
    }

    /**
     * See Catalogue of Type of BIVA operations on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfTradingRaw()}
     */
    public TypeOfTrading typeOfTrading() {
        return TypeOfTrading.get(typeOfTradingRaw());
    }

    /**
     * See Catalogue of Type of BIVA operations on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char typeOfTradingRaw() {
        return (char) (buffer.getByte(offset + TYPE_OF_TRADING_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        builder.append(", volumeLong=").append(volumeLong());
        builder.append(", priceRate=").append(priceRate());
        DirectionOfTheBid directionOfTheBid = directionOfTheBid();
        if (directionOfTheBid == null) {
            builder.append(", directionOfTheBid=").append(directionOfTheBidRaw());
        }
        else {
            builder.append(", directionOfTheBid=").append(directionOfTheBid.name());
        }
        TypeOfTrading typeOfTrading = typeOfTrading();
        if (typeOfTrading == null) {
            builder.append(", typeOfTrading=").append(typeOfTradingRaw());
        }
        else {
            builder.append(", typeOfTrading=").append(typeOfTrading.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
