package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_32.types.TextView;

/**
 * Represents the CancelOrderMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Request to cancel a single order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 0;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 20;

    /**
     * Where {@link #routingFirmId()} starts, from the message's start.
     */
    public static final int ROUTING_FIRM_ID_OFFSET = 24;

    /**
     * Where {@link #scratchPad()} starts, from the message's start.
     */
    public static final int SCRATCH_PAD_OFFSET = 28;

    private final TextView origClOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelOrderMessage() {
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
     * OrigClOrdID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origClOrdId() {
        return origClOrdIdView.wrap(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Used to optionally convey the routing firm of the order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routingFirmId() {
        return routingFirmIdView.wrap(buffer, offset + ROUTING_FIRM_ID_OFFSET);
    }

    /**
     * Used to optionally convey the routing firm of the order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routingFirmIdRaw() {
        return (Codec.getIntBE(buffer, offset + ROUTING_FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Field ignored by Cboe (any value is accepted)
     *
     * @return the value
     */
    public int scratchPad() {
        return Codec.getShortLE(buffer, offset + SCRATCH_PAD_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("origClOrdId=").append(origClOrdId());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", routingFirmId=").append(routingFirmId());
        builder.append(", scratchPad=").append(scratchPad());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
