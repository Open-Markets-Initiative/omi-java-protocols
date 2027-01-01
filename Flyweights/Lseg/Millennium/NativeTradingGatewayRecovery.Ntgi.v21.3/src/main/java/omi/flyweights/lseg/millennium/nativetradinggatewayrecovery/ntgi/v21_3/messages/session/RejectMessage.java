package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.messages.session;

import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.enums.RejectCode;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_3.types.TextView;

/**
 * Represents the RejectMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Used to reject a message that does not comply with the Native Trading Gateway messaging protocol.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 55;

    /**
     * Where {@link #rejectCode()} starts, from the message's start.
     */
    public static final int REJECT_CODE_OFFSET = 0;

    /**
     * Where {@link #rejectReason()} starts, from the message's start.
     */
    public static final int REJECT_REASON_OFFSET = 4;

    /**
     * Where {@link #rejectedMessageType()} starts, from the message's start.
     */
    public static final int REJECTED_MESSAGE_TYPE_OFFSET = 34;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 35;

    private final TextView rejectReasonView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RejectMessage() {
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
     * Code specifying the reason for the reject.
     *
     * @return the value, or null when the protocol declares none for {@link #rejectCodeRaw()}
     */
    public RejectCode rejectCode() {
        return RejectCode.get(rejectCodeRaw());
    }

    /**
     * Code specifying the reason for the reject.
     *
     * @return the value as it was sent
     */
    public int rejectCodeRaw() {
        return Codec.getIntLE(buffer, offset + REJECT_CODE_OFFSET);
    }

    /**
     * Reject Reason.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rejectReason() {
        return rejectReasonView.wrap(buffer, offset + REJECT_REASON_OFFSET);
    }

    /**
     * Message type of the rejected message.
     *
     * @return the character
     */
    public char rejectedMessageType() {
        return (char) (buffer.getByte(offset + REJECTED_MESSAGE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Client specified identifier of the rejected message if it is available.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        RejectCode rejectCode = rejectCode();
        if (rejectCode == null) {
            builder.append("rejectCode=").append(rejectCodeRaw());
        }
        else {
            builder.append("rejectCode=").append(rejectCode.name());
        }
        builder.append(", rejectReason=").append(rejectReason());
        builder.append(", rejectedMessageType=").append(rejectedMessageType());
        builder.append(", clientOrderId=").append(clientOrderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
