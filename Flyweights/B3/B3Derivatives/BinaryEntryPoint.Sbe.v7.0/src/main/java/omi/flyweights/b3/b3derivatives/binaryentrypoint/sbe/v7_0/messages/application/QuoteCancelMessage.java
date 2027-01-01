package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_0.types.TextView;

/**
 * Represents the QuoteCancelMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * QuoteCancelMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Cancel Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 63;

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
     * Where {@link #possResend()} starts, from the message's start.
     */
    public static final int POSS_RESEND_OFFSET = 16;

    /**
     * Where {@link #marketSegmentIdOptional()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OPTIONAL_OFFSET = 17;

    /**
     * Where {@link #paddingChar()} starts, from the message's start.
     */
    public static final int PADDING_CHAR_OFFSET = 18;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 20;

    /**
     * Where {@link #quoteIdOptional()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OPTIONAL_OFFSET = 28;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 36;

    /**
     * Where {@link #senderLocation()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_OFFSET = 40;

    /**
     * Where {@link #enteringTrader()} starts, from the message's start.
     */
    public static final int ENTERING_TRADER_OFFSET = 50;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 55;

    /**
     * Where {@link #quoteReqIdQuoteReqIdLength()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_QUOTE_REQ_ID_LENGTH_OFFSET = 60;

    /**
     * Where {@link #quoteReqIdData()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_DATA_OFFSET = 61;

    private final TextView paddingCharView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView senderLocationView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView enteringTraderView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView executingTraderView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView quoteReqIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView deskIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView memoDataView = new TextView(0, (byte) ' ', false, false);

    private int quoteReqIdDataStart;

    private int quoteReqIdDataEnd;

    private int deskIdDataStart;

    private int deskIdDataEnd;

    private int memoDataStart;

    private int memoDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteCancelMessage() {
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

        at = QUOTE_REQ_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteReqIdQuoteReqIdLength();
        if (count < 0) {
            throw new DecodeException("Quote Cancel Message states a Quote Req Id Data of " + count + " bytes");
        }
        quoteReqIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quoteReqIdDataEnd = (int) at;

        at = quoteReqIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = deskIdDeskIdLength();
        if (count < 0) {
            throw new DecodeException("Quote Cancel Message states a Desk Id Data of " + count + " bytes");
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
            throw new DecodeException("Quote Cancel Message states a Memo Data of " + count + " bytes");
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
     * possResend
     *
     * @return the value
     */
    public short possResend() {
        return (short) (buffer.getByte(offset + POSS_RESEND_OFFSET) & 0xFF);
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
     * padding
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView paddingChar() {
        return paddingCharView.wrap(buffer, offset + PADDING_CHAR_OFFSET);
    }

    /**
     * padding
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long paddingCharRaw() {
        return (Codec.getShortBE(buffer, offset + PADDING_CHAR_OFFSET) & 0xFFFFL);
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
     * quoteID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteIdOptional() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OPTIONAL_OFFSET);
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
     * executingTrader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executingTrader() {
        return executingTraderView.wrap(buffer, offset + EXECUTING_TRADER_OFFSET);
    }

    /**
     * executingTrader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long executingTraderRaw() {
        return Codec.getUnsigned5BE(buffer, offset + EXECUTING_TRADER_OFFSET);
    }

    /**
     * Quote Req Id Length
     *
     * @return the value
     */
    public short quoteReqIdQuoteReqIdLength() {
        return (short) (buffer.getByte(offset + QUOTE_REQ_ID_QUOTE_REQ_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Quote Req Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView quoteReqIdData() {
        return quoteReqIdDataView.wrap(buffer, offset + QUOTE_REQ_ID_DATA_OFFSET, quoteReqIdDataEnd - quoteReqIdDataStart);
    }

    /**
     * Length of trading desk identification.
     *
     * @return the value
     */
    public short deskIdDeskIdLength() {
        return (short) (buffer.getByte(offset + offsetOfDeskIdDeskIdLength()) & 0xFF);
    }

    private int offsetOfDeskIdDeskIdLength() {
        return quoteReqIdDataEnd;
    }

    /**
     * Trading desk identification in ASCII format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView deskIdData() {
        return deskIdDataView.wrap(buffer, offset + offsetOfDeskIdData(), deskIdDataEnd - deskIdDataStart);
    }

    private int offsetOfDeskIdData() {
        return quoteReqIdDataEnd + 1;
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
        builder.append(", possResend=").append(possResend());
        builder.append(", marketSegmentIdOptional=").append(marketSegmentIdOptional());
        builder.append(", paddingChar=").append(paddingChar());
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", quoteIdOptional=").append(Long.toUnsignedString(quoteIdOptional()));
        builder.append(", account=").append(account());
        builder.append(", senderLocation=").append(senderLocation());
        builder.append(", enteringTrader=").append(enteringTrader());
        builder.append(", executingTrader=").append(executingTrader());
        builder.append(", quoteReqIdQuoteReqIdLength=").append(quoteReqIdQuoteReqIdLength());
        builder.append(", quoteReqIdData=").append(quoteReqIdData());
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
