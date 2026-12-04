package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.AppId;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums.MassCancelResponse;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.types.TextView;

/**
 * Represents the OrderMassCancelReportMessage message from the NativeTradingGatewayRecovery protocol.
 *
 * <p>
 * Indicates that a mass order cancel request was accepted or rejected.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassCancelReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Cancel Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #appId()} starts, from the message's start.
     */
    public static final int APP_ID_OFFSET = 0;

    /**
     * Where {@link #sequenceNo()} starts, from the message's start.
     */
    public static final int SEQUENCE_NO_OFFSET = 1;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 5;

    /**
     * Where {@link #massCancelResponse()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_RESPONSE_OFFSET = 25;

    /**
     * Where {@link #massCancelRejectReason()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REJECT_REASON_OFFSET = 26;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 34;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 38;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassCancelReportMessage() {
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
     * App ID this message relates to.
     *
     * @return the value, or null when the protocol declares none for {@link #appIdRaw()}
     */
    public AppId appId() {
        return AppId.get(appIdRaw());
    }

    /**
     * App ID this message relates to.
     *
     * @return the value as it was sent
     */
    public short appIdRaw() {
        return (short) (buffer.getByte(offset + APP_ID_OFFSET) & 0xFF);
    }

    /**
     * Sequence number of the message.
     *
     * @return the value
     */
    public int sequenceNo() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NO_OFFSET);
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

    /**
     * Whether the Mass Cancel Request was accepted or rejected.
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelResponseRaw()}
     */
    public MassCancelResponse massCancelResponse() {
        return MassCancelResponse.get(massCancelResponseRaw());
    }

    /**
     * Whether the Mass Cancel Request was accepted or rejected.
     *
     * @return the value as it was sent
     */
    public short massCancelResponseRaw() {
        return (short) (buffer.getByte(offset + MASS_CANCEL_RESPONSE_OFFSET) & 0xFF);
    }

    /**
     * The code that identifies the reason the order mass cancel was rejected.
     *
     * @return the value
     */
    public int massCancelRejectReason() {
        return Codec.getIntLE(buffer, offset + MASS_CANCEL_REJECT_REASON_OFFSET);
    }

    /**
     * Seconds elapsed since midnight 1 January 1970 UTC, not counting leap seconds
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntLE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the Transact Time
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        AppId appId = appId();
        if (appId == null) {
            builder.append("appId=").append(appIdRaw());
        }
        else {
            builder.append("appId=").append(appId.name());
        }
        builder.append(", sequenceNo=").append(sequenceNo());
        builder.append(", clientOrderId=").append(clientOrderId());
        MassCancelResponse massCancelResponse = massCancelResponse();
        if (massCancelResponse == null) {
            builder.append(", massCancelResponse=").append(massCancelResponseRaw());
        }
        else {
            builder.append(", massCancelResponse=").append(massCancelResponse.name());
        }
        builder.append(", massCancelRejectReason=").append(massCancelRejectReason());
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
