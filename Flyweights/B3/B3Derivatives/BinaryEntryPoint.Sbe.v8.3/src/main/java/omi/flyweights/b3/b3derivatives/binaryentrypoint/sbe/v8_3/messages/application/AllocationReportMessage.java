package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums.AllocNoOrdersType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums.AllocReportType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums.AllocStatus;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums.AllocTransType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums.Side;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.types.TextView;

/**
 * Represents the AllocationReportMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * AllocationReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AllocationReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Allocation Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 84;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 8;

    /**
     * Where {@link #eventIndicator()} starts, from the message's start.
     */
    public static final int EVENT_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #marketSegmentIdOptional()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OPTIONAL_OFFSET = 17;

    /**
     * Where {@link #allocId()} starts, from the message's start.
     */
    public static final int ALLOC_ID_OFFSET = 18;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 26;

    /**
     * Where {@link #allocReportId()} starts, from the message's start.
     */
    public static final int ALLOC_REPORT_ID_OFFSET = 34;

    /**
     * Where {@link #allocTransType()} starts, from the message's start.
     */
    public static final int ALLOC_TRANS_TYPE_OFFSET = 42;

    /**
     * Where {@link #allocReportType()} starts, from the message's start.
     */
    public static final int ALLOC_REPORT_TYPE_OFFSET = 43;

    /**
     * Where {@link #allocNoOrdersType()} starts, from the message's start.
     */
    public static final int ALLOC_NO_ORDERS_TYPE_OFFSET = 44;

    /**
     * Where {@link #allocRejCode()} starts, from the message's start.
     */
    public static final int ALLOC_REJ_CODE_OFFSET = 45;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 49;

    /**
     * Where {@link #allocStatus()} starts, from the message's start.
     */
    public static final int ALLOC_STATUS_OFFSET = 57;

    /**
     * Where {@link #tradeDateOptional()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OPTIONAL_OFFSET = 58;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 60;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 68;

    /**
     * Where {@link #senderLocation()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_OFFSET = 69;

    /**
     * Where {@link #enteringTrader()} starts, from the message's start.
     */
    public static final int ENTERING_TRADER_OFFSET = 79;

    private final TextView senderLocationView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView enteringTraderView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AllocationReportMessage() {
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
     * sessionID
     *
     * @return the value
     */
    public long sessionId() {
        return Codec.getIntLE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * EventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte eventIndicator() {
        return buffer.getByte(offset + EVENT_INDICATOR_OFFSET);
    }

    /**
     * PossResend
     *
     * @return bit 0 of {@link #eventIndicator()}
     */
    public boolean eventIndicatorPossResend() {
        return (eventIndicator() & 1L) != 0L;
    }

    /**
     * LowPriority
     *
     * @return bit 1 of {@link #eventIndicator()}
     */
    public boolean eventIndicatorLowPriority() {
        return ((eventIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 2 through 7 of {@link #eventIndicator()}
     */
    public int eventIndicatorReserved3To() {
        return (int) ((eventIndicator() >>> 2) & 0x3FL);
    }

    /**
     * marketSegmentID
     *
     * @return the value
     */
    public short marketSegmentIdOptional() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * allocID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long allocId() {
        return Codec.getLongLE(buffer, offset + ALLOC_ID_OFFSET);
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
     * allocReportID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long allocReportId() {
        return Codec.getLongLE(buffer, offset + ALLOC_REPORT_ID_OFFSET);
    }

    /**
     * allocTransType
     *
     * @return the value, or null when the protocol declares none for {@link #allocTransTypeRaw()}
     */
    public AllocTransType allocTransType() {
        return AllocTransType.get(allocTransTypeRaw());
    }

    /**
     * allocTransType
     *
     * @return the value as it was sent
     */
    public char allocTransTypeRaw() {
        return (char) (buffer.getByte(offset + ALLOC_TRANS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * allocReportType
     *
     * @return the value, or null when the protocol declares none for {@link #allocReportTypeRaw()}
     */
    public AllocReportType allocReportType() {
        return AllocReportType.get(allocReportTypeRaw());
    }

    /**
     * allocReportType
     *
     * @return the value as it was sent
     */
    public char allocReportTypeRaw() {
        return (char) (buffer.getByte(offset + ALLOC_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * allocNoOrdersType
     *
     * @return the value, or null when the protocol declares none for {@link #allocNoOrdersTypeRaw()}
     */
    public AllocNoOrdersType allocNoOrdersType() {
        return AllocNoOrdersType.get(allocNoOrdersTypeRaw());
    }

    /**
     * allocNoOrdersType
     *
     * @return the value as it was sent
     */
    public char allocNoOrdersTypeRaw() {
        return (char) (buffer.getByte(offset + ALLOC_NO_ORDERS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * allocRejCode
     *
     * @return the value
     */
    public long allocRejCode() {
        return Codec.getIntLE(buffer, offset + ALLOC_REJ_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * allocStatus
     *
     * @return the value, or null when the protocol declares none for {@link #allocStatusRaw()}
     */
    public AllocStatus allocStatus() {
        return AllocStatus.get(allocStatusRaw());
    }

    /**
     * allocStatus
     *
     * @return the value as it was sent
     */
    public char allocStatusRaw() {
        return (char) (buffer.getByte(offset + ALLOC_STATUS_OFFSET) & 0xFF);
    }

    /**
     * tradeDate
     *
     * @return the value
     */
    public int tradeDateOptional() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OPTIONAL_OFFSET) & 0xFFFF;
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * senderLocation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderLocation() {
        return senderLocationView.wrap(buffer, offset + SENDER_LOCATION_OFFSET);
    }

    /**
     * enteringTrader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView enteringTrader() {
        return enteringTraderView.wrap(buffer, offset + ENTERING_TRADER_OFFSET);
    }

    /**
     * enteringTrader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long enteringTraderRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ENTERING_TRADER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", eventIndicator=").append(eventIndicator());
        builder.append(", marketSegmentIdOptional=").append(marketSegmentIdOptional());
        builder.append(", allocId=").append(Long.toUnsignedString(allocId()));
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", allocReportId=").append(Long.toUnsignedString(allocReportId()));
        AllocTransType allocTransType = allocTransType();
        if (allocTransType == null) {
            builder.append(", allocTransType=").append(allocTransTypeRaw());
        }
        else {
            builder.append(", allocTransType=").append(allocTransType.name());
        }
        AllocReportType allocReportType = allocReportType();
        if (allocReportType == null) {
            builder.append(", allocReportType=").append(allocReportTypeRaw());
        }
        else {
            builder.append(", allocReportType=").append(allocReportType.name());
        }
        AllocNoOrdersType allocNoOrdersType = allocNoOrdersType();
        if (allocNoOrdersType == null) {
            builder.append(", allocNoOrdersType=").append(allocNoOrdersTypeRaw());
        }
        else {
            builder.append(", allocNoOrdersType=").append(allocNoOrdersType.name());
        }
        builder.append(", allocRejCode=").append(allocRejCode());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        AllocStatus allocStatus = allocStatus();
        if (allocStatus == null) {
            builder.append(", allocStatus=").append(allocStatusRaw());
        }
        else {
            builder.append(", allocStatus=").append(allocStatus.name());
        }
        builder.append(", tradeDateOptional=").append(tradeDateOptional());
        builder.append(", transactTime=").append(transactTime());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", senderLocation=").append(senderLocation());
        builder.append(", enteringTrader=").append(enteringTrader());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
