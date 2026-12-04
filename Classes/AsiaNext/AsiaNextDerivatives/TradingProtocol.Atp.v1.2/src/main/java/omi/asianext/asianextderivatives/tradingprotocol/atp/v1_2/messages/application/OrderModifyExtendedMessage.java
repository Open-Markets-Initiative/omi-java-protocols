package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.DisplayQuantityField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.ExpireTimeField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.FlagsField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.MinQtyField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.OrderCapacityField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.OrderRefField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.PriceField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.QuantityField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.ShortCode1Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.ShortCode2Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.ShortCode3Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.TableSelect1Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.TableSelect2Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.TableSelect3Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.UserTagField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.PrintOptions;

/**
 * Represents the OrderModifyExtendedMessage message from the TradingProtocol protocol.
 *
 * <p>The Order Modify Extended message is sent when a user wants to modify an open Order Add Extended.</p>
 */
public final class OrderModifyExtendedMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u0016';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Modify Extended Message";

    /**
     * Order reference number
     */
    private final OrderRefField orderRef = new OrderRefField();

    /**
     * Limit price of the order
     */
    private final PriceField price = new PriceField();

    /**
     * Number of contracts
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Free form tag assigned by trading Member
     */
    private final UserTagField userTag = new UserTagField();

    /**
     * Order flags
     */
    private final FlagsField flags = new FlagsField();

    /**
     * Party role qualifier and role
     */
    private final TableSelect1Field tableSelect1 = new TableSelect1Field();

    /**
     * Short Code (as qualified by previous field)
     */
    private final ShortCode1Field shortCode1 = new ShortCode1Field();

    /**
     * Party role qualifier and role
     */
    private final TableSelect2Field tableSelect2 = new TableSelect2Field();

    /**
     * Short Code (as qualified by previous field)
     */
    private final ShortCode2Field shortCode2 = new ShortCode2Field();

    /**
     * Party role qualifier and role
     */
    private final TableSelect3Field tableSelect3 = new TableSelect3Field();

    /**
     * Short Code (as qualified by previous field)
     */
    private final ShortCode3Field shortCode3 = new ShortCode3Field();

    /**
     * 1 = AOTC (A), 2 = DEAL (P), 3 = MTCH (R)
     */
    private final OrderCapacityField orderCapacity = new OrderCapacityField();

    /**
     * Value must be set to 0
     */
    private final DisplayQuantityField displayQuantity = new DisplayQuantityField();

    /**
     * Value must be set to 0
     */
    private final MinQtyField minQty = new MinQtyField();

    /**
     * Expire date/time for Good Till Date orders. Mandatory if timeInForce = 4. If not applicable, value must be set to 0
     */
    private final ExpireTimeField expireTime = new ExpireTimeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderRef, price, quantity, userTag, flags, tableSelect1, shortCode1, tableSelect2, shortCode2, tableSelect3, shortCode3, orderCapacity, displayQuantity, minQty, expireTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Order reference number
     *
     * @return the OrderRef field
     */
    public OrderRefField orderRef() {
        return orderRef;
    }

    /**
     * Limit price of the order
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Number of contracts
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Free form tag assigned by trading Member
     *
     * @return the UserTag field
     */
    public UserTagField userTag() {
        return userTag;
    }

    /**
     * Order flags
     *
     * @return the Flags field
     */
    public FlagsField flags() {
        return flags;
    }

    /**
     * Party role qualifier and role
     *
     * @return the TableSelect1 field
     */
    public TableSelect1Field tableSelect1() {
        return tableSelect1;
    }

    /**
     * Short Code (as qualified by previous field)
     *
     * @return the ShortCode1 field
     */
    public ShortCode1Field shortCode1() {
        return shortCode1;
    }

    /**
     * Party role qualifier and role
     *
     * @return the TableSelect2 field
     */
    public TableSelect2Field tableSelect2() {
        return tableSelect2;
    }

    /**
     * Short Code (as qualified by previous field)
     *
     * @return the ShortCode2 field
     */
    public ShortCode2Field shortCode2() {
        return shortCode2;
    }

    /**
     * Party role qualifier and role
     *
     * @return the TableSelect3 field
     */
    public TableSelect3Field tableSelect3() {
        return tableSelect3;
    }

    /**
     * Short Code (as qualified by previous field)
     *
     * @return the ShortCode3 field
     */
    public ShortCode3Field shortCode3() {
        return shortCode3;
    }

    /**
     * 1 = AOTC (A), 2 = DEAL (P), 3 = MTCH (R)
     *
     * @return the OrderCapacity field
     */
    public OrderCapacityField orderCapacity() {
        return orderCapacity;
    }

    /**
     * Value must be set to 0
     *
     * @return the DisplayQuantity field
     */
    public DisplayQuantityField displayQuantity() {
        return displayQuantity;
    }

    /**
     * Value must be set to 0
     *
     * @return the MinQty field
     */
    public MinQtyField minQty() {
        return minQty;
    }

    /**
     * Expire date/time for Good Till Date orders. Mandatory if timeInForce = 4. If not applicable, value must be set to 0
     *
     * @return the ExpireTime field
     */
    public ExpireTimeField expireTime() {
        return expireTime;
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
        if (!orderRef.parse(data, cursor)) {
            return false;
        }
        cursor += OrderRefField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!userTag.parse(data, cursor)) {
            return false;
        }
        cursor += UserTagField.BYTE_LENGTH;
        if (!flags.parse(data, cursor)) {
            return false;
        }
        cursor += FlagsField.BYTE_LENGTH;
        if (!tableSelect1.parse(data, cursor)) {
            return false;
        }
        cursor += TableSelect1Field.BYTE_LENGTH;
        if (!shortCode1.parse(data, cursor)) {
            return false;
        }
        cursor += ShortCode1Field.BYTE_LENGTH;
        if (!tableSelect2.parse(data, cursor)) {
            return false;
        }
        cursor += TableSelect2Field.BYTE_LENGTH;
        if (!shortCode2.parse(data, cursor)) {
            return false;
        }
        cursor += ShortCode2Field.BYTE_LENGTH;
        if (!tableSelect3.parse(data, cursor)) {
            return false;
        }
        cursor += TableSelect3Field.BYTE_LENGTH;
        if (!shortCode3.parse(data, cursor)) {
            return false;
        }
        cursor += ShortCode3Field.BYTE_LENGTH;
        if (!orderCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += OrderCapacityField.BYTE_LENGTH;
        if (!displayQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQuantityField.BYTE_LENGTH;
        if (!minQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinQtyField.BYTE_LENGTH;
        return expireTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orderRef.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = userTag.encode(data, cursor);
        cursor = flags.encode(data, cursor);
        cursor = tableSelect1.encode(data, cursor);
        cursor = shortCode1.encode(data, cursor);
        cursor = tableSelect2.encode(data, cursor);
        cursor = shortCode2.encode(data, cursor);
        cursor = tableSelect3.encode(data, cursor);
        cursor = shortCode3.encode(data, cursor);
        cursor = orderCapacity.encode(data, cursor);
        cursor = displayQuantity.encode(data, cursor);
        cursor = minQty.encode(data, cursor);
        cursor = expireTime.encode(data, cursor);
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
            case "OrderRef" -> Optional.of(orderRef);
            case "Price" -> Optional.of(price);
            case "Quantity" -> Optional.of(quantity);
            case "UserTag" -> Optional.of(userTag);
            case "Flags" -> Optional.of(flags);
            case "TableSelect1" -> Optional.of(tableSelect1);
            case "ShortCode1" -> Optional.of(shortCode1);
            case "TableSelect2" -> Optional.of(tableSelect2);
            case "ShortCode2" -> Optional.of(shortCode2);
            case "TableSelect3" -> Optional.of(tableSelect3);
            case "ShortCode3" -> Optional.of(shortCode3);
            case "OrderCapacity" -> Optional.of(orderCapacity);
            case "DisplayQuantity" -> Optional.of(displayQuantity);
            case "MinQty" -> Optional.of(minQty);
            case "ExpireTime" -> Optional.of(expireTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderModifyExtendedMessage message)) {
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
        if (!(other instanceof OrderModifyExtendedMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
