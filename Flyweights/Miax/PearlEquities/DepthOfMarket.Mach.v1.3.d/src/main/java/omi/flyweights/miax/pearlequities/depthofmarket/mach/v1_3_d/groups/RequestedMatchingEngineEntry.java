package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.groups;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.types.Codec;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Requested Matching Engine.
 *
 * <p>
 * The trading session and sequence number the client asks of one matching engine, repeated once for each the login request counts
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RequestedMatchingEngineEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #requestedTradingSessionId()} starts, from the entry's start.
     */
    public static final int REQUESTED_TRADING_SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #requestedSequenceNumber()} starts, from the entry's start.
     */
    public static final int REQUESTED_SEQUENCE_NUMBER_OFFSET = 1;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RequestedMatchingEngineEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Specifies the Matching Engine trading session the client would like to log into, or zero to log into the currently active trading session
     *
     * @return the value
     */
    public short requestedTradingSessionId() {
        return (short) (buffer.getByte(offset + REQUESTED_TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * Specifies client requested sequence number for the Matching Engine
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long requestedSequenceNumber() {
        return Codec.getLongLE(buffer, offset + REQUESTED_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("requestedTradingSessionId=").append(requestedTradingSessionId());
        builder.append(", requestedSequenceNumber=").append(Long.toUnsignedString(requestedSequenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
