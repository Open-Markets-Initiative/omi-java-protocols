package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.messages.application;

import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.types.Codec;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.types.Flyweight;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.types.Message;
import omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.types.TextView;

/**
 * Represents the CancelOrderRequestMessage message from the ExpressInterface protocol.
 *
 * <p>
 * a cancel request for a resting order
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelOrderRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Order Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 99;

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
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 37;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 45;

    /**
     * Where {@link #originalClientOrderId()} starts, from the message's start.
     */
    public static final int ORIGINAL_CLIENT_ORDER_ID_OFFSET = 65;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 85;

    private final TextView mpIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView operatorIdView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView operatorLocationView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView originalClientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelOrderRequestMessage() {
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
     * Exchange assigned unique order ID when order is accepted.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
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
     * Target Client Order ID that is being modified
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalClientOrderId() {
        return originalClientOrderIdView.wrap(buffer, offset + ORIGINAL_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Instrument ID mapped to a given Instrument assigned by MIAX Futures Onyx
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientSendTime=").append(clientSendTime());
        builder.append(", mpId=").append(mpId());
        builder.append(", operatorId=").append(operatorId());
        builder.append(", operatorLocation=").append(operatorLocation());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", originalClientOrderId=").append(originalClientOrderId());
        builder.append(", instrumentId=").append(instrumentId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
