package omi.flyweights.bmv.bmvmarketdata.product20.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product20.intra.v1_1.enums.InstrumentStatus;
import omi.flyweights.bmv.bmvmarketdata.product20.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product20.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product20.intra.v1_1.types.Message;

/**
 * Represents the StatusChangesMessage message from the Product20 protocol.
 *
 * <p>
 * All instruments are in a certain status before and during trading session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatusChangesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Status Changes Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #instrumentStatus()} starts, from the message's start.
     */
    public static final int INSTRUMENT_STATUS_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatusChangesMessage() {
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
     * See the table of Instrument Status Catalog on the Connections and Appendix document
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentStatusRaw()}
     */
    public InstrumentStatus instrumentStatus() {
        return InstrumentStatus.get(instrumentStatusRaw());
    }

    /**
     * See the table of Instrument Status Catalog on the Connections and Appendix document
     *
     * @return the value as it was sent
     */
    public char instrumentStatusRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        InstrumentStatus instrumentStatus = instrumentStatus();
        if (instrumentStatus == null) {
            builder.append(", instrumentStatus=").append(instrumentStatusRaw());
        }
        else {
            builder.append(", instrumentStatus=").append(instrumentStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
