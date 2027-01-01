package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.ExDestination;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.LastRptRequested;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.MarketSegmentId;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.MdSubBookTypeOptional;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.SecurityRejectReason;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.SecurityResponseType;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.SecurityStatus;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups.IcebergTipDelayGroupEntry;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups.IcebergTipDelayGroupList;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups.LegsGroupEntry;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups.LegsGroupList;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups.RatePrecisionGroupEntry;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups.RatePrecisionGroupList;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups.SecAltIdGroupEntry;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups.SecAltIdGroupList;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Codec;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.DecodeException;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.TextView;

/**
 * Represents the SecurityDefinitionMessage message from the MarketData protocol.
 *
 * <p>
 * SecurityDefinitionMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 144;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 0;

    /**
     * Where {@link #applSeqNo()} starts, from the message's start.
     */
    public static final int APPL_SEQ_NO_OFFSET = 8;

    /**
     * Where {@link #lastRptRequested()} starts, from the message's start.
     */
    public static final int LAST_RPT_REQUESTED_OFFSET = 16;

    /**
     * Where {@link #securityStatus()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_OFFSET = 17;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 18;

    /**
     * Where {@link #settlType()} starts, from the message's start.
     */
    public static final int SETTL_TYPE_OFFSET = 26;

    /**
     * Where {@link #settlDate()} starts, from the message's start.
     */
    public static final int SETTL_DATE_OFFSET = 30;

    /**
     * Where {@link #fixingDate()} starts, from the message's start.
     */
    public static final int FIXING_DATE_OFFSET = 32;

    /**
     * Where {@link #currency1()} starts, from the message's start.
     */
    public static final int CURRENCY_1_OFFSET = 34;

    /**
     * Where {@link #currency2()} starts, from the message's start.
     */
    public static final int CURRENCY_2_OFFSET = 37;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 40;

    /**
     * Where {@link #bookDepthPriceThreshold()} starts, from the message's start.
     */
    public static final int BOOK_DEPTH_PRICE_THRESHOLD_OFFSET = 47;

    /**
     * The decimal places of {@link #bookDepthPriceThreshold()}: its raw integer is the value times ten to this power.
     */
    public static final int BOOK_DEPTH_PRICE_THRESHOLD_DECIMALS = 4;

    /**
     * Where {@link #depthOfBook()} starts, from the message's start.
     */
    public static final int DEPTH_OF_BOOK_OFFSET = 55;

    /**
     * Where {@link #mdPrimaryPort()} starts, from the message's start.
     */
    public static final int MD_PRIMARY_PORT_OFFSET = 59;

    /**
     * Where {@link #mdSecondaryPort()} starts, from the message's start.
     */
    public static final int MD_SECONDARY_PORT_OFFSET = 61;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 63;

    /**
     * The decimal places of {@link #minQty()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_QTY_DECIMALS = 2;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 71;

    /**
     * The decimal places of {@link #lotSize()}: its raw integer is the value times ten to this power.
     */
    public static final int LOT_SIZE_DECIMALS = 2;

    /**
     * Where {@link #exDestination()} starts, from the message's start.
     */
    public static final int EX_DESTINATION_OFFSET = 79;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 80;

    /**
     * Where {@link #mdSubBookTypeOptional()} starts, from the message's start.
     */
    public static final int MD_SUB_BOOK_TYPE_OPTIONAL_OFFSET = 81;

    /**
     * Where {@link #securityResponseType()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_TYPE_OFFSET = 82;

    /**
     * Where {@link #securityRejectReason()} starts, from the message's start.
     */
    public static final int SECURITY_REJECT_REASON_OFFSET = 83;

    /**
     * Where {@link #timedOrderMinDuration()} starts, from the message's start.
     */
    public static final int TIMED_ORDER_MIN_DURATION_OFFSET = 84;

    /**
     * Where {@link #timedOrderMaxDuration()} starts, from the message's start.
     */
    public static final int TIMED_ORDER_MAX_DURATION_OFFSET = 88;

    /**
     * Where {@link #minimumQuoteLife()} starts, from the message's start.
     */
    public static final int MINIMUM_QUOTE_LIFE_OFFSET = 92;

    /**
     * Where {@link #minIcebergOrderTipSize()} starts, from the message's start.
     */
    public static final int MIN_ICEBERG_ORDER_TIP_SIZE_OFFSET = 96;

    /**
     * The decimal places of {@link #minIcebergOrderTipSize()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_ICEBERG_ORDER_TIP_SIZE_DECIMALS = 2;

    /**
     * Where {@link #maxIcebergOrderTipSize()} starts, from the message's start.
     */
    public static final int MAX_ICEBERG_ORDER_TIP_SIZE_OFFSET = 104;

    /**
     * The decimal places of {@link #maxIcebergOrderTipSize()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_ICEBERG_ORDER_TIP_SIZE_DECIMALS = 2;

    /**
     * Where {@link #ratePrecisionGroupsBlockLength()} starts, from the message's start.
     */
    public static final int RATE_PRECISION_GROUPS_BLOCK_LENGTH_OFFSET = 112;

    /**
     * Where {@link #ratePrecisionGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int RATE_PRECISION_GROUPS_NUM_IN_GROUP_OFFSET = 114;

    /**
     * Where {@link #ratePrecisionGroupsNumGroups()} starts, from the message's start.
     */
    public static final int RATE_PRECISION_GROUPS_NUM_GROUPS_OFFSET = 116;

    /**
     * Where {@link #ratePrecisionGroupsNumVarDataFields()} starts, from the message's start.
     */
    public static final int RATE_PRECISION_GROUPS_NUM_VAR_DATA_FIELDS_OFFSET = 118;

    /**
     * Where {@link #ratePrecisionGroup()} starts, from the message's start.
     */
    public static final int RATE_PRECISION_GROUP_OFFSET = 120;

    private final TextView applIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView securityTypeView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView settlTypeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView currency1View = new TextView(3, (byte) '\u0000', false, true);

    private final TextView currency2View = new TextView(3, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(7, (byte) '\u0000', false, true);

    private final RatePrecisionGroupList ratePrecisionGroupList = new RatePrecisionGroupList();

    private final SecAltIdGroupList secAltIdGroupList = new SecAltIdGroupList();

    private final LegsGroupList legsGroupList = new LegsGroupList();

    private final IcebergTipDelayGroupList icebergTipDelayGroupList = new IcebergTipDelayGroupList();

    private int ratePrecisionGroupStart;

    private int ratePrecisionGroupCount;

    private int ratePrecisionGroupStride;

    private int ratePrecisionGroupEnd;

    private int secAltIdGroupStart;

    private int secAltIdGroupCount;

    private int secAltIdGroupStride;

    private int secAltIdGroupEnd;

    private int legsGroupStart;

    private int legsGroupCount;

    private int legsGroupStride;

    private int legsGroupEnd;

    private int icebergTipDelayGroupStart;

    private int icebergTipDelayGroupCount;

    private int icebergTipDelayGroupStride;

    private int icebergTipDelayGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionMessage() {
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

        at = RATE_PRECISION_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = ratePrecisionGroupsNumInGroup();
        stride = ratePrecisionGroupsBlockLength();
        if (stride < RatePrecisionGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Message states its Rate Precision Group entries are " + stride + " bytes, fewer than the " + RatePrecisionGroupEntry.BYTE_LENGTH + " this library reads");
        }
        ratePrecisionGroupStart = (int) at;
        ratePrecisionGroupCount = (int) count;
        ratePrecisionGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        ratePrecisionGroupEnd = (int) at;

        at = ratePrecisionGroupEnd + 8;
        if (end - offset < at) {
            return (int) at;
        }
        count = secAltIdGroupsNumInGroup();
        stride = secAltIdGroupsBlockLength();
        if (stride < SecAltIdGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Message states its Sec Alt Id Group entries are " + stride + " bytes, fewer than the " + SecAltIdGroupEntry.BYTE_LENGTH + " this library reads");
        }
        secAltIdGroupStart = (int) at;
        secAltIdGroupCount = (int) count;
        secAltIdGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        secAltIdGroupEnd = (int) at;

        at = secAltIdGroupEnd + 8;
        if (end - offset < at) {
            return (int) at;
        }
        count = legsGroupsNumInGroup();
        stride = legsGroupsBlockLength();
        if (stride < LegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Message states its Legs Group entries are " + stride + " bytes, fewer than the " + LegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        legsGroupStart = (int) at;
        legsGroupCount = (int) count;
        legsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        legsGroupEnd = (int) at;

        at = legsGroupEnd + 8;
        if (end - offset < at) {
            return (int) at;
        }
        count = icebergTipDelayGroupsNumInGroup();
        stride = icebergTipDelayGroupsBlockLength();
        if (stride < IcebergTipDelayGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Message states its Iceberg Tip Delay Group entries are " + stride + " bytes, fewer than the " + IcebergTipDelayGroupEntry.BYTE_LENGTH + " this library reads");
        }
        icebergTipDelayGroupStart = (int) at;
        icebergTipDelayGroupCount = (int) count;
        icebergTipDelayGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        icebergTipDelayGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * ApplID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applId() {
        return applIdView.wrap(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * ApplID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long applIdRaw() {
        return Codec.getLongBE(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * ApplSeqNo
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applSeqNo() {
        return Codec.getLongBE(buffer, offset + APPL_SEQ_NO_OFFSET);
    }

    /**
     * LastRptRequested
     *
     * @return the value, or null when the protocol declares none for {@link #lastRptRequestedRaw()}
     */
    public LastRptRequested lastRptRequested() {
        return LastRptRequested.get(lastRptRequestedRaw());
    }

    /**
     * LastRptRequested
     *
     * @return the value as it was sent
     */
    public short lastRptRequestedRaw() {
        return (short) (buffer.getByte(offset + LAST_RPT_REQUESTED_OFFSET) & 0xFF);
    }

    /**
     * SecurityStatus
     *
     * @return the value, or null when the protocol declares none for {@link #securityStatusRaw()}
     */
    public SecurityStatus securityStatus() {
        return SecurityStatus.get(securityStatusRaw());
    }

    /**
     * SecurityStatus
     *
     * @return the value as it was sent
     */
    public char securityStatusRaw() {
        return (char) (buffer.getByte(offset + SECURITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * SecurityType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityType() {
        return securityTypeView.wrap(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * SecurityType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityTypeRaw() {
        return Codec.getLongBE(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * SettlType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlType() {
        return settlTypeView.wrap(buffer, offset + SETTL_TYPE_OFFSET);
    }

    /**
     * SettlType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlTypeRaw() {
        return (Codec.getIntBE(buffer, offset + SETTL_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * SettlDate
     *
     * @return the value
     */
    public int settlDate() {
        return Codec.getShortBE(buffer, offset + SETTL_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * FixingDate
     *
     * @return the value
     */
    public int fixingDate() {
        return Codec.getShortBE(buffer, offset + FIXING_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Currency1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency1() {
        return currency1View.wrap(buffer, offset + CURRENCY_1_OFFSET);
    }

    /**
     * Currency1
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currency1Raw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_1_OFFSET);
    }

    /**
     * Currency2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency2() {
        return currency2View.wrap(buffer, offset + CURRENCY_2_OFFSET);
    }

    /**
     * Currency2
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currency2Raw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_2_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned7BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * BookDepthPriceThreshold
     *
     * @return the raw integer, the value times ten to the power of BOOK_DEPTH_PRICE_THRESHOLD_DECIMALS
     */
    public long bookDepthPriceThreshold() {
        return Codec.getLongBE(buffer, offset + BOOK_DEPTH_PRICE_THRESHOLD_OFFSET);
    }

    /**
     * DepthOfBook
     *
     * @return the value
     */
    public long depthOfBook() {
        return Codec.getIntBE(buffer, offset + DEPTH_OF_BOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MDPrimaryPort
     *
     * @return the value
     */
    public int mdPrimaryPort() {
        return Codec.getShortBE(buffer, offset + MD_PRIMARY_PORT_OFFSET) & 0xFFFF;
    }

    /**
     * MDSecondaryPort
     *
     * @return the value
     */
    public int mdSecondaryPort() {
        return Codec.getShortBE(buffer, offset + MD_SECONDARY_PORT_OFFSET) & 0xFFFF;
    }

    /**
     * MinQty
     *
     * @return the raw integer, the value times ten to the power of MIN_QTY_DECIMALS
     */
    public long minQty() {
        return Codec.getLongBE(buffer, offset + MIN_QTY_OFFSET);
    }

    /**
     * LotSize
     *
     * @return the raw integer, the value times ten to the power of LOT_SIZE_DECIMALS
     */
    public long lotSize() {
        return Codec.getLongBE(buffer, offset + LOT_SIZE_OFFSET);
    }

    /**
     * ExDestination
     *
     * @return the value, or null when the protocol declares none for {@link #exDestinationRaw()}
     */
    public ExDestination exDestination() {
        return ExDestination.get(exDestinationRaw());
    }

    /**
     * ExDestination
     *
     * @return the value as it was sent
     */
    public short exDestinationRaw() {
        return (short) (buffer.getByte(offset + EX_DESTINATION_OFFSET) & 0xFF);
    }

    /**
     * MarketSegmentID
     *
     * @return the value, or null when the protocol declares none for {@link #marketSegmentIdRaw()}
     */
    public MarketSegmentId marketSegmentId() {
        return MarketSegmentId.get(marketSegmentIdRaw());
    }

    /**
     * MarketSegmentID
     *
     * @return the value as it was sent
     */
    public short marketSegmentIdRaw() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    /**
     * MDSubBookType
     *
     * @return the value, or null when the protocol declares none for {@link #mdSubBookTypeOptionalRaw()}
     */
    public MdSubBookTypeOptional mdSubBookTypeOptional() {
        return MdSubBookTypeOptional.get(mdSubBookTypeOptionalRaw());
    }

    /**
     * MDSubBookType
     *
     * @return the value as it was sent
     */
    public short mdSubBookTypeOptionalRaw() {
        return (short) (buffer.getByte(offset + MD_SUB_BOOK_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * SecurityResponseType
     *
     * @return the value, or null when the protocol declares none for {@link #securityResponseTypeRaw()}
     */
    public SecurityResponseType securityResponseType() {
        return SecurityResponseType.get(securityResponseTypeRaw());
    }

    /**
     * SecurityResponseType
     *
     * @return the value as it was sent
     */
    public char securityResponseTypeRaw() {
        return (char) (buffer.getByte(offset + SECURITY_RESPONSE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * SecurityRejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #securityRejectReasonRaw()}
     */
    public SecurityRejectReason securityRejectReason() {
        return SecurityRejectReason.get(securityRejectReasonRaw());
    }

    /**
     * SecurityRejectReason
     *
     * @return the value as it was sent
     */
    public char securityRejectReasonRaw() {
        return (char) (buffer.getByte(offset + SECURITY_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * TimedOrderMinDuration
     *
     * @return the value
     */
    public long timedOrderMinDuration() {
        return Codec.getIntBE(buffer, offset + TIMED_ORDER_MIN_DURATION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * TimedOrderMaxDuration
     *
     * @return the value
     */
    public long timedOrderMaxDuration() {
        return Codec.getIntBE(buffer, offset + TIMED_ORDER_MAX_DURATION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MinimumQuoteLife
     *
     * @return the value
     */
    public long minimumQuoteLife() {
        return Codec.getIntBE(buffer, offset + MINIMUM_QUOTE_LIFE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MinIcebergOrderTipSize
     *
     * @return the raw integer, the value times ten to the power of MIN_ICEBERG_ORDER_TIP_SIZE_DECIMALS
     */
    public long minIcebergOrderTipSize() {
        return Codec.getLongBE(buffer, offset + MIN_ICEBERG_ORDER_TIP_SIZE_OFFSET);
    }

    /**
     * MaxIcebergOrderTipSize
     *
     * @return the raw integer, the value times ten to the power of MAX_ICEBERG_ORDER_TIP_SIZE_DECIMALS
     */
    public long maxIcebergOrderTipSize() {
        return Codec.getLongBE(buffer, offset + MAX_ICEBERG_ORDER_TIP_SIZE_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int ratePrecisionGroupsBlockLength() {
        return Codec.getShortBE(buffer, offset + RATE_PRECISION_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int ratePrecisionGroupsNumInGroup() {
        return Codec.getShortBE(buffer, offset + RATE_PRECISION_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * numGroups
     *
     * @return the value
     */
    public int ratePrecisionGroupsNumGroups() {
        return Codec.getShortBE(buffer, offset + RATE_PRECISION_GROUPS_NUM_GROUPS_OFFSET) & 0xFFFF;
    }

    /**
     * numVarDataFields
     *
     * @return the value
     */
    public int ratePrecisionGroupsNumVarDataFields() {
        return Codec.getShortBE(buffer, offset + RATE_PRECISION_GROUPS_NUM_VAR_DATA_FIELDS_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int secAltIdGroupsBlockLength() {
        return Codec.getShortBE(buffer, offset + offsetOfSecAltIdGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfSecAltIdGroupsBlockLength() {
        return ratePrecisionGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int secAltIdGroupsNumInGroup() {
        return Codec.getShortBE(buffer, offset + offsetOfSecAltIdGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfSecAltIdGroupsNumInGroup() {
        return ratePrecisionGroupEnd + 2;
    }

    /**
     * numGroups
     *
     * @return the value
     */
    public int secAltIdGroupsNumGroups() {
        return Codec.getShortBE(buffer, offset + offsetOfSecAltIdGroupsNumGroups()) & 0xFFFF;
    }

    private int offsetOfSecAltIdGroupsNumGroups() {
        return ratePrecisionGroupEnd + 4;
    }

    /**
     * numVarDataFields
     *
     * @return the value
     */
    public int secAltIdGroupsNumVarDataFields() {
        return Codec.getShortBE(buffer, offset + offsetOfSecAltIdGroupsNumVarDataFields()) & 0xFFFF;
    }

    private int offsetOfSecAltIdGroupsNumVarDataFields() {
        return ratePrecisionGroupEnd + 6;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int legsGroupsBlockLength() {
        return Codec.getShortBE(buffer, offset + offsetOfLegsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfLegsGroupsBlockLength() {
        return secAltIdGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int legsGroupsNumInGroup() {
        return Codec.getShortBE(buffer, offset + offsetOfLegsGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfLegsGroupsNumInGroup() {
        return secAltIdGroupEnd + 2;
    }

    /**
     * numGroups
     *
     * @return the value
     */
    public int legsGroupsNumGroups() {
        return Codec.getShortBE(buffer, offset + offsetOfLegsGroupsNumGroups()) & 0xFFFF;
    }

    private int offsetOfLegsGroupsNumGroups() {
        return secAltIdGroupEnd + 4;
    }

    /**
     * numVarDataFields
     *
     * @return the value
     */
    public int legsGroupsNumVarDataFields() {
        return Codec.getShortBE(buffer, offset + offsetOfLegsGroupsNumVarDataFields()) & 0xFFFF;
    }

    private int offsetOfLegsGroupsNumVarDataFields() {
        return secAltIdGroupEnd + 6;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int icebergTipDelayGroupsBlockLength() {
        return Codec.getShortBE(buffer, offset + offsetOfIcebergTipDelayGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfIcebergTipDelayGroupsBlockLength() {
        return legsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int icebergTipDelayGroupsNumInGroup() {
        return Codec.getShortBE(buffer, offset + offsetOfIcebergTipDelayGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfIcebergTipDelayGroupsNumInGroup() {
        return legsGroupEnd + 2;
    }

    /**
     * numGroups
     *
     * @return the value
     */
    public int icebergTipDelayGroupsNumGroups() {
        return Codec.getShortBE(buffer, offset + offsetOfIcebergTipDelayGroupsNumGroups()) & 0xFFFF;
    }

    private int offsetOfIcebergTipDelayGroupsNumGroups() {
        return legsGroupEnd + 4;
    }

    /**
     * numVarDataFields
     *
     * @return the value
     */
    public int icebergTipDelayGroupsNumVarDataFields() {
        return Codec.getShortBE(buffer, offset + offsetOfIcebergTipDelayGroupsNumVarDataFields()) & 0xFFFF;
    }

    private int offsetOfIcebergTipDelayGroupsNumVarDataFields() {
        return legsGroupEnd + 6;
    }

    /**
     * RatePrecisionGrp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #ratePrecisionGroupsNumInGroup()} counts
     */
    public RatePrecisionGroupList ratePrecisionGroup() {
        return ratePrecisionGroupList.wrap(buffer, offset + ratePrecisionGroupStart, ratePrecisionGroupCount, ratePrecisionGroupStride);
    }

    /**
     * SecAltIDGrp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #secAltIdGroupsNumInGroup()} counts
     */
    public SecAltIdGroupList secAltIdGroup() {
        return secAltIdGroupList.wrap(buffer, offset + secAltIdGroupStart, secAltIdGroupCount, secAltIdGroupStride);
    }

    /**
     * LegsGrp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legsGroupsNumInGroup()} counts
     */
    public LegsGroupList legsGroup() {
        return legsGroupList.wrap(buffer, offset + legsGroupStart, legsGroupCount, legsGroupStride);
    }

    /**
     * IcebergTipDelayGrp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #icebergTipDelayGroupsNumInGroup()} counts
     */
    public IcebergTipDelayGroupList icebergTipDelayGroup() {
        return icebergTipDelayGroupList.wrap(buffer, offset + icebergTipDelayGroupStart, icebergTipDelayGroupCount, icebergTipDelayGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("applId=").append(applId());
        builder.append(", applSeqNo=").append(Long.toUnsignedString(applSeqNo()));
        LastRptRequested lastRptRequested = lastRptRequested();
        if (lastRptRequested == null) {
            builder.append(", lastRptRequested=").append(lastRptRequestedRaw());
        }
        else {
            builder.append(", lastRptRequested=").append(lastRptRequested.name());
        }
        SecurityStatus securityStatus = securityStatus();
        if (securityStatus == null) {
            builder.append(", securityStatus=").append(securityStatusRaw());
        }
        else {
            builder.append(", securityStatus=").append(securityStatus.name());
        }
        builder.append(", securityType=").append(securityType());
        builder.append(", settlType=").append(settlType());
        builder.append(", settlDate=").append(settlDate());
        builder.append(", fixingDate=").append(fixingDate());
        builder.append(", currency1=").append(currency1());
        builder.append(", currency2=").append(currency2());
        builder.append(", symbol=").append(symbol());
        builder.append(", bookDepthPriceThreshold=").append(bookDepthPriceThreshold());
        builder.append(", depthOfBook=").append(depthOfBook());
        builder.append(", mdPrimaryPort=").append(mdPrimaryPort());
        builder.append(", mdSecondaryPort=").append(mdSecondaryPort());
        builder.append(", minQty=").append(minQty());
        builder.append(", lotSize=").append(lotSize());
        ExDestination exDestination = exDestination();
        if (exDestination == null) {
            builder.append(", exDestination=").append(exDestinationRaw());
        }
        else {
            builder.append(", exDestination=").append(exDestination.name());
        }
        MarketSegmentId marketSegmentId = marketSegmentId();
        if (marketSegmentId == null) {
            builder.append(", marketSegmentId=").append(marketSegmentIdRaw());
        }
        else {
            builder.append(", marketSegmentId=").append(marketSegmentId.name());
        }
        MdSubBookTypeOptional mdSubBookTypeOptional = mdSubBookTypeOptional();
        if (mdSubBookTypeOptional == null) {
            builder.append(", mdSubBookTypeOptional=").append(mdSubBookTypeOptionalRaw());
        }
        else {
            builder.append(", mdSubBookTypeOptional=").append(mdSubBookTypeOptional.name());
        }
        SecurityResponseType securityResponseType = securityResponseType();
        if (securityResponseType == null) {
            builder.append(", securityResponseType=").append(securityResponseTypeRaw());
        }
        else {
            builder.append(", securityResponseType=").append(securityResponseType.name());
        }
        SecurityRejectReason securityRejectReason = securityRejectReason();
        if (securityRejectReason == null) {
            builder.append(", securityRejectReason=").append(securityRejectReasonRaw());
        }
        else {
            builder.append(", securityRejectReason=").append(securityRejectReason.name());
        }
        builder.append(", timedOrderMinDuration=").append(timedOrderMinDuration());
        builder.append(", timedOrderMaxDuration=").append(timedOrderMaxDuration());
        builder.append(", minimumQuoteLife=").append(minimumQuoteLife());
        builder.append(", minIcebergOrderTipSize=").append(minIcebergOrderTipSize());
        builder.append(", maxIcebergOrderTipSize=").append(maxIcebergOrderTipSize());
        builder.append(", ratePrecisionGroupsBlockLength=").append(ratePrecisionGroupsBlockLength());
        builder.append(", ratePrecisionGroupsNumInGroup=").append(ratePrecisionGroupsNumInGroup());
        builder.append(", ratePrecisionGroupsNumGroups=").append(ratePrecisionGroupsNumGroups());
        builder.append(", ratePrecisionGroupsNumVarDataFields=").append(ratePrecisionGroupsNumVarDataFields());
        builder.append(", secAltIdGroupsBlockLength=").append(secAltIdGroupsBlockLength());
        builder.append(", secAltIdGroupsNumInGroup=").append(secAltIdGroupsNumInGroup());
        builder.append(", secAltIdGroupsNumGroups=").append(secAltIdGroupsNumGroups());
        builder.append(", secAltIdGroupsNumVarDataFields=").append(secAltIdGroupsNumVarDataFields());
        builder.append(", legsGroupsBlockLength=").append(legsGroupsBlockLength());
        builder.append(", legsGroupsNumInGroup=").append(legsGroupsNumInGroup());
        builder.append(", legsGroupsNumGroups=").append(legsGroupsNumGroups());
        builder.append(", legsGroupsNumVarDataFields=").append(legsGroupsNumVarDataFields());
        builder.append(", icebergTipDelayGroupsBlockLength=").append(icebergTipDelayGroupsBlockLength());
        builder.append(", icebergTipDelayGroupsNumInGroup=").append(icebergTipDelayGroupsNumInGroup());
        builder.append(", icebergTipDelayGroupsNumGroups=").append(icebergTipDelayGroupsNumGroups());
        builder.append(", icebergTipDelayGroupsNumVarDataFields=").append(icebergTipDelayGroupsNumVarDataFields());
        builder.append(", ratePrecisionGroup=[");
        RatePrecisionGroupList entries = ratePrecisionGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", secAltIdGroup=[");
        SecAltIdGroupList entries1 = secAltIdGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", legsGroup=[");
        LegsGroupList entries2 = legsGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", icebergTipDelayGroup=[");
        IcebergTipDelayGroupList entries3 = icebergTipDelayGroup();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
