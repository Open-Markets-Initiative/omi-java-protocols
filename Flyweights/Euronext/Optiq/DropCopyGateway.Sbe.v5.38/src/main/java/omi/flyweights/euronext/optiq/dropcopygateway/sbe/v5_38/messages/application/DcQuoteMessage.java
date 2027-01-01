package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.AccountType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.LpRole;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.enums.TradingCapacity;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.BidQuoteRepGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.BidQuoteRepGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.ClearingDatasetGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.ClearingDatasetGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.ModifiableShortCodesGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.ModifiableShortCodesGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.NonModifiableShortCodesGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.NonModifiableShortCodesGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.OfferQuoteRepGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.groups.OfferQuoteRepGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.DecodeException;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.Message;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v5_38.types.TextView;

/**
 * Represents the DcQuoteMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCQuoteMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Quote Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 83;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #produceTime()} starts, from the message's start.
     */
    public static final int PRODUCE_TIME_OFFSET = 4;

    /**
     * Where {@link #consumeTime()} starts, from the message's start.
     */
    public static final int CONSUME_TIME_OFFSET = 12;

    /**
     * Where {@link #bookIn()} starts, from the message's start.
     */
    public static final int BOOK_IN_OFFSET = 20;

    /**
     * Where {@link #bookOutTime()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OFFSET = 28;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 36;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 40;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 41;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 49;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 57;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 58;

    /**
     * Where {@link #lpRole()} starts, from the message's start.
     */
    public static final int LP_ROLE_OFFSET = 59;

    /**
     * Where {@link #miFidIndicators()} starts, from the message's start.
     */
    public static final int MI_FID_INDICATORS_OFFSET = 60;

    /**
     * Where {@link #rfeAnswer()} starts, from the message's start.
     */
    public static final int RFE_ANSWER_OFFSET = 61;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 62;

    /**
     * Where {@link #executionInstructionOptional()} starts, from the message's start.
     */
    public static final int EXECUTION_INSTRUCTION_OPTIONAL_OFFSET = 70;

    /**
     * Where {@link #stpid()} starts, from the message's start.
     */
    public static final int STPID_OFFSET = 71;

    /**
     * Where {@link #bidQuoteRepGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int BID_QUOTE_REP_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 73;

    /**
     * Where {@link #bidQuoteRepGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int BID_QUOTE_REP_GROUPS_NUM_IN_GROUP_OFFSET = 74;

    /**
     * Where {@link #bidQuoteRepGroup()} starts, from the message's start.
     */
    public static final int BID_QUOTE_REP_GROUP_OFFSET = 75;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final BidQuoteRepGroupList bidQuoteRepGroupList = new BidQuoteRepGroupList();

    private final OfferQuoteRepGroupList offerQuoteRepGroupList = new OfferQuoteRepGroupList();

    private final ClearingDatasetGroupList clearingDatasetGroupList = new ClearingDatasetGroupList();

    private final NonModifiableShortCodesGroupList nonModifiableShortCodesGroupList = new NonModifiableShortCodesGroupList();

    private final ModifiableShortCodesGroupList modifiableShortCodesGroupList = new ModifiableShortCodesGroupList();

    private int bidQuoteRepGroupStart;

    private int bidQuoteRepGroupCount;

    private int bidQuoteRepGroupStride;

    private int bidQuoteRepGroupEnd;

    private int offerQuoteRepGroupStart;

    private int offerQuoteRepGroupCount;

    private int offerQuoteRepGroupStride;

    private int offerQuoteRepGroupEnd;

    private int clearingDatasetGroupStart;

    private int clearingDatasetGroupCount;

    private int clearingDatasetGroupStride;

    private int clearingDatasetGroupEnd;

    private int nonModifiableShortCodesGroupStart;

    private int nonModifiableShortCodesGroupCount;

    private int nonModifiableShortCodesGroupStride;

    private int nonModifiableShortCodesGroupEnd;

    private int modifiableShortCodesGroupStart;

    private int modifiableShortCodesGroupCount;

    private int modifiableShortCodesGroupStride;

    private int modifiableShortCodesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcQuoteMessage() {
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

        at = BID_QUOTE_REP_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = bidQuoteRepGroupsNumInGroup();
        stride = bidQuoteRepGroupsBlockLengthShort();
        if (stride < BidQuoteRepGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Quote Message states its Bid Quote Rep Group entries are " + stride + " bytes, fewer than the " + BidQuoteRepGroupEntry.BYTE_LENGTH + " this library reads");
        }
        bidQuoteRepGroupStart = (int) at;
        bidQuoteRepGroupCount = (int) count;
        bidQuoteRepGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        bidQuoteRepGroupEnd = (int) at;

        at = bidQuoteRepGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = offerQuoteRepGroupsNumInGroup();
        stride = offerQuoteRepGroupsBlockLengthShort();
        if (stride < OfferQuoteRepGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Quote Message states its Offer Quote Rep Group entries are " + stride + " bytes, fewer than the " + OfferQuoteRepGroupEntry.BYTE_LENGTH + " this library reads");
        }
        offerQuoteRepGroupStart = (int) at;
        offerQuoteRepGroupCount = (int) count;
        offerQuoteRepGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        offerQuoteRepGroupEnd = (int) at;

        at = offerQuoteRepGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = clearingDatasetGroupsNumInGroup();
        stride = clearingDatasetGroupsBlockLengthShort();
        if (stride < ClearingDatasetGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Quote Message states its Clearing Dataset Group entries are " + stride + " bytes, fewer than the " + ClearingDatasetGroupEntry.BYTE_LENGTH + " this library reads");
        }
        clearingDatasetGroupStart = (int) at;
        clearingDatasetGroupCount = (int) count;
        clearingDatasetGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        clearingDatasetGroupEnd = (int) at;

        at = clearingDatasetGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = nonModifiableShortCodesGroupsNumInGroup();
        stride = nonModifiableShortCodesGroupsBlockLengthShort();
        if (stride < NonModifiableShortCodesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Quote Message states its Non Modifiable Short Codes Group entries are " + stride + " bytes, fewer than the " + NonModifiableShortCodesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        nonModifiableShortCodesGroupStart = (int) at;
        nonModifiableShortCodesGroupCount = (int) count;
        nonModifiableShortCodesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        nonModifiableShortCodesGroupEnd = (int) at;

        at = nonModifiableShortCodesGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = modifiableShortCodesGroupsNumInGroup();
        stride = modifiableShortCodesGroupsBlockLengthShort();
        if (stride < ModifiableShortCodesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Quote Message states its Modifiable Short Codes Group entries are " + stride + " bytes, fewer than the " + ModifiableShortCodesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        modifiableShortCodesGroupStart = (int) at;
        modifiableShortCodesGroupCount = (int) count;
        modifiableShortCodesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        modifiableShortCodesGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * produceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long produceTime() {
        return Codec.getLongLE(buffer, offset + PRODUCE_TIME_OFFSET);
    }

    /**
     * consumeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long consumeTime() {
        return Codec.getLongLE(buffer, offset + CONSUME_TIME_OFFSET);
    }

    /**
     * bookIn
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookIn() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OFFSET);
    }

    /**
     * bookOUTTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookOutTime() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OFFSET);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * eventId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
    }

    /**
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * tradingCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityRaw()}
     */
    public TradingCapacity tradingCapacity() {
        return TradingCapacity.get(tradingCapacityRaw());
    }

    /**
     * tradingCapacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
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
     * lPRole
     *
     * @return the value, or null when the protocol declares none for {@link #lpRoleRaw()}
     */
    public LpRole lpRole() {
        return LpRole.get(lpRoleRaw());
    }

    /**
     * lPRole
     *
     * @return the value as it was sent
     */
    public short lpRoleRaw() {
        return (short) (buffer.getByte(offset + LP_ROLE_OFFSET) & 0xFF);
    }

    /**
     * MiFIDIndicators_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte miFidIndicators() {
        return buffer.getByte(offset + MI_FID_INDICATORS_OFFSET);
    }

    /**
     * DEAIndicator
     *
     * @return bit 0 of {@link #miFidIndicators()}
     */
    public boolean miFidIndicatorsDeaIndicator() {
        return (miFidIndicators() & 1L) != 0L;
    }

    /**
     * InvestmentAlgoIndicator
     *
     * @return bit 1 of {@link #miFidIndicators()}
     */
    public boolean miFidIndicatorsInvestmentAlgoIndicator() {
        return ((miFidIndicators() >>> 1) & 1L) != 0L;
    }

    /**
     * ExecutionAlgoIndicator
     *
     * @return bit 2 of {@link #miFidIndicators()}
     */
    public boolean miFidIndicatorsExecutionAlgoIndicator() {
        return ((miFidIndicators() >>> 2) & 1L) != 0L;
    }

    /**
     * CommodityDerivativeIndicator
     *
     * @return bit 3 of {@link #miFidIndicators()}
     */
    public boolean miFidIndicatorsCommodityDerivativeIndicator() {
        return ((miFidIndicators() >>> 3) & 1L) != 0L;
    }

    /**
     * DeferralIndicator
     *
     * @return bit 4 of {@link #miFidIndicators()}
     */
    public boolean miFidIndicatorsDeferralIndicator() {
        return ((miFidIndicators() >>> 4) & 1L) != 0L;
    }

    /**
     * FRMARAMPLP
     *
     * @return bit 5 of {@link #miFidIndicators()}
     */
    public boolean miFidIndicatorsFrmaramplp() {
        return ((miFidIndicators() >>> 5) & 1L) != 0L;
    }

    /**
     * 2 reserved bits
     *
     * @return bits 6 through 7 of {@link #miFidIndicators()}
     */
    public int miFidIndicatorsReserved7To() {
        return (int) ((miFidIndicators() >>> 6) & 0x3L);
    }

    /**
     * rFEAnswer
     *
     * @return the value
     */
    public short rfeAnswer() {
        return (short) (buffer.getByte(offset + RFE_ANSWER_OFFSET) & 0xFF);
    }

    /**
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * ExecutionInstruction_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte executionInstructionOptional() {
        return buffer.getByte(offset + EXECUTION_INSTRUCTION_OPTIONAL_OFFSET);
    }

    /**
     * STPRestingOrder
     *
     * @return bit 0 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalStpRestingOrder() {
        return (executionInstructionOptional() & 1L) != 0L;
    }

    /**
     * STPIncomingOrder
     *
     * @return bit 1 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalStpIncomingOrder() {
        return ((executionInstructionOptional() >>> 1) & 1L) != 0L;
    }

    /**
     * DisclosedQuantityRandomization
     *
     * @return bit 2 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalDisclosedQuantityRandomization() {
        return ((executionInstructionOptional() >>> 2) & 1L) != 0L;
    }

    /**
     * DisabledCancelOnDisconnectIndicator
     *
     * @return bit 3 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalDisabledCancelOnDisconnectIndicator() {
        return ((executionInstructionOptional() >>> 3) & 1L) != 0L;
    }

    /**
     * RFQAnswer
     *
     * @return bit 4 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalRfqAnswer() {
        return ((executionInstructionOptional() >>> 4) & 1L) != 0L;
    }

    /**
     * RFQConfirmation
     *
     * @return bit 5 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalRfqConfirmation() {
        return ((executionInstructionOptional() >>> 5) & 1L) != 0L;
    }

    /**
     * ConditionalOrder
     *
     * @return bit 6 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalConditionalOrder() {
        return ((executionInstructionOptional() >>> 6) & 1L) != 0L;
    }

    /**
     * STPBothOrders
     *
     * @return bit 7 of {@link #executionInstructionOptional()}
     */
    public boolean executionInstructionOptionalStpBothOrders() {
        return ((executionInstructionOptional() >>> 7) & 1L) != 0L;
    }

    /**
     * sTPID
     *
     * @return the value
     */
    public int stpid() {
        return Codec.getShortLE(buffer, offset + STPID_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short bidQuoteRepGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + BID_QUOTE_REP_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short bidQuoteRepGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + BID_QUOTE_REP_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short offerQuoteRepGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfOfferQuoteRepGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfOfferQuoteRepGroupsBlockLengthShort() {
        return bidQuoteRepGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short offerQuoteRepGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfOfferQuoteRepGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfOfferQuoteRepGroupsNumInGroup() {
        return bidQuoteRepGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short clearingDatasetGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfClearingDatasetGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfClearingDatasetGroupsBlockLengthShort() {
        return offerQuoteRepGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short clearingDatasetGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfClearingDatasetGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfClearingDatasetGroupsNumInGroup() {
        return offerQuoteRepGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short nonModifiableShortCodesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfNonModifiableShortCodesGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfNonModifiableShortCodesGroupsBlockLengthShort() {
        return clearingDatasetGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short nonModifiableShortCodesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfNonModifiableShortCodesGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfNonModifiableShortCodesGroupsNumInGroup() {
        return clearingDatasetGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short modifiableShortCodesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfModifiableShortCodesGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfModifiableShortCodesGroupsBlockLengthShort() {
        return nonModifiableShortCodesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short modifiableShortCodesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfModifiableShortCodesGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfModifiableShortCodesGroupsNumInGroup() {
        return nonModifiableShortCodesGroupEnd + 1;
    }

    /**
     * BidQuoterep
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #bidQuoteRepGroupsNumInGroup()} counts
     */
    public BidQuoteRepGroupList bidQuoteRepGroup() {
        return bidQuoteRepGroupList.wrap(buffer, offset + bidQuoteRepGroupStart, bidQuoteRepGroupCount, bidQuoteRepGroupStride);
    }

    /**
     * OfferQuoterep
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #offerQuoteRepGroupsNumInGroup()} counts
     */
    public OfferQuoteRepGroupList offerQuoteRepGroup() {
        return offerQuoteRepGroupList.wrap(buffer, offset + offerQuoteRepGroupStart, offerQuoteRepGroupCount, offerQuoteRepGroupStride);
    }

    /**
     * ClearingDataset
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #clearingDatasetGroupsNumInGroup()} counts
     */
    public ClearingDatasetGroupList clearingDatasetGroup() {
        return clearingDatasetGroupList.wrap(buffer, offset + clearingDatasetGroupStart, clearingDatasetGroupCount, clearingDatasetGroupStride);
    }

    /**
     * NonModifiableShortCodes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #nonModifiableShortCodesGroupsNumInGroup()} counts
     */
    public NonModifiableShortCodesGroupList nonModifiableShortCodesGroup() {
        return nonModifiableShortCodesGroupList.wrap(buffer, offset + nonModifiableShortCodesGroupStart, nonModifiableShortCodesGroupCount, nonModifiableShortCodesGroupStride);
    }

    /**
     * ModifiableShortCodes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #modifiableShortCodesGroupsNumInGroup()} counts
     */
    public ModifiableShortCodesGroupList modifiableShortCodesGroup() {
        return modifiableShortCodesGroupList.wrap(buffer, offset + modifiableShortCodesGroupStart, modifiableShortCodesGroupCount, modifiableShortCodesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        builder.append(", bookIn=").append(bookIn());
        builder.append(", bookOutTime=").append(bookOutTime());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        builder.append(", clientOrderId=").append(clientOrderId());
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        LpRole lpRole = lpRole();
        if (lpRole == null) {
            builder.append(", lpRole=").append(lpRoleRaw());
        }
        else {
            builder.append(", lpRole=").append(lpRole.name());
        }
        builder.append(", miFidIndicators=").append(miFidIndicators());
        builder.append(", rfeAnswer=").append(rfeAnswer());
        builder.append(", firmId=").append(firmId());
        builder.append(", executionInstructionOptional=").append(executionInstructionOptional());
        builder.append(", stpid=").append(stpid());
        builder.append(", bidQuoteRepGroupsBlockLengthShort=").append(bidQuoteRepGroupsBlockLengthShort());
        builder.append(", bidQuoteRepGroupsNumInGroup=").append(bidQuoteRepGroupsNumInGroup());
        builder.append(", offerQuoteRepGroupsBlockLengthShort=").append(offerQuoteRepGroupsBlockLengthShort());
        builder.append(", offerQuoteRepGroupsNumInGroup=").append(offerQuoteRepGroupsNumInGroup());
        builder.append(", clearingDatasetGroupsBlockLengthShort=").append(clearingDatasetGroupsBlockLengthShort());
        builder.append(", clearingDatasetGroupsNumInGroup=").append(clearingDatasetGroupsNumInGroup());
        builder.append(", nonModifiableShortCodesGroupsBlockLengthShort=").append(nonModifiableShortCodesGroupsBlockLengthShort());
        builder.append(", nonModifiableShortCodesGroupsNumInGroup=").append(nonModifiableShortCodesGroupsNumInGroup());
        builder.append(", modifiableShortCodesGroupsBlockLengthShort=").append(modifiableShortCodesGroupsBlockLengthShort());
        builder.append(", modifiableShortCodesGroupsNumInGroup=").append(modifiableShortCodesGroupsNumInGroup());
        builder.append(", bidQuoteRepGroup=[");
        BidQuoteRepGroupList entries = bidQuoteRepGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", offerQuoteRepGroup=[");
        OfferQuoteRepGroupList entries1 = offerQuoteRepGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", clearingDatasetGroup=[");
        ClearingDatasetGroupList entries2 = clearingDatasetGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", nonModifiableShortCodesGroup=[");
        NonModifiableShortCodesGroupList entries3 = nonModifiableShortCodesGroup();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", modifiableShortCodesGroup=[");
        ModifiableShortCodesGroupList entries4 = modifiableShortCodesGroup();
        for (int index = 0; index < entries4.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries4.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
