package omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.messages.application;

import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.enums.Action;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.types.Codec;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.types.Message;
import omi.flyweights.miax.sapphireoptions.expressorders.meo.v1_1_e.types.TextView;

/**
 * Represents the SeriesAssignmentRequest message from the ExpressOrders protocol.
 *
 * <p>
 * Market Making firms can use this message format to communicate to Sapphire which of their MM MPIDs is assigned or unassigned in a product
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SeriesAssignmentRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Series Assignment Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 8;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 12;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SeriesAssignmentRequest() {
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
     * Unique message ID assigned by the firm
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sapphire assigned ID of the Member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Sapphire assigned ID of the Member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Sapphire Product ID mapped to a given option. It is assigned per trading session and is valid for that session
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Action
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * Action
     *
     * @return the value as it was sent
     */
    public char actionRaw() {
        return (char) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        builder.append(", productId=").append(productId());
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
