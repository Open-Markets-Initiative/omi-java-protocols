package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.ContraryInstructionIndicator;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.PosTransType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.TextView;

/**
 * Represents the PositionMaintenanceRequestMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * PositionMaintenanceRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PositionMaintenanceRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Position Maintenance Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 75;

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
     * Where {@link #posReqId()} starts, from the message's start.
     */
    public static final int POS_REQ_ID_OFFSET = 18;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 26;

    /**
     * Where {@link #thresholdAmount()} starts, from the message's start.
     */
    public static final int THRESHOLD_AMOUNT_OFFSET = 34;

    /**
     * The decimal places of {@link #thresholdAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int THRESHOLD_AMOUNT_DECIMALS = 4;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 42;

    /**
     * Where {@link #senderLocation()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_OFFSET = 46;

    /**
     * Where {@link #posTransType()} starts, from the message's start.
     */
    public static final int POS_TRANS_TYPE_OFFSET = 56;

    /**
     * Where {@link #clearingBusinessDate()} starts, from the message's start.
     */
    public static final int CLEARING_BUSINESS_DATE_OFFSET = 57;

    /**
     * Where {@link #contraryInstructionIndicator()} starts, from the message's start.
     */
    public static final int CONTRARY_INSTRUCTION_INDICATOR_OFFSET = 59;

    /**
     * Where {@link #enteringTrader()} starts, from the message's start.
     */
    public static final int ENTERING_TRADER_OFFSET = 60;

    /**
     * Where {@link #longQty()} starts, from the message's start.
     */
    public static final int LONG_QTY_OFFSET = 65;

    /**
     * Where {@link #deskIdDeskIdLength()} starts, from the message's start.
     */
    public static final int DESK_ID_DESK_ID_LENGTH_OFFSET = 73;

    /**
     * Where {@link #deskIdData()} starts, from the message's start.
     */
    public static final int DESK_ID_DATA_OFFSET = 74;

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
    public PositionMaintenanceRequestMessage() {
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
            throw new DecodeException("Position Maintenance Request Message states a Desk Id Data of " + count + " bytes");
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
            throw new DecodeException("Position Maintenance Request Message states a Memo Data of " + count + " bytes");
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
     * posReqID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long posReqId() {
        return Codec.getLongLE(buffer, offset + POS_REQ_ID_OFFSET);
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
     * thresholdAmount
     *
     * @return the raw integer, the value times ten to the power of THRESHOLD_AMOUNT_DECIMALS
     */
    public long thresholdAmount() {
        return Codec.getLongLE(buffer, offset + THRESHOLD_AMOUNT_OFFSET);
    }

    /**
     * account
     *
     * @return the value
     */
    public long account() {
        return Codec.getIntLE(buffer, offset + ACCOUNT_OFFSET) & 0xFFFFFFFFL;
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
     * posTransType
     *
     * @return the value, or null when the protocol declares none for {@link #posTransTypeRaw()}
     */
    public PosTransType posTransType() {
        return PosTransType.get(posTransTypeRaw());
    }

    /**
     * posTransType
     *
     * @return the value as it was sent
     */
    public short posTransTypeRaw() {
        return (short) (buffer.getByte(offset + POS_TRANS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * clearingBusinessDate
     *
     * @return the value
     */
    public int clearingBusinessDate() {
        return Codec.getShortLE(buffer, offset + CLEARING_BUSINESS_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * contraryInstructionIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #contraryInstructionIndicatorRaw()}
     */
    public ContraryInstructionIndicator contraryInstructionIndicator() {
        return ContraryInstructionIndicator.get(contraryInstructionIndicatorRaw());
    }

    /**
     * contraryInstructionIndicator
     *
     * @return the value as it was sent
     */
    public short contraryInstructionIndicatorRaw() {
        return (short) (buffer.getByte(offset + CONTRARY_INSTRUCTION_INDICATOR_OFFSET) & 0xFF);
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
     * longQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long longQty() {
        return Codec.getLongLE(buffer, offset + LONG_QTY_OFFSET);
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
        builder.append(", posReqId=").append(Long.toUnsignedString(posReqId()));
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", thresholdAmount=").append(thresholdAmount());
        builder.append(", account=").append(account());
        builder.append(", senderLocation=").append(senderLocation());
        PosTransType posTransType = posTransType();
        if (posTransType == null) {
            builder.append(", posTransType=").append(posTransTypeRaw());
        }
        else {
            builder.append(", posTransType=").append(posTransType.name());
        }
        builder.append(", clearingBusinessDate=").append(clearingBusinessDate());
        ContraryInstructionIndicator contraryInstructionIndicator = contraryInstructionIndicator();
        if (contraryInstructionIndicator == null) {
            builder.append(", contraryInstructionIndicator=").append(contraryInstructionIndicatorRaw());
        }
        else {
            builder.append(", contraryInstructionIndicator=").append(contraryInstructionIndicator.name());
        }
        builder.append(", enteringTrader=").append(enteringTrader());
        builder.append(", longQty=").append(Long.toUnsignedString(longQty()));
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
