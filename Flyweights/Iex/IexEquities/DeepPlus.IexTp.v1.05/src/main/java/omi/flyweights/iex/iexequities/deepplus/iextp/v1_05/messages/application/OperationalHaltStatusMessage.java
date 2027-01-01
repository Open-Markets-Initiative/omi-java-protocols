package omi.flyweights.iex.iexequities.deepplus.iextp.v1_05.messages.application;

import omi.flyweights.iex.iexequities.deepplus.iextp.v1_05.enums.OperationalHaltStatus;
import omi.flyweights.iex.iexequities.deepplus.iextp.v1_05.types.Codec;
import omi.flyweights.iex.iexequities.deepplus.iextp.v1_05.types.Flyweight;
import omi.flyweights.iex.iexequities.deepplus.iextp.v1_05.types.Message;
import omi.flyweights.iex.iexequities.deepplus.iextp.v1_05.types.TextView;

/**
 * Represents the OperationalHaltStatusMessage message from the DeepPlus protocol.
 *
 * <p>
 * The Exchange may suspend trading of one or more securities on IEX for operational reasons and indicates such operational halt using the Operational Halt Status Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OperationalHaltStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Operational Halt Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #operationalHaltStatus()} starts, from the message's start.
     */
    public static final int OPERATIONAL_HALT_STATUS_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 1;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 9;

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OperationalHaltStatusMessage() {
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
     * Operational halt status identifier
     *
     * @return the value, or null when the protocol declares none for {@link #operationalHaltStatusRaw()}
     */
    public OperationalHaltStatus operationalHaltStatus() {
        return OperationalHaltStatus.get(operationalHaltStatusRaw());
    }

    /**
     * Operational halt status identifier
     *
     * @return the value as it was sent
     */
    public char operationalHaltStatusRaw() {
        return (char) (buffer.getByte(offset + OPERATIONAL_HALT_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Time stamp of the system event
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Security identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Security identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        OperationalHaltStatus operationalHaltStatus = operationalHaltStatus();
        if (operationalHaltStatus == null) {
            builder.append("operationalHaltStatus=").append(operationalHaltStatusRaw());
        }
        else {
            builder.append("operationalHaltStatus=").append(operationalHaltStatus.name());
        }
        builder.append(", timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
