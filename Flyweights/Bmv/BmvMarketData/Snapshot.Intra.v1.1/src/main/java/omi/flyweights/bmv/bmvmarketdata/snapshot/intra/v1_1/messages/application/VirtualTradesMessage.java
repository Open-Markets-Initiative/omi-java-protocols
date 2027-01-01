package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.Concertation;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.OperationType;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.VirtualTradesStatus;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.TextView;

/**
 * Represents the VirtualTradesMessage message from the Snapshot protocol.
 *
 * <p>
 * When an operation has been pre-assigned to the at closing and average day Price electronic books, a virtual trade message is sent, where also notifying of this operation.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class VirtualTradesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Virtual Trades Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #virtualTradesStatus()} starts, from the message's start.
     */
    public static final int VIRTUAL_TRADES_STATUS_OFFSET = 4;

    /**
     * Where {@link #operationType()} starts, from the message's start.
     */
    public static final int OPERATION_TYPE_OFFSET = 5;

    /**
     * Where {@link #number()} starts, from the message's start.
     */
    public static final int NUMBER_OFFSET = 6;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 10;

    /**
     * Where {@link #concertation()} starts, from the message's start.
     */
    public static final int CONCERTATION_OFFSET = 14;

    /**
     * Where {@link #buyBroker()} starts, from the message's start.
     */
    public static final int BUY_BROKER_OFFSET = 15;

    /**
     * Where {@link #sellBroker()} starts, from the message's start.
     */
    public static final int SELL_BROKER_OFFSET = 20;

    private final TextView buyBrokerView = new TextView(5, (byte) ' ', false, true);

    private final TextView sellBrokerView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public VirtualTradesMessage() {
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
     * A-Addition B-Deletion (Document label: Status)
     *
     * @return the value, or null when the protocol declares none for {@link #virtualTradesStatusRaw()}
     */
    public VirtualTradesStatus virtualTradesStatus() {
        return VirtualTradesStatus.get(virtualTradesStatusRaw());
    }

    /**
     * A-Addition B-Deletion (Document label: Status)
     *
     * @return the value as it was sent
     */
    public char virtualTradesStatusRaw() {
        return (char) (buffer.getByte(offset + VIRTUAL_TRADES_STATUS_OFFSET) & 0xFF);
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
     * Virtual trade number
     *
     * @return the value
     */
    public int number() {
        return Codec.getIntBE(buffer, offset + NUMBER_OFFSET);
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
     * See the table of Concertation Type Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #concertationRaw()}
     */
    public Concertation concertation() {
        return Concertation.get(concertationRaw());
    }

    /**
     * See the table of Concertation Type Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char concertationRaw() {
        return (char) (buffer.getByte(offset + CONCERTATION_OFFSET) & 0xFF);
    }

    /**
     * Buyers’ brokerage house short key
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyBroker() {
        return buyBrokerView.wrap(buffer, offset + BUY_BROKER_OFFSET);
    }

    /**
     * Buyers’ brokerage house short key
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long buyBrokerRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BUY_BROKER_OFFSET);
    }

    /**
     * Seller’s brokerage house short key
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellBroker() {
        return sellBrokerView.wrap(buffer, offset + SELL_BROKER_OFFSET);
    }

    /**
     * Seller’s brokerage house short key
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sellBrokerRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SELL_BROKER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        VirtualTradesStatus virtualTradesStatus = virtualTradesStatus();
        if (virtualTradesStatus == null) {
            builder.append(", virtualTradesStatus=").append(virtualTradesStatusRaw());
        }
        else {
            builder.append(", virtualTradesStatus=").append(virtualTradesStatus.name());
        }
        OperationType operationType = operationType();
        if (operationType == null) {
            builder.append(", operationType=").append(operationTypeRaw());
        }
        else {
            builder.append(", operationType=").append(operationType.name());
        }
        builder.append(", number=").append(number());
        builder.append(", volume=").append(volume());
        Concertation concertation = concertation();
        if (concertation == null) {
            builder.append(", concertation=").append(concertationRaw());
        }
        else {
            builder.append(", concertation=").append(concertation.name());
        }
        builder.append(", buyBroker=").append(buyBroker());
        builder.append(", sellBroker=").append(sellBroker());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
