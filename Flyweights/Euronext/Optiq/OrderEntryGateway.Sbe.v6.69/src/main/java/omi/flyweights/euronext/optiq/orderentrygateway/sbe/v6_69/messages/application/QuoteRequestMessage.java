package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.enums.AccountTypeOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.enums.ClearingInstruction;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.enums.RfqType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.enums.SideOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.enums.TechnicalOrigin;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.enums.TradingCapacityOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.groups.FreeTextGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.groups.FreeTextGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.groups.RfqOptionalFieldGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.groups.RfqOptionalFieldGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_69.types.TextView;

/**
 * Represents the QuoteRequestMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * QuoteRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 120;

    /**
     * Where {@link #clMsgSeqNum()} starts, from the message's start.
     */
    public static final int CL_MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 12;

    /**
     * Where {@link #executionWithinFirmShortCode()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET = 20;

    /**
     * Where {@link #clientIdentificationShortcode()} starts, from the message's start.
     */
    public static final int CLIENT_IDENTIFICATION_SHORTCODE_OFFSET = 24;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 28;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 36;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 44;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 48;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 49;

    /**
     * Where {@link #firmIdPublication()} starts, from the message's start.
     */
    public static final int FIRM_ID_PUBLICATION_OFFSET = 50;

    /**
     * Where {@link #endClient()} starts, from the message's start.
     */
    public static final int END_CLIENT_OFFSET = 51;

    /**
     * Where {@link #darkExecutionInstruction()} starts, from the message's start.
     */
    public static final int DARK_EXECUTION_INSTRUCTION_OFFSET = 62;

    /**
     * Where {@link #minOrderQty()} starts, from the message's start.
     */
    public static final int MIN_ORDER_QTY_OFFSET = 63;

    /**
     * Where {@link #accountTypeOptional()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OPTIONAL_OFFSET = 71;

    /**
     * Where {@link #tradingCapacityOptional()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OPTIONAL_OFFSET = 72;

    /**
     * Where {@link #mifidIndicatorsOptional()} starts, from the message's start.
     */
    public static final int MIFID_INDICATORS_OPTIONAL_OFFSET = 73;

    /**
     * Where {@link #investmentDecisionWFirmShortCode()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_W_FIRM_SHORT_CODE_OFFSET = 74;

    /**
     * Where {@link #nonExecutingBrokerShortCode()} starts, from the message's start.
     */
    public static final int NON_EXECUTING_BROKER_SHORT_CODE_OFFSET = 78;

    /**
     * Where {@link #clearingFirmId()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_ID_OFFSET = 82;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 90;

    /**
     * Where {@link #accountNumber()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_OFFSET = 98;

    /**
     * Where {@link #technicalOrigin()} starts, from the message's start.
     */
    public static final int TECHNICAL_ORIGIN_OFFSET = 110;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 111;

    /**
     * Where {@link #clearingInstruction()} starts, from the message's start.
     */
    public static final int CLEARING_INSTRUCTION_OFFSET = 113;

    /**
     * Where {@link #rfqType()} starts, from the message's start.
     */
    public static final int RFQ_TYPE_OFFSET = 115;

    /**
     * Where {@link #freeTextGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int FREE_TEXT_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 116;

    /**
     * Where {@link #freeTextGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int FREE_TEXT_GROUPS_NUM_IN_GROUP_OFFSET = 117;

    /**
     * Where {@link #freeTextGroup()} starts, from the message's start.
     */
    public static final int FREE_TEXT_GROUP_OFFSET = 118;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView endClientView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView clearingFirmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clientIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountNumberView = new TextView(12, (byte) '\u0000', false, true);

    private final FreeTextGroupList freeTextGroupList = new FreeTextGroupList();

    private final RfqOptionalFieldGroupList rfqOptionalFieldGroupList = new RfqOptionalFieldGroupList();

    private int freeTextGroupStart;

    private int freeTextGroupCount;

    private int freeTextGroupStride;

    private int freeTextGroupEnd;

    private int rfqOptionalFieldGroupStart;

    private int rfqOptionalFieldGroupCount;

    private int rfqOptionalFieldGroupStride;

    private int rfqOptionalFieldGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteRequestMessage() {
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

        at = FREE_TEXT_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = freeTextGroupsNumInGroup();
        stride = freeTextGroupsBlockLengthShort();
        if (stride < FreeTextGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Quote Request Message states its Free Text Group entries are " + stride + " bytes, fewer than the " + FreeTextGroupEntry.BYTE_LENGTH + " this library reads");
        }
        freeTextGroupStart = (int) at;
        freeTextGroupCount = (int) count;
        freeTextGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        freeTextGroupEnd = (int) at;

        at = freeTextGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = rfqOptionalFieldGroupsNumInGroup();
        stride = rfqOptionalFieldGroupsBlockLengthShort();
        if (stride < RfqOptionalFieldGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Quote Request Message states its Rfq Optional Field Group entries are " + stride + " bytes, fewer than the " + RfqOptionalFieldGroupEntry.BYTE_LENGTH + " this library reads");
        }
        rfqOptionalFieldGroupStart = (int) at;
        rfqOptionalFieldGroupCount = (int) count;
        rfqOptionalFieldGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        rfqOptionalFieldGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * clMsgSeqNum
     *
     * @return the value
     */
    public long clMsgSeqNum() {
        return Codec.getIntLE(buffer, offset + CL_MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * executionWithinFirmShortCode
     *
     * @return the value
     */
    public int executionWithinFirmShortCode() {
        return Codec.getIntLE(buffer, offset + EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * clientIdentificationShortcode
     *
     * @return the value
     */
    public int clientIdentificationShortcode() {
        return Codec.getIntLE(buffer, offset + CLIENT_IDENTIFICATION_SHORTCODE_OFFSET);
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
     * orderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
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
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideOptionalRaw()}
     */
    public SideOptional sideOptional() {
        return SideOptional.get(sideOptionalRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideOptionalRaw() {
        return (short) (buffer.getByte(offset + SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * firmIDPublication
     *
     * @return the value
     */
    public short firmIdPublication() {
        return (short) (buffer.getByte(offset + FIRM_ID_PUBLICATION_OFFSET) & 0xFF);
    }

    /**
     * endClient
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView endClient() {
        return endClientView.wrap(buffer, offset + END_CLIENT_OFFSET);
    }

    /**
     * DarkExecutionInstruction_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte darkExecutionInstruction() {
        return buffer.getByte(offset + DARK_EXECUTION_INSTRUCTION_OFFSET);
    }

    /**
     * DarkIndicator
     *
     * @return bit 0 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDarkIndicator() {
        return (darkExecutionInstruction() & 1L) != 0L;
    }

    /**
     * DeferredTradeIndicator
     *
     * @return bit 1 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDeferredTradeIndicator() {
        return ((darkExecutionInstruction() >>> 1) & 1L) != 0L;
    }

    /**
     * DisplayedOrderInteraction
     *
     * @return bit 2 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDisplayedOrderInteraction() {
        return ((darkExecutionInstruction() >>> 2) & 1L) != 0L;
    }

    /**
     * SweepOrderIndicator
     *
     * @return bit 3 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionSweepOrderIndicator() {
        return ((darkExecutionInstruction() >>> 3) & 1L) != 0L;
    }

    /**
     * MinimumQuantityType
     *
     * @return bit 4 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionMinimumQuantityType() {
        return ((darkExecutionInstruction() >>> 4) & 1L) != 0L;
    }

    /**
     * DarkSTPIndicator
     *
     * @return bit 5 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDarkStpIndicator() {
        return ((darkExecutionInstruction() >>> 5) & 1L) != 0L;
    }

    /**
     * DarkPassiveOrderIndicator
     *
     * @return bit 6 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDarkPassiveOrderIndicator() {
        return ((darkExecutionInstruction() >>> 6) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 7 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionReserved() {
        return ((darkExecutionInstruction() >>> 7) & 1L) != 0L;
    }

    /**
     * minOrderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minOrderQty() {
        return Codec.getLongLE(buffer, offset + MIN_ORDER_QTY_OFFSET);
    }

    /**
     * accountType
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeOptionalRaw()}
     */
    public AccountTypeOptional accountTypeOptional() {
        return AccountTypeOptional.get(accountTypeOptionalRaw());
    }

    /**
     * accountType
     *
     * @return the value as it was sent
     */
    public short accountTypeOptionalRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * tradingCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityOptionalRaw()}
     */
    public TradingCapacityOptional tradingCapacityOptional() {
        return TradingCapacityOptional.get(tradingCapacityOptionalRaw());
    }

    /**
     * tradingCapacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityOptionalRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * MiFIDIndicators_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte mifidIndicatorsOptional() {
        return buffer.getByte(offset + MIFID_INDICATORS_OPTIONAL_OFFSET);
    }

    /**
     * DEAIndicator
     *
     * @return bit 0 of {@link #mifidIndicatorsOptional()}
     */
    public boolean mifidIndicatorsOptionalDeaIndicator() {
        return (mifidIndicatorsOptional() & 1L) != 0L;
    }

    /**
     * InvestmentAlgoIndicator
     *
     * @return bit 1 of {@link #mifidIndicatorsOptional()}
     */
    public boolean mifidIndicatorsOptionalInvestmentAlgoIndicator() {
        return ((mifidIndicatorsOptional() >>> 1) & 1L) != 0L;
    }

    /**
     * ExecutionAlgoIndicator
     *
     * @return bit 2 of {@link #mifidIndicatorsOptional()}
     */
    public boolean mifidIndicatorsOptionalExecutionAlgoIndicator() {
        return ((mifidIndicatorsOptional() >>> 2) & 1L) != 0L;
    }

    /**
     * CommodityDerivativeIndicator
     *
     * @return bit 3 of {@link #mifidIndicatorsOptional()}
     */
    public boolean mifidIndicatorsOptionalCommodityDerivativeIndicator() {
        return ((mifidIndicatorsOptional() >>> 3) & 1L) != 0L;
    }

    /**
     * DeferralIndicator
     *
     * @return bit 4 of {@link #mifidIndicatorsOptional()}
     */
    public boolean mifidIndicatorsOptionalDeferralIndicator() {
        return ((mifidIndicatorsOptional() >>> 4) & 1L) != 0L;
    }

    /**
     * FRMARAMPLP
     *
     * @return bit 5 of {@link #mifidIndicatorsOptional()}
     */
    public boolean mifidIndicatorsOptionalFrmaramplp() {
        return ((mifidIndicatorsOptional() >>> 5) & 1L) != 0L;
    }

    /**
     * 2 reserved bits
     *
     * @return bits 6 through 7 of {@link #mifidIndicatorsOptional()}
     */
    public int mifidIndicatorsOptionalReserved7To() {
        return (int) ((mifidIndicatorsOptional() >>> 6) & 0x3L);
    }

    /**
     * investmentDecisionWFirmShortCode
     *
     * @return the value
     */
    public int investmentDecisionWFirmShortCode() {
        return Codec.getIntLE(buffer, offset + INVESTMENT_DECISION_W_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * nonExecutingBrokerShortCode
     *
     * @return the value
     */
    public int nonExecutingBrokerShortCode() {
        return Codec.getIntLE(buffer, offset + NON_EXECUTING_BROKER_SHORT_CODE_OFFSET);
    }

    /**
     * clearingFirmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirmId() {
        return clearingFirmIdView.wrap(buffer, offset + CLEARING_FIRM_ID_OFFSET);
    }

    /**
     * clearingFirmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmIdRaw() {
        return Codec.getLongBE(buffer, offset + CLEARING_FIRM_ID_OFFSET);
    }

    /**
     * clientID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientId() {
        return clientIdView.wrap(buffer, offset + CLIENT_ID_OFFSET);
    }

    /**
     * clientID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clientIdRaw() {
        return Codec.getLongBE(buffer, offset + CLIENT_ID_OFFSET);
    }

    /**
     * accountNumber
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNumber() {
        return accountNumberView.wrap(buffer, offset + ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * technicalOrigin
     *
     * @return the value, or null when the protocol declares none for {@link #technicalOriginRaw()}
     */
    public TechnicalOrigin technicalOrigin() {
        return TechnicalOrigin.get(technicalOriginRaw());
    }

    /**
     * technicalOrigin
     *
     * @return the value as it was sent
     */
    public short technicalOriginRaw() {
        return (short) (buffer.getByte(offset + TECHNICAL_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * OpenClose_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short openClose() {
        return Codec.getShortLE(buffer, offset + OPEN_CLOSE_OFFSET);
    }

    /**
     * FieldActivelyUsed
     *
     * @return bit 0 of {@link #openClose()}
     */
    public boolean openCloseFieldActivelyUsed() {
        return (openClose() & 1L) != 0L;
    }

    /**
     * Leg1
     *
     * @return bit 1 of {@link #openClose()}
     */
    public boolean openCloseLeg1() {
        return ((openClose() >>> 1) & 1L) != 0L;
    }

    /**
     * Leg2
     *
     * @return bit 2 of {@link #openClose()}
     */
    public boolean openCloseLeg2() {
        return ((openClose() >>> 2) & 1L) != 0L;
    }

    /**
     * Leg3
     *
     * @return bit 3 of {@link #openClose()}
     */
    public boolean openCloseLeg3() {
        return ((openClose() >>> 3) & 1L) != 0L;
    }

    /**
     * Leg4
     *
     * @return bit 4 of {@link #openClose()}
     */
    public boolean openCloseLeg4() {
        return ((openClose() >>> 4) & 1L) != 0L;
    }

    /**
     * Leg5
     *
     * @return bit 5 of {@link #openClose()}
     */
    public boolean openCloseLeg5() {
        return ((openClose() >>> 5) & 1L) != 0L;
    }

    /**
     * Leg6
     *
     * @return bit 6 of {@link #openClose()}
     */
    public boolean openCloseLeg6() {
        return ((openClose() >>> 6) & 1L) != 0L;
    }

    /**
     * Leg7
     *
     * @return bit 7 of {@link #openClose()}
     */
    public boolean openCloseLeg7() {
        return ((openClose() >>> 7) & 1L) != 0L;
    }

    /**
     * Leg8
     *
     * @return bit 8 of {@link #openClose()}
     */
    public boolean openCloseLeg8() {
        return ((openClose() >>> 8) & 1L) != 0L;
    }

    /**
     * Leg9
     *
     * @return bit 9 of {@link #openClose()}
     */
    public boolean openCloseLeg9() {
        return ((openClose() >>> 9) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 10 through 15 of {@link #openClose()}
     */
    public int openCloseReserved11To() {
        return (int) ((openClose() >>> 10) & 0x3FL);
    }

    /**
     * clearingInstruction
     *
     * @return the value, or null when the protocol declares none for {@link #clearingInstructionRaw()}
     */
    public ClearingInstruction clearingInstruction() {
        return ClearingInstruction.get(clearingInstructionRaw());
    }

    /**
     * clearingInstruction
     *
     * @return the value as it was sent
     */
    public int clearingInstructionRaw() {
        return Codec.getShortLE(buffer, offset + CLEARING_INSTRUCTION_OFFSET) & 0xFFFF;
    }

    /**
     * rFQType
     *
     * @return the value, or null when the protocol declares none for {@link #rfqTypeRaw()}
     */
    public RfqType rfqType() {
        return RfqType.get(rfqTypeRaw());
    }

    /**
     * rFQType
     *
     * @return the value as it was sent
     */
    public short rfqTypeRaw() {
        return (short) (buffer.getByte(offset + RFQ_TYPE_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short freeTextGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + FREE_TEXT_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short freeTextGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + FREE_TEXT_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short rfqOptionalFieldGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfRfqOptionalFieldGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfRfqOptionalFieldGroupsBlockLengthShort() {
        return freeTextGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short rfqOptionalFieldGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfRfqOptionalFieldGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfRfqOptionalFieldGroupsNumInGroup() {
        return freeTextGroupEnd + 1;
    }

    /**
     * FreeTextSection
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #freeTextGroupsNumInGroup()} counts
     */
    public FreeTextGroupList freeTextGroup() {
        return freeTextGroupList.wrap(buffer, offset + freeTextGroupStart, freeTextGroupCount, freeTextGroupStride);
    }

    /**
     * RFQOptionalFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #rfqOptionalFieldGroupsNumInGroup()} counts
     */
    public RfqOptionalFieldGroupList rfqOptionalFieldGroup() {
        return rfqOptionalFieldGroupList.wrap(buffer, offset + rfqOptionalFieldGroupStart, rfqOptionalFieldGroupCount, rfqOptionalFieldGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clMsgSeqNum=").append(clMsgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", executionWithinFirmShortCode=").append(executionWithinFirmShortCode());
        builder.append(", clientIdentificationShortcode=").append(clientIdentificationShortcode());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        builder.append(", firmIdPublication=").append(firmIdPublication());
        builder.append(", endClient=").append(endClient());
        builder.append(", darkExecutionInstruction=").append(darkExecutionInstruction());
        builder.append(", minOrderQty=").append(Long.toUnsignedString(minOrderQty()));
        AccountTypeOptional accountTypeOptional = accountTypeOptional();
        if (accountTypeOptional == null) {
            builder.append(", accountTypeOptional=").append(accountTypeOptionalRaw());
        }
        else {
            builder.append(", accountTypeOptional=").append(accountTypeOptional.name());
        }
        TradingCapacityOptional tradingCapacityOptional = tradingCapacityOptional();
        if (tradingCapacityOptional == null) {
            builder.append(", tradingCapacityOptional=").append(tradingCapacityOptionalRaw());
        }
        else {
            builder.append(", tradingCapacityOptional=").append(tradingCapacityOptional.name());
        }
        builder.append(", mifidIndicatorsOptional=").append(mifidIndicatorsOptional());
        builder.append(", investmentDecisionWFirmShortCode=").append(investmentDecisionWFirmShortCode());
        builder.append(", nonExecutingBrokerShortCode=").append(nonExecutingBrokerShortCode());
        builder.append(", clearingFirmId=").append(clearingFirmId());
        builder.append(", clientId=").append(clientId());
        builder.append(", accountNumber=").append(accountNumber());
        TechnicalOrigin technicalOrigin = technicalOrigin();
        if (technicalOrigin == null) {
            builder.append(", technicalOrigin=").append(technicalOriginRaw());
        }
        else {
            builder.append(", technicalOrigin=").append(technicalOrigin.name());
        }
        builder.append(", openClose=").append(openClose());
        ClearingInstruction clearingInstruction = clearingInstruction();
        if (clearingInstruction == null) {
            builder.append(", clearingInstruction=").append(clearingInstructionRaw());
        }
        else {
            builder.append(", clearingInstruction=").append(clearingInstruction.name());
        }
        RfqType rfqType = rfqType();
        if (rfqType == null) {
            builder.append(", rfqType=").append(rfqTypeRaw());
        }
        else {
            builder.append(", rfqType=").append(rfqType.name());
        }
        builder.append(", freeTextGroupsBlockLengthShort=").append(freeTextGroupsBlockLengthShort());
        builder.append(", freeTextGroupsNumInGroup=").append(freeTextGroupsNumInGroup());
        builder.append(", rfqOptionalFieldGroupsBlockLengthShort=").append(rfqOptionalFieldGroupsBlockLengthShort());
        builder.append(", rfqOptionalFieldGroupsNumInGroup=").append(rfqOptionalFieldGroupsNumInGroup());
        builder.append(", freeTextGroup=[");
        FreeTextGroupList entries = freeTextGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", rfqOptionalFieldGroup=[");
        RfqOptionalFieldGroupList entries1 = rfqOptionalFieldGroup();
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
