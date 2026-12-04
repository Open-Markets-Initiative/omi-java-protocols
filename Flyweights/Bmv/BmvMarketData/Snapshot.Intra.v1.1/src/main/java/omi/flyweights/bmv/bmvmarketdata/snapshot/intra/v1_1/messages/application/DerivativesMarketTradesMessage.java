package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.ConcertationType;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.LegType;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.OperationType;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Represents the DerivativesMarketTradesMessage message from the Snapshot protocol.
 *
 * <p>
 * Contains information on any MexDer accepted transaction.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DerivativesMarketTradesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Derivatives Market Trades Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 4;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 12;

    /**
     * Where {@link #priceRate()} starts, from the message's start.
     */
    public static final int PRICE_RATE_OFFSET = 16;

    /**
     * The decimal places of {@link #priceRate()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_RATE_DECIMALS = 8;

    /**
     * Where {@link #concertationType()} starts, from the message's start.
     */
    public static final int CONCERTATION_TYPE_OFFSET = 24;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 25;

    /**
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 29;

    /**
     * Where {@link #amount()} starts, from the message's start.
     */
    public static final int AMOUNT_OFFSET = 30;

    /**
     * The decimal places of {@link #amount()}: its raw integer is the value times ten to this power.
     */
    public static final int AMOUNT_DECIMALS = 8;

    /**
     * Where {@link #parentTradeNumber()} starts, from the message's start.
     */
    public static final int PARENT_TRADE_NUMBER_OFFSET = 38;

    /**
     * Where {@link #legType()} starts, from the message's start.
     */
    public static final int LEG_TYPE_OFFSET = 42;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DerivativesMarketTradesMessage() {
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
     * Time the operation was carried out
     *
     * @return the value
     */
    public long tradeTime() {
        return Codec.getLongBE(buffer, offset + TRADE_TIME_OFFSET);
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
     * See the table of Concertation Type Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #concertationTypeRaw()}
     */
    public ConcertationType concertationType() {
        return ConcertationType.get(concertationTypeRaw());
    }

    /**
     * See the table of Concertation Type Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char concertationTypeRaw() {
        return (char) (buffer.getByte(offset + CONCERTATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Stamp number by instrument
     *
     * @return the value
     */
    public int tradeNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_NUMBER_OFFSET);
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

    /**
     * Amount
     *
     * @return the raw integer, the value times ten to the power of AMOUNT_DECIMALS
     */
    public long amount() {
        return Codec.getLongBE(buffer, offset + AMOUNT_OFFSET);
    }

    /**
     * Will only contain a value if and only if is about a strategy leg.
     *
     * @return the value
     */
    public int parentTradeNumber() {
        return Codec.getIntBE(buffer, offset + PARENT_TRADE_NUMBER_OFFSET);
    }

    /**
     * L-Long leg C-Short leg X-Forwards chain leg P-Indicates if its parent strategy ""-Fact not generated from a strategy
     *
     * @return the value, or null when the protocol declares none for {@link #legTypeRaw()}
     */
    public LegType legType() {
        return LegType.get(legTypeRaw());
    }

    /**
     * L-Long leg C-Short leg X-Forwards chain leg P-Indicates if its parent strategy ""-Fact not generated from a strategy
     *
     * @return the value as it was sent
     */
    public char legTypeRaw() {
        return (char) (buffer.getByte(offset + LEG_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", tradeTime=").append(tradeTime());
        builder.append(", volume=").append(volume());
        builder.append(", priceRate=").append(priceRate());
        ConcertationType concertationType = concertationType();
        if (concertationType == null) {
            builder.append(", concertationType=").append(concertationTypeRaw());
        }
        else {
            builder.append(", concertationType=").append(concertationType.name());
        }
        builder.append(", tradeNumber=").append(tradeNumber());
        OperationType operationType = operationType();
        if (operationType == null) {
            builder.append(", operationType=").append(operationTypeRaw());
        }
        else {
            builder.append(", operationType=").append(operationType.name());
        }
        builder.append(", amount=").append(amount());
        builder.append(", parentTradeNumber=").append(parentTradeNumber());
        LegType legType = legType();
        if (legType == null) {
            builder.append(", legType=").append(legTypeRaw());
        }
        else {
            builder.append(", legType=").append(legType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
