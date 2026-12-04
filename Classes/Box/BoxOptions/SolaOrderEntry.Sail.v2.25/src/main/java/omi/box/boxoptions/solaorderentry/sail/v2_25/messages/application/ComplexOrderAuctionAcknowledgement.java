package omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AdditionalClientMemoField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AssignedPriceField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.AuctionIdOptionalField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.GroupField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.InstrumentOptionalField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.OrderIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.OriginalOrderIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.QuantityField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.StatusField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.TraderIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.VerbSideField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.structs.ClearingData;
import omi.box.boxoptions.solaorderentry.sail.v2_25.structs.OwnerData;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Field;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.PrintOptions;

/**
 * Represents the ComplexOrderAuctionAcknowledgement message from the SolaOrderEntry protocol.
 */
public final class ComplexOrderAuctionAcknowledgement implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 167;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Complex Order Auction Acknowledgement";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 163, 4 };

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     */
    private final GroupField group = new GroupField();

    /**
     * Instrument identification within a Group
     */
    private final InstrumentOptionalField instrumentOptional = new InstrumentOptionalField();

    /**
     * Identifies the trader 4 first characters: Firm Identifier 4 Last characters: Trader Identifier
     */
    private final TraderIdField traderId = new TraderIdField();

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Provides the Participant with the outcome reserved for the order that is the subject of the entry, modification, or cancellation. " ": Order put in the Order Book (having possibly been partially executed) A: Order cancelled by the trader or at the end of the exposition phase B: Order has been eliminated by the trading system due to invalid out of limits price D: The order is a 'Directed/Routed Order' and has been received by ExecutingParticipant E: The order has been eliminated by the trading system G: Cancelled By Supervisor I: Session Order has been cancelled when the Participant closes or loses his connection to the SOLA trading system J: Eliminated Due To Maximum Nb Triggers Limit Exceeded K: Eliminated Due To Trade Activity Limit Exceeded L: Order has been sent to the away exchange M: Cancelled by the BOX Market Operations Center (MOC) O: Eliminated Due To Drill Through Protection P: Order is being exposed R: Order is eliminated due to trading restriction T: Eliminated Due To Trade Limit Exceeded W: Cancel Pending X: Order executed in full (or partially and the remaining part could not be put in the Order Book) (Fill &amp; Kill) The guide states no width for this type. One character is inferred from the values it states, each of which is one character wide.
     */
    private final StatusField status = new StatusField();

    /**
     * Identifies an order/quote side B: Buy S: Sell
     */
    private final VerbSideField verbSide = new VerbSideField();

    /**
     * Number of contracts or shares
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Price assigned by the Trading System. Refer toPrice for format details.
     */
    private final AssignedPriceField assignedPrice = new AssignedPriceField();

    /**
     * First Order ID assigned to the order by the trading system
     */
    private final OriginalOrderIdField originalOrderId = new OriginalOrderIdField();

    /**
     * Identifies the number of an auction (Improvement Phase). It is a sequential number which is unique per Instrument and per Trading Day. Current Auction identifier if the trade occurred during an auction.
     */
    private final AuctionIdOptionalField auctionIdOptional = new AuctionIdOptionalField();

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     */
    private final AdditionalClientMemoField additionalClientMemo = new AdditionalClientMemoField();

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     */
    private final ClearingData clearingData = new ClearingData();

    /**
     * The guide states these fields once, as Owner Data, for every message that carries them.
     */
    private final OwnerData ownerData = new OwnerData();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(group), List.<Field>of(instrumentOptional), List.<Field>of(traderId), List.<Field>of(orderId), List.<Field>of(status), List.<Field>of(verbSide), List.<Field>of(quantity), List.<Field>of(assignedPrice), clearingData.fields(), ownerData.fields(), List.<Field>of(originalOrderId), List.<Field>of(auctionIdOptional), List.<Field>of(additionalClientMemo)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Instrument identification within a Group
     *
     * @return the InstrumentOptional field
     */
    public InstrumentOptionalField instrumentOptional() {
        return instrumentOptional;
    }

    /**
     * Identifies the trader 4 first characters: Firm Identifier 4 Last characters: Trader Identifier
     *
     * @return the TraderId field
     */
    public TraderIdField traderId() {
        return traderId;
    }

    /**
     * Identifies an order. Associated with Group ID and Instrument ID; it is the Order Key identifier
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Provides the Participant with the outcome reserved for the order that is the subject of the entry, modification, or cancellation. " ": Order put in the Order Book (having possibly been partially executed) A: Order cancelled by the trader or at the end of the exposition phase B: Order has been eliminated by the trading system due to invalid out of limits price D: The order is a 'Directed/Routed Order' and has been received by ExecutingParticipant E: The order has been eliminated by the trading system G: Cancelled By Supervisor I: Session Order has been cancelled when the Participant closes or loses his connection to the SOLA trading system J: Eliminated Due To Maximum Nb Triggers Limit Exceeded K: Eliminated Due To Trade Activity Limit Exceeded L: Order has been sent to the away exchange M: Cancelled by the BOX Market Operations Center (MOC) O: Eliminated Due To Drill Through Protection P: Order is being exposed R: Order is eliminated due to trading restriction T: Eliminated Due To Trade Limit Exceeded W: Cancel Pending X: Order executed in full (or partially and the remaining part could not be put in the Order Book) (Fill &amp; Kill) The guide states no width for this type. One character is inferred from the values it states, each of which is one character wide.
     *
     * @return the Status field
     */
    public StatusField status() {
        return status;
    }

    /**
     * Identifies an order/quote side B: Buy S: Sell
     *
     * @return the VerbSide field
     */
    public VerbSideField verbSide() {
        return verbSide;
    }

    /**
     * Number of contracts or shares
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Price assigned by the Trading System. Refer toPrice for format details.
     *
     * @return the AssignedPrice field
     */
    public AssignedPriceField assignedPrice() {
        return assignedPrice;
    }

    /**
     * First Order ID assigned to the order by the trading system
     *
     * @return the OriginalOrderId field
     */
    public OriginalOrderIdField originalOrderId() {
        return originalOrderId;
    }

    /**
     * Identifies the number of an auction (Improvement Phase). It is a sequential number which is unique per Instrument and per Trading Day. Current Auction identifier if the trade occurred during an auction.
     *
     * @return the AuctionIdOptional field
     */
    public AuctionIdOptionalField auctionIdOptional() {
        return auctionIdOptional;
    }

    /**
     * Free format text string can be used to transmit additional information for processing. Left justified, right blank filled Format rules: None of the following ascii characters: ‘%’ (percent sign), ‘,’ (comma), ‘;’ (semi-colon), ‘#’ (pound sign), ‘ “ ’ (double-quote) and ‘|’ (pipe) ASCII characters in the decimal code ranges between 0 and 31 and 127 and up are not permitted.
     *
     * @return the AdditionalClientMemo field
     */
    public AdditionalClientMemoField additionalClientMemo() {
        return additionalClientMemo;
    }

    /**
     * The guide states these fields once, as Clearing Data, for every message that carries them.
     *
     * @return the ClearingData record
     */
    public ClearingData clearingData() {
        return clearingData;
    }

    /**
     * The guide states these fields once, as Owner Data, for every message that carries them.
     *
     * @return the OwnerData record
     */
    public OwnerData ownerData() {
        return ownerData;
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
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!instrumentOptional.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentOptionalField.BYTE_LENGTH;
        if (!traderId.parse(data, cursor)) {
            return false;
        }
        cursor += TraderIdField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!status.parse(data, cursor)) {
            return false;
        }
        cursor += StatusField.BYTE_LENGTH;
        if (!verbSide.parse(data, cursor)) {
            return false;
        }
        cursor += VerbSideField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!assignedPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AssignedPriceField.BYTE_LENGTH;
        if (!clearingData.parseFrom(data, cursor, end - 105)) {
            return false;
        }
        cursor += clearingData.byteLength();
        if (!ownerData.parseFrom(data, cursor, end - 34)) {
            return false;
        }
        cursor += ownerData.byteLength();
        if (!originalOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalOrderIdField.BYTE_LENGTH;
        if (!auctionIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionIdOptionalField.BYTE_LENGTH;
        if (!additionalClientMemo.parse(data, cursor)) {
            return false;
        }
        cursor += AdditionalClientMemoField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = group.encode(data, cursor);
        cursor = instrumentOptional.encode(data, cursor);
        cursor = traderId.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = status.encode(data, cursor);
        cursor = verbSide.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = assignedPrice.encode(data, cursor);
        cursor = clearingData.encode(data, cursor);
        cursor = ownerData.encode(data, cursor);
        cursor = originalOrderId.encode(data, cursor);
        cursor = auctionIdOptional.encode(data, cursor);
        cursor = additionalClientMemo.encode(data, cursor);
        if (buffer != null && buffer.length >= 167) {
            System.arraycopy(buffer, 163, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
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
        clearingData.clear();
        ownerData.clear();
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
            case "Group" -> Optional.of(group);
            case "InstrumentOptional" -> Optional.of(instrumentOptional);
            case "TraderId" -> Optional.of(traderId);
            case "OrderId" -> Optional.of(orderId);
            case "Status" -> Optional.of(status);
            case "VerbSide" -> Optional.of(verbSide);
            case "Quantity" -> Optional.of(quantity);
            case "AssignedPrice" -> Optional.of(assignedPrice);
            case "OriginalOrderId" -> Optional.of(originalOrderId);
            case "AuctionIdOptional" -> Optional.of(auctionIdOptional);
            case "AdditionalClientMemo" -> Optional.of(additionalClientMemo);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ComplexOrderAuctionAcknowledgement message)) {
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
        if (!(other instanceof ComplexOrderAuctionAcknowledgement message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
