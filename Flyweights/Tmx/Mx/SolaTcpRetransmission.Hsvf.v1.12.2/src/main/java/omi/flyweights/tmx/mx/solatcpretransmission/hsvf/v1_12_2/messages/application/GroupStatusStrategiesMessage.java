package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.enums.ExchangeId;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.enums.GroupStatus;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.types.Codec;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.types.Message;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.types.TextView;

/**
 * Represents the GroupStatusStrategiesMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * This message will be sent when a strategy group of trading instruments enters a new status. All strategies have a predetermined group that can be found in the JS: Strategy Instrument Keys message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GroupStatusStrategiesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Group Status Strategies Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #messageTimestamp()} starts, from the message's start.
     */
    public static final int MESSAGE_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 12;

    /**
     * Where {@link #groupInstrument()} starts, from the message's start.
     */
    public static final int GROUP_INSTRUMENT_OFFSET = 13;

    /**
     * Where {@link #groupStatus()} starts, from the message's start.
     */
    public static final int GROUP_STATUS_OFFSET = 15;

    private final TextView groupInstrumentView = new TextView(2, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GroupStatusStrategiesMessage() {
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
     * Message Timestamp
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long messageTimestamp() {
        return Codec.getClock(buffer, offset + MESSAGE_TIMESTAMP_OFFSET, 12, "hhiissffffff");
    }

    /**
     * Exchange Id
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * Exchange Id
     *
     * @return the value as it was sent
     */
    public char exchangeIdRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Group Instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView groupInstrument() {
        return groupInstrumentView.wrap(buffer, offset + GROUP_INSTRUMENT_OFFSET);
    }

    /**
     * Group Instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupInstrumentRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_INSTRUMENT_OFFSET) & 0xFFFFL);
    }

    /**
     * Group Status
     *
     * @return the value, or null when the protocol declares none for {@link #groupStatusRaw()}
     */
    public GroupStatus groupStatus() {
        return GroupStatus.get(groupStatusRaw());
    }

    /**
     * Group Status
     *
     * @return the value as it was sent
     */
    public char groupStatusRaw() {
        return (char) (buffer.getByte(offset + GROUP_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageTimestamp=");
        Codec.appendText(builder, buffer, offset + MESSAGE_TIMESTAMP_OFFSET, 12);
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append(", exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append(", exchangeId=").append(exchangeId.name());
        }
        builder.append(", groupInstrument=").append(groupInstrument());
        GroupStatus groupStatus = groupStatus();
        if (groupStatus == null) {
            builder.append(", groupStatus=").append(groupStatusRaw());
        }
        else {
            builder.append(", groupStatus=").append(groupStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
