package omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.ClientMessageIdField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.ClientSendTimeField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.ComplexEventIdField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.EQuoteActionField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.EQuoteTypeField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.MpidField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.NetPriceField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.SideField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.SizeField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.StockSellShortIndicatorField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.StrategyIdField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.fields.TargetMessageIdField;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.Field;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.Message;
import omi.miax.emeraldoptions.expressinterface.mei.v2_2_c.types.PrintOptions;

/**
 * Represents the ComplexEnhancedQuoteEQuoteMessage message from the ExpressInterface protocol.
 *
 * <p>This is the format for a Complex eQuote message that can be sent either to match with complex book or when responding to a complex auction liquidity seeking event.</p>
 */
public final class ComplexEnhancedQuoteEQuoteMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 59;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Complex Enhanced Quote E Quote Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 44, 15 };

    /**
     * Unique message ID assigned by the firm
     */
    private final ClientMessageIdField clientMessageId = new ClientMessageIdField();

    /**
     * Emerald assigned ID of the Market Maker
     */
    private final MpidField mpid = new MpidField();

    /**
     * Firm’s send time for the Quotes. Nanoseconds since Epoch.
     */
    private final ClientSendTimeField clientSendTime = new ClientSendTimeField();

    /**
     * Emerald Strategy ID is assigned per trading day and is valid only for that day. ID is not unique between Series Product ID.
     */
    private final StrategyIdField strategyId = new StrategyIdField();

    /**
     * eQuote Action
     */
    private final EQuoteActionField eQuoteAction = new EQuoteActionField();

    /**
     * Type of eQuote
     */
    private final EQuoteTypeField eQuoteType = new EQuoteTypeField();

    /**
     * When complex eQuote Type = “A”: For Auction events, Event ID must match the Event ID of the event in progress (Emerald Event ID that was published in the Complex Liquidity seeking event notification) When complex eQuote Type is other than “A”: Emerald will ignore Event ID. Firms can send an Event ID of zero.
     */
    private final ComplexEventIdField complexEventId = new ComplexEventIdField();

    /**
     * Zero if this is a new request. Otherwise, Client Message ID of the pending eQuote that is being replaced.
     */
    private final TargetMessageIdField targetMessageId = new TargetMessageIdField();

    /**
     * The net limit price for the strategy If Side is “B”: • Positive number represents net debit • Negative number represents net credit If Side is “A”: • Positive number represents net credit • Negative number represents a net debit Price of zero is net neutral transaction for either side.
     */
    private final NetPriceField netPrice = new NetPriceField();

    /**
     * Number of contracts. Max Size: 999,999 This can be changed in a replacement eQuote. Not applicable for eQuote cancel because eQuote cancel request will result in entire remaining size to be canceled.
     */
    private final SizeField size = new SizeField();

    /**
     * Side of this eQuote
     */
    private final SideField side = new SideField();

    /**
     * Sell Short indicator if this complex eQuote sells the stock leg of the strategy
     */
    private final StockSellShortIndicatorField stockSellShortIndicator = new StockSellShortIndicatorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientMessageId, mpid, clientSendTime, strategyId, eQuoteAction, eQuoteType, complexEventId, targetMessageId, netPrice, size, side, stockSellShortIndicator);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique message ID assigned by the firm
     *
     * @return the ClientMessageId field
     */
    public ClientMessageIdField clientMessageId() {
        return clientMessageId;
    }

    /**
     * Emerald assigned ID of the Market Maker
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Firm’s send time for the Quotes. Nanoseconds since Epoch.
     *
     * @return the ClientSendTime field
     */
    public ClientSendTimeField clientSendTime() {
        return clientSendTime;
    }

    /**
     * Emerald Strategy ID is assigned per trading day and is valid only for that day. ID is not unique between Series Product ID.
     *
     * @return the StrategyId field
     */
    public StrategyIdField strategyId() {
        return strategyId;
    }

    /**
     * eQuote Action
     *
     * @return the EQuoteAction field
     */
    public EQuoteActionField eQuoteAction() {
        return eQuoteAction;
    }

    /**
     * Type of eQuote
     *
     * @return the EQuoteType field
     */
    public EQuoteTypeField eQuoteType() {
        return eQuoteType;
    }

    /**
     * When complex eQuote Type = “A”: For Auction events, Event ID must match the Event ID of the event in progress (Emerald Event ID that was published in the Complex Liquidity seeking event notification) When complex eQuote Type is other than “A”: Emerald will ignore Event ID. Firms can send an Event ID of zero.
     *
     * @return the ComplexEventId field
     */
    public ComplexEventIdField complexEventId() {
        return complexEventId;
    }

    /**
     * Zero if this is a new request. Otherwise, Client Message ID of the pending eQuote that is being replaced.
     *
     * @return the TargetMessageId field
     */
    public TargetMessageIdField targetMessageId() {
        return targetMessageId;
    }

    /**
     * The net limit price for the strategy If Side is “B”: • Positive number represents net debit • Negative number represents net credit If Side is “A”: • Positive number represents net credit • Negative number represents a net debit Price of zero is net neutral transaction for either side.
     *
     * @return the NetPrice field
     */
    public NetPriceField netPrice() {
        return netPrice;
    }

    /**
     * Number of contracts. Max Size: 999,999 This can be changed in a replacement eQuote. Not applicable for eQuote cancel because eQuote cancel request will result in entire remaining size to be canceled.
     *
     * @return the Size field
     */
    public SizeField size() {
        return size;
    }

    /**
     * Side of this eQuote
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Sell Short indicator if this complex eQuote sells the stock leg of the strategy
     *
     * @return the StockSellShortIndicator field
     */
    public StockSellShortIndicatorField stockSellShortIndicator() {
        return stockSellShortIndicator;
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
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(clientSendTime.value());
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
        if (!clientMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientMessageIdField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!clientSendTime.parse(data, cursor)) {
            return false;
        }
        cursor += ClientSendTimeField.BYTE_LENGTH;
        if (!strategyId.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyIdField.BYTE_LENGTH;
        if (!eQuoteAction.parse(data, cursor)) {
            return false;
        }
        cursor += EQuoteActionField.BYTE_LENGTH;
        if (!eQuoteType.parse(data, cursor)) {
            return false;
        }
        cursor += EQuoteTypeField.BYTE_LENGTH;
        if (!complexEventId.parse(data, cursor)) {
            return false;
        }
        cursor += ComplexEventIdField.BYTE_LENGTH;
        if (!targetMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += TargetMessageIdField.BYTE_LENGTH;
        if (!netPrice.parse(data, cursor)) {
            return false;
        }
        cursor += NetPriceField.BYTE_LENGTH;
        if (!size.parse(data, cursor)) {
            return false;
        }
        cursor += SizeField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!stockSellShortIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += StockSellShortIndicatorField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clientMessageId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = clientSendTime.encode(data, cursor);
        cursor = strategyId.encode(data, cursor);
        cursor = eQuoteAction.encode(data, cursor);
        cursor = eQuoteType.encode(data, cursor);
        cursor = complexEventId.encode(data, cursor);
        cursor = targetMessageId.encode(data, cursor);
        cursor = netPrice.encode(data, cursor);
        cursor = size.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = stockSellShortIndicator.encode(data, cursor);
        if (buffer != null && buffer.length >= 59) {
            System.arraycopy(buffer, 44, data, cursor, 15); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 15, (byte) 0); // padding
        }
        cursor += 15;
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
            case "ClientMessageId" -> Optional.of(clientMessageId);
            case "Mpid" -> Optional.of(mpid);
            case "ClientSendTime" -> Optional.of(clientSendTime);
            case "StrategyId" -> Optional.of(strategyId);
            case "EQuoteAction" -> Optional.of(eQuoteAction);
            case "EQuoteType" -> Optional.of(eQuoteType);
            case "ComplexEventId" -> Optional.of(complexEventId);
            case "TargetMessageId" -> Optional.of(targetMessageId);
            case "NetPrice" -> Optional.of(netPrice);
            case "Size" -> Optional.of(size);
            case "Side" -> Optional.of(side);
            case "StockSellShortIndicator" -> Optional.of(stockSellShortIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ComplexEnhancedQuoteEQuoteMessage message)) {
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
        if (!(other instanceof ComplexEnhancedQuoteEQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
