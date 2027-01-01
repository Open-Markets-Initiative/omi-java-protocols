package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the ImprovementOrderCancellation message from the SolaOrderEntry protocol.
 *
 * <p>
 * Stated by the guide as having the same number of bytes and format as XE, whose fields are written out here.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ImprovementOrderCancellation extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Improvement Order Cancellation";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 0;

    /**
     * Where {@link #instrumentOptional()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OPTIONAL_OFFSET = 2;

    /**
     * Where {@link #cancelledOrderId()} starts, from the message's start.
     */
    public static final int CANCELLED_ORDER_ID_OFFSET = 6;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    private final TextView instrumentOptionalView = new TextView(4, (byte) '0', true, false);

    private final TextView cancelledOrderIdView = new TextView(8, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ImprovementOrderCancellation() {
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
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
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
     * Instrument identification within a Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentOptional() {
        return instrumentOptionalView.wrap(buffer, offset + INSTRUMENT_OPTIONAL_OFFSET);
    }

    /**
     * Instrument identification within a Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + INSTRUMENT_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cancelledOrderId() {
        return cancelledOrderIdView.wrap(buffer, offset + CANCELLED_ORDER_ID_OFFSET);
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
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
        builder.append("group=").append(group());
        builder.append(", instrumentOptional=").append(instrumentOptional());
        builder.append(", cancelledOrderId=").append(cancelledOrderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
