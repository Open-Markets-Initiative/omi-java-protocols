package omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.AccountField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.AlgorithmicIndicatorField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.BookInstField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.CapacityField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.ClOrdIdField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.ClearingAccountField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.ClearingFirmField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.ClientIdField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.ClientQualifiedRoleField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.DisplayIndicatorField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.ExecInstField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.ExecutorIdField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.ExecutorQualifiedRoleField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.ExpireTimeField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.ExtExecInstField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.InvestorIdField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.InvestorQualifiedRoleField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.LiquidityProvisionField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.MaxFloorField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.MinQtyField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.OrdTypeField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.OrderOriginationField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.OrderQtyField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.PegDifferenceField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.PriceField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.RiskGroupIdField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.RoutingInstField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.SideField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.SymbolField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.fields.TimeInForceField;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.structs.PreventMatch;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.types.Field;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.types.Message;
import omi.cboe.bxeequities.binaryorderentry.boe3.v1_3.types.PrintOptions;

/**
 * Represents the NewOrderEuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>Submits a new order; every field is fixed and must be present</p>
 */
public final class NewOrderEuEquitiesV implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 122;

    /**
     * This message's declared name.
     */
    public static final String NAME = "New Order Eu Equities V";

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
     */
    private final ClearingFirmField clearingFirm = new ClearingFirmField();

    /**
     * Supplemental identifier, recorded and made available in execution reports
     */
    private final ClearingAccountField clearingAccount = new ClearingAccountField();

    /**
     * Day-unique ID chosen by the client
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * Uniform symbology identifier for the instrument
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Limit price, or an optional cap price for pegged orders
     */
    private final PriceField price = new PriceField();

    /**
     * Order quantity
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * Minimum fill quantity
     */
    private final MinQtyField minQty = new MinQtyField();

    /**
     * Portion of OrderQty to display; 0 displays the entire quantity
     */
    private final MaxFloorField maxFloor = new MaxFloorField();

    /**
     * Signed value added to the result of the peg calculation
     */
    private final PegDifferenceField pegDifference = new PegDifferenceField();

    /**
     * Date and time (in UTC) that the order expires; required for GTD orders
     */
    private final ExpireTimeField expireTime = new ExpireTimeField();

    /**
     * Sweep chain specifying the routing strategy; each nibble is a venue in sweep priority order, the lowest being the final resting book
     */
    private final RoutingInstField routingInst = new RoutingInstField();

    /**
     * Per-book behaviour options
     */
    private final BookInstField bookInst = new BookInstField();

    /**
     * Side of the order
     */
    private final SideField side = new SideField();

    /**
     * Order type
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * How long the order is in force
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * Execution instruction
     */
    private final ExecInstField execInst = new ExecInstField();

    /**
     * Extended execution instruction
     */
    private final ExtExecInstField extExecInst = new ExtExecInstField();

    /**
     * Whether the order is visible
     */
    private final DisplayIndicatorField displayIndicator = new DisplayIndicatorField();

    /**
     * Capacity of the order; sent on New Order only
     */
    private final CapacityField capacity = new CapacityField();

    /**
     * Whether the order is related to liquidity provision activity, as defined by MiFID II
     */
    private final LiquidityProvisionField liquidityProvision = new LiquidityProvisionField();

    /**
     * Account; may be made available in the clearing file
     */
    private final AccountField account = new AccountField();

    /**
     * Short code representing the client behind the order
     */
    private final ClientIdField clientId = new ClientIdField();

    /**
     * Short code representing the investment decision maker of the order
     */
    private final InvestorIdField investorId = new InvestorIdField();

    /**
     * Short code representing the execution decision maker of the order
     */
    private final ExecutorIdField executorId = new ExecutorIdField();

    /**
     * Custom risk group identifier
     */
    private final RiskGroupIdField riskGroupId = new RiskGroupIdField();

    /**
     * Required whenever a ClientID is specified
     */
    private final ClientQualifiedRoleField clientQualifiedRole = new ClientQualifiedRoleField();

    /**
     * Required whenever an InvestorID is specified
     */
    private final InvestorQualifiedRoleField investorQualifiedRole = new InvestorQualifiedRoleField();

    /**
     * Required whenever an ExecutorID is specified
     */
    private final ExecutorQualifiedRoleField executorQualifiedRole = new ExecutorQualifiedRoleField();

    /**
     * Whether DEA activity, as deemed by MiFID II, is involved in this order
     */
    private final OrderOriginationField orderOrigination = new OrderOriginationField();

    /**
     * Whether an algorithm was involved in the investment decision or execution of this order
     */
    private final AlgorithmicIndicatorField algorithmicIndicator = new AlgorithmicIndicatorField();

    /**
     * Prevent Match
     */
    private final PreventMatch preventMatch = new PreventMatch();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(clearingFirm), List.<Field>of(clearingAccount), List.<Field>of(clOrdId), List.<Field>of(symbol), List.<Field>of(price), List.<Field>of(orderQty), List.<Field>of(minQty), List.<Field>of(maxFloor), List.<Field>of(pegDifference), List.<Field>of(expireTime), List.<Field>of(routingInst), List.<Field>of(bookInst), List.<Field>of(side), List.<Field>of(ordType), List.<Field>of(timeInForce), List.<Field>of(execInst), List.<Field>of(extExecInst), List.<Field>of(displayIndicator), List.<Field>of(capacity), List.<Field>of(liquidityProvision), List.<Field>of(account), List.<Field>of(clientId), List.<Field>of(investorId), List.<Field>of(executorId), List.<Field>of(riskGroupId), List.<Field>of(clientQualifiedRole), List.<Field>of(investorQualifiedRole), List.<Field>of(executorQualifiedRole), List.<Field>of(orderOrigination), List.<Field>of(algorithmicIndicator), preventMatch.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
     *
     * @return the ClearingFirm field
     */
    public ClearingFirmField clearingFirm() {
        return clearingFirm;
    }

    /**
     * Supplemental identifier, recorded and made available in execution reports
     *
     * @return the ClearingAccount field
     */
    public ClearingAccountField clearingAccount() {
        return clearingAccount;
    }

    /**
     * Day-unique ID chosen by the client
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * Uniform symbology identifier for the instrument
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Limit price, or an optional cap price for pegged orders
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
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
     * Minimum fill quantity
     *
     * @return the MinQty field
     */
    public MinQtyField minQty() {
        return minQty;
    }

    /**
     * Portion of OrderQty to display; 0 displays the entire quantity
     *
     * @return the MaxFloor field
     */
    public MaxFloorField maxFloor() {
        return maxFloor;
    }

    /**
     * Signed value added to the result of the peg calculation
     *
     * @return the PegDifference field
     */
    public PegDifferenceField pegDifference() {
        return pegDifference;
    }

    /**
     * Date and time (in UTC) that the order expires; required for GTD orders
     *
     * @return the ExpireTime field
     */
    public ExpireTimeField expireTime() {
        return expireTime;
    }

    /**
     * Sweep chain specifying the routing strategy; each nibble is a venue in sweep priority order, the lowest being the final resting book
     *
     * @return the RoutingInst field
     */
    public RoutingInstField routingInst() {
        return routingInst;
    }

    /**
     * Per-book behaviour options
     *
     * @return the BookInst field
     */
    public BookInstField bookInst() {
        return bookInst;
    }

    /**
     * Side of the order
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
     * How long the order is in force
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * Execution instruction
     *
     * @return the ExecInst field
     */
    public ExecInstField execInst() {
        return execInst;
    }

    /**
     * Extended execution instruction
     *
     * @return the ExtExecInst field
     */
    public ExtExecInstField extExecInst() {
        return extExecInst;
    }

    /**
     * Whether the order is visible
     *
     * @return the DisplayIndicator field
     */
    public DisplayIndicatorField displayIndicator() {
        return displayIndicator;
    }

    /**
     * Capacity of the order; sent on New Order only
     *
     * @return the Capacity field
     */
    public CapacityField capacity() {
        return capacity;
    }

    /**
     * Whether the order is related to liquidity provision activity, as defined by MiFID II
     *
     * @return the LiquidityProvision field
     */
    public LiquidityProvisionField liquidityProvision() {
        return liquidityProvision;
    }

    /**
     * Account; may be made available in the clearing file
     *
     * @return the Account field
     */
    public AccountField account() {
        return account;
    }

    /**
     * Short code representing the client behind the order
     *
     * @return the ClientId field
     */
    public ClientIdField clientId() {
        return clientId;
    }

    /**
     * Short code representing the investment decision maker of the order
     *
     * @return the InvestorId field
     */
    public InvestorIdField investorId() {
        return investorId;
    }

    /**
     * Short code representing the execution decision maker of the order
     *
     * @return the ExecutorId field
     */
    public ExecutorIdField executorId() {
        return executorId;
    }

    /**
     * Custom risk group identifier
     *
     * @return the RiskGroupId field
     */
    public RiskGroupIdField riskGroupId() {
        return riskGroupId;
    }

    /**
     * Required whenever a ClientID is specified
     *
     * @return the ClientQualifiedRole field
     */
    public ClientQualifiedRoleField clientQualifiedRole() {
        return clientQualifiedRole;
    }

    /**
     * Required whenever an InvestorID is specified
     *
     * @return the InvestorQualifiedRole field
     */
    public InvestorQualifiedRoleField investorQualifiedRole() {
        return investorQualifiedRole;
    }

    /**
     * Required whenever an ExecutorID is specified
     *
     * @return the ExecutorQualifiedRole field
     */
    public ExecutorQualifiedRoleField executorQualifiedRole() {
        return executorQualifiedRole;
    }

    /**
     * Whether DEA activity, as deemed by MiFID II, is involved in this order
     *
     * @return the OrderOrigination field
     */
    public OrderOriginationField orderOrigination() {
        return orderOrigination;
    }

    /**
     * Whether an algorithm was involved in the investment decision or execution of this order
     *
     * @return the AlgorithmicIndicator field
     */
    public AlgorithmicIndicatorField algorithmicIndicator() {
        return algorithmicIndicator;
    }

    /**
     * Prevent Match
     *
     * @return the PreventMatch record
     */
    public PreventMatch preventMatch() {
        return preventMatch;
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
        return Optional.ofNullable(expireTime.value());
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
        if (!clearingFirm.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingFirmField.BYTE_LENGTH;
        if (!clearingAccount.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingAccountField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!minQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinQtyField.BYTE_LENGTH;
        if (!maxFloor.parse(data, cursor)) {
            return false;
        }
        cursor += MaxFloorField.BYTE_LENGTH;
        if (!pegDifference.parse(data, cursor)) {
            return false;
        }
        cursor += PegDifferenceField.BYTE_LENGTH;
        if (!expireTime.parse(data, cursor)) {
            return false;
        }
        cursor += ExpireTimeField.BYTE_LENGTH;
        if (!routingInst.parse(data, cursor)) {
            return false;
        }
        cursor += RoutingInstField.BYTE_LENGTH;
        if (!bookInst.parse(data, cursor)) {
            return false;
        }
        cursor += BookInstField.BYTE_LENGTH;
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
        if (!execInst.parse(data, cursor)) {
            return false;
        }
        cursor += ExecInstField.BYTE_LENGTH;
        if (!extExecInst.parse(data, cursor)) {
            return false;
        }
        cursor += ExtExecInstField.BYTE_LENGTH;
        if (!displayIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayIndicatorField.BYTE_LENGTH;
        if (!capacity.parse(data, cursor)) {
            return false;
        }
        cursor += CapacityField.BYTE_LENGTH;
        if (!liquidityProvision.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityProvisionField.BYTE_LENGTH;
        if (!account.parse(data, cursor)) {
            return false;
        }
        cursor += AccountField.BYTE_LENGTH;
        if (!clientId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientIdField.BYTE_LENGTH;
        if (!investorId.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorIdField.BYTE_LENGTH;
        if (!executorId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutorIdField.BYTE_LENGTH;
        if (!riskGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += RiskGroupIdField.BYTE_LENGTH;
        if (!clientQualifiedRole.parse(data, cursor)) {
            return false;
        }
        cursor += ClientQualifiedRoleField.BYTE_LENGTH;
        if (!investorQualifiedRole.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorQualifiedRoleField.BYTE_LENGTH;
        if (!executorQualifiedRole.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutorQualifiedRoleField.BYTE_LENGTH;
        if (!orderOrigination.parse(data, cursor)) {
            return false;
        }
        cursor += OrderOriginationField.BYTE_LENGTH;
        if (!algorithmicIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += AlgorithmicIndicatorField.BYTE_LENGTH;
        return preventMatch.parseFrom(data, cursor, end);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clearingFirm.encode(data, cursor);
        cursor = clearingAccount.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = minQty.encode(data, cursor);
        cursor = maxFloor.encode(data, cursor);
        cursor = pegDifference.encode(data, cursor);
        cursor = expireTime.encode(data, cursor);
        cursor = routingInst.encode(data, cursor);
        cursor = bookInst.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = ordType.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = execInst.encode(data, cursor);
        cursor = extExecInst.encode(data, cursor);
        cursor = displayIndicator.encode(data, cursor);
        cursor = capacity.encode(data, cursor);
        cursor = liquidityProvision.encode(data, cursor);
        cursor = account.encode(data, cursor);
        cursor = clientId.encode(data, cursor);
        cursor = investorId.encode(data, cursor);
        cursor = executorId.encode(data, cursor);
        cursor = riskGroupId.encode(data, cursor);
        cursor = clientQualifiedRole.encode(data, cursor);
        cursor = investorQualifiedRole.encode(data, cursor);
        cursor = executorQualifiedRole.encode(data, cursor);
        cursor = orderOrigination.encode(data, cursor);
        cursor = algorithmicIndicator.encode(data, cursor);
        cursor = preventMatch.encode(data, cursor);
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
        preventMatch.clear();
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
            case "ClearingFirm" -> Optional.of(clearingFirm);
            case "ClearingAccount" -> Optional.of(clearingAccount);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "Symbol" -> Optional.of(symbol);
            case "Price" -> Optional.of(price);
            case "OrderQty" -> Optional.of(orderQty);
            case "MinQty" -> Optional.of(minQty);
            case "MaxFloor" -> Optional.of(maxFloor);
            case "PegDifference" -> Optional.of(pegDifference);
            case "ExpireTime" -> Optional.of(expireTime);
            case "RoutingInst" -> Optional.of(routingInst);
            case "BookInst" -> Optional.of(bookInst);
            case "Side" -> Optional.of(side);
            case "OrdType" -> Optional.of(ordType);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "ExecInst" -> Optional.of(execInst);
            case "ExtExecInst" -> Optional.of(extExecInst);
            case "DisplayIndicator" -> Optional.of(displayIndicator);
            case "Capacity" -> Optional.of(capacity);
            case "LiquidityProvision" -> Optional.of(liquidityProvision);
            case "Account" -> Optional.of(account);
            case "ClientId" -> Optional.of(clientId);
            case "InvestorId" -> Optional.of(investorId);
            case "ExecutorId" -> Optional.of(executorId);
            case "RiskGroupId" -> Optional.of(riskGroupId);
            case "ClientQualifiedRole" -> Optional.of(clientQualifiedRole);
            case "InvestorQualifiedRole" -> Optional.of(investorQualifiedRole);
            case "ExecutorQualifiedRole" -> Optional.of(executorQualifiedRole);
            case "OrderOrigination" -> Optional.of(orderOrigination);
            case "AlgorithmicIndicator" -> Optional.of(algorithmicIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof NewOrderEuEquitiesV message)) {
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
        if (!(other instanceof NewOrderEuEquitiesV message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
