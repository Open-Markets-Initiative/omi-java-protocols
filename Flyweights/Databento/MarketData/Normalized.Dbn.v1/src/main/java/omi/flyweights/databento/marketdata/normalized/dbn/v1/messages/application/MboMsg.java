package omi.flyweights.databento.marketdata.normalized.dbn.v1.messages.application;

import omi.flyweights.databento.marketdata.normalized.dbn.v1.enums.Action;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.enums.Side;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.types.Codec;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.types.Flyweight;
import omi.flyweights.databento.marketdata.normalized.dbn.v1.types.Message;

/**
 * Represents the MboMsg message from the Normalized protocol.
 *
 * <p>
 * A market-by-order (MBO) tick message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MboMsg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mbo Msg";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 16;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 20;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 21;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 22;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 23;

    /**
     * Where {@link #tsRecv()} starts, from the message's start.
     */
    public static final int TS_RECV_OFFSET = 24;

    /**
     * Where {@link #tsInDelta()} starts, from the message's start.
     */
    public static final int TS_IN_DELTA_OFFSET = 32;

    /**
     * Where {@link #sequence()} starts, from the message's start.
     */
    public static final int SEQUENCE_OFFSET = 36;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MboMsg() {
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
     * The order ID assigned at the venue
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * The price where every 1 unit corresponds to 1e-9
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The order quantity
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A bit field indicating event end, message characteristics, and data quality; declared least significant bit first
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte flags() {
        return buffer.getByte(offset + FLAGS_OFFSET);
    }

    /**
     * Bit 0, unused
     *
     * @return bit 0 of {@link #flags()}
     */
    public boolean flagsReservedFlag() {
        return (flags() & 1L) != 0L;
    }

    /**
     * Indicates a publisher-specific event (bit 1)
     *
     * @return bit 1 of {@link #flags()}
     */
    public boolean flagsPublisherSpecific() {
        return ((flags() >>> 1) & 1L) != 0L;
    }

    /**
     * Indicates an unrecoverable gap was detected in the channel (bit 2)
     *
     * @return bit 2 of {@link #flags()}
     */
    public boolean flagsMaybeBadBook() {
        return ((flags() >>> 2) & 1L) != 0L;
    }

    /**
     * Indicates the ts_recv value is inaccurate due to clock issues or packet reordering (bit 3)
     *
     * @return bit 3 of {@link #flags()}
     */
    public boolean flagsBadTsRecv() {
        return ((flags() >>> 3) & 1L) != 0L;
    }

    /**
     * Indicates an aggregated price level message, not an individual order (bit 4)
     *
     * @return bit 4 of {@link #flags()}
     */
    public boolean flagsMbp() {
        return ((flags() >>> 4) & 1L) != 0L;
    }

    /**
     * Indicates the message was sourced from a replay, such as a snapshot server (bit 5)
     *
     * @return bit 5 of {@link #flags()}
     */
    public boolean flagsSnapshot() {
        return ((flags() >>> 5) & 1L) != 0L;
    }

    /**
     * Indicates a top-of-book message, not an individual order (bit 6)
     *
     * @return bit 6 of {@link #flags()}
     */
    public boolean flagsTob() {
        return ((flags() >>> 6) & 1L) != 0L;
    }

    /**
     * Marks the last record in a single event for a given instrument_id (bit 7)
     *
     * @return bit 7 of {@link #flags()}
     */
    public boolean flagsLast() {
        return ((flags() >>> 7) & 1L) != 0L;
    }

    /**
     * The channel ID assigned by Databento as an incrementing integer starting at zero
     *
     * @return the value
     */
    public short channelId() {
        return (short) (buffer.getByte(offset + CHANNEL_ID_OFFSET) & 0xFF);
    }

    /**
     * The event action
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * The event action
     *
     * @return the value as it was sent
     */
    public char actionRaw() {
        return (char) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
    }

    /**
     * The side that initiates the event
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The side that initiates the event
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The capture-server-received timestamp expressed as the number of nanoseconds since the UNIX epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tsRecv() {
        return Codec.getLongLE(buffer, offset + TS_RECV_OFFSET);
    }

    /**
     * The matching-engine-sending timestamp expressed as the number of nanoseconds before ts_recv
     *
     * @return the value
     */
    public int tsInDelta() {
        return Codec.getIntLE(buffer, offset + TS_IN_DELTA_OFFSET);
    }

    /**
     * The message sequence number assigned at the venue
     *
     * @return the value
     */
    public long sequence() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(price());
        builder.append(", size=").append(size());
        builder.append(", flags=").append(flags());
        builder.append(", channelId=").append(channelId());
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", tsRecv=").append(tsRecv());
        builder.append(", tsInDelta=").append(tsInDelta());
        builder.append(", sequence=").append(sequence());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
