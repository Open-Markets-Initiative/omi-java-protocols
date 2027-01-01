package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.OrdStatusTrd;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.OrdTypeOptional;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.PossRetransFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.Side;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.FillsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.FillsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.SpreadLegOrderEventsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.SpreadLegOrderEventsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;

/**
 * Represents the ExecutionReportTradeSpreadLeg message from the iLink3 protocol.
 *
 * <p>
 * The Execution Report - Trade Spread Leg message is sent upon fill or partial fill of a client order for spread leg instruments.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportTradeSpreadLeg extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Trade Spread Leg";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 225;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 4;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 12;

    /**
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 52;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 72;

    /**
     * Where {@link #volatilityMantissa()} starts, from the message's start.
     */
    public static final int VOLATILITY_MANTISSA_OFFSET = 92;

    /**
     * Where {@link #volatilityExponent()} starts, from the message's start.
     */
    public static final int VOLATILITY_EXPONENT_OFFSET = 100;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 101;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 109;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 9;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 117;

    /**
     * Where {@link #underlyingPx()} starts, from the message's start.
     */
    public static final int UNDERLYING_PX_OFFSET = 125;

    /**
     * The decimal places of {@link #underlyingPx()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_PX_DECIMALS = 9;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 133;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 141;

    /**
     * Where {@link #secExecId()} starts, from the message's start.
     */
    public static final int SEC_EXEC_ID_OFFSET = 149;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 157;

    /**
     * Where {@link #optionDeltaMantissa()} starts, from the message's start.
     */
    public static final int OPTION_DELTA_MANTISSA_OFFSET = 162;

    /**
     * Where {@link #optionDeltaExponent()} starts, from the message's start.
     */
    public static final int OPTION_DELTA_EXPONENT_OFFSET = 166;

    /**
     * Where {@link #timeToExpirationMantissa()} starts, from the message's start.
     */
    public static final int TIME_TO_EXPIRATION_MANTISSA_OFFSET = 167;

    /**
     * Where {@link #timeToExpirationExponent()} starts, from the message's start.
     */
    public static final int TIME_TO_EXPIRATION_EXPONENT_OFFSET = 171;

    /**
     * Where {@link #riskFreeRateMantissa()} starts, from the message's start.
     */
    public static final int RISK_FREE_RATE_MANTISSA_OFFSET = 172;

    /**
     * Where {@link #riskFreeRateExponent()} starts, from the message's start.
     */
    public static final int RISK_FREE_RATE_EXPONENT_OFFSET = 176;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 177;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 181;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 185;

    /**
     * Where {@link #sideTradeId()} starts, from the message's start.
     */
    public static final int SIDE_TRADE_ID_OFFSET = 189;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 193;

    /**
     * Where {@link #ordStatusTrd()} starts, from the message's start.
     */
    public static final int ORD_STATUS_TRD_OFFSET = 195;

    /**
     * Where {@link #ordTypeOptional()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OPTIONAL_OFFSET = 196;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 197;

    /**
     * Where {@link #possRetransFlag()} starts, from the message's start.
     */
    public static final int POSS_RETRANS_FLAG_OFFSET = 198;

    /**
     * Where {@link #settlDate()} starts, from the message's start.
     */
    public static final int SETTL_DATE_OFFSET = 199;

    /**
     * Where {@link #calculatedCcyLastQtyMantissa()} starts, from the message's start.
     */
    public static final int CALCULATED_CCY_LAST_QTY_MANTISSA_OFFSET = 201;

    /**
     * Where {@link #calculatedCcyLastQtyExponent()} starts, from the message's start.
     */
    public static final int CALCULATED_CCY_LAST_QTY_EXPONENT_OFFSET = 209;

    /**
     * Where {@link #grossTradeAmtMantissa()} starts, from the message's start.
     */
    public static final int GROSS_TRADE_AMT_MANTISSA_OFFSET = 210;

    /**
     * Where {@link #grossTradeAmtExponent()} starts, from the message's start.
     */
    public static final int GROSS_TRADE_AMT_EXPONENT_OFFSET = 218;

    /**
     * Where {@link #fillsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int FILLS_GROUPS_BLOCK_LENGTH_OFFSET = 219;

    /**
     * Where {@link #fillsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int FILLS_GROUPS_NUM_IN_GROUP_OFFSET = 221;

    /**
     * Where {@link #fillsGroup()} starts, from the message's start.
     */
    public static final int FILLS_GROUP_OFFSET = 222;

    private final TextView execIdView = new TextView(40, (byte) '\u0000', false, true);

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final FillsGroupList fillsGroupList = new FillsGroupList();

    private final SpreadLegOrderEventsGroupList spreadLegOrderEventsGroupList = new SpreadLegOrderEventsGroupList();

    private int fillsGroupStart;

    private int fillsGroupCount;

    private int fillsGroupStride;

    private int fillsGroupEnd;

    private int spreadLegOrderEventsGroupStart;

    private int spreadLegOrderEventsGroupCount;

    private int spreadLegOrderEventsGroupStride;

    private int spreadLegOrderEventsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportTradeSpreadLeg() {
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

        at = FILLS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = fillsGroupsNumInGroup();
        stride = fillsGroupsBlockLength();
        if (stride < FillsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Execution Report Trade Spread Leg states its Fills Group entries are " + stride + " bytes, fewer than the " + FillsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        fillsGroupStart = (int) at;
        fillsGroupCount = (int) count;
        fillsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        fillsGroupEnd = (int) at;

        at = fillsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = spreadLegOrderEventsGroupsNumInGroup();
        stride = spreadLegOrderEventsGroupsBlockLength();
        if (stride < SpreadLegOrderEventsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Execution Report Trade Spread Leg states its Spread Leg Order Events Group entries are " + stride + " bytes, fewer than the " + SpreadLegOrderEventsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        spreadLegOrderEventsGroupStart = (int) at;
        spreadLegOrderEventsGroupCount = (int) count;
        spreadLegOrderEventsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        spreadLegOrderEventsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Sequence number as assigned to message
     *
     * @return the value
     */
    public long seqNum() {
        return Codec.getIntLE(buffer, offset + SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Session Identifier defined as type long (uInt64); recommended to use timestamp as number of microseconds since epoch (Jan 1, 1970)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long uuid() {
        return Codec.getLongLE(buffer, offset + UUID_OFFSET);
    }

    /**
     * Unique identifier of execution message as assigned by the exchange and is unique per day across all instruments and across all good till orders.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView execId() {
        return execIdView.wrap(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Operator ID. Should be unique per Firm ID. Assigned value used to identify specific message originator. Represents last individual or team in charge of the system which modifies the order before submission to the Globex platform, or if not modified from initiator (party role=118), last individual or team in charge of the system, which submit the order to the Globex platform
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderId() {
        return senderIdView.wrap(buffer, offset + SENDER_ID_OFFSET);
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
     * mantissa
     *
     * @return the value
     */
    public long volatilityMantissa() {
        return Codec.getLongLE(buffer, offset + VOLATILITY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte volatilityExponent() {
        return buffer.getByte(offset + VOLATILITY_EXPONENT_OFFSET);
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
     * Price of this (last) fill
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Unique identifier for order as assigned by the exchange. Uniqueness is guaranteed within a single trading day across all instruments.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Underlying price associated with a derivative instrument. Price for the future used in calculating the conversion of vol. to premium for the option. Only applicable for vol quoted option trades.
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_PX_DECIMALS
     */
    public long underlyingPx() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_PX_OFFSET);
    }

    /**
     * Time the transaction represented by this ExecutionReport (35=8) occurred. Expressed as nanoseconds since epoch time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Time when the message is sent. 64-bit integer expressing the number of nano seconds since midnight January 1, 1970.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTimeEpoch() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_EPOCH_OFFSET);
    }

    /**
     * Unique identifier that allows linking id spread summary fill notice with leg fill notice and trade cancel messages
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secExecId() {
        return Codec.getLongLE(buffer, offset + SEC_EXEC_ID_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView location() {
        return locationView.wrap(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locationRaw() {
        return Codec.getUnsigned5BE(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public int optionDeltaMantissa() {
        return Codec.getIntLE(buffer, offset + OPTION_DELTA_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte optionDeltaExponent() {
        return buffer.getByte(offset + OPTION_DELTA_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public int timeToExpirationMantissa() {
        return Codec.getIntLE(buffer, offset + TIME_TO_EXPIRATION_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte timeToExpirationExponent() {
        return buffer.getByte(offset + TIME_TO_EXPIRATION_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public int riskFreeRateMantissa() {
        return Codec.getIntLE(buffer, offset + RISK_FREE_RATE_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte riskFreeRateExponent() {
        return buffer.getByte(offset + RISK_FREE_RATE_EXPONENT_OFFSET);
    }

    /**
     * Security ID as defined by CME. For the security ID list, see the security definition messages
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Quantity of shares bought/sold on this (last) fill
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity filled
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntLE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID assigned to the trade once it is received or matched by the exchange
     *
     * @return the value
     */
    public long sideTradeId() {
        return Codec.getIntLE(buffer, offset + SIDE_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates date of trading day (expressed in local time at place of trade).
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifies status of order as partially filled or completely filled
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusTrdRaw()}
     */
    public OrdStatusTrd ordStatusTrd() {
        return OrdStatusTrd.get(ordStatusTrdRaw());
    }

    /**
     * Identifies status of order as partially filled or completely filled
     *
     * @return the value as it was sent
     */
    public short ordStatusTrdRaw() {
        return (short) (buffer.getByte(offset + ORD_STATUS_TRD_OFFSET) & 0xFF);
    }

    /**
     * Order type.
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeOptionalRaw()}
     */
    public OrdTypeOptional ordTypeOptional() {
        return OrdTypeOptional.get(ordTypeOptionalRaw());
    }

    /**
     * Order type.
     *
     * @return the value as it was sent
     */
    public char ordTypeOptionalRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OPTIONAL_OFFSET) & 0xFF);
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
     * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
     *
     * @return the value, or null when the protocol declares none for {@link #possRetransFlagRaw()}
     */
    public PossRetransFlag possRetransFlag() {
        return PossRetransFlag.get(possRetransFlagRaw());
    }

    /**
     * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
     *
     * @return the value as it was sent
     */
    public short possRetransFlagRaw() {
        return (short) (buffer.getByte(offset + POSS_RETRANS_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Specific date of trade settlement
     *
     * @return the value
     */
    public int settlDate() {
        return Codec.getShortLE(buffer, offset + SETTL_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long calculatedCcyLastQtyMantissa() {
        return Codec.getLongLE(buffer, offset + CALCULATED_CCY_LAST_QTY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte calculatedCcyLastQtyExponent() {
        return buffer.getByte(offset + CALCULATED_CCY_LAST_QTY_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long grossTradeAmtMantissa() {
        return Codec.getLongLE(buffer, offset + GROSS_TRADE_AMT_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte grossTradeAmtExponent() {
        return buffer.getByte(offset + GROSS_TRADE_AMT_EXPONENT_OFFSET);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int fillsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + FILLS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short fillsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + FILLS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int spreadLegOrderEventsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfSpreadLegOrderEventsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfSpreadLegOrderEventsGroupsBlockLength() {
        return fillsGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short spreadLegOrderEventsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfSpreadLegOrderEventsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfSpreadLegOrderEventsGroupsNumInGroup() {
        return fillsGroupEnd + 2;
    }

    /**
     * Specifies the number of fill reasons included in this Execution Report
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #fillsGroupsNumInGroup()} counts
     */
    public FillsGroupList fillsGroup() {
        return fillsGroupList.wrap(buffer, offset + fillsGroupStart, fillsGroupCount, fillsGroupStride);
    }

    /**
     * Number of fills which comprise fill quantity
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #spreadLegOrderEventsGroupsNumInGroup()} counts
     */
    public SpreadLegOrderEventsGroupList spreadLegOrderEventsGroup() {
        return spreadLegOrderEventsGroupList.wrap(buffer, offset + spreadLegOrderEventsGroupStart, spreadLegOrderEventsGroupCount, spreadLegOrderEventsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seqNum=").append(seqNum());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", execId=").append(execId());
        builder.append(", senderId=").append(senderId());
        builder.append(", clordid=").append(clordid());
        builder.append(", volatilityMantissa=").append(volatilityMantissa());
        builder.append(", volatilityExponent=").append(volatilityExponent());
        builder.append(", partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", lastPx=").append(lastPx());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", underlyingPx=").append(underlyingPx());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", secExecId=").append(Long.toUnsignedString(secExecId()));
        builder.append(", location=").append(location());
        builder.append(", optionDeltaMantissa=").append(optionDeltaMantissa());
        builder.append(", optionDeltaExponent=").append(optionDeltaExponent());
        builder.append(", timeToExpirationMantissa=").append(timeToExpirationMantissa());
        builder.append(", timeToExpirationExponent=").append(timeToExpirationExponent());
        builder.append(", riskFreeRateMantissa=").append(riskFreeRateMantissa());
        builder.append(", riskFreeRateExponent=").append(riskFreeRateExponent());
        builder.append(", securityId=").append(securityId());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", sideTradeId=").append(sideTradeId());
        builder.append(", tradeDate=").append(tradeDate());
        OrdStatusTrd ordStatusTrd = ordStatusTrd();
        if (ordStatusTrd == null) {
            builder.append(", ordStatusTrd=").append(ordStatusTrdRaw());
        }
        else {
            builder.append(", ordStatusTrd=").append(ordStatusTrd.name());
        }
        OrdTypeOptional ordTypeOptional = ordTypeOptional();
        if (ordTypeOptional == null) {
            builder.append(", ordTypeOptional=").append(ordTypeOptionalRaw());
        }
        else {
            builder.append(", ordTypeOptional=").append(ordTypeOptional.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        PossRetransFlag possRetransFlag = possRetransFlag();
        if (possRetransFlag == null) {
            builder.append(", possRetransFlag=").append(possRetransFlagRaw());
        }
        else {
            builder.append(", possRetransFlag=").append(possRetransFlag.name());
        }
        builder.append(", settlDate=").append(settlDate());
        builder.append(", calculatedCcyLastQtyMantissa=").append(calculatedCcyLastQtyMantissa());
        builder.append(", calculatedCcyLastQtyExponent=").append(calculatedCcyLastQtyExponent());
        builder.append(", grossTradeAmtMantissa=").append(grossTradeAmtMantissa());
        builder.append(", grossTradeAmtExponent=").append(grossTradeAmtExponent());
        builder.append(", fillsGroupsBlockLength=").append(fillsGroupsBlockLength());
        builder.append(", fillsGroupsNumInGroup=").append(fillsGroupsNumInGroup());
        builder.append(", spreadLegOrderEventsGroupsBlockLength=").append(spreadLegOrderEventsGroupsBlockLength());
        builder.append(", spreadLegOrderEventsGroupsNumInGroup=").append(spreadLegOrderEventsGroupsNumInGroup());
        builder.append(", fillsGroup=[");
        FillsGroupList entries = fillsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", spreadLegOrderEventsGroup=[");
        SpreadLegOrderEventsGroupList entries1 = spreadLegOrderEventsGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
