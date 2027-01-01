package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.messages.application;

import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Codec;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Flyweight;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.Message;
import omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.types.TextView;

/**
 * Represents the OrderCancellation message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancellation extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancellation";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #userTimestampLocalHhmmss()} starts, from the message's start.
     */
    public static final int USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET = 0;

    /**
     * Where {@link #traderId()} starts, from the message's start.
     */
    public static final int TRADER_ID_OFFSET = 6;

    /**
     * Where {@link #userSequenceId()} starts, from the message's start.
     */
    public static final int USER_SEQUENCE_ID_OFFSET = 14;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 22;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 24;

    /**
     * Where {@link #cancelledOrderId()} starts, from the message's start.
     */
    public static final int CANCELLED_ORDER_ID_OFFSET = 28;

    private final TextView traderIdView = new TextView(8, (byte) '0', true, false);

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentView = new TextView(4, (byte) '0', true, false);

    private final TextView cancelledOrderIdView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancellation() {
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
     * User message or trading engine timestamp, Local, HHMMSS
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long userTimestampLocalHhmmss() {
        return Codec.getClock(buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6, "hhiiss");
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderId() {
        return traderIdView.wrap(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies the Trader: 4 first characters = Firm identifier 4 last characters = Trader identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderIdRaw() {
        return Codec.getLongBE(buffer, offset + TRADER_ID_OFFSET);
    }

    /**
     * Identifies all the incoming business messages for one connection. Must be sequential and start at 1 at the beginning of the day. Used by SOLA® to track gaps in message sequence.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long userSequenceId() {
        return Codec.getDigits(buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Instrument identification within a group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrument() {
        return instrumentView.wrap(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Instrument identification within a group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cancelledOrderId() {
        return cancelledOrderIdView.wrap(buffer, offset + CANCELLED_ORDER_ID_OFFSET);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID. It is the order key identifier.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cancelledOrderIdRaw() {
        return Codec.getLongBE(buffer, offset + CANCELLED_ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userTimestampLocalHhmmss=");
        Codec.appendText(builder, buffer, offset + USER_TIMESTAMP_LOCAL_HHMMSS_OFFSET, 6);
        builder.append(", traderId=").append(traderId());
        builder.append(", userSequenceId=");
        Codec.appendText(builder, buffer, offset + USER_SEQUENCE_ID_OFFSET, 8);
        builder.append(", group=").append(group());
        builder.append(", instrument=").append(instrument());
        builder.append(", cancelledOrderId=").append(cancelledOrderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
