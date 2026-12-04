package omi.blueoceanats.blueequities.memo.sbe.v1_13.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.ClordidField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.CumQtyField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.DisplayQtyField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.ExecIdField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.LeavesQtyField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.LinkIdOptionalField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.LocateBrokerOptionalField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.LocateReqdField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.OrdStatusField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.OrdTypeField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.OrderIdField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.OrderQtyField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.OrigclordidOptionalField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.PriceField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.SendingTimeField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.SideField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.SymbolField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.SymbolSfxField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.fields.TransactTimeField;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.structs.PartiesGroups;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.types.Field;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.types.Message;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.types.PrintOptions;

/**
 * Represents the ExecutionReportReplacedMessage message from the Memo protocol.
 *
 * <p>Unsolicited event on an order successfully replaced; the original order is fully cancelled and replaced by the stated replacement on receipt</p>
 */
public final class ExecutionReportReplacedMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u000E';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 114;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report Replaced Message";

    /**
     * The time the message was sent, nanoseconds since the unix epoch
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * Order Id as assigned by the exchange
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Unique identifier of the order as assigned by the client, unique within a single trading day
     */
    private final ClordidField clordid = new ClordidField();

    /**
     * The ClOrdID of the previous order, not the initial order of the day
     */
    private final OrigclordidOptionalField origclordidOptional = new OrigclordidOptionalField();

    /**
     * Unique identifier of the execution message as assigned by the exchange, unique within a single trading day
     */
    private final ExecIdField execId = new ExecIdField();

    /**
     * Cms symbol tradable instrument
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Cms symbol suffix, additional information about the security such as preferred or warrants
     */
    private final SymbolSfxField symbolSfx = new SymbolSfxField();

    /**
     * Side of order
     */
    private final SideField side = new SideField();

    /**
     * Quantity ordered, the number of shares; may not exceed 1MM shares or 30MM notional
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * Type of the order
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * Price per unit of quantity, per share, a signed mantissa scaled by a constant exponent of -6
     */
    private final PriceField price = new PriceField();

    /**
     * Quantity of the order to be displayed
     */
    private final DisplayQtyField displayQty = new DisplayQtyField();

    /**
     * Required on Short Sell and Short Sell Exempt orders; the only acceptable value N indicates the member has secured the required locate
     */
    private final LocateReqdField locateReqd = new LocateReqdField();

    /**
     * The status of the order
     */
    private final OrdStatusField ordStatus = new OrdStatusField();

    /**
     * Quantity open for further execution
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * Total quantity filled
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * The time at which the transaction occurred, nanoseconds since the unix epoch
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * A link identifier clients assign for their own order tracking
     */
    private final LinkIdOptionalField linkIdOptional = new LinkIdOptionalField();

    /**
     * For a short sell order, the broker Mpid the member borrows shares from; a port may be configured to require it
     */
    private final LocateBrokerOptionalField locateBrokerOptional = new LocateBrokerOptionalField();

    /**
     * The parties associated with the order, a repeating group of party identifiers
     */
    private final PartiesGroups partiesGroups = new PartiesGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sendingTime, orderId, clordid, origclordidOptional, execId, symbol, symbolSfx, side, orderQty, ordType, price, displayQty, locateReqd, ordStatus, leavesQty, cumQty, transactTime, linkIdOptional, locateBrokerOptional);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The time the message was sent, nanoseconds since the unix epoch
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    /**
     * Order Id as assigned by the exchange
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Unique identifier of the order as assigned by the client, unique within a single trading day
     *
     * @return the Clordid field
     */
    public ClordidField clordid() {
        return clordid;
    }

    /**
     * The ClOrdID of the previous order, not the initial order of the day
     *
     * @return the OrigclordidOptional field
     */
    public OrigclordidOptionalField origclordidOptional() {
        return origclordidOptional;
    }

    /**
     * Unique identifier of the execution message as assigned by the exchange, unique within a single trading day
     *
     * @return the ExecId field
     */
    public ExecIdField execId() {
        return execId;
    }

    /**
     * Cms symbol tradable instrument
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Cms symbol suffix, additional information about the security such as preferred or warrants
     *
     * @return the SymbolSfx field
     */
    public SymbolSfxField symbolSfx() {
        return symbolSfx;
    }

    /**
     * Side of order
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Quantity ordered, the number of shares; may not exceed 1MM shares or 30MM notional
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * Type of the order
     *
     * @return the OrdType field
     */
    public OrdTypeField ordType() {
        return ordType;
    }

    /**
     * Price per unit of quantity, per share, a signed mantissa scaled by a constant exponent of -6
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Quantity of the order to be displayed
     *
     * @return the DisplayQty field
     */
    public DisplayQtyField displayQty() {
        return displayQty;
    }

    /**
     * Required on Short Sell and Short Sell Exempt orders; the only acceptable value N indicates the member has secured the required locate
     *
     * @return the LocateReqd field
     */
    public LocateReqdField locateReqd() {
        return locateReqd;
    }

    /**
     * The status of the order
     *
     * @return the OrdStatus field
     */
    public OrdStatusField ordStatus() {
        return ordStatus;
    }

    /**
     * Quantity open for further execution
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * Total quantity filled
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
    }

    /**
     * The time at which the transaction occurred, nanoseconds since the unix epoch
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * A link identifier clients assign for their own order tracking
     *
     * @return the LinkIdOptional field
     */
    public LinkIdOptionalField linkIdOptional() {
        return linkIdOptional;
    }

    /**
     * For a short sell order, the broker Mpid the member borrows shares from; a port may be configured to require it
     *
     * @return the LocateBrokerOptional field
     */
    public LocateBrokerOptionalField locateBrokerOptional() {
        return locateBrokerOptional;
    }

    /**
     * The parties associated with the order, a repeating group of party identifiers
     *
     * @return the PartiesGroups record
     */
    public PartiesGroups partiesGroups() {
        return partiesGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + partiesGroups.byteLength() - PartiesGroups.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(sendingTime.value());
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
        if (!sendingTime.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!clordid.parse(data, cursor)) {
            return false;
        }
        cursor += ClordidField.BYTE_LENGTH;
        if (!origclordidOptional.parse(data, cursor)) {
            return false;
        }
        cursor += OrigclordidOptionalField.BYTE_LENGTH;
        if (!execId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecIdField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!symbolSfx.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolSfxField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!ordType.parse(data, cursor)) {
            return false;
        }
        cursor += OrdTypeField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!displayQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQtyField.BYTE_LENGTH;
        if (!locateReqd.parse(data, cursor)) {
            return false;
        }
        cursor += LocateReqdField.BYTE_LENGTH;
        if (!ordStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrdStatusField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!cumQty.parse(data, cursor)) {
            return false;
        }
        cursor += CumQtyField.BYTE_LENGTH;
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!linkIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LinkIdOptionalField.BYTE_LENGTH;
        if (!locateBrokerOptional.parse(data, cursor)) {
            return false;
        }
        cursor += LocateBrokerOptionalField.BYTE_LENGTH;
        if (!partiesGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += partiesGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = sendingTime.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = clordid.encode(data, cursor);
        cursor = origclordidOptional.encode(data, cursor);
        cursor = execId.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = symbolSfx.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = ordType.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = displayQty.encode(data, cursor);
        cursor = locateReqd.encode(data, cursor);
        cursor = ordStatus.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = cumQty.encode(data, cursor);
        cursor = transactTime.encode(data, cursor);
        cursor = linkIdOptional.encode(data, cursor);
        cursor = locateBrokerOptional.encode(data, cursor);
        cursor = partiesGroups.encode(data, cursor);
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
        partiesGroups.clear();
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
            if (!field.isRecognized()) {
                return false;
            }
        }
        return partiesGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!partiesGroups.isValid()) {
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
        if (!sendingTime.isDecoded()) {
            return Optional.of(sendingTime);
        }
        if (!orderId.isDecoded()) {
            return Optional.of(orderId);
        }
        if (!clordid.isDecoded()) {
            return Optional.of(clordid);
        }
        if (!origclordidOptional.isDecoded()) {
            return Optional.of(origclordidOptional);
        }
        if (!execId.isDecoded()) {
            return Optional.of(execId);
        }
        if (!symbol.isDecoded()) {
            return Optional.of(symbol);
        }
        if (!symbolSfx.isDecoded()) {
            return Optional.of(symbolSfx);
        }
        if (!side.isDecoded()) {
            return Optional.of(side);
        }
        if (!orderQty.isDecoded()) {
            return Optional.of(orderQty);
        }
        if (!ordType.isDecoded()) {
            return Optional.of(ordType);
        }
        if (!price.isDecoded()) {
            return Optional.of(price);
        }
        if (!displayQty.isDecoded()) {
            return Optional.of(displayQty);
        }
        if (!locateReqd.isDecoded()) {
            return Optional.of(locateReqd);
        }
        if (!ordStatus.isDecoded()) {
            return Optional.of(ordStatus);
        }
        if (!leavesQty.isDecoded()) {
            return Optional.of(leavesQty);
        }
        if (!cumQty.isDecoded()) {
            return Optional.of(cumQty);
        }
        if (!transactTime.isDecoded()) {
            return Optional.of(transactTime);
        }
        if (!linkIdOptional.isDecoded()) {
            return Optional.of(linkIdOptional);
        }
        if (!locateBrokerOptional.isDecoded()) {
            return Optional.of(locateBrokerOptional);
        }
        if (!partiesGroups.isDecoded()) {
            return partiesGroups.failedAt();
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
            case "SendingTime" -> Optional.of(sendingTime);
            case "OrderId" -> Optional.of(orderId);
            case "Clordid" -> Optional.of(clordid);
            case "OrigclordidOptional" -> Optional.of(origclordidOptional);
            case "ExecId" -> Optional.of(execId);
            case "Symbol" -> Optional.of(symbol);
            case "SymbolSfx" -> Optional.of(symbolSfx);
            case "Side" -> Optional.of(side);
            case "OrderQty" -> Optional.of(orderQty);
            case "OrdType" -> Optional.of(ordType);
            case "Price" -> Optional.of(price);
            case "DisplayQty" -> Optional.of(displayQty);
            case "LocateReqd" -> Optional.of(locateReqd);
            case "OrdStatus" -> Optional.of(ordStatus);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "CumQty" -> Optional.of(cumQty);
            case "TransactTime" -> Optional.of(transactTime);
            case "LinkIdOptional" -> Optional.of(linkIdOptional);
            case "LocateBrokerOptional" -> Optional.of(locateBrokerOptional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExecutionReportReplacedMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(partiesGroups.diffFields(message.partiesGroups));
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
            partiesGroups.toFormattedString(builder, options);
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
        partiesGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof ExecutionReportReplacedMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && partiesGroups.equals(message.partiesGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, partiesGroups);
    }
}
