package omi.flyweights.nyse.nyseequities.binarygateway.pillarstream.v5_10.messages.application;

import omi.flyweights.nyse.nyseequities.binarygateway.pillarstream.v5_10.enums.BulkCancelType;
import omi.flyweights.nyse.nyseequities.binarygateway.pillarstream.v5_10.enums.Side;
import omi.flyweights.nyse.nyseequities.binarygateway.pillarstream.v5_10.types.Codec;
import omi.flyweights.nyse.nyseequities.binarygateway.pillarstream.v5_10.types.Flyweight;
import omi.flyweights.nyse.nyseequities.binarygateway.pillarstream.v5_10.types.Message;
import omi.flyweights.nyse.nyseequities.binarygateway.pillarstream.v5_10.types.TextView;

/**
 * Represents the BulkCancelRequestMessage message from the BinaryGateway protocol.
 *
 * <p>
 * This message is used to bulk cancel multiple orders based on the specified combination of criteria. MPID must be valid for the session. Depending on BulkCancelType, cancellation may apply at the session or MPID level. Certain order types are always excluded from bulk cancellation.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BulkCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bulk Cancel Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #mmid()} starts, from the message's start.
     */
    public static final int MMID_OFFSET = 8;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 12;

    /**
     * Where {@link #deliverToCompId()} starts, from the message's start.
     */
    public static final int DELIVER_TO_COMP_ID_OFFSET = 20;

    /**
     * Where {@link #bulkCancelType()} starts, from the message's start.
     */
    public static final int BULK_CANCEL_TYPE_OFFSET = 25;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 26;

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView deliverToCompIdView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BulkCancelRequestMessage() {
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
     * Identification number assigned to the security
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm Identifier – MPID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm Identifier – MPID.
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
     * This value represents the integer representation of a Market Maker, LMM, SLP, SLMM or DMM, agreed upon between the firm and the Exchange
     *
     * @return the value
     */
    public long mmid() {
        return Codec.getIntLE(buffer, offset + MMID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique ID of the new Order, Cancel/Replace, Cancel, Modify, or Bulk Cancel request as assigned by the firm.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * NYSE Agency Code or Floor Trader Badge.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView deliverToCompId() {
        return deliverToCompIdView.wrap(buffer, offset + DELIVER_TO_COMP_ID_OFFSET);
    }

    /**
     * NYSE Agency Code or Floor Trader Badge.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long deliverToCompIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + DELIVER_TO_COMP_ID_OFFSET);
    }

    /**
     * Cancellation scope and behavior code
     *
     * @return the value, or null when the protocol declares none for {@link #bulkCancelTypeRaw()}
     */
    public BulkCancelType bulkCancelType() {
        return BulkCancelType.get(bulkCancelTypeRaw());
    }

    /**
     * Cancellation scope and behavior code
     *
     * @return the value as it was sent
     */
    public short bulkCancelTypeRaw() {
        return (short) (buffer.getByte(offset + BULK_CANCEL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolId=").append(symbolId());
        builder.append(", mpid=").append(mpid());
        builder.append(", mmid=").append(mmid());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", deliverToCompId=").append(deliverToCompId());
        BulkCancelType bulkCancelType = bulkCancelType();
        if (bulkCancelType == null) {
            builder.append(", bulkCancelType=").append(bulkCancelTypeRaw());
        }
        else {
            builder.append(", bulkCancelType=").append(bulkCancelType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
