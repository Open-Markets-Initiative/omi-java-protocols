package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums.AllocNoOrdersType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums.AllocTransType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.enums.AllocType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.TextView;

/**
 * Represents the AllocationInstructionMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * AllocationInstructionMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AllocationInstructionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Allocation Instruction Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 88;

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
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 16;

    /**
     * Where {@link #padding()} starts, from the message's start.
     */
    public static final int PADDING_OFFSET = 17;

    /**
     * Where {@link #allocId()} starts, from the message's start.
     */
    public static final int ALLOC_ID_OFFSET = 18;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 26;

    /**
     * Where {@link #allocTransType()} starts, from the message's start.
     */
    public static final int ALLOC_TRANS_TYPE_OFFSET = 34;

    /**
     * Where {@link #allocType()} starts, from the message's start.
     */
    public static final int ALLOC_TYPE_OFFSET = 35;

    /**
     * Where {@link #allocNoOrdersType()} starts, from the message's start.
     */
    public static final int ALLOC_NO_ORDERS_TYPE_OFFSET = 36;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 37;

    /**
     * Where {@link #senderLocation()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_OFFSET = 45;

    /**
     * Where {@link #enteringTrader()} starts, from the message's start.
     */
    public static final int ENTERING_TRADER_OFFSET = 55;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 60;

    /**
     * Where {@link #tradeDateOptional()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OPTIONAL_OFFSET = 64;

    /**
     * Where {@link #individualAllocId()} starts, from the message's start.
     */
    public static final int INDIVIDUAL_ALLOC_ID_OFFSET = 66;

    /**
     * Where {@link #allocAccount()} starts, from the message's start.
     */
    public static final int ALLOC_ACCOUNT_OFFSET = 74;

    /**
     * Where {@link #allocQty()} starts, from the message's start.
     */
    public static final int ALLOC_QTY_OFFSET = 78;

    /**
     * Where {@link #deskIdDeskIdLength()} starts, from the message's start.
     */
    public static final int DESK_ID_DESK_ID_LENGTH_OFFSET = 86;

    /**
     * Where {@link #deskIdData()} starts, from the message's start.
     */
    public static final int DESK_ID_DATA_OFFSET = 87;

    private final TextView senderLocationView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView enteringTraderView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView deskIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView memoDataView = new TextView(0, (byte) ' ', false, false);

    private int deskIdDataStart;

    private int deskIdDataEnd;

    private int memoDataStart;

    private int memoDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AllocationInstructionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = DESK_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = deskIdDeskIdLength();
        if (count < 0) {
            throw new DecodeException("Allocation Instruction Message states a Desk Id Data of " + count + " bytes");
        }
        deskIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        deskIdDataEnd = (int) at;

        at = deskIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = memoMemoLength();
        if (count < 0) {
            throw new DecodeException("Allocation Instruction Message states a Memo Data of " + count + " bytes");
        }
        memoDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        memoDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * marketSegmentID
     *
     * @return the value
     */
    public short marketSegmentId() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    /**
     * padding
     *
     * @return the character
     */
    public char padding() {
        return (char) (buffer.getByte(offset + PADDING_OFFSET) & 0xFF);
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
     * allocType
     *
     * @return the value, or null when the protocol declares none for {@link #allocTypeRaw()}
     */
    public AllocType allocType() {
        return AllocType.get(allocTypeRaw());
    }

    /**
     * allocType
     *
     * @return the value as it was sent
     */
    public char allocTypeRaw() {
        return (char) (buffer.getByte(offset + ALLOC_TYPE_OFFSET) & 0xFF);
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
     * quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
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

    /**
     * tradeID
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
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
     * individualAllocID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long individualAllocId() {
        return Codec.getLongLE(buffer, offset + INDIVIDUAL_ALLOC_ID_OFFSET);
    }

    /**
     * allocAccount
     *
     * @return the value
     */
    public long allocAccount() {
        return Codec.getIntLE(buffer, offset + ALLOC_ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * allocQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long allocQty() {
        return Codec.getLongLE(buffer, offset + ALLOC_QTY_OFFSET);
    }

    /**
     * Length of trading desk identification.
     *
     * @return the value
     */
    public short deskIdDeskIdLength() {
        return (short) (buffer.getByte(offset + DESK_ID_DESK_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Trading desk identification in ASCII format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView deskIdData() {
        return deskIdDataView.wrap(buffer, offset + DESK_ID_DATA_OFFSET, deskIdDataEnd - deskIdDataStart);
    }

    /**
     * Length of free format text field defined by client.
     *
     * @return the value
     */
    public short memoMemoLength() {
        return (short) (buffer.getByte(offset + offsetOfMemoMemoLength()) & 0xFF);
    }

    private int offsetOfMemoMemoLength() {
        return deskIdDataEnd;
    }

    /**
     * Free ASCII format text field defined by client.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView memoData() {
        return memoDataView.wrap(buffer, offset + offsetOfMemoData(), memoDataEnd - memoDataStart);
    }

    private int offsetOfMemoData() {
        return deskIdDataEnd + 1;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", padding=").append(padding());
        builder.append(", allocId=").append(Long.toUnsignedString(allocId()));
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        AllocTransType allocTransType = allocTransType();
        if (allocTransType == null) {
            builder.append(", allocTransType=").append(allocTransTypeRaw());
        }
        else {
            builder.append(", allocTransType=").append(allocTransType.name());
        }
        AllocType allocType = allocType();
        if (allocType == null) {
            builder.append(", allocType=").append(allocTypeRaw());
        }
        else {
            builder.append(", allocType=").append(allocType.name());
        }
        AllocNoOrdersType allocNoOrdersType = allocNoOrdersType();
        if (allocNoOrdersType == null) {
            builder.append(", allocNoOrdersType=").append(allocNoOrdersTypeRaw());
        }
        else {
            builder.append(", allocNoOrdersType=").append(allocNoOrdersType.name());
        }
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", senderLocation=").append(senderLocation());
        builder.append(", enteringTrader=").append(enteringTrader());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", tradeDateOptional=").append(tradeDateOptional());
        builder.append(", individualAllocId=").append(Long.toUnsignedString(individualAllocId()));
        builder.append(", allocAccount=").append(allocAccount());
        builder.append(", allocQty=").append(Long.toUnsignedString(allocQty()));
        builder.append(", deskIdDeskIdLength=").append(deskIdDeskIdLength());
        builder.append(", deskIdData=").append(deskIdData());
        builder.append(", memoMemoLength=").append(memoMemoLength());
        builder.append(", memoData=").append(memoData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
