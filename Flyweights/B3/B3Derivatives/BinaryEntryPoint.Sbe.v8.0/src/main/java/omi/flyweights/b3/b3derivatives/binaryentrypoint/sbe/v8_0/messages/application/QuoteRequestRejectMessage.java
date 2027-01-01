package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.enums.SettlTypeOptional;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.groups.SidesGroupEntry;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.groups.SidesGroupList;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_0.types.TextView;

/**
 * Represents the QuoteRequestRejectMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * QuoteRequestRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteRequestRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Request Reject Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 110;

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
     * Where {@link #quoteRequestRejectReason()} starts, from the message's start.
     */
    public static final int QUOTE_REQUEST_REJECT_REASON_OFFSET = 20;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 24;

    /**
     * Where {@link #quoteIdOptional()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OPTIONAL_OFFSET = 32;

    /**
     * Where {@link #tradeIdOptional()} starts, from the message's start.
     */
    public static final int TRADE_ID_OPTIONAL_OFFSET = 40;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 44;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 48;

    /**
     * Where {@link #enteringTrader()} starts, from the message's start.
     */
    public static final int ENTERING_TRADER_OFFSET = 56;

    /**
     * Where {@link #settlTypeOptional()} starts, from the message's start.
     */
    public static final int SETTL_TYPE_OPTIONAL_OFFSET = 61;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 62;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #orderQtyOptional()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OPTIONAL_OFFSET = 70;

    /**
     * Where {@link #senderLocation()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_OFFSET = 78;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 88;

    /**
     * Where {@link #fixedRateOptional()} starts, from the message's start.
     */
    public static final int FIXED_RATE_OPTIONAL_OFFSET = 93;

    /**
     * The decimal places of {@link #fixedRateOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int FIXED_RATE_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #daysToSettlementOptional()} starts, from the message's start.
     */
    public static final int DAYS_TO_SETTLEMENT_OPTIONAL_OFFSET = 101;

    /**
     * Where {@link #sidesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int SIDES_GROUPS_BLOCK_LENGTH_OFFSET = 103;

    /**
     * Where {@link #sidesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int SIDES_GROUPS_NUM_IN_GROUP_OFFSET = 105;

    /**
     * Where {@link #sidesGroup()} starts, from the message's start.
     */
    public static final int SIDES_GROUP_OFFSET = 106;

    private final TextView paddingCharView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView enteringTraderView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView senderLocationView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView executingTraderView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView quoteReqIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView deskIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView memoDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView textDataView = new TextView(0, (byte) ' ', false, false);

    private final SidesGroupList sidesGroupList = new SidesGroupList();

    private int sidesGroupStart;

    private int sidesGroupCount;

    private int sidesGroupStride;

    private int sidesGroupEnd;

    private int quoteReqIdDataStart;

    private int quoteReqIdDataEnd;

    private int deskIdDataStart;

    private int deskIdDataEnd;

    private int memoDataStart;

    private int memoDataEnd;

    private int textDataStart;

    private int textDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteRequestRejectMessage() {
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

        at = SIDES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = sidesGroupsNumInGroup();
        stride = sidesGroupsBlockLength();
        if (stride < SidesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Quote Request Reject Message states its Sides Group entries are " + stride + " bytes, fewer than the " + SidesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        sidesGroupStart = (int) at;
        sidesGroupCount = (int) count;
        sidesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        sidesGroupEnd = (int) at;

        at = sidesGroupEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteReqIdQuoteReqIdLength();
        if (count < 0) {
            throw new DecodeException("Quote Request Reject Message states a Quote Req Id Data of " + count + " bytes");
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
            throw new DecodeException("Quote Request Reject Message states a Desk Id Data of " + count + " bytes");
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
            throw new DecodeException("Quote Request Reject Message states a Memo Data of " + count + " bytes");
        }
        memoDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        memoDataEnd = (int) at;

        at = memoDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = textTextLength();
        if (count < 0) {
            throw new DecodeException("Quote Request Reject Message states a Text Data of " + count + " bytes");
        }
        textDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        textDataEnd = (int) at;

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
     * quoteRequestRejectReason
     *
     * @return the value
     */
    public long quoteRequestRejectReason() {
        return Codec.getIntLE(buffer, offset + QUOTE_REQUEST_REJECT_REASON_OFFSET) & 0xFFFFFFFFL;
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
     * tradeID
     *
     * @return the value
     */
    public long tradeIdOptional() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * contraBroker
     *
     * @return the value
     */
    public long contraBroker() {
        return Codec.getIntLE(buffer, offset + CONTRA_BROKER_OFFSET) & 0xFFFFFFFFL;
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
     * settlType
     *
     * @return the value, or null when the protocol declares none for {@link #settlTypeOptionalRaw()}
     */
    public SettlTypeOptional settlTypeOptional() {
        return SettlTypeOptional.get(settlTypeOptionalRaw());
    }

    /**
     * settlType
     *
     * @return the value as it was sent
     */
    public char settlTypeOptionalRaw() {
        return (char) (buffer.getByte(offset + SETTL_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_OPTIONAL_DECIMALS
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
    }

    /**
     * orderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQtyOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OPTIONAL_OFFSET);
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
     * fixedRate
     *
     * @return the raw integer, the value times ten to the power of FIXED_RATE_OPTIONAL_DECIMALS
     */
    public long fixedRateOptional() {
        return Codec.getLongLE(buffer, offset + FIXED_RATE_OPTIONAL_OFFSET);
    }

    /**
     * daysToSettlement
     *
     * @return the value
     */
    public int daysToSettlementOptional() {
        return Codec.getShortLE(buffer, offset + DAYS_TO_SETTLEMENT_OPTIONAL_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int sidesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + SIDES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short sidesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + SIDES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Quote Req Id Length
     *
     * @return the value
     */
    public short quoteReqIdQuoteReqIdLength() {
        return (short) (buffer.getByte(offset + offsetOfQuoteReqIdQuoteReqIdLength()) & 0xFF);
    }

    private int offsetOfQuoteReqIdQuoteReqIdLength() {
        return sidesGroupEnd;
    }

    /**
     * Quote Req Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView quoteReqIdData() {
        return quoteReqIdDataView.wrap(buffer, offset + offsetOfQuoteReqIdData(), quoteReqIdDataEnd - quoteReqIdDataStart);
    }

    private int offsetOfQuoteReqIdData() {
        return sidesGroupEnd + 1;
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

    /**
     * Length of free format text string generated by exchange.
     *
     * @return the value
     */
    public short textTextLength() {
        return (short) (buffer.getByte(offset + offsetOfTextTextLength()) & 0xFF);
    }

    private int offsetOfTextTextLength() {
        return memoDataEnd;
    }

    /**
     * Free ASCII format text string generated by exchange.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView textData() {
        return textDataView.wrap(buffer, offset + offsetOfTextData(), textDataEnd - textDataStart);
    }

    private int offsetOfTextData() {
        return memoDataEnd + 1;
    }

    /**
     * noSides
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #sidesGroupsNumInGroup()} counts
     */
    public SidesGroupList sidesGroup() {
        return sidesGroupList.wrap(buffer, offset + sidesGroupStart, sidesGroupCount, sidesGroupStride);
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
        builder.append(", quoteRequestRejectReason=").append(quoteRequestRejectReason());
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", quoteIdOptional=").append(Long.toUnsignedString(quoteIdOptional()));
        builder.append(", tradeIdOptional=").append(tradeIdOptional());
        builder.append(", contraBroker=").append(contraBroker());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", enteringTrader=").append(enteringTrader());
        SettlTypeOptional settlTypeOptional = settlTypeOptional();
        if (settlTypeOptional == null) {
            builder.append(", settlTypeOptional=").append(settlTypeOptionalRaw());
        }
        else {
            builder.append(", settlTypeOptional=").append(settlTypeOptional.name());
        }
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", orderQtyOptional=").append(Long.toUnsignedString(orderQtyOptional()));
        builder.append(", senderLocation=").append(senderLocation());
        builder.append(", executingTrader=").append(executingTrader());
        builder.append(", fixedRateOptional=").append(fixedRateOptional());
        builder.append(", daysToSettlementOptional=").append(daysToSettlementOptional());
        builder.append(", sidesGroupsBlockLength=").append(sidesGroupsBlockLength());
        builder.append(", sidesGroupsNumInGroup=").append(sidesGroupsNumInGroup());
        builder.append(", quoteReqIdQuoteReqIdLength=").append(quoteReqIdQuoteReqIdLength());
        builder.append(", quoteReqIdData=").append(quoteReqIdData());
        builder.append(", deskIdDeskIdLength=").append(deskIdDeskIdLength());
        builder.append(", deskIdData=").append(deskIdData());
        builder.append(", memoMemoLength=").append(memoMemoLength());
        builder.append(", memoData=").append(memoData());
        builder.append(", textTextLength=").append(textTextLength());
        builder.append(", textData=").append(textData());
        builder.append(", sidesGroup=[");
        SidesGroupList entries = sidesGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
