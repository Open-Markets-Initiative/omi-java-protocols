package omi.flyweights.databento.marketdata.normalized.dbn.v3.messages.application;

import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.StatType;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.enums.UpdateAction;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Codec;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Flyweight;
import omi.flyweights.databento.marketdata.normalized.dbn.v3.types.Message;

/**
 * Represents the StatMsg message from the Normalized protocol.
 *
 * <p>
 * A statistics message; the record of the statistics schema
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatMsg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stat Msg";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #tsRecv()} starts, from the message's start.
     */
    public static final int TS_RECV_OFFSET = 0;

    /**
     * Where {@link #tsRef()} starts, from the message's start.
     */
    public static final int TS_REF_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 24;

    /**
     * Where {@link #sequence()} starts, from the message's start.
     */
    public static final int SEQUENCE_OFFSET = 32;

    /**
     * Where {@link #tsInDelta()} starts, from the message's start.
     */
    public static final int TS_IN_DELTA_OFFSET = 36;

    /**
     * Where {@link #statType()} starts, from the message's start.
     */
    public static final int STAT_TYPE_OFFSET = 40;

    /**
     * Where {@link #channel()} starts, from the message's start.
     */
    public static final int CHANNEL_OFFSET = 42;

    /**
     * Where {@link #updateAction()} starts, from the message's start.
     */
    public static final int UPDATE_ACTION_OFFSET = 44;

    /**
     * Where {@link #statFlags()} starts, from the message's start.
     */
    public static final int STAT_FLAGS_OFFSET = 45;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatMsg() {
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
     * The capture-server-received timestamp expressed as the number of nanoseconds since the UNIX epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tsRecv() {
        return Codec.getLongLE(buffer, offset + TS_RECV_OFFSET);
    }

    /**
     * The reference timestamp of the statistic value expressed as the number of nanoseconds since the UNIX epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tsRef() {
        return Codec.getLongLE(buffer, offset + TS_REF_OFFSET);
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
     * The value for non-price statistics
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * The message sequence number assigned at the venue
     *
     * @return the value
     */
    public long sequence() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_OFFSET) & 0xFFFFFFFFL;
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
     * The type of statistic value contained in the message
     *
     * @return the value, or null when the protocol declares none for {@link #statTypeRaw()}
     */
    public StatType statType() {
        return StatType.get(statTypeRaw());
    }

    /**
     * The type of statistic value contained in the message
     *
     * @return the value as it was sent
     */
    public int statTypeRaw() {
        return Codec.getShortLE(buffer, offset + STAT_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * The channel ID assigned by Databento as an incrementing integer starting at zero
     *
     * @return the value
     */
    public int channel() {
        return Codec.getShortLE(buffer, offset + CHANNEL_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates if the statistic is newly added or deleted
     *
     * @return the value, or null when the protocol declares none for {@link #updateActionRaw()}
     */
    public UpdateAction updateAction() {
        return UpdateAction.get(updateActionRaw());
    }

    /**
     * Indicates if the statistic is newly added or deleted
     *
     * @return the value as it was sent
     */
    public short updateActionRaw() {
        return (short) (buffer.getByte(offset + UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Additional flags associated with certain stat types
     *
     * @return the value
     */
    public short statFlags() {
        return (short) (buffer.getByte(offset + STAT_FLAGS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tsRecv=").append(tsRecv());
        builder.append(", tsRef=").append(tsRef());
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        builder.append(", sequence=").append(sequence());
        builder.append(", tsInDelta=").append(tsInDelta());
        StatType statType = statType();
        if (statType == null) {
            builder.append(", statType=").append(statTypeRaw());
        }
        else {
            builder.append(", statType=").append(statType.name());
        }
        builder.append(", channel=").append(channel());
        UpdateAction updateAction = updateAction();
        if (updateAction == null) {
            builder.append(", updateAction=").append(updateActionRaw());
        }
        else {
            builder.append(", updateAction=").append(updateAction.name());
        }
        builder.append(", statFlags=").append(statFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
