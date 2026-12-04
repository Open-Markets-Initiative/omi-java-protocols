package omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.enums.OperationType;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Message;

/**
 * Represents the ExecutionOfOrdersMessage message from the Product37 protocol.
 *
 * <p>
 * The message is disseminated as soon as there is a match in the BMV's electronic system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionOfOrdersMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Of Orders Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #idInstrument()} starts, from the message's start.
     */
    public static final int ID_INSTRUMENT_OFFSET = 0;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 4;

    /**
     * Where {@link #folio()} starts, from the message's start.
     */
    public static final int FOLIO_OFFSET = 12;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 16;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 20;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 8;

    /**
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionOfOrdersMessage() {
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
     * Unique code during instrument life
     *
     * @return the value
     */
    public int idInstrument() {
        return Codec.getIntBE(buffer, offset + ID_INSTRUMENT_OFFSET);
    }

    /**
     * Addition order date
     *
     * @return the value
     */
    public long date() {
        return Codec.getLongBE(buffer, offset + DATE_OFFSET);
    }

    /**
     * Assigned number to the order when registered
     *
     * @return the value
     */
    public int folio() {
        return Codec.getIntBE(buffer, offset + FOLIO_OFFSET);
    }

    /**
     * Order Volume
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Trade number
     *
     * @return the value
     */
    public int tradeNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_NUMBER_OFFSET);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getLongBE(buffer, offset + EXECUTION_PRICE_OFFSET);
    }

    /**
     * Operation type, see operation type table in page 2
     *
     * @return the value, or null when the protocol declares none for {@link #operationTypeRaw()}
     */
    public OperationType operationType() {
        return OperationType.get(operationTypeRaw());
    }

    /**
     * Operation type, see operation type table in page 2
     *
     * @return the value as it was sent
     */
    public char operationTypeRaw() {
        return (char) (buffer.getByte(offset + OPERATION_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("idInstrument=").append(idInstrument());
        builder.append(", date=").append(date());
        builder.append(", folio=").append(folio());
        builder.append(", volume=").append(volume());
        builder.append(", tradeNumber=").append(tradeNumber());
        builder.append(", executionPrice=").append(executionPrice());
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
