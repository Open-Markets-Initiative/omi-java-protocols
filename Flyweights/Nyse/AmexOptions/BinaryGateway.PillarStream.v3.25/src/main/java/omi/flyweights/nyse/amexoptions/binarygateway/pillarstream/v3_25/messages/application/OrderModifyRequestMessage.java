package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums.LocateReqdU;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.enums.SideU;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_25.types.TextView;

/**
 * Represents the OrderModifyRequestMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Request to reduce order quantity while preserving order ranking and original OrderID
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifyRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modify Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 16;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 24;

    /**
     * Where {@link #sideU()} starts, from the message's start.
     */
    public static final int SIDE_U_OFFSET = 28;

    /**
     * Where {@link #locateReqdU()} starts, from the message's start.
     */
    public static final int LOCATE_REQD_U_OFFSET = 29;

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifyRequestMessage() {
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
     * Identifier of the security; both sides of a cross must match
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm identifier; must match original order on cancel/replace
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
     * Client order identifier unique per Username and MPID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Original client order ID for cancel/replace; zero for new orders
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origClOrdId() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Total order quantity
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the value, or null when the protocol declares none for {@link #sideURaw()}
     */
    public SideU sideU() {
        return SideU.get(sideURaw());
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the value as it was sent
     */
    public short sideURaw() {
        return (short) (buffer.getByte(offset + SIDE_U_OFFSET) & 0xFF);
    }

    /**
     * Locate requirement indicator
     *
     * @return the value, or null when the protocol declares none for {@link #locateReqdURaw()}
     */
    public LocateReqdU locateReqdU() {
        return LocateReqdU.get(locateReqdURaw());
    }

    /**
     * Locate requirement indicator
     *
     * @return the value as it was sent
     */
    public short locateReqdURaw() {
        return (short) (buffer.getByte(offset + LOCATE_REQD_U_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolId=").append(symbolId());
        builder.append(", mpid=").append(mpid());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", origClOrdId=").append(Long.toUnsignedString(origClOrdId()));
        builder.append(", orderQty=").append(orderQty());
        SideU sideU = sideU();
        if (sideU == null) {
            builder.append(", sideU=").append(sideURaw());
        }
        else {
            builder.append(", sideU=").append(sideU.name());
        }
        LocateReqdU locateReqdU = locateReqdU();
        if (locateReqdU == null) {
            builder.append(", locateReqdU=").append(locateReqdURaw());
        }
        else {
            builder.append(", locateReqdU=").append(locateReqdU.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
