package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.messages.application;

import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.enums.Action;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.enums.ProductType;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.enums.Scope;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.types.Codec;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.types.Flyweight;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.types.Message;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.types.TextView;

/**
 * Represents the MassCancelRequest message from the ExpressInterface protocol.
 *
 * <p>
 * request the cancellation of all orders based on the requested scope and the provided criteria
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 86;

    /**
     * Where {@link #clientSendTime()} starts, from the message's start.
     */
    public static final int CLIENT_SEND_TIME_OFFSET = 0;

    /**
     * Where {@link #mpId()} starts, from the message's start.
     */
    public static final int MP_ID_OFFSET = 8;

    /**
     * Where {@link #operatorId()} starts, from the message's start.
     */
    public static final int OPERATOR_ID_OFFSET = 13;

    /**
     * Where {@link #operatorLocation()} starts, from the message's start.
     */
    public static final int OPERATOR_LOCATION_OFFSET = 31;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 47;

    /**
     * Where {@link #scope()} starts, from the message's start.
     */
    public static final int SCOPE_OFFSET = 67;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 68;

    /**
     * Where {@link #productGroupCode()} starts, from the message's start.
     */
    public static final int PRODUCT_GROUP_CODE_OFFSET = 69;

    /**
     * Where {@link #productType()} starts, from the message's start.
     */
    public static final int PRODUCT_TYPE_OFFSET = 75;

    /**
     * Where {@link #purgeGroup()} starts, from the message's start.
     */
    public static final int PURGE_GROUP_OFFSET = 76;

    private final TextView mpIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView operatorIdView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView operatorLocationView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView productGroupCodeView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelRequest() {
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
     * Firm’s send time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long clientSendTime() {
        return Codec.getLongLE(buffer, offset + CLIENT_SEND_TIME_OFFSET);
    }

    /**
     * Five character MPID of the Firm whose order is sent
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpId() {
        return mpIdView.wrap(buffer, offset + MP_ID_OFFSET);
    }

    /**
     * Five character MPID of the Firm whose order is sent
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + MP_ID_OFFSET);
    }

    /**
     * This must contain a 2 to 18 character Operator.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView operatorId() {
        return operatorIdView.wrap(buffer, offset + OPERATOR_ID_OFFSET);
    }

    /**
     * The location associated with Operator ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView operatorLocation() {
        return operatorLocationView.wrap(buffer, offset + OPERATOR_LOCATION_OFFSET);
    }

    /**
     * The location associated with Operator ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long operatorLocationRaw() {
        return Codec.getUnsigned6BE(buffer, offset + OPERATOR_LOCATION_OFFSET);
    }

    /**
     * Firm specified unique order ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Mass-Cancel Scope:
     *
     * @return the value, or null when the protocol declares none for {@link #scopeRaw()}
     */
    public Scope scope() {
        return Scope.get(scopeRaw());
    }

    /**
     * Mass-Cancel Scope:
     *
     * @return the value as it was sent
     */
    public char scopeRaw() {
        return (char) (buffer.getByte(offset + SCOPE_OFFSET) & 0xFF);
    }

    /**
     * Action to be taken for the specified Scope:
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * Action to be taken for the specified Scope:
     *
     * @return the value as it was sent
     */
    public char actionRaw() {
        return (char) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
    }

    /**
     * Product Group Code: e.g. MWE for Hard Red Spring Wheat Standard Deliverable (5000 Bushels)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productGroupCode() {
        return productGroupCodeView.wrap(buffer, offset + PRODUCT_GROUP_CODE_OFFSET);
    }

    /**
     * Product Group Code: e.g. MWE for Hard Red Spring Wheat Standard Deliverable (5000 Bushels)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productGroupCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PRODUCT_GROUP_CODE_OFFSET);
    }

    /**
     * Product Type:
     *
     * @return the value, or null when the protocol declares none for {@link #productTypeRaw()}
     */
    public ProductType productType() {
        return ProductType.get(productTypeRaw());
    }

    /**
     * Product Type:
     *
     * @return the value as it was sent
     */
    public char productTypeRaw() {
        return (char) (buffer.getByte(offset + PRODUCT_TYPE_OFFSET) & 0xFF);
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
        builder.append("clientSendTime=").append(clientSendTime());
        builder.append(", mpId=").append(mpId());
        builder.append(", operatorId=").append(operatorId());
        builder.append(", operatorLocation=").append(operatorLocation());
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
        builder.append(", productGroupCode=").append(productGroupCode());
        ProductType productType = productType();
        if (productType == null) {
            builder.append(", productType=").append(productTypeRaw());
        }
        else {
            builder.append(", productType=").append(productType.name());
        }
        builder.append(", purgeGroup=").append(purgeGroup());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
