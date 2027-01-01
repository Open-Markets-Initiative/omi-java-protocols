package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.messages.application;

import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums.Action;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums.Scope;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.Codec;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.Flyweight;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.Message;
import omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.types.TextView;

/**
 * Represents the MassCancelRequestMessage message from the ExpressOrders protocol.
 *
 * <p>
 * Firms can use this message format to request the cancellation of all orders for an MPID
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 8;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #scope()} starts, from the message's start.
     */
    public static final int SCOPE_OFFSET = 32;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 33;

    /**
     * Where {@link #purgeGroup()} starts, from the message's start.
     */
    public static final int PURGE_GROUP_OFFSET = 34;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelRequestMessage() {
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
     * Four character NSCC MPID of the Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Four character NSCC MPID of the Firm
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
     * Firm specified unique order Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Scope
     *
     * @return the value, or null when the protocol declares none for {@link #scopeRaw()}
     */
    public Scope scope() {
        return Scope.get(scopeRaw());
    }

    /**
     * Scope
     *
     * @return the value as it was sent
     */
    public char scopeRaw() {
        return (char) (buffer.getByte(offset + SCOPE_OFFSET) & 0xFF);
    }

    /**
     * ‘B’ – Block only The system will reject all new
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * ‘B’ – Block only The system will reject all new
     *
     * @return the value as it was sent
     */
    public char actionRaw() {
        return (char) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
    }

    /**
     * Customer specified purge group
     *
     * @return the character
     */
    public char purgeGroup() {
        return (char) (buffer.getByte(offset + PURGE_GROUP_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mpid=").append(mpid());
        builder.append(", clientOrderId=").append(clientOrderId());
        Scope scope = scope();
        if (scope == null) {
            builder.append(", scope=").append(scopeRaw());
        }
        else {
            builder.append(", scope=").append(scope.name());
        }
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        builder.append(", purgeGroup=").append(purgeGroup());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
