package omi._24x._24xequities.memo.sbe.v1_13.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi._24x._24xequities.memo.sbe.v1_13.fields.ClordidField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.CumQtyField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.DisplayQtyField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.ExecIdField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.LeavesQtyField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.LinkIdOptionalField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.LocateBrokerOptionalField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.LocateReqdField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.OrdStatusField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.OrdTypeField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.OrderIdField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.OrderQtyField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.OrigclordidOptionalField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.PriceField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.SendingTimeField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.SideField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.SymbolField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.SymbolSfxField;
import omi._24x._24xequities.memo.sbe.v1_13.fields.TransactTimeField;
import omi._24x._24xequities.memo.sbe.v1_13.structs.PartiesGroups;
import omi._24x._24xequities.memo.sbe.v1_13.types.Field;
import omi._24x._24xequities.memo.sbe.v1_13.types.Message;
import omi._24x._24xequities.memo.sbe.v1_13.types.PrintOptions;

/**
 * Represents the ExecutionReportReplacedMessage message from the Memo protocol.
 *
 * <p>ExecutionReport_ReplacedMessage</p>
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
     * SendingTime
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * OrderID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * ClOrdID
     */
    private final ClordidField clordid = new ClordidField();

    /**
     * OrigClOrdID
     */
    private final OrigclordidOptionalField origclordidOptional = new OrigclordidOptionalField();

    /**
     * ExecID
     */
    private final ExecIdField execId = new ExecIdField();

    /**
     * Symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * SymbolSfx
     */
    private final SymbolSfxField symbolSfx = new SymbolSfxField();

    /**
     * Side
     */
    private final SideField side = new SideField();

    /**
     * OrderQty
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * OrdType
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * Price
     */
    private final PriceField price = new PriceField();

    /**
     * DisplayQty
     */
    private final DisplayQtyField displayQty = new DisplayQtyField();

    /**
     * LocateReqd
     */
    private final LocateReqdField locateReqd = new LocateReqdField();

    /**
     * OrdStatus
     */
    private final OrdStatusField ordStatus = new OrdStatusField();

    /**
     * LeavesQty
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * CumQty
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * TransactTime
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * LnkId
     */
    private final LinkIdOptionalField linkIdOptional = new LinkIdOptionalField();

    /**
     * LocateBroker
     */
    private final LocateBrokerOptionalField locateBrokerOptional = new LocateBrokerOptionalField();

    /**
     * Parties Block
     */
    private final PartiesGroups partiesGroups = new PartiesGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sendingTime, orderId, clordid, origclordidOptional, execId, symbol, symbolSfx, side, orderQty, ordType, price, displayQty, locateReqd, ordStatus, leavesQty, cumQty, transactTime, linkIdOptional, locateBrokerOptional);

    private byte[] buffer;

    private boolean decoded;

    /**
     * SendingTime
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    /**
     * OrderID
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * ClOrdID
     *
     * @return the Clordid field
     */
    public ClordidField clordid() {
        return clordid;
    }

    /**
     * OrigClOrdID
     *
     * @return the OrigclordidOptional field
     */
    public OrigclordidOptionalField origclordidOptional() {
        return origclordidOptional;
    }

    /**
     * ExecID
     *
     * @return the ExecId field
     */
    public ExecIdField execId() {
        return execId;
    }

    /**
     * Symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * SymbolSfx
     *
     * @return the SymbolSfx field
     */
    public SymbolSfxField symbolSfx() {
        return symbolSfx;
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
     * OrderQty
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * OrdType
     *
     * @return the OrdType field
     */
    public OrdTypeField ordType() {
        return ordType;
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
     * DisplayQty
     *
     * @return the DisplayQty field
     */
    public DisplayQtyField displayQty() {
        return displayQty;
    }

    /**
     * LocateReqd
     *
     * @return the LocateReqd field
     */
    public LocateReqdField locateReqd() {
        return locateReqd;
    }

    /**
     * OrdStatus
     *
     * @return the OrdStatus field
     */
    public OrdStatusField ordStatus() {
        return ordStatus;
    }

    /**
     * LeavesQty
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * CumQty
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
    }

    /**
     * TransactTime
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * LnkId
     *
     * @return the LinkIdOptional field
     */
    public LinkIdOptionalField linkIdOptional() {
        return linkIdOptional;
    }

    /**
     * LocateBroker
     *
     * @return the LocateBrokerOptional field
     */
    public LocateBrokerOptionalField locateBrokerOptional() {
        return locateBrokerOptional;
    }

    /**
     * Parties Block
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
