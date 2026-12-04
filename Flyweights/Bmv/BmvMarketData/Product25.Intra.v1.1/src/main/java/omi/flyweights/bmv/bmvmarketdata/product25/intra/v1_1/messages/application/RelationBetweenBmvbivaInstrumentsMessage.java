package omi.flyweights.bmv.bmvmarketdata.product25.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product25.intra.v1_1.enums.TypeOfTrading;
import omi.flyweights.bmv.bmvmarketdata.product25.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product25.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product25.intra.v1_1.types.Message;

/**
 * Represents the RelationBetweenBmvbivaInstrumentsMessage message from the Product25 protocol.
 *
 * <p>
 * Relation between identifiers of instruments between BIVA and BMV.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RelationBetweenBmvbivaInstrumentsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Relation Between Bmvbiva Instruments Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #numberOfTheBmvInstrument()} starts, from the message's start.
     */
    public static final int NUMBER_OF_THE_BMV_INSTRUMENT_OFFSET = 0;

    /**
     * Where {@link #bivaInstrument()} starts, from the message's start.
     */
    public static final int BIVA_INSTRUMENT_OFFSET = 4;

    /**
     * Where {@link #typeOfTrading()} starts, from the message's start.
     */
    public static final int TYPE_OF_TRADING_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RelationBetweenBmvbivaInstrumentsMessage() {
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
     * Sole code throughout the life of the instrument at BMV
     *
     * @return the value
     */
    public int numberOfTheBmvInstrument() {
        return Codec.getIntBE(buffer, offset + NUMBER_OF_THE_BMV_INSTRUMENT_OFFSET);
    }

    /**
     * Code of the instrument at BIVA
     *
     * @return the value
     */
    public int bivaInstrument() {
        return Codec.getIntBE(buffer, offset + BIVA_INSTRUMENT_OFFSET);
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
        builder.append("numberOfTheBmvInstrument=").append(numberOfTheBmvInstrument());
        builder.append(", bivaInstrument=").append(bivaInstrument());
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
