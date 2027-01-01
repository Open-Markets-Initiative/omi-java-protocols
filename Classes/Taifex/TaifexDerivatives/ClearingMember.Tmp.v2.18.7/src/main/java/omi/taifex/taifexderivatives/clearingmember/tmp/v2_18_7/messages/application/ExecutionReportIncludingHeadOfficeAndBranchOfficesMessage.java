package omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.branches.SymSymbolX;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.BeforeQtyField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.CmIdField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.CumQtyField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.ExecTypeField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.FcmIdField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.InvestorAcnoField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.InvestorFlagField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.LastPxField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.LastQtyField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.LeavesQtyField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.OrdIdField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.OrdTypeField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.OrderNoField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.PositionEffectField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.PriceField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.ProtocolTypeField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.PxSubtotalField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.QtyField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.RptSeqField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.RptSessionIdField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.SideField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.StatusCodeField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.SymbolTypeField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.TargetIdField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.TimeInForceField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.UniqIdField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.fields.UserDefineField;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.groups.BothLegPxsEntry;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.groups.BothLegPxsList;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.groups.BothLegQtysEntry;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.groups.BothLegQtysList;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.groups.BothLegSidesEntry;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.groups.BothLegSidesList;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.structs.OrgTransTimeMsgTime;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.structs.TransactTimeMsgTime;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Field;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.Message;
import omi.taifex.taifexderivatives.clearingmember.tmp.v2_18_7.types.PrintOptions;

/**
 * Represents the ExecutionReportIncludingHeadOfficeAndBranchOfficesMessage message from the ClearingMember protocol.
 *
 * <p>Execution report including head office and branch offices, which carries the executions of every protocol and neither the order response nor a deletion or decrease.</p>
 */
public final class ExecutionReportIncludingHeadOfficeAndBranchOfficesMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'j';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 117;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report Including Head Office And Branch Offices Message";

    /**
     * The number of entries that BothLegSides carries on the wire.
     */
    public static final int BOTH_LEG_SIDES_COUNT = 2;

    /**
     * The number of entries that BothLegPxs carries on the wire.
     */
    public static final int BOTH_LEG_PXS_COUNT = 2;

    /**
     * The number of entries that BothLegQtys carries on the wire.
     */
    public static final int BOTH_LEG_QTYS_COUNT = 2;

    /**
     * Status code, referring to the Error Message Tables.
     */
    private final StatusCodeField statusCode = new StatusCodeField();

    /**
     * Execution type.
     */
    private final ExecTypeField execType = new ExecTypeField();

    /**
     * Clearing member ID, read from the FCM ID Mapping File P06.
     */
    private final CmIdField cmId = new CmIdField();

    /**
     * FCM ID, read from the FCM ID Mapping File P06.
     */
    private final FcmIdField fcmId = new FcmIdField();

    /**
     * Order No, whose five characters may all be alphanumeric.
     */
    private final OrderNoField orderNo = new OrderNoField();

    /**
     * Order serial No, a number of at most seven digits.
     */
    private final OrdIdField ordId = new OrdIdField();

    /**
     * FCM defined variable, which the trading system updates in the order status when it adds, cancels or changes an order.
     */
    private final UserDefineField userDefine = new UserDefineField();

    /**
     * Product ID format, 1 for a numeric and 2 for a text product ID.
     */
    private final SymbolTypeField symbolType = new SymbolTypeField();

    /**
     * Order price, an integer whose number of decimal digits is the Decimal_Locator of the product definition file.
     */
    private final PriceField price = new PriceField();

    /**
     * Order quantity.
     */
    private final QtyField qty = new QtyField();

    /**
     * Investor account No.
     */
    private final InvestorAcnoField investorAcno = new InvestorAcnoField();

    /**
     * Investor ID code.
     */
    private final InvestorFlagField investorFlag = new InvestorFlagField();

    /**
     * Buy/sell code.
     */
    private final SideField side = new SideField();

    /**
     * Order type.
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * Order condition.
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * Open/offset code.
     */
    private final PositionEffectField positionEffect = new PositionEffectField();

    /**
     * Last execution price, which is the last execution price for an execution report and 0 for a cancel, decrease or modify price order.
     */
    private final LastPxField lastPx = new LastPxField();

    /**
     * Last quantity executed, which is the last execution quantity for an execution report and 0 for a cancel, decrease or modify price order.
     */
    private final LastQtyField lastQty = new LastQtyField();

    /**
     * Cumulative weighted execution price, which divided by CumQty is the average price per contract.
     */
    private final PxSubtotalField pxSubtotal = new PxSubtotalField();

    /**
     * Total quantity executed.
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * Remaining quantity.
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * Remaining order quantity before match.
     */
    private final BeforeQtyField beforeQty = new BeforeQtyField();

    /**
     * Target ID, naming the report this message carries and the line it is sent on.
     */
    private final TargetIdField targetId = new TargetIdField();

    /**
     * Unique ID, a system unique No assigned to the order reply of each order.
     */
    private final UniqIdField uniqId = new UniqIdField();

    /**
     * Report sequence No.
     */
    private final RptSeqField rptSeq = new RptSeqField();

    /**
     * Source of new order data, distinguishing the protocol the order was placed over.
     */
    private final ProtocolTypeField protocolType = new ProtocolTypeField();

    /**
     * Session ID of the session the report relates to.
     */
    private final RptSessionIdField rptSessionId = new RptSessionIdField();

    /**
     * Buy/sell code for both legs, where 0 in the first element means a single order.
     */
    private final BothLegSidesList bothLegSides = new BothLegSidesList(BOTH_LEG_SIDES_COUNT);

    /**
     * Execution price for both legs.
     */
    private final BothLegPxsList bothLegPxs = new BothLegPxsList(BOTH_LEG_PXS_COUNT);

    /**
     * Quantity executed for both legs.
     */
    private final BothLegQtysList bothLegQtys = new BothLegQtysList(BOTH_LEG_QTYS_COUNT);

    /**
     * Branch
     */
    private final SymSymbolX symSymbolX = new SymSymbolX();

    /**
     * Tmp time format, the seconds since the epoch and the thousandth of a second
     */
    private final OrgTransTimeMsgTime orgTransTimeMsgTime = new OrgTransTimeMsgTime();

    /**
     * Tmp time format, the seconds since the epoch and the thousandth of a second
     */
    private final TransactTimeMsgTime transactTimeMsgTime = new TransactTimeMsgTime();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(statusCode), List.<Field>of(execType), List.<Field>of(cmId), List.<Field>of(fcmId), List.<Field>of(orderNo), List.<Field>of(ordId), List.<Field>of(userDefine), List.<Field>of(symbolType), List.<Field>of(price), List.<Field>of(qty), List.<Field>of(investorAcno), List.<Field>of(investorFlag), List.<Field>of(side), List.<Field>of(ordType), List.<Field>of(timeInForce), List.<Field>of(positionEffect), List.<Field>of(lastPx), List.<Field>of(lastQty), List.<Field>of(pxSubtotal), List.<Field>of(cumQty), List.<Field>of(leavesQty), List.<Field>of(beforeQty), orgTransTimeMsgTime.fields(), transactTimeMsgTime.fields(), List.<Field>of(targetId), List.<Field>of(uniqId), List.<Field>of(rptSeq), List.<Field>of(protocolType), List.<Field>of(rptSessionId)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Status code, referring to the Error Message Tables.
     *
     * @return the StatusCode field
     */
    public StatusCodeField statusCode() {
        return statusCode;
    }

    /**
     * Execution type.
     *
     * @return the ExecType field
     */
    public ExecTypeField execType() {
        return execType;
    }

    /**
     * Clearing member ID, read from the FCM ID Mapping File P06.
     *
     * @return the CmId field
     */
    public CmIdField cmId() {
        return cmId;
    }

    /**
     * FCM ID, read from the FCM ID Mapping File P06.
     *
     * @return the FcmId field
     */
    public FcmIdField fcmId() {
        return fcmId;
    }

    /**
     * Order No, whose five characters may all be alphanumeric.
     *
     * @return the OrderNo field
     */
    public OrderNoField orderNo() {
        return orderNo;
    }

    /**
     * Order serial No, a number of at most seven digits.
     *
     * @return the OrdId field
     */
    public OrdIdField ordId() {
        return ordId;
    }

    /**
     * FCM defined variable, which the trading system updates in the order status when it adds, cancels or changes an order.
     *
     * @return the UserDefine field
     */
    public UserDefineField userDefine() {
        return userDefine;
    }

    /**
     * Product ID format, 1 for a numeric and 2 for a text product ID.
     *
     * @return the SymbolType field
     */
    public SymbolTypeField symbolType() {
        return symbolType;
    }

    /**
     * Order price, an integer whose number of decimal digits is the Decimal_Locator of the product definition file.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Order quantity.
     *
     * @return the Qty field
     */
    public QtyField qty() {
        return qty;
    }

    /**
     * Investor account No.
     *
     * @return the InvestorAcno field
     */
    public InvestorAcnoField investorAcno() {
        return investorAcno;
    }

    /**
     * Investor ID code.
     *
     * @return the InvestorFlag field
     */
    public InvestorFlagField investorFlag() {
        return investorFlag;
    }

    /**
     * Buy/sell code.
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Order type.
     *
     * @return the OrdType field
     */
    public OrdTypeField ordType() {
        return ordType;
    }

    /**
     * Order condition.
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * Open/offset code.
     *
     * @return the PositionEffect field
     */
    public PositionEffectField positionEffect() {
        return positionEffect;
    }

    /**
     * Last execution price, which is the last execution price for an execution report and 0 for a cancel, decrease or modify price order.
     *
     * @return the LastPx field
     */
    public LastPxField lastPx() {
        return lastPx;
    }

    /**
     * Last quantity executed, which is the last execution quantity for an execution report and 0 for a cancel, decrease or modify price order.
     *
     * @return the LastQty field
     */
    public LastQtyField lastQty() {
        return lastQty;
    }

    /**
     * Cumulative weighted execution price, which divided by CumQty is the average price per contract.
     *
     * @return the PxSubtotal field
     */
    public PxSubtotalField pxSubtotal() {
        return pxSubtotal;
    }

    /**
     * Total quantity executed.
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
    }

    /**
     * Remaining quantity.
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * Remaining order quantity before match.
     *
     * @return the BeforeQty field
     */
    public BeforeQtyField beforeQty() {
        return beforeQty;
    }

    /**
     * Target ID, naming the report this message carries and the line it is sent on.
     *
     * @return the TargetId field
     */
    public TargetIdField targetId() {
        return targetId;
    }

    /**
     * Unique ID, a system unique No assigned to the order reply of each order.
     *
     * @return the UniqId field
     */
    public UniqIdField uniqId() {
        return uniqId;
    }

    /**
     * Report sequence No.
     *
     * @return the RptSeq field
     */
    public RptSeqField rptSeq() {
        return rptSeq;
    }

    /**
     * Source of new order data, distinguishing the protocol the order was placed over.
     *
     * @return the ProtocolType field
     */
    public ProtocolTypeField protocolType() {
        return protocolType;
    }

    /**
     * Session ID of the session the report relates to.
     *
     * @return the RptSessionId field
     */
    public RptSessionIdField rptSessionId() {
        return rptSessionId;
    }

    /**
     * Buy/sell code for both legs, where 0 in the first element means a single order.
     *
     * <p>This list always holds 2 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the BothLegSides entries
     */
    public BothLegSidesList bothLegSides() {
        return bothLegSides;
    }

    /**
     * Execution price for both legs.
     *
     * <p>This list always holds 2 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the BothLegPxs entries
     */
    public BothLegPxsList bothLegPxs() {
        return bothLegPxs;
    }

    /**
     * Quantity executed for both legs.
     *
     * <p>This list always holds 2 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the BothLegQtys entries
     */
    public BothLegQtysList bothLegQtys() {
        return bothLegQtys;
    }

    /**
     * Branch
     *
     * @return the SymSymbolX record
     */
    public SymSymbolX symSymbolX() {
        return symSymbolX;
    }

    /**
     * Tmp time format, the seconds since the epoch and the thousandth of a second
     *
     * @return the OrgTransTimeMsgTime record
     */
    public OrgTransTimeMsgTime orgTransTimeMsgTime() {
        return orgTransTimeMsgTime;
    }

    /**
     * Tmp time format, the seconds since the epoch and the thousandth of a second
     *
     * @return the TransactTimeMsgTime record
     */
    public TransactTimeMsgTime transactTimeMsgTime() {
        return transactTimeMsgTime;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + symSymbolX.byteLength() - SymSymbolX.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 1;
        cursor += 1;
        cursor += 2;
        cursor += 2;
        cursor += 5;
        cursor += 4;
        cursor += 8;
        cursor += 1;
        cursor = symSymbolX.padding(runs, cursor);
        cursor += 4;
        cursor += 2;
        cursor += 4;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += 4;
        cursor += 2;
        cursor += 8;
        cursor += 2;
        cursor += 2;
        cursor += 2;
        cursor += bothLegSides.byteLength();
        cursor += bothLegPxs.byteLength();
        cursor += bothLegQtys.byteLength();
        for (int[] run = OrgTransTimeMsgTime.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += OrgTransTimeMsgTime.BYTE_LENGTH;
        for (int[] run = TransactTimeMsgTime.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
            runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
        }
        cursor += TransactTimeMsgTime.BYTE_LENGTH;
        cursor += 1;
        cursor += 4;
        cursor += 4;
        cursor += 1;
        cursor += 2;
        return cursor;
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!statusCode.parse(data, cursor)) {
            return false;
        }
        cursor += StatusCodeField.BYTE_LENGTH;
        if (!execType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeField.BYTE_LENGTH;
        if (!cmId.parse(data, cursor)) {
            return false;
        }
        cursor += CmIdField.BYTE_LENGTH;
        if (!fcmId.parse(data, cursor)) {
            return false;
        }
        cursor += FcmIdField.BYTE_LENGTH;
        if (!orderNo.parse(data, cursor)) {
            return false;
        }
        cursor += OrderNoField.BYTE_LENGTH;
        if (!ordId.parse(data, cursor)) {
            return false;
        }
        cursor += OrdIdField.BYTE_LENGTH;
        if (!userDefine.parse(data, cursor)) {
            return false;
        }
        cursor += UserDefineField.BYTE_LENGTH;
        if (!symbolType.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolTypeField.BYTE_LENGTH;
        if (!symSymbolX.parseFrom(symbolType, data, cursor, end - 73)) {
            return false;
        }
        cursor += symSymbolX.byteLength();
        if (end - cursor < 73) {
            return false;
        }
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!qty.parse(data, cursor)) {
            return false;
        }
        cursor += QtyField.BYTE_LENGTH;
        if (!investorAcno.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorAcnoField.BYTE_LENGTH;
        if (!investorFlag.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorFlagField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!ordType.parse(data, cursor)) {
            return false;
        }
        cursor += OrdTypeField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        if (!positionEffect.parse(data, cursor)) {
            return false;
        }
        cursor += PositionEffectField.BYTE_LENGTH;
        if (!lastPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastPxField.BYTE_LENGTH;
        if (!lastQty.parse(data, cursor)) {
            return false;
        }
        cursor += LastQtyField.BYTE_LENGTH;
        if (!pxSubtotal.parse(data, cursor)) {
            return false;
        }
        cursor += PxSubtotalField.BYTE_LENGTH;
        if (!cumQty.parse(data, cursor)) {
            return false;
        }
        cursor += CumQtyField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!beforeQty.parse(data, cursor)) {
            return false;
        }
        cursor += BeforeQtyField.BYTE_LENGTH;
        if (!bothLegSides.parse(data, cursor, end - 36, BOTH_LEG_SIDES_COUNT)) {
            return false;
        }
        cursor += bothLegSides.byteLength();
        if (!bothLegPxs.parse(data, cursor, end - 28, BOTH_LEG_PXS_COUNT)) {
            return false;
        }
        cursor += bothLegPxs.byteLength();
        if (!bothLegQtys.parse(data, cursor, end - 24, BOTH_LEG_QTYS_COUNT)) {
            return false;
        }
        cursor += bothLegQtys.byteLength();
        if (!orgTransTimeMsgTime.parseFrom(data, cursor, end - 18)) {
            return false;
        }
        cursor += orgTransTimeMsgTime.byteLength();
        if (!transactTimeMsgTime.parseFrom(data, cursor, end - 12)) {
            return false;
        }
        cursor += transactTimeMsgTime.byteLength();
        if (!targetId.parse(data, cursor)) {
            return false;
        }
        cursor += TargetIdField.BYTE_LENGTH;
        if (!uniqId.parse(data, cursor)) {
            return false;
        }
        cursor += UniqIdField.BYTE_LENGTH;
        if (!rptSeq.parse(data, cursor)) {
            return false;
        }
        cursor += RptSeqField.BYTE_LENGTH;
        if (!protocolType.parse(data, cursor)) {
            return false;
        }
        cursor += ProtocolTypeField.BYTE_LENGTH;
        return rptSessionId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        symSymbolX.writeKey(symbolType);
        int cursor = offset;
        cursor = statusCode.encode(data, cursor);
        cursor = execType.encode(data, cursor);
        cursor = cmId.encode(data, cursor);
        cursor = fcmId.encode(data, cursor);
        cursor = orderNo.encode(data, cursor);
        cursor = ordId.encode(data, cursor);
        cursor = userDefine.encode(data, cursor);
        cursor = symbolType.encode(data, cursor);
        cursor = symSymbolX.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = qty.encode(data, cursor);
        cursor = investorAcno.encode(data, cursor);
        cursor = investorFlag.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = ordType.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = positionEffect.encode(data, cursor);
        cursor = lastPx.encode(data, cursor);
        cursor = lastQty.encode(data, cursor);
        cursor = pxSubtotal.encode(data, cursor);
        cursor = cumQty.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = beforeQty.encode(data, cursor);
        cursor = bothLegSides.encode(data, cursor);
        cursor = bothLegPxs.encode(data, cursor);
        cursor = bothLegQtys.encode(data, cursor);
        cursor = orgTransTimeMsgTime.encode(data, cursor);
        cursor = transactTimeMsgTime.encode(data, cursor);
        cursor = targetId.encode(data, cursor);
        cursor = uniqId.encode(data, cursor);
        cursor = rptSeq.encode(data, cursor);
        cursor = protocolType.encode(data, cursor);
        cursor = rptSessionId.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        symSymbolX.clear();
        bothLegSides.clear();
        bothLegPxs.clear();
        bothLegQtys.clear();
        orgTransTimeMsgTime.clear();
        transactTimeMsgTime.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != symbolType && !field.isRecognized()) {
                return false;
            }
        }
        if (!symSymbolX.isRecognized()) {
            return false;
        }
        if (!bothLegSides.isRecognized()) {
            return false;
        }
        if (!bothLegPxs.isRecognized()) {
            return false;
        }
        return bothLegQtys.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != symbolType && !field.isValid()) {
                return false;
            }
        }
        if (!symSymbolX.isValid()) {
            return false;
        }
        if (!bothLegSides.isValid()) {
            return false;
        }
        if (!bothLegPxs.isValid()) {
            return false;
        }
        if (!bothLegQtys.isValid()) {
            return false;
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
        if (!statusCode.isDecoded()) {
            return Optional.of(statusCode);
        }
        if (!execType.isDecoded()) {
            return Optional.of(execType);
        }
        if (!cmId.isDecoded()) {
            return Optional.of(cmId);
        }
        if (!fcmId.isDecoded()) {
            return Optional.of(fcmId);
        }
        if (!orderNo.isDecoded()) {
            return Optional.of(orderNo);
        }
        if (!ordId.isDecoded()) {
            return Optional.of(ordId);
        }
        if (!userDefine.isDecoded()) {
            return Optional.of(userDefine);
        }
        if (!symbolType.isDecoded()) {
            return Optional.of(symbolType);
        }
        if (!symSymbolX.isDecoded()) {
            return symSymbolX.failedAt();
        }
        if (!price.isDecoded()) {
            return Optional.of(price);
        }
        if (!qty.isDecoded()) {
            return Optional.of(qty);
        }
        if (!investorAcno.isDecoded()) {
            return Optional.of(investorAcno);
        }
        if (!investorFlag.isDecoded()) {
            return Optional.of(investorFlag);
        }
        if (!side.isDecoded()) {
            return Optional.of(side);
        }
        if (!ordType.isDecoded()) {
            return Optional.of(ordType);
        }
        if (!timeInForce.isDecoded()) {
            return Optional.of(timeInForce);
        }
        if (!positionEffect.isDecoded()) {
            return Optional.of(positionEffect);
        }
        if (!lastPx.isDecoded()) {
            return Optional.of(lastPx);
        }
        if (!lastQty.isDecoded()) {
            return Optional.of(lastQty);
        }
        if (!pxSubtotal.isDecoded()) {
            return Optional.of(pxSubtotal);
        }
        if (!cumQty.isDecoded()) {
            return Optional.of(cumQty);
        }
        if (!leavesQty.isDecoded()) {
            return Optional.of(leavesQty);
        }
        if (!beforeQty.isDecoded()) {
            return Optional.of(beforeQty);
        }
        if (!bothLegSides.isDecoded()) {
            return bothLegSides.failedEntry().flatMap(BothLegSidesEntry::failedAt);
        }
        if (!bothLegPxs.isDecoded()) {
            return bothLegPxs.failedEntry().flatMap(BothLegPxsEntry::failedAt);
        }
        if (!bothLegQtys.isDecoded()) {
            return bothLegQtys.failedEntry().flatMap(BothLegQtysEntry::failedAt);
        }
        if (!orgTransTimeMsgTime.isDecoded()) {
            return orgTransTimeMsgTime.failedAt();
        }
        if (!transactTimeMsgTime.isDecoded()) {
            return transactTimeMsgTime.failedAt();
        }
        if (!targetId.isDecoded()) {
            return Optional.of(targetId);
        }
        if (!uniqId.isDecoded()) {
            return Optional.of(uniqId);
        }
        if (!rptSeq.isDecoded()) {
            return Optional.of(rptSeq);
        }
        if (!protocolType.isDecoded()) {
            return Optional.of(protocolType);
        }
        if (!rptSessionId.isDecoded()) {
            return Optional.of(rptSessionId);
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
            case "StatusCode" -> Optional.of(statusCode);
            case "ExecType" -> Optional.of(execType);
            case "CmId" -> Optional.of(cmId);
            case "FcmId" -> Optional.of(fcmId);
            case "OrderNo" -> Optional.of(orderNo);
            case "OrdId" -> Optional.of(ordId);
            case "UserDefine" -> Optional.of(userDefine);
            case "SymbolType" -> Optional.of(symbolType);
            case "Price" -> Optional.of(price);
            case "Qty" -> Optional.of(qty);
            case "InvestorAcno" -> Optional.of(investorAcno);
            case "InvestorFlag" -> Optional.of(investorFlag);
            case "Side" -> Optional.of(side);
            case "OrdType" -> Optional.of(ordType);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "PositionEffect" -> Optional.of(positionEffect);
            case "LastPx" -> Optional.of(lastPx);
            case "LastQty" -> Optional.of(lastQty);
            case "PxSubtotal" -> Optional.of(pxSubtotal);
            case "CumQty" -> Optional.of(cumQty);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "BeforeQty" -> Optional.of(beforeQty);
            case "TargetId" -> Optional.of(targetId);
            case "UniqId" -> Optional.of(uniqId);
            case "RptSeq" -> Optional.of(rptSeq);
            case "ProtocolType" -> Optional.of(protocolType);
            case "RptSessionId" -> Optional.of(rptSessionId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExecutionReportIncludingHeadOfficeAndBranchOfficesMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(symSymbolX.diffFields(message.symSymbolX));
        changed.addAll(bothLegSides.diffFields(message.bothLegSides));
        changed.addAll(bothLegPxs.diffFields(message.bothLegPxs));
        changed.addAll(bothLegQtys.diffFields(message.bothLegQtys));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            symSymbolX.toFormattedString(builder, options);
            builder.append(", ");
            bothLegSides.toFormattedString(builder, options);
            builder.append(", ");
            bothLegPxs.toFormattedString(builder, options);
            builder.append(", ");
            bothLegQtys.toFormattedString(builder, options);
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
        symSymbolX.toFormattedString(builder, nested);
        bothLegSides.toFormattedString(builder, nested);
        bothLegPxs.toFormattedString(builder, nested);
        bothLegQtys.toFormattedString(builder, nested);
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
        if (!(other instanceof ExecutionReportIncludingHeadOfficeAndBranchOfficesMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && symSymbolX.equals(message.symSymbolX) && bothLegSides.equals(message.bothLegSides) && bothLegPxs.equals(message.bothLegPxs) && bothLegQtys.equals(message.bothLegQtys);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, symSymbolX, bothLegSides, bothLegPxs, bothLegQtys);
    }
}
