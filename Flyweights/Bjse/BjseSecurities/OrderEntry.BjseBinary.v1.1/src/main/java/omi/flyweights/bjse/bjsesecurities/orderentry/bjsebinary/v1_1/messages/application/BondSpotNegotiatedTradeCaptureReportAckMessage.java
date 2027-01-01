package omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application;

import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.CashMargin;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.OwnerType;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.SettlPeriod;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.SettlType;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.Side;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.TradeHandlingInstr;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.TradeReportRejectReason;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.TradeReportTransType;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.TradeReportType;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.TrdAckStatus;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.TrdRptStatus;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.TrdSubType;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Codec;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Flyweight;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Message;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.TextView;

/**
 * Represents the BondSpotNegotiatedTradeCaptureReportAckMessage message from the OrderEntry protocol.
 *
 * <p>
 * Trading gateway response to a trade capture report for spot bond trading by negotiation, ApplID 031.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondSpotNegotiatedTradeCaptureReportAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bond Spot Negotiated Trade Capture Report Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 348;

    /**
     * Where {@link #partitionNo()} starts, from the message's start.
     */
    public static final int PARTITION_NO_OFFSET = 0;

    /**
     * Where {@link #reportIndex()} starts, from the message's start.
     */
    public static final int REPORT_INDEX_OFFSET = 4;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 12;

    /**
     * Where {@link #reportingPbuid()} starts, from the message's start.
     */
    public static final int REPORTING_PBUID_OFFSET = 15;

    /**
     * Where {@link #submittingPbuid()} starts, from the message's start.
     */
    public static final int SUBMITTING_PBUID_OFFSET = 21;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 27;

    /**
     * Where {@link #securityIdSource()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SOURCE_OFFSET = 35;

    /**
     * Where {@link #ownerType()} starts, from the message's start.
     */
    public static final int OWNER_TYPE_OFFSET = 39;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 41;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 43;

    /**
     * Where {@link #userInfo()} starts, from the message's start.
     */
    public static final int USER_INFO_OFFSET = 51;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 83;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 99;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 109;

    /**
     * Where {@link #tradeReportTransType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TRANS_TYPE_OFFSET = 110;

    /**
     * Where {@link #tradeHandlingInstr()} starts, from the message's start.
     */
    public static final int TRADE_HANDLING_INSTR_OFFSET = 111;

    /**
     * Where {@link #tradeReportRefId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_REF_ID_OFFSET = 112;

    /**
     * Where {@link #trdAckStatus()} starts, from the message's start.
     */
    public static final int TRD_ACK_STATUS_OFFSET = 122;

    /**
     * Where {@link #trdRptStatus()} starts, from the message's start.
     */
    public static final int TRD_RPT_STATUS_OFFSET = 123;

    /**
     * Where {@link #tradeReportRejectReason()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_REJECT_REASON_OFFSET = 124;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 126;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 5;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 134;

    /**
     * The decimal places of {@link #lastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_QTY_DECIMALS = 3;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 142;

    /**
     * Where {@link #trdSubType()} starts, from the message's start.
     */
    public static final int TRD_SUB_TYPE_OFFSET = 144;

    /**
     * Where {@link #confirmId()} starts, from the message's start.
     */
    public static final int CONFIRM_ID_OFFSET = 146;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 150;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 166;

    /**
     * Where {@link #pbuid()} starts, from the message's start.
     */
    public static final int PBUID_OFFSET = 167;

    /**
     * Where {@link #accountId()} starts, from the message's start.
     */
    public static final int ACCOUNT_ID_OFFSET = 173;

    /**
     * Where {@link #branchId()} starts, from the message's start.
     */
    public static final int BRANCH_ID_OFFSET = 183;

    /**
     * Where {@link #counterpartyPbuid()} starts, from the message's start.
     */
    public static final int COUNTERPARTY_PBUID_OFFSET = 185;

    /**
     * Where {@link #counterpartyAccountId()} starts, from the message's start.
     */
    public static final int COUNTERPARTY_ACCOUNT_ID_OFFSET = 191;

    /**
     * Where {@link #counterpartyBranchId()} starts, from the message's start.
     */
    public static final int COUNTERPARTY_BRANCH_ID_OFFSET = 201;

    /**
     * Where {@link #memberId()} starts, from the message's start.
     */
    public static final int MEMBER_ID_OFFSET = 203;

    /**
     * Where {@link #traderCode()} starts, from the message's start.
     */
    public static final int TRADER_CODE_OFFSET = 209;

    /**
     * Where {@link #counterpartyMemberId()} starts, from the message's start.
     */
    public static final int COUNTERPARTY_MEMBER_ID_OFFSET = 214;

    /**
     * Where {@link #counterpartyTraderCode()} starts, from the message's start.
     */
    public static final int COUNTERPARTY_TRADER_CODE_OFFSET = 220;

    /**
     * Where {@link #settlType()} starts, from the message's start.
     */
    public static final int SETTL_TYPE_OFFSET = 225;

    /**
     * Where {@link #settlPeriod()} starts, from the message's start.
     */
    public static final int SETTL_PERIOD_OFFSET = 226;

    /**
     * Where {@link #cashMargin()} starts, from the message's start.
     */
    public static final int CASH_MARGIN_OFFSET = 227;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 228;

    private final TextView applIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView reportingPbuidView = new TextView(6, (byte) ' ', true, true);

    private final TextView submittingPbuidView = new TextView(6, (byte) ' ', true, true);

    private final TextView securityIdView = new TextView(8, (byte) ' ', true, true);

    private final TextView securityIdSourceView = new TextView(4, (byte) ' ', true, true);

    private final TextView clearingFirmView = new TextView(2, (byte) ' ', false, true);

    private final TextView userInfoView = new TextView(32, (byte) ' ', false, true);

    private final TextView tradeIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(10, (byte) '0', true, false);

    private final TextView tradeReportRefIdView = new TextView(10, (byte) '0', true, false);

    private final TextView execIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView pbuidView = new TextView(6, (byte) ' ', true, true);

    private final TextView accountIdView = new TextView(10, (byte) ' ', false, true);

    private final TextView branchIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView counterpartyPbuidView = new TextView(6, (byte) ' ', true, true);

    private final TextView counterpartyAccountIdView = new TextView(10, (byte) ' ', false, true);

    private final TextView counterpartyBranchIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView memberIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView traderCodeView = new TextView(5, (byte) ' ', false, true);

    private final TextView counterpartyMemberIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView counterpartyTraderCodeView = new TextView(5, (byte) ' ', false, true);

    private final TextView memoView = new TextView(120, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondSpotNegotiatedTradeCaptureReportAckMessage() {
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
     * Platform partition number
     *
     * @return the value
     */
    public int partitionNo() {
        return Codec.getIntBE(buffer, offset + PARTITION_NO_OFFSET);
    }

    /**
     * Report record number, continuing the numbering of the partition's reports
     *
     * @return the value
     */
    public long reportIndex() {
        return Codec.getLongBE(buffer, offset + REPORT_INDEX_OFFSET);
    }

    /**
     * Application identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applId() {
        return applIdView.wrap(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * Application identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long applIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * Reporting trading unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reportingPbuid() {
        return reportingPbuidView.wrap(buffer, offset + REPORTING_PBUID_OFFSET);
    }

    /**
     * Reporting trading unit
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reportingPbuidRaw() {
        return Codec.getUnsigned6BE(buffer, offset + REPORTING_PBUID_OFFSET);
    }

    /**
     * Submitting trading unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView submittingPbuid() {
        return submittingPbuidView.wrap(buffer, offset + SUBMITTING_PBUID_OFFSET);
    }

    /**
     * Submitting trading unit
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long submittingPbuidRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SUBMITTING_PBUID_OFFSET);
    }

    /**
     * Security code, 6 digits behind 2 leading spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityId() {
        return securityIdView.wrap(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Security code, 6 digits behind 2 leading spaces
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityIdRaw() {
        return Codec.getLongBE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Security code source, 3 digits behind a leading space
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityIdSource() {
        return securityIdSourceView.wrap(buffer, offset + SECURITY_ID_SOURCE_OFFSET);
    }

    /**
     * Security code source, 3 digits behind a leading space
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityIdSourceRaw() {
        return (Codec.getIntBE(buffer, offset + SECURITY_ID_SOURCE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Order owner type
     *
     * @return the value, or null when the protocol declares none for {@link #ownerTypeRaw()}
     */
    public OwnerType ownerType() {
        return OwnerType.get(ownerTypeRaw());
    }

    /**
     * Order owner type
     *
     * @return the value as it was sent
     */
    public int ownerTypeRaw() {
        return Codec.getShortBE(buffer, offset + OWNER_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Clearing firm code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Clearing firm code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getShortBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFL);
    }

    /**
     * Report time
     *
     * @return the value
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * User private information, printable Ascii only
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userInfo() {
        return userInfoView.wrap(buffer, offset + USER_INFO_OFFSET);
    }

    /**
     * Exchange trade report number, unique across trading days
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeId() {
        return tradeIdView.wrap(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Client trade report number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportId() {
        return tradeReportIdView.wrap(buffer, offset + TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Trade report type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportTypeRaw()}
     */
    public TradeReportType tradeReportType() {
        return TradeReportType.get(tradeReportTypeRaw());
    }

    /**
     * Trade report type
     *
     * @return the value as it was sent
     */
    public short tradeReportTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trade report transaction type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportTransTypeRaw()}
     */
    public TradeReportTransType tradeReportTransType() {
        return TradeReportTransType.get(tradeReportTransTypeRaw());
    }

    /**
     * Trade report transaction type
     *
     * @return the value as it was sent
     */
    public short tradeReportTransTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_REPORT_TRANS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trade report mode
     *
     * @return the value, or null when the protocol declares none for {@link #tradeHandlingInstrRaw()}
     */
    public TradeHandlingInstr tradeHandlingInstr() {
        return TradeHandlingInstr.get(tradeHandlingInstrRaw());
    }

    /**
     * Trade report mode
     *
     * @return the value as it was sent
     */
    public char tradeHandlingInstrRaw() {
        return (char) (buffer.getByte(offset + TRADE_HANDLING_INSTR_OFFSET) & 0xFF);
    }

    /**
     * Original client trade report number, used when cancelling a trade report
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportRefId() {
        return tradeReportRefIdView.wrap(buffer, offset + TRADE_REPORT_REF_ID_OFFSET);
    }

    /**
     * Trade report acknowledgement status
     *
     * @return the value, or null when the protocol declares none for {@link #trdAckStatusRaw()}
     */
    public TrdAckStatus trdAckStatus() {
        return TrdAckStatus.get(trdAckStatusRaw());
    }

    /**
     * Trade report acknowledgement status
     *
     * @return the value as it was sent
     */
    public short trdAckStatusRaw() {
        return (short) (buffer.getByte(offset + TRD_ACK_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Trade report status
     *
     * @return the value, or null when the protocol declares none for {@link #trdRptStatusRaw()}
     */
    public TrdRptStatus trdRptStatus() {
        return TrdRptStatus.get(trdRptStatusRaw());
    }

    /**
     * Trade report status
     *
     * @return the value as it was sent
     */
    public short trdRptStatusRaw() {
        return (short) (buffer.getByte(offset + TRD_RPT_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Trade report reject reason code
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportRejectReasonRaw()}
     */
    public TradeReportRejectReason tradeReportRejectReason() {
        return TradeReportRejectReason.get(tradeReportRejectReasonRaw());
    }

    /**
     * Trade report reject reason code
     *
     * @return the value as it was sent
     */
    public int tradeReportRejectReasonRaw() {
        return Codec.getShortBE(buffer, offset + TRADE_REPORT_REJECT_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * Trade price
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongBE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Trade quantity
     *
     * @return the raw integer, the value times ten to the power of LAST_QTY_DECIMALS
     */
    public long lastQty() {
        return Codec.getLongBE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Trade report business type
     *
     * @return the value
     */
    public int trdType() {
        return Codec.getShortBE(buffer, offset + TRD_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Trade report business sub type
     *
     * @return the value, or null when the protocol declares none for {@link #trdSubTypeRaw()}
     */
    public TrdSubType trdSubType() {
        return TrdSubType.get(trdSubTypeRaw());
    }

    /**
     * Trade report business sub type
     *
     * @return the value as it was sent
     */
    public int trdSubTypeRaw() {
        return Codec.getShortBE(buffer, offset + TRD_SUB_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Agreement number, N8(0)
     *
     * @return the value
     */
    public long confirmId() {
        return Codec.getIntBE(buffer, offset + CONFIRM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Execution number, the Beijing Stock Exchange trade number, assigned by the exchange and unique within a trading day
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView execId() {
        return execIdView.wrap(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Own trading unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView pbuid() {
        return pbuidView.wrap(buffer, offset + PBUID_OFFSET);
    }

    /**
     * Own trading unit
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long pbuidRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PBUID_OFFSET);
    }

    /**
     * Securities account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountId() {
        return accountIdView.wrap(buffer, offset + ACCOUNT_ID_OFFSET);
    }

    /**
     * Branch identification code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView branchId() {
        return branchIdView.wrap(buffer, offset + BRANCH_ID_OFFSET);
    }

    /**
     * Branch identification code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long branchIdRaw() {
        return (Codec.getShortBE(buffer, offset + BRANCH_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Counterparty trading unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterpartyPbuid() {
        return counterpartyPbuidView.wrap(buffer, offset + COUNTERPARTY_PBUID_OFFSET);
    }

    /**
     * Counterparty trading unit
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long counterpartyPbuidRaw() {
        return Codec.getUnsigned6BE(buffer, offset + COUNTERPARTY_PBUID_OFFSET);
    }

    /**
     * Counterparty securities account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterpartyAccountId() {
        return counterpartyAccountIdView.wrap(buffer, offset + COUNTERPARTY_ACCOUNT_ID_OFFSET);
    }

    /**
     * Counterparty branch identification code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterpartyBranchId() {
        return counterpartyBranchIdView.wrap(buffer, offset + COUNTERPARTY_BRANCH_ID_OFFSET);
    }

    /**
     * Counterparty branch identification code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long counterpartyBranchIdRaw() {
        return (Codec.getShortBE(buffer, offset + COUNTERPARTY_BRANCH_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Own dealer code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memberId() {
        return memberIdView.wrap(buffer, offset + MEMBER_ID_OFFSET);
    }

    /**
     * Own dealer code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long memberIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + MEMBER_ID_OFFSET);
    }

    /**
     * Own trader code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderCode() {
        return traderCodeView.wrap(buffer, offset + TRADER_CODE_OFFSET);
    }

    /**
     * Own trader code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long traderCodeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + TRADER_CODE_OFFSET);
    }

    /**
     * Counterparty dealer code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterpartyMemberId() {
        return counterpartyMemberIdView.wrap(buffer, offset + COUNTERPARTY_MEMBER_ID_OFFSET);
    }

    /**
     * Counterparty dealer code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long counterpartyMemberIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + COUNTERPARTY_MEMBER_ID_OFFSET);
    }

    /**
     * Counterparty trader code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterpartyTraderCode() {
        return counterpartyTraderCodeView.wrap(buffer, offset + COUNTERPARTY_TRADER_CODE_OFFSET);
    }

    /**
     * Counterparty trader code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long counterpartyTraderCodeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + COUNTERPARTY_TRADER_CODE_OFFSET);
    }

    /**
     * Settlement method
     *
     * @return the value, or null when the protocol declares none for {@link #settlTypeRaw()}
     */
    public SettlType settlType() {
        return SettlType.get(settlTypeRaw());
    }

    /**
     * Settlement method
     *
     * @return the value as it was sent
     */
    public char settlTypeRaw() {
        return (char) (buffer.getByte(offset + SETTL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Settlement period
     *
     * @return the value, or null when the protocol declares none for {@link #settlPeriodRaw()}
     */
    public SettlPeriod settlPeriod() {
        return SettlPeriod.get(settlPeriodRaw());
    }

    /**
     * Settlement period
     *
     * @return the value as it was sent
     */
    public char settlPeriodRaw() {
        return (char) (buffer.getByte(offset + SETTL_PERIOD_OFFSET) & 0xFF);
    }

    /**
     * Credit flag
     *
     * @return the value, or null when the protocol declares none for {@link #cashMarginRaw()}
     */
    public CashMargin cashMargin() {
        return CashMargin.get(cashMarginRaw());
    }

    /**
     * Credit flag
     *
     * @return the value as it was sent
     */
    public char cashMarginRaw() {
        return (char) (buffer.getByte(offset + CASH_MARGIN_OFFSET) & 0xFF);
    }

    /**
     * Remarks, up to 120 bytes that may include Chinese characters
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partitionNo=").append(partitionNo());
        builder.append(", reportIndex=").append(reportIndex());
        builder.append(", applId=").append(applId());
        builder.append(", reportingPbuid=").append(reportingPbuid());
        builder.append(", submittingPbuid=").append(submittingPbuid());
        builder.append(", securityId=").append(securityId());
        builder.append(", securityIdSource=").append(securityIdSource());
        OwnerType ownerType = ownerType();
        if (ownerType == null) {
            builder.append(", ownerType=").append(ownerTypeRaw());
        }
        else {
            builder.append(", ownerType=").append(ownerType.name());
        }
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", userInfo=").append(userInfo());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", tradeReportId=").append(tradeReportId());
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        TradeReportTransType tradeReportTransType = tradeReportTransType();
        if (tradeReportTransType == null) {
            builder.append(", tradeReportTransType=").append(tradeReportTransTypeRaw());
        }
        else {
            builder.append(", tradeReportTransType=").append(tradeReportTransType.name());
        }
        TradeHandlingInstr tradeHandlingInstr = tradeHandlingInstr();
        if (tradeHandlingInstr == null) {
            builder.append(", tradeHandlingInstr=").append(tradeHandlingInstrRaw());
        }
        else {
            builder.append(", tradeHandlingInstr=").append(tradeHandlingInstr.name());
        }
        builder.append(", tradeReportRefId=").append(tradeReportRefId());
        TrdAckStatus trdAckStatus = trdAckStatus();
        if (trdAckStatus == null) {
            builder.append(", trdAckStatus=").append(trdAckStatusRaw());
        }
        else {
            builder.append(", trdAckStatus=").append(trdAckStatus.name());
        }
        TrdRptStatus trdRptStatus = trdRptStatus();
        if (trdRptStatus == null) {
            builder.append(", trdRptStatus=").append(trdRptStatusRaw());
        }
        else {
            builder.append(", trdRptStatus=").append(trdRptStatus.name());
        }
        TradeReportRejectReason tradeReportRejectReason = tradeReportRejectReason();
        if (tradeReportRejectReason == null) {
            builder.append(", tradeReportRejectReason=").append(tradeReportRejectReasonRaw());
        }
        else {
            builder.append(", tradeReportRejectReason=").append(tradeReportRejectReason.name());
        }
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", trdType=").append(trdType());
        TrdSubType trdSubType = trdSubType();
        if (trdSubType == null) {
            builder.append(", trdSubType=").append(trdSubTypeRaw());
        }
        else {
            builder.append(", trdSubType=").append(trdSubType.name());
        }
        builder.append(", confirmId=").append(confirmId());
        builder.append(", execId=").append(execId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", pbuid=").append(pbuid());
        builder.append(", accountId=").append(accountId());
        builder.append(", branchId=").append(branchId());
        builder.append(", counterpartyPbuid=").append(counterpartyPbuid());
        builder.append(", counterpartyAccountId=").append(counterpartyAccountId());
        builder.append(", counterpartyBranchId=").append(counterpartyBranchId());
        builder.append(", memberId=").append(memberId());
        builder.append(", traderCode=").append(traderCode());
        builder.append(", counterpartyMemberId=").append(counterpartyMemberId());
        builder.append(", counterpartyTraderCode=").append(counterpartyTraderCode());
        SettlType settlType = settlType();
        if (settlType == null) {
            builder.append(", settlType=").append(settlTypeRaw());
        }
        else {
            builder.append(", settlType=").append(settlType.name());
        }
        SettlPeriod settlPeriod = settlPeriod();
        if (settlPeriod == null) {
            builder.append(", settlPeriod=").append(settlPeriodRaw());
        }
        else {
            builder.append(", settlPeriod=").append(settlPeriod.name());
        }
        CashMargin cashMargin = cashMargin();
        if (cashMargin == null) {
            builder.append(", cashMargin=").append(cashMarginRaw());
        }
        else {
            builder.append(", cashMargin=").append(cashMargin.name());
        }
        builder.append(", memo=").append(memo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
