package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.enums.TradingInstrumentStatus;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.types.DecodeException;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the PongMessage message from the OrdersApi protocol.
 *
 * <p>
 * PongMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PongMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Pong Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 0;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 8;

    /**
     * Where {@link #serverTime()} starts, from the message's start.
     */
    public static final int SERVER_TIME_OFFSET = 16;

    /**
     * Where {@link #tradingInstrumentStatus()} starts, from the message's start.
     */
    public static final int TRADING_INSTRUMENT_STATUS_OFFSET = 24;

    /**
     * Where {@link #dataDataLength()} starts, from the message's start.
     */
    public static final int DATA_DATA_LENGTH_OFFSET = 25;

    /**
     * Where {@link #dataValue()} starts, from the message's start.
     */
    public static final int DATA_VALUE_OFFSET = 26;

    private final UnsafeBuffer dataValueView = new UnsafeBuffer(new byte[0]);

    private int dataValueStart;

    private int dataValueEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PongMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = DATA_VALUE_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = dataDataLength();
        if (count < 0) {
            throw new DecodeException("Pong Message states a Data Value of " + count + " bytes");
        }
        dataValueStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        dataValueEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * requestTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * serverTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long serverTime() {
        return Codec.getLongLE(buffer, offset + SERVER_TIME_OFFSET);
    }

    /**
     * status
     *
     * @return the value, or null when the protocol declares none for {@link #tradingInstrumentStatusRaw()}
     */
    public TradingInstrumentStatus tradingInstrumentStatus() {
        return TradingInstrumentStatus.get(tradingInstrumentStatusRaw());
    }

    /**
     * status
     *
     * @return the value as it was sent
     */
    public byte tradingInstrumentStatusRaw() {
        return buffer.getByte(offset + TRADING_INSTRUMENT_STATUS_OFFSET);
    }

    /**
     * Data Length
     *
     * @return the value
     */
    public short dataDataLength() {
        return (short) (buffer.getByte(offset + DATA_DATA_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Data Value
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes, as many as the message states
     */
    public DirectBuffer dataValue() {
        dataValueView.wrap(buffer, offset + DATA_VALUE_OFFSET, dataValueEnd - dataValueStart);
        return dataValueView;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("correlationId=").append(correlationId());
        builder.append(", requestTime=").append(requestTime());
        builder.append(", serverTime=").append(serverTime());
        TradingInstrumentStatus tradingInstrumentStatus = tradingInstrumentStatus();
        if (tradingInstrumentStatus == null) {
            builder.append(", tradingInstrumentStatus=").append(tradingInstrumentStatusRaw());
        }
        else {
            builder.append(", tradingInstrumentStatus=").append(tradingInstrumentStatus.name());
        }
        builder.append(", dataDataLength=").append(dataDataLength());
        builder.append(", dataValue=").append('[').append(dataValue().capacity()).append(" bytes]");
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
