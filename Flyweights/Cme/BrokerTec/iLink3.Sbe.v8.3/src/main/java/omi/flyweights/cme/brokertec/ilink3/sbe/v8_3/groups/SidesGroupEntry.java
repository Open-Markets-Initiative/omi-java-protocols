package omi.flyweights.cme.brokertec.ilink3.sbe.v8_3.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_3.enums.Side;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_3.enums.SideTimeInForce;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_3.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_3.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_3.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Sides Group.
 *
 * <p>
 * Number of Side repeating group instances
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SidesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #clordid()} starts, from the entry's start.
     */
    public static final int CLORDID_OFFSET = 0;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the entry's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 20;

    /**
     * Where {@link #orderQty()} starts, from the entry's start.
     */
    public static final int ORDER_QTY_OFFSET = 28;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 32;

    /**
     * Where {@link #sideTimeInForce()} starts, from the entry's start.
     */
    public static final int SIDE_TIME_IN_FORCE_OFFSET = 33;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SidesGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Unique identifier for Order as assigned by the buy-side (institution, broker, intermediary etc.). Uniqueness must be guaranteed within a single trading day. Firms, particularly those which electronically submit multi-day orders, trade globally or throughout market close periods, should ensure uniqueness across days, for example by embedding a date within the ClOrdID field
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Refers to the ID of the related PartyDetailsDefinitionRequest message which will logically be tied to this message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyDetailsListReqId() {
        return Codec.getLongLE(buffer, offset + PARTY_DETAILS_LIST_REQ_ID_OFFSET);
    }

    /**
     * Number of shares or contracts ordered
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of order
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Indicates how long the order as specified in the side stays in effect. SideTimeInForce allows a two-sided cross order to specify order behavior separately for each side. Defaults to Day if absent.
     *
     * @return the value, or null when the protocol declares none for {@link #sideTimeInForceRaw()}
     */
    public SideTimeInForce sideTimeInForce() {
        return SideTimeInForce.get(sideTimeInForceRaw());
    }

    /**
     * Indicates how long the order as specified in the side stays in effect. SideTimeInForce allows a two-sided cross order to specify order behavior separately for each side. Defaults to Day if absent.
     *
     * @return the value as it was sent
     */
    public short sideTimeInForceRaw() {
        return (short) (buffer.getByte(offset + SIDE_TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("clordid=").append(clordid());
        builder.append(", partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", orderQty=").append(orderQty());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        SideTimeInForce sideTimeInForce = sideTimeInForce();
        if (sideTimeInForce == null) {
            builder.append(", sideTimeInForce=").append(sideTimeInForceRaw());
        }
        else {
            builder.append(", sideTimeInForce=").append(sideTimeInForce.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
