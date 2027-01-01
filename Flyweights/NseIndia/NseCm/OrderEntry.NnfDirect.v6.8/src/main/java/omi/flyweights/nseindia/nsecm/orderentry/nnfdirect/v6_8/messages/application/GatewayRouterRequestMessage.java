package omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application;

import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.Codec;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.Flyweight;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.Message;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.TextView;

/**
 * Represents the GatewayRouterRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as GR_REQUEST
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GatewayRouterRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Gateway Router Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #boxId()} starts, from the message's start.
     */
    public static final int BOX_ID_OFFSET = 0;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 2;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GatewayRouterRequestMessage() {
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
     * Exchange provided Box ID to be used for this connection 165 SECURE_BOX_REGISTRATION_RESPONSE Exchange provided Box ID to be used for this connection 166 Exchange provided Box ID used for this connection Exchange provided Box ID used for this connection 170
     *
     * @return the value
     */
    public short boxId() {
        return Codec.getShortBE(buffer, offset + BOX_ID_OFFSET);
    }

    /**
     * This field should contain the trading member ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * This field should contain the trading member ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BROKER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("boxId=").append(boxId());
        builder.append(", brokerId=").append(brokerId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
