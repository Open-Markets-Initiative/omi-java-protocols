package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.messages.application;

import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.InstrumentType;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Message;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.TextView;

/**
 * Represents the MmParameterDefinitionNotificationMessage message from the Quoting protocol.
 *
 * <p>
 * Optionally delivered participant per-underlying/instrument type configuration settings. Sequenced.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MmParameterDefinitionNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mm Parameter Definition Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #badge()} starts, from the message's start.
     */
    public static final int BADGE_OFFSET = 8;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 12;

    /**
     * Where {@link #underlying()} starts, from the message's start.
     */
    public static final int UNDERLYING_OFFSET = 13;

    /**
     * Where {@link #interval()} starts, from the message's start.
     */
    public static final int INTERVAL_OFFSET = 26;

    /**
     * Where {@link #percentage()} starts, from the message's start.
     */
    public static final int PERCENTAGE_OFFSET = 28;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 30;

    /**
     * Where {@link #delta()} starts, from the message's start.
     */
    public static final int DELTA_OFFSET = 34;

    /**
     * Where {@link #vega()} starts, from the message's start.
     */
    public static final int VEGA_OFFSET = 38;

    private final TextView badgeView = new TextView(4, (byte) ' ', false, true);

    private final TextView underlyingView = new TextView(13, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MmParameterDefinitionNotificationMessage() {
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
     * Seconds portion of the timestamp: whole seconds after midnight, US Eastern Time (0 to 86399)
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of the timestamp (0 to 999999999)
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Participant identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView badge() {
        return badgeView.wrap(buffer, offset + BADGE_OFFSET);
    }

    /**
     * Participant identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long badgeRaw() {
        return (Codec.getIntBE(buffer, offset + BADGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * S=Simple Instruments, C=Complex Instruments
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * S=Simple Instruments, C=Complex Instruments
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Underlying Stock Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlying() {
        return underlyingView.wrap(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * Time interval (in milliseconds) 100 &lt;= n &lt;= 30,000
     *
     * @return the value
     */
    public int interval() {
        return Codec.getShortBE(buffer, offset + INTERVAL_OFFSET) & 0xFFFF;
    }

    /**
     * Displayed size percentage 1 &lt;= n &lt;= MAX INT
     *
     * @return the value
     */
    public int percentage() {
        return Codec.getShortBE(buffer, offset + PERCENTAGE_OFFSET) & 0xFFFF;
    }

    /**
     * Total execution volume that will trigger a rapid fire within the interval 1 &lt;= n &lt;= MAX_INT
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntBE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 1 &lt;= n &lt;= MAX_INT
     *
     * @return the value
     */
    public long delta() {
        return Codec.getIntBE(buffer, offset + DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 1 &lt;= n &lt;= MAX_INT
     *
     * @return the value
     */
    public long vega() {
        return Codec.getIntBE(buffer, offset + VEGA_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", badge=").append(badge());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", underlying=").append(underlying());
        builder.append(", interval=").append(interval());
        builder.append(", percentage=").append(percentage());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", delta=").append(delta());
        builder.append(", vega=").append(vega());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
