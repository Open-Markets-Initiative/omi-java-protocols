package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums.AggressorSide;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Message;

/**
 * Represents the ExecutionSummary55Message message from the BinaryUmdf protocol.
 *
 * <p>
 * ExecutionSummary_55Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionSummary55Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Summary 55 Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #aggressorSide()} starts, from the message's start.
     */
    public static final int AGGRESSOR_SIDE_OFFSET = 10;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 12;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #fillQty()} starts, from the message's start.
     */
    public static final int FILL_QTY_OFFSET = 20;

    /**
     * Where {@link #tradedHiddenQty()} starts, from the message's start.
     */
    public static final int TRADED_HIDDEN_QTY_OFFSET = 28;

    /**
     * Where {@link #cxlQty()} starts, from the message's start.
     */
    public static final int CXL_QTY_OFFSET = 36;

    /**
     * Where {@link #aggressorTime()} starts, from the message's start.
     */
    public static final int AGGRESSOR_TIME_OFFSET = 44;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 52;

    /**
     * Where {@link #mdEntryTimestamp()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TIMESTAMP_OFFSET = 56;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionSummary55Message() {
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
     * securityID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * aggressorSide
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorSideRaw()}
     */
    public AggressorSide aggressorSide() {
        return AggressorSide.get(aggressorSideRaw());
    }

    /**
     * aggressorSide
     *
     * @return the value as it was sent
     */
    public short aggressorSideRaw() {
        return (short) (buffer.getByte(offset + AGGRESSOR_SIDE_OFFSET) & 0xFF);
    }

    /**
     * lastPx
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * fillQty
     *
     * @return the value
     */
    public long fillQty() {
        return Codec.getLongLE(buffer, offset + FILL_QTY_OFFSET);
    }

    /**
     * tradedHiddenQty
     *
     * @return the value
     */
    public long tradedHiddenQty() {
        return Codec.getLongLE(buffer, offset + TRADED_HIDDEN_QTY_OFFSET);
    }

    /**
     * cxlQty
     *
     * @return the value
     */
    public long cxlQty() {
        return Codec.getLongLE(buffer, offset + CXL_QTY_OFFSET);
    }

    /**
     * aggressorTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long aggressorTime() {
        return Codec.getLongLE(buffer, offset + AGGRESSOR_TIME_OFFSET);
    }

    /**
     * rptSeq
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * mDEntryTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long mdEntryTimestamp() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(Long.toUnsignedString(securityId()));
        AggressorSide aggressorSide = aggressorSide();
        if (aggressorSide == null) {
            builder.append(", aggressorSide=").append(aggressorSideRaw());
        }
        else {
            builder.append(", aggressorSide=").append(aggressorSide.name());
        }
        builder.append(", lastPx=").append(lastPx());
        builder.append(", fillQty=").append(fillQty());
        builder.append(", tradedHiddenQty=").append(tradedHiddenQty());
        builder.append(", cxlQty=").append(cxlQty());
        builder.append(", aggressorTime=").append(aggressorTime());
        builder.append(", rptSeq=").append(rptSeq());
        builder.append(", mdEntryTimestamp=").append(mdEntryTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
