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
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ClOrdIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ClearingFirmField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.CumQtyField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ExecIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ExecTypeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.LeavesQtyField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.MaxPriceLevelsField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.MinQtyField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.OrdRejReasonField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.OrdStatusField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.OrdTypeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.OrderIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.OrderQtyField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.OrderRestrictionsField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.OrigClOrdIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.OwnerTypeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.PartitionNoField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.PriceField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ReportIndexField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.ReportingPbuidField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SecurityIdField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SecurityIdSourceField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SideField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.StopPxField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.SubmittingPbuidField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TimeInForceField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.TransactTimeField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.fields.UserInfoField;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Field;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Message;
import omi.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.PrintOptions;

/**
 * Represents the CentralizedAuctionExecutionReportMessage message from the OrderEntry protocol.
 *
 * <p>Order response and cancel execution report for centralized auction stock trading, ApplID 040: confirms or rejects a new order, a successful cancel, or an order the system cancels itself. Not yet enabled.</p>
 */
public final class CentralizedAuctionExecutionReportMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 209;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Centralized Auction Execution Report Message";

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
     * Exchange order number of the original order
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Client order number, a 10 digit string with leading zeros
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * Client order number of the original order, a 10 digit string with leading zeros
     */
    private final OrigClOrdIdField origClOrdId = new OrigClOrdIdField();

    /**
     * Execution number, the Beijing Stock Exchange trade number, assigned by the exchange and unique within a trading day
     */
    private final ExecIdField execId = new ExecIdField();

    /**
     * Execution report type
     */
    private final ExecTypeField execType = new ExecTypeField();

    /**
     * Order status
     */
    private final OrdStatusField ordStatus = new OrdStatusField();

    /**
     * Cancel or reject reason code
     */
    private final OrdRejReasonField ordRejReason = new OrdRejReasonField();

    /**
     * Remaining order quantity
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * Cumulative executed quantity
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * Side
     */
    private final SideField side = new SideField();

    /**
     * Order type
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * Order quantity
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * Price
     */
    private final PriceField price = new PriceField();

    /**
     * Securities account
     */
    private final AccountIdField accountId = new AccountIdField();

    /**
     * Branch identification code
     */
    private final BranchIdField branchId = new BranchIdField();

    /**
     * Order restrictions, up to four codes at once, blank when none: 1 = programmatic trading, E = algorithmic trading
     */
    private final OrderRestrictionsField orderRestrictions = new OrderRestrictionsField();

    /**
     * Stop price
     */
    private final StopPxField stopPx = new StopPxField();

    /**
     * Minimum trade quantity
     */
    private final MinQtyField minQty = new MinQtyField();

    /**
     * Maximum number of price levels to trade at; 0 means unlimited
     */
    private final MaxPriceLevelsField maxPriceLevels = new MaxPriceLevelsField();

    /**
     * Time in force type
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * Credit flag
     */
    private final CashMarginField cashMargin = new CashMarginField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(partitionNo, reportIndex, applId, reportingPbuid, submittingPbuid, securityId, securityIdSource, ownerType, clearingFirm, transactTime, userInfo, orderId, clOrdId, origClOrdId, execId, execType, ordStatus, ordRejReason, leavesQty, cumQty, side, ordType, orderQty, price, accountId, branchId, orderRestrictions, stopPx, minQty, maxPriceLevels, timeInForce, cashMargin);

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
     * Exchange order number of the original order
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Client order number, a 10 digit string with leading zeros
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * Client order number of the original order, a 10 digit string with leading zeros
     *
     * @return the OrigClOrdId field
     */
    public OrigClOrdIdField origClOrdId() {
        return origClOrdId;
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
     * Execution report type
     *
     * @return the ExecType field
     */
    public ExecTypeField execType() {
        return execType;
    }

    /**
     * Order status
     *
     * @return the OrdStatus field
     */
    public OrdStatusField ordStatus() {
        return ordStatus;
    }

    /**
     * Cancel or reject reason code
     *
     * @return the OrdRejReason field
     */
    public OrdRejReasonField ordRejReason() {
        return ordRejReason;
    }

    /**
     * Remaining order quantity
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * Cumulative executed quantity
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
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
     * Order type
     *
     * @return the OrdType field
     */
    public OrdTypeField ordType() {
        return ordType;
    }

    /**
     * Order quantity
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * Price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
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
     * Order restrictions, up to four codes at once, blank when none: 1 = programmatic trading, E = algorithmic trading
     *
     * @return the OrderRestrictions field
     */
    public OrderRestrictionsField orderRestrictions() {
        return orderRestrictions;
    }

    /**
     * Stop price
     *
     * @return the StopPx field
     */
    public StopPxField stopPx() {
        return stopPx;
    }

    /**
     * Minimum trade quantity
     *
     * @return the MinQty field
     */
    public MinQtyField minQty() {
        return minQty;
    }

    /**
     * Maximum number of price levels to trade at; 0 means unlimited
     *
     * @return the MaxPriceLevels field
     */
    public MaxPriceLevelsField maxPriceLevels() {
        return maxPriceLevels;
    }

    /**
     * Time in force type
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * Credit flag
     *
     * @return the CashMargin field
     */
    public CashMarginField cashMargin() {
        return cashMargin;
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
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!origClOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += OrigClOrdIdField.BYTE_LENGTH;
        if (!execId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecIdField.BYTE_LENGTH;
        if (!execType.parse(data, cursor)) {
            return false;
        }
        cursor += ExecTypeField.BYTE_LENGTH;
        if (!ordStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrdStatusField.BYTE_LENGTH;
        if (!ordRejReason.parse(data, cursor)) {
            return false;
        }
        cursor += OrdRejReasonField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!cumQty.parse(data, cursor)) {
            return false;
        }
        cursor += CumQtyField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!ordType.parse(data, cursor)) {
            return false;
        }
        cursor += OrdTypeField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!accountId.parse(data, cursor)) {
            return false;
        }
        cursor += AccountIdField.BYTE_LENGTH;
        if (!branchId.parse(data, cursor)) {
            return false;
        }
        cursor += BranchIdField.BYTE_LENGTH;
        if (!orderRestrictions.parse(data, cursor)) {
            return false;
        }
        cursor += OrderRestrictionsField.BYTE_LENGTH;
        if (!stopPx.parse(data, cursor)) {
            return false;
        }
        cursor += StopPxField.BYTE_LENGTH;
        if (!minQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinQtyField.BYTE_LENGTH;
        if (!maxPriceLevels.parse(data, cursor)) {
            return false;
        }
        cursor += MaxPriceLevelsField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        return cashMargin.parse(data, cursor);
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
        cursor = orderId.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = origClOrdId.encode(data, cursor);
        cursor = execId.encode(data, cursor);
        cursor = execType.encode(data, cursor);
        cursor = ordStatus.encode(data, cursor);
        cursor = ordRejReason.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = cumQty.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = ordType.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = accountId.encode(data, cursor);
        cursor = branchId.encode(data, cursor);
        cursor = orderRestrictions.encode(data, cursor);
        cursor = stopPx.encode(data, cursor);
        cursor = minQty.encode(data, cursor);
        cursor = maxPriceLevels.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = cashMargin.encode(data, cursor);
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
            case "OrderId" -> Optional.of(orderId);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "OrigClOrdId" -> Optional.of(origClOrdId);
            case "ExecId" -> Optional.of(execId);
            case "ExecType" -> Optional.of(execType);
            case "OrdStatus" -> Optional.of(ordStatus);
            case "OrdRejReason" -> Optional.of(ordRejReason);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "CumQty" -> Optional.of(cumQty);
            case "Side" -> Optional.of(side);
            case "OrdType" -> Optional.of(ordType);
            case "OrderQty" -> Optional.of(orderQty);
            case "Price" -> Optional.of(price);
            case "AccountId" -> Optional.of(accountId);
            case "BranchId" -> Optional.of(branchId);
            case "OrderRestrictions" -> Optional.of(orderRestrictions);
            case "StopPx" -> Optional.of(stopPx);
            case "MinQty" -> Optional.of(minQty);
            case "MaxPriceLevels" -> Optional.of(maxPriceLevels);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "CashMargin" -> Optional.of(cashMargin);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CentralizedAuctionExecutionReportMessage message)) {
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
        if (!(other instanceof CentralizedAuctionExecutionReportMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
