package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.FaultToleranceIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.KeepAliveIntervalLapsed;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;

/**
 * Represents the Sequence message from the iLink3 protocol.
 *
 * <p>
 * The Sequence message is used in both Recoverable (CME to customer) and Idempotent (customer to CME) flows.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Sequence extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Sequence";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 0;

    /**
     * Where {@link #nextSeqNo()} starts, from the message's start.
     */
    public static final int NEXT_SEQ_NO_OFFSET = 8;

    /**
     * Where {@link #faultToleranceIndicator()} starts, from the message's start.
     */
    public static final int FAULT_TOLERANCE_INDICATOR_OFFSET = 12;

    /**
     * Where {@link #keepAliveIntervalLapsed()} starts, from the message's start.
     */
    public static final int KEEP_ALIVE_INTERVAL_LAPSED_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Sequence() {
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
     * Session Identifier defined as type long (uInt64); recommended to use timestamp as number of microseconds since epoch (Jan 1, 1970)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long uuid() {
        return Codec.getLongLE(buffer, offset + UUID_OFFSET);
    }

    /**
     * Next expected message sequence number
     *
     * @return the value
     */
    public long nextSeqNo() {
        return Codec.getIntLE(buffer, offset + NEXT_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates whether the connection is primary or backup
     *
     * @return the value, or null when the protocol declares none for {@link #faultToleranceIndicatorRaw()}
     */
    public FaultToleranceIndicator faultToleranceIndicator() {
        return FaultToleranceIndicator.get(faultToleranceIndicatorRaw());
    }

    /**
     * Indicates whether the connection is primary or backup
     *
     * @return the value as it was sent
     */
    public short faultToleranceIndicatorRaw() {
        return (short) (buffer.getByte(offset + FAULT_TOLERANCE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * This indicates if the Sequence message being sent by CME is to warn that one keep alive interval has lapsed without any message received from customer (this can also be sent from customer to CME)
     *
     * @return the value, or null when the protocol declares none for {@link #keepAliveIntervalLapsedRaw()}
     */
    public KeepAliveIntervalLapsed keepAliveIntervalLapsed() {
        return KeepAliveIntervalLapsed.get(keepAliveIntervalLapsedRaw());
    }

    /**
     * This indicates if the Sequence message being sent by CME is to warn that one keep alive interval has lapsed without any message received from customer (this can also be sent from customer to CME)
     *
     * @return the value as it was sent
     */
    public short keepAliveIntervalLapsedRaw() {
        return (short) (buffer.getByte(offset + KEEP_ALIVE_INTERVAL_LAPSED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", nextSeqNo=").append(nextSeqNo());
        FaultToleranceIndicator faultToleranceIndicator = faultToleranceIndicator();
        if (faultToleranceIndicator == null) {
            builder.append(", faultToleranceIndicator=").append(faultToleranceIndicatorRaw());
        }
        else {
            builder.append(", faultToleranceIndicator=").append(faultToleranceIndicator.name());
        }
        KeepAliveIntervalLapsed keepAliveIntervalLapsed = keepAliveIntervalLapsed();
        if (keepAliveIntervalLapsed == null) {
            builder.append(", keepAliveIntervalLapsed=").append(keepAliveIntervalLapsedRaw());
        }
        else {
            builder.append(", keepAliveIntervalLapsed=").append(keepAliveIntervalLapsed.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
