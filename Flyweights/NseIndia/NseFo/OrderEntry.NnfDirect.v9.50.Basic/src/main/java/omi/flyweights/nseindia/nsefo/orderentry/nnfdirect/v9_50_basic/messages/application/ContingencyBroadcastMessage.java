package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.enums.OutageStatus;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Message;

/**
 * Represents the ContingencyBroadcastMessage message from the OrderEntry protocol.
 *
 * <p>
 * Signals the start or end of an outage on one or all matching engine streams
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ContingencyBroadcastMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Contingency Broadcast Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 204;

    /**
     * Where {@link #streamNumber()} starts, from the message's start.
     */
    public static final int STREAM_NUMBER_OFFSET = 0;

    /**
     * Where {@link #outageStatus()} starts, from the message's start.
     */
    public static final int OUTAGE_STATUS_OFFSET = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ContingencyBroadcastMessage() {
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
     * Impacted stream number, or zero when all streams are impacted
     *
     * @return the value
     */
    public short streamNumber() {
        return Codec.getShortBE(buffer, offset + STREAM_NUMBER_OFFSET);
    }

    /**
     * Whether the outage is starting or ending
     *
     * @return the value, or null when the protocol declares none for {@link #outageStatusRaw()}
     */
    public OutageStatus outageStatus() {
        return OutageStatus.get(outageStatusRaw());
    }

    /**
     * Whether the outage is starting or ending
     *
     * @return the value as it was sent
     */
    public short outageStatusRaw() {
        return Codec.getShortBE(buffer, offset + OUTAGE_STATUS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("streamNumber=").append(streamNumber());
        OutageStatus outageStatus = outageStatus();
        if (outageStatus == null) {
            builder.append(", outageStatus=").append(outageStatusRaw());
        }
        else {
            builder.append(", outageStatus=").append(outageStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
