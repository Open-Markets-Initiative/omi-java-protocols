package omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.AccountField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.AccountTypeField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.CapacityField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.ClearingMemberClearingIdentifierField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.ClearingMemberCodeField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.ClientOrderIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.DisplayQtyField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.ExecInstField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.ExpireField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.FeeStructureIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.FlagsField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.InstrumentIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.InterestedPartyField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.MemoField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.OrderTypeField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.PriceField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.QuantityField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.SideField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.StpIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.TimeInForceField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.TriggerPriceField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.structs.MifidFields;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Field;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.PrintOptions;

/**
 * Represents the OrderAdd message from the OrderEntry protocol.
 *
 * <p>Message used to add new orders to the system</p>
 */
public final class OrderAdd implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 151;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Add";

    /**
     * ID assigned by the client used in the Self Trade Prevention mechanism. Optional: Never required, can be 0 to disable stp
     */
    private final StpIdField stpId = new StpIdField();

    /**
     * ID of the instrument being traded
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Indicates the order type
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * Indicates the order's time in force (e.g. GTC)
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * Indicates the order's side (buy or sell)
     */
    private final SideField side = new SideField();

    /**
     * Indicates the price of the order
     */
    private final PriceField price = new PriceField();

    /**
     * Indicates the trigger price (Last Trade Price - LTP) after which the order should be added to the order book. Optional: Required for OrderType::StopLimit and OrderType::StopLoss, otherwise 0
     */
    private final TriggerPriceField triggerPrice = new TriggerPriceField();

    /**
     * Indicates the quantity of the instrument included in the order
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Used only for iceberg order. The quantity to be displayed. Optional: Required for OrderType::Iceberg, otherwise 0
     */
    private final DisplayQtyField displayQty = new DisplayQtyField();

    /**
     * Capacity of the party making the order (either principal or agency)
     */
    private final CapacityField capacity = new CapacityField();

    /**
     * Account number. Optional: Required for AccountType different than Missing, otherwise filled with 0x0
     */
    private final AccountField account = new AccountField();

    /**
     * Type of account associated with the order
     */
    private final AccountTypeField accountType = new AccountTypeField();

    /**
     * Order related flags
     */
    private final FlagsField flags = new FlagsField();

    /**
     * Expiration time indicating the validity of the order - relevant only when TimeInForce is set to GTD (Good Till Date) or GTT (Good Till Time). Optional: Required for TimeInForce::GTD or TimeInForce::GTT, otherwise 0
     */
    private final ExpireField expire = new ExpireField();

    /**
     * Free text. Optional: Never required, if unused filled with 0x0
     */
    private final MemoField memo = new MemoField();

    /**
     * Arbitrary user provided value associated with the order. Optional: Never required, if unused filled with 0x0
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * Clearing member code. Optional: Never required, if unused filled with 0x0
     */
    private final ClearingMemberCodeField clearingMemberCode = new ClearingMemberCodeField();

    /**
     * Clearing member's clearing identifier
     */
    private final ClearingMemberClearingIdentifierField clearingMemberClearingIdentifier = new ClearingMemberClearingIdentifierField();

    /**
     * Instructions for order handling on exchange trading floor
     */
    private final ExecInstField execInst = new ExecInstField();

    /**
     * Optional identifier of a fee scheme for billing purposes. Optional: Never required, if unused 0
     */
    private final FeeStructureIdField feeStructureId = new FeeStructureIdField();

    /**
     * 3rd party interested in this order or trade. Optional: Never required, if unused filled with 0x0
     */
    private final InterestedPartyField interestedParty = new InterestedPartyField();

    /**
     * MifidFields
     */
    private final MifidFields mifidFields = new MifidFields();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(stpId), List.<Field>of(instrumentId), List.<Field>of(orderType), List.<Field>of(timeInForce), List.<Field>of(side), List.<Field>of(price), List.<Field>of(triggerPrice), List.<Field>of(quantity), List.<Field>of(displayQty), List.<Field>of(capacity), List.<Field>of(account), List.<Field>of(accountType), List.<Field>of(flags), mifidFields.fields(), List.<Field>of(expire), List.<Field>of(memo), List.<Field>of(clientOrderId), List.<Field>of(clearingMemberCode), List.<Field>of(clearingMemberClearingIdentifier), List.<Field>of(execInst), List.<Field>of(feeStructureId), List.<Field>of(interestedParty)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * ID assigned by the client used in the Self Trade Prevention mechanism. Optional: Never required, can be 0 to disable stp
     *
     * @return the StpId field
     */
    public StpIdField stpId() {
        return stpId;
    }

    /**
     * ID of the instrument being traded
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Indicates the order type
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * Indicates the order's time in force (e.g. GTC)
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * Indicates the order's side (buy or sell)
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Indicates the price of the order
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Indicates the trigger price (Last Trade Price - LTP) after which the order should be added to the order book. Optional: Required for OrderType::StopLimit and OrderType::StopLoss, otherwise 0
     *
     * @return the TriggerPrice field
     */
    public TriggerPriceField triggerPrice() {
        return triggerPrice;
    }

    /**
     * Indicates the quantity of the instrument included in the order
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Used only for iceberg order. The quantity to be displayed. Optional: Required for OrderType::Iceberg, otherwise 0
     *
     * @return the DisplayQty field
     */
    public DisplayQtyField displayQty() {
        return displayQty;
    }

    /**
     * Capacity of the party making the order (either principal or agency)
     *
     * @return the Capacity field
     */
    public CapacityField capacity() {
        return capacity;
    }

    /**
     * Account number. Optional: Required for AccountType different than Missing, otherwise filled with 0x0
     *
     * @return the Account field
     */
    public AccountField account() {
        return account;
    }

    /**
     * Type of account associated with the order
     *
     * @return the AccountType field
     */
    public AccountTypeField accountType() {
        return accountType;
    }

    /**
     * Order related flags
     *
     * @return the Flags field
     */
    public FlagsField flags() {
        return flags;
    }

    /**
     * Expiration time indicating the validity of the order - relevant only when TimeInForce is set to GTD (Good Till Date) or GTT (Good Till Time). Optional: Required for TimeInForce::GTD or TimeInForce::GTT, otherwise 0
     *
     * @return the Expire field
     */
    public ExpireField expire() {
        return expire;
    }

    /**
     * Free text. Optional: Never required, if unused filled with 0x0
     *
     * @return the Memo field
     */
    public MemoField memo() {
        return memo;
    }

    /**
     * Arbitrary user provided value associated with the order. Optional: Never required, if unused filled with 0x0
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
    }

    /**
     * Clearing member code. Optional: Never required, if unused filled with 0x0
     *
     * @return the ClearingMemberCode field
     */
    public ClearingMemberCodeField clearingMemberCode() {
        return clearingMemberCode;
    }

    /**
     * Clearing member's clearing identifier
     *
     * @return the ClearingMemberClearingIdentifier field
     */
    public ClearingMemberClearingIdentifierField clearingMemberClearingIdentifier() {
        return clearingMemberClearingIdentifier;
    }

    /**
     * Instructions for order handling on exchange trading floor
     *
     * @return the ExecInst field
     */
    public ExecInstField execInst() {
        return execInst;
    }

    /**
     * Optional identifier of a fee scheme for billing purposes. Optional: Never required, if unused 0
     *
     * @return the FeeStructureId field
     */
    public FeeStructureIdField feeStructureId() {
        return feeStructureId;
    }

    /**
     * 3rd party interested in this order or trade. Optional: Never required, if unused filled with 0x0
     *
     * @return the InterestedParty field
     */
    public InterestedPartyField interestedParty() {
        return interestedParty;
    }

    /**
     * MifidFields
     *
     * @return the MifidFields record
     */
    public MifidFields mifidFields() {
        return mifidFields;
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
        return Optional.ofNullable(expire.value());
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
        if (!stpId.parse(data, cursor)) {
            return false;
        }
        cursor += StpIdField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!triggerPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerPriceField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!displayQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQtyField.BYTE_LENGTH;
        if (!capacity.parse(data, cursor)) {
            return false;
        }
        cursor += CapacityField.BYTE_LENGTH;
        if (!account.parse(data, cursor)) {
            return false;
        }
        cursor += AccountField.BYTE_LENGTH;
        if (!accountType.parse(data, cursor)) {
            return false;
        }
        cursor += AccountTypeField.BYTE_LENGTH;
        if (!flags.parse(data, cursor)) {
            return false;
        }
        cursor += FlagsField.BYTE_LENGTH;
        if (!mifidFields.parseFrom(data, cursor, end - 77)) {
            return false;
        }
        cursor += mifidFields.byteLength();
        if (!expire.parse(data, cursor)) {
            return false;
        }
        cursor += ExpireField.BYTE_LENGTH;
        if (!memo.parse(data, cursor)) {
            return false;
        }
        cursor += MemoField.BYTE_LENGTH;
        if (!clientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdField.BYTE_LENGTH;
        if (!clearingMemberCode.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingMemberCodeField.BYTE_LENGTH;
        if (!clearingMemberClearingIdentifier.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingMemberClearingIdentifierField.BYTE_LENGTH;
        if (!execInst.parse(data, cursor)) {
            return false;
        }
        cursor += ExecInstField.BYTE_LENGTH;
        if (!feeStructureId.parse(data, cursor)) {
            return false;
        }
        cursor += FeeStructureIdField.BYTE_LENGTH;
        return interestedParty.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = stpId.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = triggerPrice.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = displayQty.encode(data, cursor);
        cursor = capacity.encode(data, cursor);
        cursor = account.encode(data, cursor);
        cursor = accountType.encode(data, cursor);
        cursor = flags.encode(data, cursor);
        cursor = mifidFields.encode(data, cursor);
        cursor = expire.encode(data, cursor);
        cursor = memo.encode(data, cursor);
        cursor = clientOrderId.encode(data, cursor);
        cursor = clearingMemberCode.encode(data, cursor);
        cursor = clearingMemberClearingIdentifier.encode(data, cursor);
        cursor = execInst.encode(data, cursor);
        cursor = feeStructureId.encode(data, cursor);
        cursor = interestedParty.encode(data, cursor);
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
        mifidFields.clear();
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
            case "StpId" -> Optional.of(stpId);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "OrderType" -> Optional.of(orderType);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "Side" -> Optional.of(side);
            case "Price" -> Optional.of(price);
            case "TriggerPrice" -> Optional.of(triggerPrice);
            case "Quantity" -> Optional.of(quantity);
            case "DisplayQty" -> Optional.of(displayQty);
            case "Capacity" -> Optional.of(capacity);
            case "Account" -> Optional.of(account);
            case "AccountType" -> Optional.of(accountType);
            case "Flags" -> Optional.of(flags);
            case "Expire" -> Optional.of(expire);
            case "Memo" -> Optional.of(memo);
            case "ClientOrderId" -> Optional.of(clientOrderId);
            case "ClearingMemberCode" -> Optional.of(clearingMemberCode);
            case "ClearingMemberClearingIdentifier" -> Optional.of(clearingMemberClearingIdentifier);
            case "ExecInst" -> Optional.of(execInst);
            case "FeeStructureId" -> Optional.of(feeStructureId);
            case "InterestedParty" -> Optional.of(interestedParty);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderAdd message)) {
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
        if (!(other instanceof OrderAdd message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
