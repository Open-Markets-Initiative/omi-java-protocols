package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.AccountType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.MmProtectionReset;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.Ordtype;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.RoutingInstruction;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.SelfTradePreventionInstruction;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.Side;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.TimeInForceOptional;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.TextView;

/**
 * Represents the OrderCancelReplaceRequestMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * OrderCancelReplaceRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelReplaceRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Replace Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 147;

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
     * Where {@link #ordtagid()} starts, from the message's start.
     */
    public static final int ORDTAGID_OFFSET = 18;

    /**
     * Where {@link #mmProtectionReset()} starts, from the message's start.
     */
    public static final int MM_PROTECTION_RESET_OFFSET = 19;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 20;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 28;

    /**
     * Where {@link #senderLocation()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_OFFSET = 32;

    /**
     * Where {@link #enteringTrader()} starts, from the message's start.
     */
    public static final int ENTERING_TRADER_OFFSET = 42;

    /**
     * Where {@link #selfTradePreventionInstruction()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PREVENTION_INSTRUCTION_OFFSET = 47;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 48;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 56;

    /**
     * Where {@link #ordtype()} starts, from the message's start.
     */
    public static final int ORDTYPE_OFFSET = 57;

    /**
     * Where {@link #timeInForceOptional()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OPTIONAL_OFFSET = 58;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 59;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 60;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 68;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #orderIdOptional()} starts, from the message's start.
     */
    public static final int ORDER_ID_OPTIONAL_OFFSET = 76;

    /**
     * Where {@link #origclordid()} starts, from the message's start.
     */
    public static final int ORIGCLORDID_OFFSET = 84;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 92;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 100;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 108;

    /**
     * Where {@link #executingTraderOptional()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OPTIONAL_OFFSET = 116;

    /**
     * Where {@link #routingInstruction()} starts, from the message's start.
     */
    public static final int ROUTING_INSTRUCTION_OFFSET = 121;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 122;

    /**
     * Where {@link #custodian()} starts, from the message's start.
     */
    public static final int CUSTODIAN_OFFSET = 124;

    /**
     * Where {@link #custodyAccount()} starts, from the message's start.
     */
    public static final int CUSTODY_ACCOUNT_OFFSET = 128;

    /**
     * Where {@link #custodyAllocationType()} starts, from the message's start.
     */
    public static final int CUSTODY_ALLOCATION_TYPE_OFFSET = 132;

    /**
     * Where {@link #prefix()} starts, from the message's start.
     */
    public static final int PREFIX_OFFSET = 136;

    /**
     * Where {@link #document()} starts, from the message's start.
     */
    public static final int DOCUMENT_OFFSET = 140;

    /**
     * Where {@link #deprecatedInvestorIdDeprecatedInvestorIdLength()} starts, from the message's start.
     */
    public static final int DEPRECATED_INVESTOR_ID_DEPRECATED_INVESTOR_ID_LENGTH_OFFSET = 144;

    /**
     * Where {@link #deprecatedInvestorIdData()} starts, from the message's start.
     */
    public static final int DEPRECATED_INVESTOR_ID_DATA_OFFSET = 145;

    private final TextView senderLocationView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView enteringTraderView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView executingTraderOptionalView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView deprecatedInvestorIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView deskIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView memoDataView = new TextView(0, (byte) ' ', false, false);

    private int deprecatedInvestorIdDataStart;

    private int deprecatedInvestorIdDataEnd;

    private int deskIdDataStart;

    private int deskIdDataEnd;

    private int memoDataStart;

    private int memoDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelReplaceRequestMessage() {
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

        at = DEPRECATED_INVESTOR_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = deprecatedInvestorIdDeprecatedInvestorIdLength();
        if (count < 0) {
            throw new DecodeException("Order Cancel Replace Request Message states a Deprecated Investor Id Data of " + count + " bytes");
        }
        deprecatedInvestorIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        deprecatedInvestorIdDataEnd = (int) at;

        at = deprecatedInvestorIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = deskIdDeskIdLength();
        if (count < 0) {
            throw new DecodeException("Order Cancel Replace Request Message states a Desk Id Data of " + count + " bytes");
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
            throw new DecodeException("Order Cancel Replace Request Message states a Memo Data of " + count + " bytes");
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
     * ordTagID
     *
     * @return the value
     */
    public short ordtagid() {
        return (short) (buffer.getByte(offset + ORDTAGID_OFFSET) & 0xFF);
    }

    /**
     * mmProtectionReset
     *
     * @return the value, or null when the protocol declares none for {@link #mmProtectionResetRaw()}
     */
    public MmProtectionReset mmProtectionReset() {
        return MmProtectionReset.get(mmProtectionResetRaw());
    }

    /**
     * mmProtectionReset
     *
     * @return the value as it was sent
     */
    public short mmProtectionResetRaw() {
        return (short) (buffer.getByte(offset + MM_PROTECTION_RESET_OFFSET) & 0xFF);
    }

    /**
     * clOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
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
     * selfTradePreventionInstruction
     *
     * @return the value, or null when the protocol declares none for {@link #selfTradePreventionInstructionRaw()}
     */
    public SelfTradePreventionInstruction selfTradePreventionInstruction() {
        return SelfTradePreventionInstruction.get(selfTradePreventionInstructionRaw());
    }

    /**
     * selfTradePreventionInstruction
     *
     * @return the value as it was sent
     */
    public short selfTradePreventionInstructionRaw() {
        return (short) (buffer.getByte(offset + SELF_TRADE_PREVENTION_INSTRUCTION_OFFSET) & 0xFF);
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
     * ordType
     *
     * @return the value, or null when the protocol declares none for {@link #ordtypeRaw()}
     */
    public Ordtype ordtype() {
        return Ordtype.get(ordtypeRaw());
    }

    /**
     * ordType
     *
     * @return the value as it was sent
     */
    public char ordtypeRaw() {
        return (char) (buffer.getByte(offset + ORDTYPE_OFFSET) & 0xFF);
    }

    /**
     * timeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceOptionalRaw()}
     */
    public TimeInForceOptional timeInForceOptional() {
        return TimeInForceOptional.get(timeInForceOptionalRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public char timeInForceOptionalRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * accountType
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * accountType
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * orderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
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
     * orderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderIdOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OPTIONAL_OFFSET);
    }

    /**
     * origClOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origclordid() {
        return Codec.getLongLE(buffer, offset + ORIGCLORDID_OFFSET);
    }

    /**
     * stopPx
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     */
    public long stopPx() {
        return Codec.getLongLE(buffer, offset + STOP_PX_OFFSET);
    }

    /**
     * minQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minQty() {
        return Codec.getLongLE(buffer, offset + MIN_QTY_OFFSET);
    }

    /**
     * maxFloor
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long maxFloor() {
        return Codec.getLongLE(buffer, offset + MAX_FLOOR_OFFSET);
    }

    /**
     * executingTrader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executingTraderOptional() {
        return executingTraderOptionalView.wrap(buffer, offset + EXECUTING_TRADER_OPTIONAL_OFFSET);
    }

    /**
     * executingTrader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long executingTraderOptionalRaw() {
        return Codec.getUnsigned5BE(buffer, offset + EXECUTING_TRADER_OPTIONAL_OFFSET);
    }

    /**
     * routingInstruction
     *
     * @return the value, or null when the protocol declares none for {@link #routingInstructionRaw()}
     */
    public RoutingInstruction routingInstruction() {
        return RoutingInstruction.get(routingInstructionRaw());
    }

    /**
     * routingInstruction
     *
     * @return the value as it was sent
     */
    public short routingInstructionRaw() {
        return (short) (buffer.getByte(offset + ROUTING_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * expireDate
     *
     * @return the value
     */
    public int expireDate() {
        return Codec.getShortLE(buffer, offset + EXPIRE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * custodian
     *
     * @return the value
     */
    public long custodian() {
        return Codec.getIntLE(buffer, offset + CUSTODIAN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * custodyAccount
     *
     * @return the value
     */
    public long custodyAccount() {
        return Codec.getIntLE(buffer, offset + CUSTODY_ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * custodyAllocationType
     *
     * @return the value
     */
    public long custodyAllocationType() {
        return Codec.getIntLE(buffer, offset + CUSTODY_ALLOCATION_TYPE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * prefix
     *
     * @return the value
     */
    public int prefix() {
        return Codec.getShortLE(buffer, offset + PREFIX_OFFSET) & 0xFFFF;
    }

    /**
     * document
     *
     * @return the value
     */
    public long document() {
        return Codec.getIntLE(buffer, offset + DOCUMENT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Deprecated Investor Id Length
     *
     * @return the value
     */
    public short deprecatedInvestorIdDeprecatedInvestorIdLength() {
        return (short) (buffer.getByte(offset + DEPRECATED_INVESTOR_ID_DEPRECATED_INVESTOR_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Deprecated Investor Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView deprecatedInvestorIdData() {
        return deprecatedInvestorIdDataView.wrap(buffer, offset + DEPRECATED_INVESTOR_ID_DATA_OFFSET, deprecatedInvestorIdDataEnd - deprecatedInvestorIdDataStart);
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
        return deprecatedInvestorIdDataEnd;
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
        return deprecatedInvestorIdDataEnd + 1;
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
        builder.append(", ordtagid=").append(ordtagid());
        MmProtectionReset mmProtectionReset = mmProtectionReset();
        if (mmProtectionReset == null) {
            builder.append(", mmProtectionReset=").append(mmProtectionResetRaw());
        }
        else {
            builder.append(", mmProtectionReset=").append(mmProtectionReset.name());
        }
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", account=").append(account());
        builder.append(", senderLocation=").append(senderLocation());
        builder.append(", enteringTrader=").append(enteringTrader());
        SelfTradePreventionInstruction selfTradePreventionInstruction = selfTradePreventionInstruction();
        if (selfTradePreventionInstruction == null) {
            builder.append(", selfTradePreventionInstruction=").append(selfTradePreventionInstructionRaw());
        }
        else {
            builder.append(", selfTradePreventionInstruction=").append(selfTradePreventionInstruction.name());
        }
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        Ordtype ordtype = ordtype();
        if (ordtype == null) {
            builder.append(", ordtype=").append(ordtypeRaw());
        }
        else {
            builder.append(", ordtype=").append(ordtype.name());
        }
        TimeInForceOptional timeInForceOptional = timeInForceOptional();
        if (timeInForceOptional == null) {
            builder.append(", timeInForceOptional=").append(timeInForceOptionalRaw());
        }
        else {
            builder.append(", timeInForceOptional=").append(timeInForceOptional.name());
        }
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", orderIdOptional=").append(Long.toUnsignedString(orderIdOptional()));
        builder.append(", origclordid=").append(Long.toUnsignedString(origclordid()));
        builder.append(", stopPx=").append(stopPx());
        builder.append(", minQty=").append(Long.toUnsignedString(minQty()));
        builder.append(", maxFloor=").append(Long.toUnsignedString(maxFloor()));
        builder.append(", executingTraderOptional=").append(executingTraderOptional());
        RoutingInstruction routingInstruction = routingInstruction();
        if (routingInstruction == null) {
            builder.append(", routingInstruction=").append(routingInstructionRaw());
        }
        else {
            builder.append(", routingInstruction=").append(routingInstruction.name());
        }
        builder.append(", expireDate=").append(expireDate());
        builder.append(", custodian=").append(custodian());
        builder.append(", custodyAccount=").append(custodyAccount());
        builder.append(", custodyAllocationType=").append(custodyAllocationType());
        builder.append(", prefix=").append(prefix());
        builder.append(", document=").append(document());
        builder.append(", deprecatedInvestorIdDeprecatedInvestorIdLength=").append(deprecatedInvestorIdDeprecatedInvestorIdLength());
        builder.append(", deprecatedInvestorIdData=").append(deprecatedInvestorIdData());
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
