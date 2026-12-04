package omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.fields.ExecutedQuantityField;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.fields.MatchIdField;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.fields.NanosecondsField;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.fields.OccurredAtCrossField;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.fields.OrderBookIdField;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.fields.OrderIdField;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.fields.ParticipantIdCounterpartyField;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.fields.ParticipantIdOwnerField;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.fields.PrintableField;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.fields.SideField;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.fields.TradePriceField;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Field;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Message;
import omi.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.PrintOptions;

/**
 * Represents the OrderExecutedWithPriceMessage message from the DepthOfBook protocol.
 *
 * <p>Sent in the relatively rare event that an order on the book is executed in whole or in part with a price different than the initial display price. Combination orders on the book that execute are always represented by this message, with the Printable flag set to N</p>
 */
public final class OrderExecutedWithPriceMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'C';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 57;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Executed With Price Message";

    /**
     * Timestamp - Nanoseconds. Nanoseconds portion of the timestamp
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * The identifier assigned to the new order. NOTE: The number is only unique per Order book and side
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments
     */
    private final OrderBookIdField orderBookId = new OrderBookIdField();

    /**
     * The type of order. Values: B = buy order, S = sell order
     */
    private final SideField side = new SideField();

    /**
     * The quantity being executed
     */
    private final ExecutedQuantityField executedQuantity = new ExecutedQuantityField();

    /**
     * Assigned by the system to each match executed
     */
    private final MatchIdField matchId = new MatchIdField();

    /**
     * Participant ID, owner. NOTE: Will be set to blank (space) for anonymous markets
     */
    private final ParticipantIdOwnerField participantIdOwner = new ParticipantIdOwnerField();

    /**
     * Participant ID, counterparty. NOTE: Will be set to blank (space) for anonymous markets
     */
    private final ParticipantIdCounterpartyField participantIdCounterparty = new ParticipantIdCounterpartyField();

    /**
     * Trade price
     */
    private final TradePriceField tradePrice = new TradePriceField();

    /**
     * Values: Y = Yes, trade occurred at the cross. N = No, trade occurred at continuous market
     */
    private final OccurredAtCrossField occurredAtCross = new OccurredAtCrossField();

    /**
     * Indicates if the trade should be included in trade tickers and volume calculations. Values: N = non-printable, Y = printable
     */
    private final PrintableField printable = new PrintableField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, orderId, orderBookId, side, executedQuantity, matchId, participantIdOwner, participantIdCounterparty, tradePrice, occurredAtCross, printable);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Timestamp - Nanoseconds. Nanoseconds portion of the timestamp
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * The identifier assigned to the new order. NOTE: The number is only unique per Order book and side
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments
     *
     * @return the OrderBookId field
     */
    public OrderBookIdField orderBookId() {
        return orderBookId;
    }

    /**
     * The type of order. Values: B = buy order, S = sell order
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * The quantity being executed
     *
     * @return the ExecutedQuantity field
     */
    public ExecutedQuantityField executedQuantity() {
        return executedQuantity;
    }

    /**
     * Assigned by the system to each match executed
     *
     * @return the MatchId field
     */
    public MatchIdField matchId() {
        return matchId;
    }

    /**
     * Participant ID, owner. NOTE: Will be set to blank (space) for anonymous markets
     *
     * @return the ParticipantIdOwner field
     */
    public ParticipantIdOwnerField participantIdOwner() {
        return participantIdOwner;
    }

    /**
     * Participant ID, counterparty. NOTE: Will be set to blank (space) for anonymous markets
     *
     * @return the ParticipantIdCounterparty field
     */
    public ParticipantIdCounterpartyField participantIdCounterparty() {
        return participantIdCounterparty;
    }

    /**
     * Trade price
     *
     * @return the TradePrice field
     */
    public TradePriceField tradePrice() {
        return tradePrice;
    }

    /**
     * Values: Y = Yes, trade occurred at the cross. N = No, trade occurred at continuous market
     *
     * @return the OccurredAtCross field
     */
    public OccurredAtCrossField occurredAtCross() {
        return occurredAtCross;
    }

    /**
     * Indicates if the trade should be included in trade tickers and volume calculations. Values: N = non-printable, Y = printable
     *
     * @return the Printable field
     */
    public PrintableField printable() {
        return printable;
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
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!orderBookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderBookIdField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!executedQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutedQuantityField.BYTE_LENGTH;
        if (!matchId.parse(data, cursor)) {
            return false;
        }
        cursor += MatchIdField.BYTE_LENGTH;
        if (!participantIdOwner.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantIdOwnerField.BYTE_LENGTH;
        if (!participantIdCounterparty.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantIdCounterpartyField.BYTE_LENGTH;
        if (!tradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradePriceField.BYTE_LENGTH;
        if (!occurredAtCross.parse(data, cursor)) {
            return false;
        }
        cursor += OccurredAtCrossField.BYTE_LENGTH;
        return printable.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = orderBookId.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = executedQuantity.encode(data, cursor);
        cursor = matchId.encode(data, cursor);
        cursor = participantIdOwner.encode(data, cursor);
        cursor = participantIdCounterparty.encode(data, cursor);
        cursor = tradePrice.encode(data, cursor);
        cursor = occurredAtCross.encode(data, cursor);
        cursor = printable.encode(data, cursor);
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
            case "Nanoseconds" -> Optional.of(nanoseconds);
            case "OrderId" -> Optional.of(orderId);
            case "OrderBookId" -> Optional.of(orderBookId);
            case "Side" -> Optional.of(side);
            case "ExecutedQuantity" -> Optional.of(executedQuantity);
            case "MatchId" -> Optional.of(matchId);
            case "ParticipantIdOwner" -> Optional.of(participantIdOwner);
            case "ParticipantIdCounterparty" -> Optional.of(participantIdCounterparty);
            case "TradePrice" -> Optional.of(tradePrice);
            case "OccurredAtCross" -> Optional.of(occurredAtCross);
            case "Printable" -> Optional.of(printable);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderExecutedWithPriceMessage message)) {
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
        if (!(other instanceof OrderExecutedWithPriceMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
