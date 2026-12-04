package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.AccountField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.AutoCancelField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.CapacityField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.ClOrdLinkIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.ClearingAccountField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.ClientIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.ClientOrderIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.DisplayQtyField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.ExecInstructionField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.ExecutingWithinFirmField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.ExpireDateTimeField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.InvestmentDecisionMakerField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.LimitPriceField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.MiFidFlagsField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.MinimumQuantityField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.MtfCommonSymbolField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.OrderQtyField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.OrderSubTypeField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.OrderTypeField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.OwnerTypeField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.PartyRoleQualifiersField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.PassiveOnlyOrderField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.PegPriceTypeField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SideField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.TargetBookField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.TifField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.TraderIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Field;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Message;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.PrintOptions;

/**
 * Represents the NewOrderMessage message from the NativeTradingGateway protocol.
 *
 * <p>Allows the Participant to submit a new order.</p>
 */
public final class NewOrderMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'D';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 121;

    /**
     * This message's declared name.
     */
    public static final String NAME = "New Order Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 77, 8, 91, 1, 92, 1 };

    /**
     * Participant specified identifier of the rejected message if it is available.
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * Optional Trader ID that Participants may submit.
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Optional reference of the desk the order is submitted for.
     */
    private final AccountField account = new AccountField();

    /**
     * Clearing Account Type.
     */
    private final ClearingAccountField clearingAccount = new ClearingAccountField();

    /**
     * MTF Common Symbol of the instrument.
     */
    private final MtfCommonSymbolField mtfCommonSymbol = new MtfCommonSymbolField();

    /**
     * Type of order.
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * Time qualifier of the order.
     */
    private final TifField tif = new TifField();

    /**
     * Time the order expires on, in Unix (Posix) time: seconds since midnight 1 January 1970 UTC, not counting leap seconds. Ignored if the TIF is not GTT.
     */
    private final ExpireDateTimeField expireDateTime = new ExpireDateTimeField();

    /**
     * Side of the order.
     */
    private final SideField side = new SideField();

    /**
     * Total order quantity.
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * Maximum quantity that may be displayed.
     */
    private final DisplayQtyField displayQty = new DisplayQtyField();

    /**
     * Limit Price. Required if OrderType is Limit. Else this field will be ignored.
     */
    private final LimitPriceField limitPrice = new LimitPriceField();

    /**
     * Capacity of the order.
     */
    private final CapacityField capacity = new CapacityField();

    /**
     * Checks Participant preferences on logout/disconnection of session.
     */
    private final AutoCancelField autoCancel = new AutoCancelField();

    /**
     * Used to specify the order sub type.
     */
    private final OrderSubTypeField orderSubType = new OrderSubTypeField();

    /**
     * Denotes whether the order is Retail, from a Retail Liquidity Provider (LP) or neither.
     */
    private final OwnerTypeField ownerType = new OwnerTypeField();

    /**
     * Indicates the target book for the order.
     */
    private final TargetBookField targetBook = new TargetBookField();

    /**
     * Indicates if the order should participate only in Turquoise Dark Uncross events, or in continuous trading as well.
     */
    private final ExecInstructionField execInstruction = new ExecInstructionField();

    /**
     * Minimum Fill size. Set to zero if there is no minimum fill size.
     */
    private final MinimumQuantityField minimumQuantity = new MinimumQuantityField();

    /**
     * Pegged Price Type of the Order.
     */
    private final PegPriceTypeField pegPriceType = new PegPriceTypeField();

    /**
     * Whether an order will rest prior to execution, and for a BI whether it matches with CBIs.
     */
    private final PassiveOnlyOrderField passiveOnlyOrder = new PassiveOnlyOrderField();

    /**
     * Identifier linking the Order to the OSR. Must be populated with the Order ID of the OSR.
     */
    private final ClOrdLinkIdField clOrdLinkId = new ClOrdLinkIdField();

    /**
     * Identifier of the client. Short codes 4 - 4,294,967,295.
     */
    private final ClientIdField clientId = new ClientIdField();

    /**
     * Identifier of the trading member/participant who made investment decision. Short codes 4 - 4,294,967,295.
     */
    private final InvestmentDecisionMakerField investmentDecisionMaker = new InvestmentDecisionMakerField();

    /**
     * Identifier of the trading member/participant who made the execution decision. Short codes 4 - 4,294,967,295.
     */
    private final ExecutingWithinFirmField executingWithinFirm = new ExecutingWithinFirmField();

    /**
     * Flags identifying DEA involvement, Algo and liquidity provision activity
     */
    private final MiFidFlagsField miFidFlags = new MiFidFlagsField();

    /**
     * Further qualification for the Client ID, Investment Decision Maker and Executing Trader identifiers
     */
    private final PartyRoleQualifiersField partyRoleQualifiers = new PartyRoleQualifiersField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientOrderId, traderId, account, clearingAccount, mtfCommonSymbol, orderType, tif, expireDateTime, side, orderQty, displayQty, limitPrice, capacity, autoCancel, orderSubType, ownerType, targetBook, execInstruction, minimumQuantity, pegPriceType, passiveOnlyOrder, clOrdLinkId, clientId, investmentDecisionMaker, executingWithinFirm, miFidFlags, partyRoleQualifiers);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Participant specified identifier of the rejected message if it is available.
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
    }

    /**
     * Optional Trader ID that Participants may submit.
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Optional reference of the desk the order is submitted for.
     *
     * @return the Account field
     */
    public AccountField account() {
        return account;
    }

    /**
     * Clearing Account Type.
     *
     * @return the ClearingAccount field
     */
    public ClearingAccountField clearingAccount() {
        return clearingAccount;
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * @return the MtfCommonSymbol field
     */
    public MtfCommonSymbolField mtfCommonSymbol() {
        return mtfCommonSymbol;
    }

    /**
     * Type of order.
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * Time qualifier of the order.
     *
     * @return the Tif field
     */
    public TifField tif() {
        return tif;
    }

    /**
     * Time the order expires on, in Unix (Posix) time: seconds since midnight 1 January 1970 UTC, not counting leap seconds. Ignored if the TIF is not GTT.
     *
     * @return the ExpireDateTime field
     */
    public ExpireDateTimeField expireDateTime() {
        return expireDateTime;
    }

    /**
     * Side of the order.
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Total order quantity.
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * Maximum quantity that may be displayed.
     *
     * @return the DisplayQty field
     */
    public DisplayQtyField displayQty() {
        return displayQty;
    }

    /**
     * Limit Price. Required if OrderType is Limit. Else this field will be ignored.
     *
     * @return the LimitPrice field
     */
    public LimitPriceField limitPrice() {
        return limitPrice;
    }

    /**
     * Capacity of the order.
     *
     * @return the Capacity field
     */
    public CapacityField capacity() {
        return capacity;
    }

    /**
     * Checks Participant preferences on logout/disconnection of session.
     *
     * @return the AutoCancel field
     */
    public AutoCancelField autoCancel() {
        return autoCancel;
    }

    /**
     * Used to specify the order sub type.
     *
     * @return the OrderSubType field
     */
    public OrderSubTypeField orderSubType() {
        return orderSubType;
    }

    /**
     * Denotes whether the order is Retail, from a Retail Liquidity Provider (LP) or neither.
     *
     * @return the OwnerType field
     */
    public OwnerTypeField ownerType() {
        return ownerType;
    }

    /**
     * Indicates the target book for the order.
     *
     * @return the TargetBook field
     */
    public TargetBookField targetBook() {
        return targetBook;
    }

    /**
     * Indicates if the order should participate only in Turquoise Dark Uncross events, or in continuous trading as well.
     *
     * @return the ExecInstruction field
     */
    public ExecInstructionField execInstruction() {
        return execInstruction;
    }

    /**
     * Minimum Fill size. Set to zero if there is no minimum fill size.
     *
     * @return the MinimumQuantity field
     */
    public MinimumQuantityField minimumQuantity() {
        return minimumQuantity;
    }

    /**
     * Pegged Price Type of the Order.
     *
     * @return the PegPriceType field
     */
    public PegPriceTypeField pegPriceType() {
        return pegPriceType;
    }

    /**
     * Whether an order will rest prior to execution, and for a BI whether it matches with CBIs.
     *
     * @return the PassiveOnlyOrder field
     */
    public PassiveOnlyOrderField passiveOnlyOrder() {
        return passiveOnlyOrder;
    }

    /**
     * Identifier linking the Order to the OSR. Must be populated with the Order ID of the OSR.
     *
     * @return the ClOrdLinkId field
     */
    public ClOrdLinkIdField clOrdLinkId() {
        return clOrdLinkId;
    }

    /**
     * Identifier of the client. Short codes 4 - 4,294,967,295.
     *
     * @return the ClientId field
     */
    public ClientIdField clientId() {
        return clientId;
    }

    /**
     * Identifier of the trading member/participant who made investment decision. Short codes 4 - 4,294,967,295.
     *
     * @return the InvestmentDecisionMaker field
     */
    public InvestmentDecisionMakerField investmentDecisionMaker() {
        return investmentDecisionMaker;
    }

    /**
     * Identifier of the trading member/participant who made the execution decision. Short codes 4 - 4,294,967,295.
     *
     * @return the ExecutingWithinFirm field
     */
    public ExecutingWithinFirmField executingWithinFirm() {
        return executingWithinFirm;
    }

    /**
     * Flags identifying DEA involvement, Algo and liquidity provision activity
     *
     * @return the MiFidFlags field
     */
    public MiFidFlagsField miFidFlags() {
        return miFidFlags;
    }

    /**
     * Further qualification for the Client ID, Investment Decision Maker and Executing Trader identifiers
     *
     * @return the PartyRoleQualifiers field
     */
    public PartyRoleQualifiersField partyRoleQualifiers() {
        return partyRoleQualifiers;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        return PADDING.clone();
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
        if (!clientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!account.parse(data, cursor)) {
            return false;
        }
        cursor += AccountField.BYTE_LENGTH;
        if (!clearingAccount.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingAccountField.BYTE_LENGTH;
        if (!mtfCommonSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += MtfCommonSymbolField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!tif.parse(data, cursor)) {
            return false;
        }
        cursor += TifField.BYTE_LENGTH;
        if (!expireDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += ExpireDateTimeField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!displayQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQtyField.BYTE_LENGTH;
        if (!limitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LimitPriceField.BYTE_LENGTH;
        if (!capacity.parse(data, cursor)) {
            return false;
        }
        cursor += CapacityField.BYTE_LENGTH;
        if (!autoCancel.parse(data, cursor)) {
            return false;
        }
        cursor += AutoCancelField.BYTE_LENGTH;
        if (!orderSubType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderSubTypeField.BYTE_LENGTH;
        if (!ownerType.parse(data, cursor)) {
            return false;
        }
        cursor += OwnerTypeField.BYTE_LENGTH;
        cursor += 8; // padding
        if (!targetBook.parse(data, cursor)) {
            return false;
        }
        cursor += TargetBookField.BYTE_LENGTH;
        if (!execInstruction.parse(data, cursor)) {
            return false;
        }
        cursor += ExecInstructionField.BYTE_LENGTH;
        if (!minimumQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumQuantityField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!pegPriceType.parse(data, cursor)) {
            return false;
        }
        cursor += PegPriceTypeField.BYTE_LENGTH;
        if (!passiveOnlyOrder.parse(data, cursor)) {
            return false;
        }
        cursor += PassiveOnlyOrderField.BYTE_LENGTH;
        if (!clOrdLinkId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdLinkIdField.BYTE_LENGTH;
        if (!clientId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientIdField.BYTE_LENGTH;
        if (!investmentDecisionMaker.parse(data, cursor)) {
            return false;
        }
        cursor += InvestmentDecisionMakerField.BYTE_LENGTH;
        if (!executingWithinFirm.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutingWithinFirmField.BYTE_LENGTH;
        if (!miFidFlags.parse(data, cursor)) {
            return false;
        }
        cursor += MiFidFlagsField.BYTE_LENGTH;
        return partyRoleQualifiers.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clientOrderId.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = account.encode(data, cursor);
        cursor = clearingAccount.encode(data, cursor);
        cursor = mtfCommonSymbol.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
        cursor = tif.encode(data, cursor);
        cursor = expireDateTime.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = displayQty.encode(data, cursor);
        cursor = limitPrice.encode(data, cursor);
        cursor = capacity.encode(data, cursor);
        cursor = autoCancel.encode(data, cursor);
        cursor = orderSubType.encode(data, cursor);
        cursor = ownerType.encode(data, cursor);
        if (buffer != null && buffer.length >= 85) {
            System.arraycopy(buffer, 77, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
        cursor = targetBook.encode(data, cursor);
        cursor = execInstruction.encode(data, cursor);
        cursor = minimumQuantity.encode(data, cursor);
        if (buffer != null && buffer.length >= 93) {
            System.arraycopy(buffer, 91, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = pegPriceType.encode(data, cursor);
        cursor = passiveOnlyOrder.encode(data, cursor);
        cursor = clOrdLinkId.encode(data, cursor);
        cursor = clientId.encode(data, cursor);
        cursor = investmentDecisionMaker.encode(data, cursor);
        cursor = executingWithinFirm.encode(data, cursor);
        cursor = miFidFlags.encode(data, cursor);
        cursor = partyRoleQualifiers.encode(data, cursor);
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
            case "ClientOrderId" -> Optional.of(clientOrderId);
            case "TraderId" -> Optional.of(traderId);
            case "Account" -> Optional.of(account);
            case "ClearingAccount" -> Optional.of(clearingAccount);
            case "MtfCommonSymbol" -> Optional.of(mtfCommonSymbol);
            case "OrderType" -> Optional.of(orderType);
            case "Tif" -> Optional.of(tif);
            case "ExpireDateTime" -> Optional.of(expireDateTime);
            case "Side" -> Optional.of(side);
            case "OrderQty" -> Optional.of(orderQty);
            case "DisplayQty" -> Optional.of(displayQty);
            case "LimitPrice" -> Optional.of(limitPrice);
            case "Capacity" -> Optional.of(capacity);
            case "AutoCancel" -> Optional.of(autoCancel);
            case "OrderSubType" -> Optional.of(orderSubType);
            case "OwnerType" -> Optional.of(ownerType);
            case "TargetBook" -> Optional.of(targetBook);
            case "ExecInstruction" -> Optional.of(execInstruction);
            case "MinimumQuantity" -> Optional.of(minimumQuantity);
            case "PegPriceType" -> Optional.of(pegPriceType);
            case "PassiveOnlyOrder" -> Optional.of(passiveOnlyOrder);
            case "ClOrdLinkId" -> Optional.of(clOrdLinkId);
            case "ClientId" -> Optional.of(clientId);
            case "InvestmentDecisionMaker" -> Optional.of(investmentDecisionMaker);
            case "ExecutingWithinFirm" -> Optional.of(executingWithinFirm);
            case "MiFidFlags" -> Optional.of(miFidFlags);
            case "PartyRoleQualifiers" -> Optional.of(partyRoleQualifiers);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof NewOrderMessage message)) {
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
        if (!(other instanceof NewOrderMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
