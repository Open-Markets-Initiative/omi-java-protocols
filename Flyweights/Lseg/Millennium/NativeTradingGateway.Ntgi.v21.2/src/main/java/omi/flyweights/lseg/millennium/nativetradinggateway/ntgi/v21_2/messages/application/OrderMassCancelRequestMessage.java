package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.enums.MassCancelRequestType;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.enums.OrderMassCancelRequestOrderSubType;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.TextView;

/**
 * Represents the OrderMassCancelRequestMessage message from the NativeTradingGateway protocol.
 *
 * <p>
 * Allows the client to mass cancel live orders, optionally scoped to an instrument or a segment.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Cancel Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #massCancelRequestType()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REQUEST_TYPE_OFFSET = 20;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 21;

    /**
     * Where {@link #groupId()} starts, from the message's start.
     */
    public static final int GROUP_ID_OFFSET = 26;

    /**
     * Where {@link #segment()} starts, from the message's start.
     */
    public static final int SEGMENT_OFFSET = 27;

    /**
     * Where {@link #orderMassCancelRequestOrderSubType()} starts, from the message's start.
     */
    public static final int ORDER_MASS_CANCEL_REQUEST_ORDER_SUB_TYPE_OFFSET = 31;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView segmentView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassCancelRequestMessage() {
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
     * Type of Mass Cancellation.
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRequestTypeRaw()}
     */
    public MassCancelRequestType massCancelRequestType() {
        return MassCancelRequestType.get(massCancelRequestTypeRaw());
    }

    /**
     * Type of Mass Cancellation.
     *
     * @return the value as it was sent
     */
    public short massCancelRequestTypeRaw() {
        return (short) (buffer.getByte(offset + MASS_CANCEL_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the instrument for which the order is submitted.
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Specified by the user as order submission.
     *
     * @return the value
     */
    public short groupId() {
        return (short) (buffer.getByte(offset + GROUP_ID_OFFSET) & 0xFF);
    }

    /**
     * The segment for which the orders will be cancelled.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView segment() {
        return segmentView.wrap(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * The segment for which the orders will be cancelled.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long segmentRaw() {
        return (Codec.getIntBE(buffer, offset + SEGMENT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Whether cancellation should apply to orders or quotes.
     *
     * @return the value, or null when the protocol declares none for {@link #orderMassCancelRequestOrderSubTypeRaw()}
     */
    public OrderMassCancelRequestOrderSubType orderMassCancelRequestOrderSubType() {
        return OrderMassCancelRequestOrderSubType.get(orderMassCancelRequestOrderSubTypeRaw());
    }

    /**
     * Whether cancellation should apply to orders or quotes.
     *
     * @return the value as it was sent
     */
    public short orderMassCancelRequestOrderSubTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_MASS_CANCEL_REQUEST_ORDER_SUB_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        MassCancelRequestType massCancelRequestType = massCancelRequestType();
        if (massCancelRequestType == null) {
            builder.append(", massCancelRequestType=").append(massCancelRequestTypeRaw());
        }
        else {
            builder.append(", massCancelRequestType=").append(massCancelRequestType.name());
        }
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", groupId=").append(groupId());
        builder.append(", segment=").append(segment());
        OrderMassCancelRequestOrderSubType orderMassCancelRequestOrderSubType = orderMassCancelRequestOrderSubType();
        if (orderMassCancelRequestOrderSubType == null) {
            builder.append(", orderMassCancelRequestOrderSubType=").append(orderMassCancelRequestOrderSubTypeRaw());
        }
        else {
            builder.append(", orderMassCancelRequestOrderSubType=").append(orderMassCancelRequestOrderSubType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
