package omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.fields.BuyAccountField;
import omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.fields.BuyOrderCapacityField;
import omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.fields.PriceField;
import omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.fields.QuantityField;
import omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.fields.SecurityIdLongField;
import omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.fields.SellAccountField;
import omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.fields.SellOrderCapacityField;
import omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.fields.TradeCaptureTypeField;
import omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.fields.UserTagField;
import omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.types.Field;
import omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.types.Message;
import omi.a2x.a2xequities.tradingprotocol.atp.v2_9_3.types.PrintOptions;

/**
 * Represents the TradeCaptureMessage message from the TradingProtocol protocol.
 *
 * <p>A2X uses a Trade Capture Report message for the purpose of allowing members to submit Large in Scale (LS), Negotiated Benchmark Cross (NBC) and Matched Principal (MP) trades to the exchange.</p>
 */
public final class TradeCaptureMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u001A';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Capture Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 17, 1, 26, 8, 37, 8 };

    /**
     * Number of shares
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Price of the order or trade
     */
    private final PriceField price = new PriceField();

    /**
     * Numeric security identifier
     */
    private final SecurityIdLongField securityIdLong = new SecurityIdLongField();

    /**
     * Trade capture type
     */
    private final TradeCaptureTypeField tradeCaptureType = new TradeCaptureTypeField();

    /**
     * Free form tag assigned by trading Member
     */
    private final UserTagField userTag = new UserTagField();

    /**
     * Clearing account identifier of the buy side
     */
    private final BuyAccountField buyAccount = new BuyAccountField();

    /**
     * Order capacity of the buy side
     */
    private final BuyOrderCapacityField buyOrderCapacity = new BuyOrderCapacityField();

    /**
     * Clearing account identifier of the sell side
     */
    private final SellAccountField sellAccount = new SellAccountField();

    /**
     * Order capacity of the sell side
     */
    private final SellOrderCapacityField sellOrderCapacity = new SellOrderCapacityField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(quantity, price, securityIdLong, tradeCaptureType, userTag, buyAccount, buyOrderCapacity, sellAccount, sellOrderCapacity);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Number of shares
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Price of the order or trade
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Numeric security identifier
     *
     * @return the SecurityIdLong field
     */
    public SecurityIdLongField securityIdLong() {
        return securityIdLong;
    }

    /**
     * Trade capture type
     *
     * @return the TradeCaptureType field
     */
    public TradeCaptureTypeField tradeCaptureType() {
        return tradeCaptureType;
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
     * Clearing account identifier of the buy side
     *
     * @return the BuyAccount field
     */
    public BuyAccountField buyAccount() {
        return buyAccount;
    }

    /**
     * Order capacity of the buy side
     *
     * @return the BuyOrderCapacity field
     */
    public BuyOrderCapacityField buyOrderCapacity() {
        return buyOrderCapacity;
    }

    /**
     * Clearing account identifier of the sell side
     *
     * @return the SellAccount field
     */
    public SellAccountField sellAccount() {
        return sellAccount;
    }

    /**
     * Order capacity of the sell side
     *
     * @return the SellOrderCapacity field
     */
    public SellOrderCapacityField sellOrderCapacity() {
        return sellOrderCapacity;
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
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!securityIdLong.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdLongField.BYTE_LENGTH;
        if (!tradeCaptureType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeCaptureTypeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!userTag.parse(data, cursor)) {
            return false;
        }
        cursor += UserTagField.BYTE_LENGTH;
        cursor += 8; // padding
        if (!buyAccount.parse(data, cursor)) {
            return false;
        }
        cursor += BuyAccountField.BYTE_LENGTH;
        if (!buyOrderCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += BuyOrderCapacityField.BYTE_LENGTH;
        cursor += 8; // padding
        if (!sellAccount.parse(data, cursor)) {
            return false;
        }
        cursor += SellAccountField.BYTE_LENGTH;
        return sellOrderCapacity.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = quantity.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = securityIdLong.encode(data, cursor);
        cursor = tradeCaptureType.encode(data, cursor);
        if (buffer != null && buffer.length >= 18) {
            System.arraycopy(buffer, 17, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = userTag.encode(data, cursor);
        if (buffer != null && buffer.length >= 34) {
            System.arraycopy(buffer, 26, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
        cursor = buyAccount.encode(data, cursor);
        cursor = buyOrderCapacity.encode(data, cursor);
        if (buffer != null && buffer.length >= 45) {
            System.arraycopy(buffer, 37, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
        cursor = sellAccount.encode(data, cursor);
        cursor = sellOrderCapacity.encode(data, cursor);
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
            case "Quantity" -> Optional.of(quantity);
            case "Price" -> Optional.of(price);
            case "SecurityIdLong" -> Optional.of(securityIdLong);
            case "TradeCaptureType" -> Optional.of(tradeCaptureType);
            case "UserTag" -> Optional.of(userTag);
            case "BuyAccount" -> Optional.of(buyAccount);
            case "BuyOrderCapacity" -> Optional.of(buyOrderCapacity);
            case "SellAccount" -> Optional.of(sellAccount);
            case "SellOrderCapacity" -> Optional.of(sellOrderCapacity);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeCaptureMessage message)) {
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
        if (!(other instanceof TradeCaptureMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
