package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.messages.application;

import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.enums.GroupStatus;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Codec;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Flyweight;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Message;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.TextView;

/**
 * Represents the ComplexOrderGroupStatusMessage message from the SolaUnicast protocol.
 *
 * <p>
 * This message will be sent when a group of complex trading instruments enters a new status
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOrderGroupStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Order Group Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #groupOfTheComplexOrderInstrument()} starts, from the message's start.
     */
    public static final int GROUP_OF_THE_COMPLEX_ORDER_INSTRUMENT_OFFSET = 1;

    /**
     * Where {@link #groupStatus()} starts, from the message's start.
     */
    public static final int GROUP_STATUS_OFFSET = 3;

    private final TextView groupOfTheComplexOrderInstrumentView = new TextView(2, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOrderGroupStatusMessage() {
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
     * Q by default
     *
     * @return the character
     */
    public char exchangeId() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Group of the Complex Order Instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView groupOfTheComplexOrderInstrument() {
        return groupOfTheComplexOrderInstrumentView.wrap(buffer, offset + GROUP_OF_THE_COMPLEX_ORDER_INSTRUMENT_OFFSET);
    }

    /**
     * Group of the Complex Order Instrument
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupOfTheComplexOrderInstrumentRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OF_THE_COMPLEX_ORDER_INSTRUMENT_OFFSET) & 0xFFFFL);
    }

    /**
     * Value is O
     *
     * @return the value, or null when the protocol declares none for {@link #groupStatusRaw()}
     */
    public GroupStatus groupStatus() {
        return GroupStatus.get(groupStatusRaw());
    }

    /**
     * Value is O
     *
     * @return the value as it was sent
     */
    public char groupStatusRaw() {
        return (char) (buffer.getByte(offset + GROUP_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", groupOfTheComplexOrderInstrument=").append(groupOfTheComplexOrderInstrument());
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
