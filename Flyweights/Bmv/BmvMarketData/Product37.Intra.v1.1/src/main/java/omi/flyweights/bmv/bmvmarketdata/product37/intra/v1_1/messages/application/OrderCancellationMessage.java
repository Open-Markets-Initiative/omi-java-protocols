package omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.enums.OperationType;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product37.intra.v1_1.types.Message;

/**
 * Represents the OrderCancellationMessage message from the Product37 protocol.
 *
 * <p>
 * This message indicates the fully elimination of an order in the trading floor
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancellationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancellation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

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
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancellationMessage() {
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
