package omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.CcpCodeField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.LiqIndicatorField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.OrderRefField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.PriceField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.QuantityField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.SecurityIdShortField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.SideField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.TradeFlagsField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.TradeRefField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.TradeTimestampField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.UserTagField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.types.Field;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.types.Message;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.types.PrintOptions;

/**
 * Represents the TradeMessage message from the TradingProtocol protocol.
 *
 * <p>The Trade message is published by Aquis when an order executes. The Trade message is also used to communicate indicative trade reports at lock time for Market at Close orders, and matched firm VWAP orders beginning their crossing duration.</p>
 */
public final class TradeMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u000B';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Message";

    /**
     * Order reference number
     */
    private final OrderRefField orderRef = new OrderRefField();

    /**
     * Number of shares
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Price of the order or trade
     */
    private final PriceField price = new PriceField();

    /**
     * Side of the order
     */
    private final SideField side = new SideField();

    /**
     * Trade reference number. Corresponds to the TVTIC (RTS 24 Art.12 &amp; RTS 22 Field 3 Table 2).
     */
    private final TradeRefField tradeRef = new TradeRefField();

    /**
     * Clearing CCP code
     */
    private final CcpCodeField ccpCode = new CcpCodeField();

    /**
     * Liquidity indicator
     */
    private final LiqIndicatorField liqIndicator = new LiqIndicatorField();

    /**
     * Numeric security identifier
     */
    private final SecurityIdShortField securityIdShort = new SecurityIdShortField();

    /**
     * Time that the trade occurred on the Aquis system
     */
    private final TradeTimestampField tradeTimestamp = new TradeTimestampField();

    /**
     * Free form tag assigned by trading Member
     */
    private final UserTagField userTag = new UserTagField();

    /**
     * Trade flags
     */
    private final TradeFlagsField tradeFlags = new TradeFlagsField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderRef, quantity, price, side, tradeRef, ccpCode, liqIndicator, securityIdShort, tradeTimestamp, userTag, tradeFlags);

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
     * Side of the order
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Trade reference number. Corresponds to the TVTIC (RTS 24 Art.12 &amp; RTS 22 Field 3 Table 2).
     *
     * @return the TradeRef field
     */
    public TradeRefField tradeRef() {
        return tradeRef;
    }

    /**
     * Clearing CCP code
     *
     * @return the CcpCode field
     */
    public CcpCodeField ccpCode() {
        return ccpCode;
    }

    /**
     * Liquidity indicator
     *
     * @return the LiqIndicator field
     */
    public LiqIndicatorField liqIndicator() {
        return liqIndicator;
    }

    /**
     * Numeric security identifier
     *
     * @return the SecurityIdShort field
     */
    public SecurityIdShortField securityIdShort() {
        return securityIdShort;
    }

    /**
     * Time that the trade occurred on the Aquis system
     *
     * @return the TradeTimestamp field
     */
    public TradeTimestampField tradeTimestamp() {
        return tradeTimestamp;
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
     * Trade flags
     *
     * @return the TradeFlags field
     */
    public TradeFlagsField tradeFlags() {
        return tradeFlags;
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
        return Optional.ofNullable(tradeTimestamp.value());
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
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!tradeRef.parse(data, cursor)) {
            return false;
        }
        cursor += TradeRefField.BYTE_LENGTH;
        if (!ccpCode.parse(data, cursor)) {
            return false;
        }
        cursor += CcpCodeField.BYTE_LENGTH;
        if (!liqIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += LiqIndicatorField.BYTE_LENGTH;
        if (!securityIdShort.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdShortField.BYTE_LENGTH;
        if (!tradeTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTimestampField.BYTE_LENGTH;
        if (!userTag.parse(data, cursor)) {
            return false;
        }
        cursor += UserTagField.BYTE_LENGTH;
        return tradeFlags.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orderRef.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = tradeRef.encode(data, cursor);
        cursor = ccpCode.encode(data, cursor);
        cursor = liqIndicator.encode(data, cursor);
        cursor = securityIdShort.encode(data, cursor);
        cursor = tradeTimestamp.encode(data, cursor);
        cursor = userTag.encode(data, cursor);
        cursor = tradeFlags.encode(data, cursor);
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
            case "Quantity" -> Optional.of(quantity);
            case "Price" -> Optional.of(price);
            case "Side" -> Optional.of(side);
            case "TradeRef" -> Optional.of(tradeRef);
            case "CcpCode" -> Optional.of(ccpCode);
            case "LiqIndicator" -> Optional.of(liqIndicator);
            case "SecurityIdShort" -> Optional.of(securityIdShort);
            case "TradeTimestamp" -> Optional.of(tradeTimestamp);
            case "UserTag" -> Optional.of(userTag);
            case "TradeFlags" -> Optional.of(tradeFlags);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeMessage message)) {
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
        if (!(other instanceof TradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
