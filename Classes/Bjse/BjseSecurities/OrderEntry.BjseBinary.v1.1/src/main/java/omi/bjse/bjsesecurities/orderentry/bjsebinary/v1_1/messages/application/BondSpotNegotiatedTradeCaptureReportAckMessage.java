package omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.AccountIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ApplIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.BranchIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.CashMarginField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ClearingFirmField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ConfirmIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.CounterpartyAccountIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.CounterpartyBranchIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.CounterpartyMemberIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.CounterpartyPbuidField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.CounterpartyTraderCodeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ExecIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.LastPxField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.LastQtyField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.MemberIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.MemoField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.OwnerTypeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.PartitionNoField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.PbuidField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ReportIndexField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ReportingPbuidField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SecurityIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SecurityIdSourceField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SettlPeriodField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SettlTypeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SideField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SubmittingPbuidField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TradeHandlingInstrField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TradeIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TradeReportIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TradeReportRefIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TradeReportRejectReasonField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TradeReportTransTypeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TradeReportTypeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TraderCodeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TransactTimeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TrdAckStatusField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TrdRptStatusField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TrdSubTypeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TrdTypeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.UserInfoField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Field;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Message;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.PrintOptions;

/**
 * Represents the BondSpotNegotiatedTradeCaptureReportAckMessage message from the OrderEntry protocol.
 *
 * <p>Trading gateway response to a trade capture report for spot bond trading by negotiation, ApplID 031.</p>
 */
public final class BondSpotNegotiatedTradeCaptureReportAckMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 348;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bond Spot Negotiated Trade Capture Report Ack Message";

    /**
     * Platform partition number
     */
    private final PartitionNoField partitionNo = new PartitionNoField();

    /**
     * Report record number, continuing the numbering of the partition's reports
     */
    private final ReportIndexField reportIndex = new ReportIndexField();

    /**
     * Application identifier
     */
    private final ApplIdField applId = new ApplIdField();

    /**
     * Reporting trading unit
     */
    private final ReportingPbuidField reportingPbuid = new ReportingPbuidField();

    /**
     * Submitting trading unit
     */
    private final SubmittingPbuidField submittingPbuid = new SubmittingPbuidField();

    /**
     * Security code, 6 digits behind 2 leading spaces
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * Security code source, 3 digits behind a leading space
     */
    private final SecurityIdSourceField securityIdSource = new SecurityIdSourceField();

    /**
     * Order owner type
     */
    private final OwnerTypeField ownerType = new OwnerTypeField();

    /**
     * Clearing firm code
     */
    private final ClearingFirmField clearingFirm = new ClearingFirmField();

    /**
     * Report time
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * User private information, printable Ascii only
     */
    private final UserInfoField userInfo = new UserInfoField();

    /**
     * Exchange trade report number, unique across trading days
     */
    private final TradeIdField tradeId = new TradeIdField();

    /**
     * Client trade report number
     */
    private final TradeReportIdField tradeReportId = new TradeReportIdField();

    /**
     * Trade report type
     */
    private final TradeReportTypeField tradeReportType = new TradeReportTypeField();

    /**
     * Trade report transaction type
     */
    private final TradeReportTransTypeField tradeReportTransType = new TradeReportTransTypeField();

    /**
     * Trade report mode
     */
    private final TradeHandlingInstrField tradeHandlingInstr = new TradeHandlingInstrField();

    /**
     * Original client trade report number, used when cancelling a trade report
     */
    private final TradeReportRefIdField tradeReportRefId = new TradeReportRefIdField();

    /**
     * Trade report acknowledgement status
     */
    private final TrdAckStatusField trdAckStatus = new TrdAckStatusField();

    /**
     * Trade report status
     */
    private final TrdRptStatusField trdRptStatus = new TrdRptStatusField();

    /**
     * Trade report reject reason code
     */
    private final TradeReportRejectReasonField tradeReportRejectReason = new TradeReportRejectReasonField();

    /**
     * Trade price
     */
    private final LastPxField lastPx = new LastPxField();

    /**
     * Trade quantity
     */
    private final LastQtyField lastQty = new LastQtyField();

    /**
     * Trade report business type
     */
    private final TrdTypeField trdType = new TrdTypeField();

    /**
     * Trade report business sub type
     */
    private final TrdSubTypeField trdSubType = new TrdSubTypeField();

    /**
     * Agreement number, N8(0)
     */
    private final ConfirmIdField confirmId = new ConfirmIdField();

    /**
     * Execution number, the Beijing Stock Exchange trade number, assigned by the exchange and unique within a trading day
     */
    private final ExecIdField execId = new ExecIdField();

    /**
     * Side
     */
    private final SideField side = new SideField();

    /**
     * Own trading unit
     */
    private final PbuidField pbuid = new PbuidField();

    /**
     * Securities account
     */
    private final AccountIdField accountId = new AccountIdField();

    /**
     * Branch identification code
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * Counterparty trading unit
     */
    private final CounterpartyPbuidField counterpartyPbuid = new CounterpartyPbuidField();

    /**
     * Counterparty securities account
     */
    private final CounterpartyAccountIdField counterpartyAccountId = new CounterpartyAccountIdField();

    /**
     * Counterparty branch identification code
     */
    private final CounterpartyBranchIdField counterpartyBranchId = new CounterpartyBranchIdField();

    /**
     * Own dealer code
     */
    private final MemberIdField memberId = new MemberIdField();

    /**
     * Own trader code
     */
    private final TraderCodeField traderCode = new TraderCodeField();

    /**
     * Counterparty dealer code
     */
    private final CounterpartyMemberIdField counterpartyMemberId = new CounterpartyMemberIdField();

    /**
     * Counterparty trader code
     */
    private final CounterpartyTraderCodeField counterpartyTraderCode = new CounterpartyTraderCodeField();

    /**
     * Settlement method
     */
    private final SettlTypeField settlType = new SettlTypeField();

    /**
     * Settlement period
     */
    private final SettlPeriodField settlPeriod = new SettlPeriodField();

    /**
     * Credit flag
     */
    private final CashMarginField cashMargin = new CashMarginField();

    /**
     * Remarks, up to 120 bytes that may include Chinese characters
     */
    private final MemoField memo = new MemoField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(partitionNo, reportIndex, applId, reportingPbuid, submittingPbuid, securityId, securityIdSource, ownerType, clearingFirm, transactTime, userInfo, tradeId, tradeReportId, tradeReportType, tradeReportTransType, tradeHandlingInstr, tradeReportRefId, trdAckStatus, trdRptStatus, tradeReportRejectReason, lastPx, lastQty, trdType, trdSubType, confirmId, execId, side, pbuid, accountId, branchId, counterpartyPbuid, counterpartyAccountId, counterpartyBranchId, memberId, traderCode, counterpartyMemberId, counterpartyTraderCode, settlType, settlPeriod, cashMargin, memo);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Platform partition number
     *
     * @return the PartitionNo field
     */
    public PartitionNoField partitionNo() {
        return partitionNo;
    }

    /**
     * Report record number, continuing the numbering of the partition's reports
     *
     * @return the ReportIndex field
     */
    public ReportIndexField reportIndex() {
        return reportIndex;
    }

    /**
     * Application identifier
     *
     * @return the ApplId field
     */
    public ApplIdField applId() {
        return applId;
    }

    /**
     * Reporting trading unit
     *
     * @return the ReportingPbuid field
     */
    public ReportingPbuidField reportingPbuid() {
        return reportingPbuid;
    }

    /**
     * Submitting trading unit
     *
     * @return the SubmittingPbuid field
     */
    public SubmittingPbuidField submittingPbuid() {
        return submittingPbuid;
    }

    /**
     * Security code, 6 digits behind 2 leading spaces
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * Security code source, 3 digits behind a leading space
     *
     * @return the SecurityIdSource field
     */
    public SecurityIdSourceField securityIdSource() {
        return securityIdSource;
    }

    /**
     * Order owner type
     *
     * @return the OwnerType field
     */
    public OwnerTypeField ownerType() {
        return ownerType;
    }

    /**
     * Clearing firm code
     *
     * @return the ClearingFirm field
     */
    public ClearingFirmField clearingFirm() {
        return clearingFirm;
    }

    /**
     * Report time
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * User private information, printable Ascii only
     *
     * @return the UserInfo field
     */
    public UserInfoField userInfo() {
        return userInfo;
    }

    /**
     * Exchange trade report number, unique across trading days
     *
     * @return the TradeId field
     */
    public TradeIdField tradeId() {
        return tradeId;
    }

    /**
     * Client trade report number
     *
     * @return the TradeReportId field
     */
    public TradeReportIdField tradeReportId() {
        return tradeReportId;
    }

    /**
     * Trade report type
     *
     * @return the TradeReportType field
     */
    public TradeReportTypeField tradeReportType() {
        return tradeReportType;
    }

    /**
     * Trade report transaction type
     *
     * @return the TradeReportTransType field
     */
    public TradeReportTransTypeField tradeReportTransType() {
        return tradeReportTransType;
    }

    /**
     * Trade report mode
     *
     * @return the TradeHandlingInstr field
     */
    public TradeHandlingInstrField tradeHandlingInstr() {
        return tradeHandlingInstr;
    }

    /**
     * Original client trade report number, used when cancelling a trade report
     *
     * @return the TradeReportRefId field
     */
    public TradeReportRefIdField tradeReportRefId() {
        return tradeReportRefId;
    }

    /**
     * Trade report acknowledgement status
     *
     * @return the TrdAckStatus field
     */
    public TrdAckStatusField trdAckStatus() {
        return trdAckStatus;
    }

    /**
     * Trade report status
     *
     * @return the TrdRptStatus field
     */
    public TrdRptStatusField trdRptStatus() {
        return trdRptStatus;
    }

    /**
     * Trade report reject reason code
     *
     * @return the TradeReportRejectReason field
     */
    public TradeReportRejectReasonField tradeReportRejectReason() {
        return tradeReportRejectReason;
    }

    /**
     * Trade price
     *
     * @return the LastPx field
     */
    public LastPxField lastPx() {
        return lastPx;
    }

    /**
     * Trade quantity
     *
     * @return the LastQty field
     */
    public LastQtyField lastQty() {
        return lastQty;
    }

    /**
     * Trade report business type
     *
     * @return the TrdType field
     */
    public TrdTypeField trdType() {
        return trdType;
    }

    /**
     * Trade report business sub type
     *
     * @return the TrdSubType field
     */
    public TrdSubTypeField trdSubType() {
        return trdSubType;
    }

    /**
     * Agreement number, N8(0)
     *
     * @return the ConfirmId field
     */
    public ConfirmIdField confirmId() {
        return confirmId;
    }

    /**
     * Execution number, the Beijing Stock Exchange trade number, assigned by the exchange and unique within a trading day
     *
     * @return the ExecId field
     */
    public ExecIdField execId() {
        return execId;
    }

    /**
     * Side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Own trading unit
     *
     * @return the Pbuid field
     */
    public PbuidField pbuid() {
        return pbuid;
    }

    /**
     * Securities account
     *
     * @return the AccountId field
     */
    public AccountIdField accountId() {
        return accountId;
    }

    /**
     * Branch identification code
     *
     * @return the BranchId field
     */
    public BranchIdField branchId() {
        return branchId;
    }

    /**
     * Counterparty trading unit
     *
     * @return the CounterpartyPbuid field
     */
    public CounterpartyPbuidField counterpartyPbuid() {
        return counterpartyPbuid;
    }

    /**
     * Counterparty securities account
     *
     * @return the CounterpartyAccountId field
     */
    public CounterpartyAccountIdField counterpartyAccountId() {
        return counterpartyAccountId;
    }

    /**
     * Counterparty branch identification code
     *
     * @return the CounterpartyBranchId field
     */
    public CounterpartyBranchIdField counterpartyBranchId() {
        return counterpartyBranchId;
    }

    /**
     * Own dealer code
     *
     * @return the MemberId field
     */
    public MemberIdField memberId() {
        return memberId;
    }

    /**
     * Own trader code
     *
     * @return the TraderCode field
     */
    public TraderCodeField traderCode() {
        return traderCode;
    }

    /**
     * Counterparty dealer code
     *
     * @return the CounterpartyMemberId field
     */
    public CounterpartyMemberIdField counterpartyMemberId() {
        return counterpartyMemberId;
    }

    /**
     * Counterparty trader code
     *
     * @return the CounterpartyTraderCode field
     */
    public CounterpartyTraderCodeField counterpartyTraderCode() {
        return counterpartyTraderCode;
    }

    /**
     * Settlement method
     *
     * @return the SettlType field
     */
    public SettlTypeField settlType() {
        return settlType;
    }

    /**
     * Settlement period
     *
     * @return the SettlPeriod field
     */
    public SettlPeriodField settlPeriod() {
        return settlPeriod;
    }

    /**
     * Credit flag
     *
     * @return the CashMargin field
     */
    public CashMarginField cashMargin() {
        return cashMargin;
    }

    /**
     * Remarks, up to 120 bytes that may include Chinese characters
     *
     * @return the Memo field
     */
    public MemoField memo() {
        return memo;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!partitionNo.parse(data, cursor)) {
            return false;
        }
        cursor += PartitionNoField.BYTE_LENGTH;
        if (!reportIndex.parse(data, cursor)) {
            return false;
        }
        cursor += ReportIndexField.BYTE_LENGTH;
        if (!applId.parse(data, cursor)) {
            return false;
        }
        cursor += ApplIdField.BYTE_LENGTH;
        if (!reportingPbuid.parse(data, cursor)) {
            return false;
        }
        cursor += ReportingPbuidField.BYTE_LENGTH;
        if (!submittingPbuid.parse(data, cursor)) {
            return false;
        }
        cursor += SubmittingPbuidField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!securityIdSource.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdSourceField.BYTE_LENGTH;
        if (!ownerType.parse(data, cursor)) {
            return false;
        }
        cursor += OwnerTypeField.BYTE_LENGTH;
        if (!clearingFirm.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingFirmField.BYTE_LENGTH;
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!userInfo.parse(data, cursor)) {
            return false;
        }
        cursor += UserInfoField.BYTE_LENGTH;
        if (!tradeId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdField.BYTE_LENGTH;
        if (!tradeReportId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportIdField.BYTE_LENGTH;
        if (!tradeReportType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportTypeField.BYTE_LENGTH;
        if (!tradeReportTransType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportTransTypeField.BYTE_LENGTH;
        if (!tradeHandlingInstr.parse(data, cursor)) {
            return false;
        }
        cursor += TradeHandlingInstrField.BYTE_LENGTH;
        if (!tradeReportRefId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportRefIdField.BYTE_LENGTH;
        if (!trdAckStatus.parse(data, cursor)) {
            return false;
        }
        cursor += TrdAckStatusField.BYTE_LENGTH;
        if (!trdRptStatus.parse(data, cursor)) {
            return false;
        }
        cursor += TrdRptStatusField.BYTE_LENGTH;
        if (!tradeReportRejectReason.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportRejectReasonField.BYTE_LENGTH;
        if (!lastPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastPxField.BYTE_LENGTH;
        if (!lastQty.parse(data, cursor)) {
            return false;
        }
        cursor += LastQtyField.BYTE_LENGTH;
        if (!trdType.parse(data, cursor)) {
            return false;
        }
        cursor += TrdTypeField.BYTE_LENGTH;
        if (!trdSubType.parse(data, cursor)) {
            return false;
        }
        cursor += TrdSubTypeField.BYTE_LENGTH;
        if (!confirmId.parse(data, cursor)) {
            return false;
        }
        cursor += ConfirmIdField.BYTE_LENGTH;
        if (!execId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecIdField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!pbuid.parse(data, cursor)) {
            return false;
        }
        cursor += PbuidField.BYTE_LENGTH;
        if (!accountId.parse(data, cursor)) {
            return false;
        }
        cursor += AccountIdField.BYTE_LENGTH;
        if (!branchId.parse(data, cursor)) {
            return false;
        }
        cursor += BranchIdField.BYTE_LENGTH;
        if (!counterpartyPbuid.parse(data, cursor)) {
            return false;
        }
        cursor += CounterpartyPbuidField.BYTE_LENGTH;
        if (!counterpartyAccountId.parse(data, cursor)) {
            return false;
        }
        cursor += CounterpartyAccountIdField.BYTE_LENGTH;
        if (!counterpartyBranchId.parse(data, cursor)) {
            return false;
        }
        cursor += CounterpartyBranchIdField.BYTE_LENGTH;
        if (!memberId.parse(data, cursor)) {
            return false;
        }
        cursor += MemberIdField.BYTE_LENGTH;
        if (!traderCode.parse(data, cursor)) {
            return false;
        }
        cursor += TraderCodeField.BYTE_LENGTH;
        if (!counterpartyMemberId.parse(data, cursor)) {
            return false;
        }
        cursor += CounterpartyMemberIdField.BYTE_LENGTH;
        if (!counterpartyTraderCode.parse(data, cursor)) {
            return false;
        }
        cursor += CounterpartyTraderCodeField.BYTE_LENGTH;
        if (!settlType.parse(data, cursor)) {
            return false;
        }
        cursor += SettlTypeField.BYTE_LENGTH;
        if (!settlPeriod.parse(data, cursor)) {
            return false;
        }
        cursor += SettlPeriodField.BYTE_LENGTH;
        if (!cashMargin.parse(data, cursor)) {
            return false;
        }
        cursor += CashMarginField.BYTE_LENGTH;
        return memo.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = partitionNo.encode(data, cursor);
        cursor = reportIndex.encode(data, cursor);
        cursor = applId.encode(data, cursor);
        cursor = reportingPbuid.encode(data, cursor);
        cursor = submittingPbuid.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = securityIdSource.encode(data, cursor);
        cursor = ownerType.encode(data, cursor);
        cursor = clearingFirm.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
        cursor = userInfo.encode(data, cursor);
        cursor = tradeId.encode(data, cursor);
        cursor = tradeReportId.encode(data, cursor);
        cursor = tradeReportType.encode(data, cursor);
        cursor = tradeReportTransType.encode(data, cursor);
        cursor = tradeHandlingInstr.encode(data, cursor);
        cursor = tradeReportRefId.encode(data, cursor);
        cursor = trdAckStatus.encode(data, cursor);
        cursor = trdRptStatus.encode(data, cursor);
        cursor = tradeReportRejectReason.encode(data, cursor);
        cursor = lastPx.encode(data, cursor);
        cursor = lastQty.encode(data, cursor);
        cursor = trdType.encode(data, cursor);
        cursor = trdSubType.encode(data, cursor);
        cursor = confirmId.encode(data, cursor);
        cursor = execId.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = pbuid.encode(data, cursor);
        cursor = accountId.encode(data, cursor);
        cursor = branchId.encode(data, cursor);
        cursor = counterpartyPbuid.encode(data, cursor);
        cursor = counterpartyAccountId.encode(data, cursor);
        cursor = counterpartyBranchId.encode(data, cursor);
        cursor = memberId.encode(data, cursor);
        cursor = traderCode.encode(data, cursor);
        cursor = counterpartyMemberId.encode(data, cursor);
        cursor = counterpartyTraderCode.encode(data, cursor);
        cursor = settlType.encode(data, cursor);
        cursor = settlPeriod.encode(data, cursor);
        cursor = cashMargin.encode(data, cursor);
        cursor = memo.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "PartitionNo" -> Optional.of(partitionNo);
            case "ReportIndex" -> Optional.of(reportIndex);
            case "ApplId" -> Optional.of(applId);
            case "ReportingPbuid" -> Optional.of(reportingPbuid);
            case "SubmittingPbuid" -> Optional.of(submittingPbuid);
            case "SecurityId" -> Optional.of(securityId);
            case "SecurityIdSource" -> Optional.of(securityIdSource);
            case "OwnerType" -> Optional.of(ownerType);
            case "ClearingFirm" -> Optional.of(clearingFirm);
            case "TransactTime" -> Optional.of(transactTime);
            case "UserInfo" -> Optional.of(userInfo);
            case "TradeId" -> Optional.of(tradeId);
            case "TradeReportId" -> Optional.of(tradeReportId);
            case "TradeReportType" -> Optional.of(tradeReportType);
            case "TradeReportTransType" -> Optional.of(tradeReportTransType);
            case "TradeHandlingInstr" -> Optional.of(tradeHandlingInstr);
            case "TradeReportRefId" -> Optional.of(tradeReportRefId);
            case "TrdAckStatus" -> Optional.of(trdAckStatus);
            case "TrdRptStatus" -> Optional.of(trdRptStatus);
            case "TradeReportRejectReason" -> Optional.of(tradeReportRejectReason);
            case "LastPx" -> Optional.of(lastPx);
            case "LastQty" -> Optional.of(lastQty);
            case "TrdType" -> Optional.of(trdType);
            case "TrdSubType" -> Optional.of(trdSubType);
            case "ConfirmId" -> Optional.of(confirmId);
            case "ExecId" -> Optional.of(execId);
            case "Side" -> Optional.of(side);
            case "Pbuid" -> Optional.of(pbuid);
            case "AccountId" -> Optional.of(accountId);
            case "BranchId" -> Optional.of(branchId);
            case "CounterpartyPbuid" -> Optional.of(counterpartyPbuid);
            case "CounterpartyAccountId" -> Optional.of(counterpartyAccountId);
            case "CounterpartyBranchId" -> Optional.of(counterpartyBranchId);
            case "MemberId" -> Optional.of(memberId);
            case "TraderCode" -> Optional.of(traderCode);
            case "CounterpartyMemberId" -> Optional.of(counterpartyMemberId);
            case "CounterpartyTraderCode" -> Optional.of(counterpartyTraderCode);
            case "SettlType" -> Optional.of(settlType);
            case "SettlPeriod" -> Optional.of(settlPeriod);
            case "CashMargin" -> Optional.of(cashMargin);
            case "Memo" -> Optional.of(memo);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BondSpotNegotiatedTradeCaptureReportAckMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BondSpotNegotiatedTradeCaptureReportAckMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
