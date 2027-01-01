package omi.flyweights.nseindia.nseix.snapshot.tbt.v1_4.messages.application;

import omi.flyweights.nseindia.nseix.snapshot.tbt.v1_4.enums.RequestStatus;
import omi.flyweights.nseindia.nseix.snapshot.tbt.v1_4.types.Flyweight;
import omi.flyweights.nseindia.nseix.snapshot.tbt.v1_4.types.Message;

/**
 * Represents the OrderBookSnapshotRecoveryResponseMessage message from the Snapshot protocol.
 *
 * <p>
 * Sent by the Orderbook Snapshot Recovery Server to indicate whether the request was processed successfully; the Stream Header's sequence number is zero.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookSnapshotRecoveryResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Snapshot Recovery Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #requestStatus()} starts, from the message's start.
     */
    public static final int REQUEST_STATUS_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookSnapshotRecoveryResponseMessage() {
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
     * Request Status
     *
     * @return the value, or null when the protocol declares none for {@link #requestStatusRaw()}
     */
    public RequestStatus requestStatus() {
        return RequestStatus.get(requestStatusRaw());
    }

    /**
     * Request Status
     *
     * @return the value as it was sent
     */
    public char requestStatusRaw() {
        return (char) (buffer.getByte(offset + REQUEST_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        RequestStatus requestStatus = requestStatus();
        if (requestStatus == null) {
            builder.append("requestStatus=").append(requestStatusRaw());
        }
        else {
            builder.append("requestStatus=").append(requestStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
