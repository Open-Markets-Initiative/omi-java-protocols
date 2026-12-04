package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.AuctionIdField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.BadgeField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.ContractsField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.CrossIdField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.InstrumentIdField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.LegIdField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.LegInstrumentIdField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.LegSideField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.LiquidityIndicatorField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.MatchIdField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.MessageIdField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.NanosecondsField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.NotificationTypeField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.Price6Field;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.PriceField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.SecondsField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.SideField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Field;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Message;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.PrintOptions;

/**
 * Represents the ComplexMsarLegNotificationMessage message from the Quoting protocol.
 *
 * <p>Leg-level information on the execution/out of an MSAR for a complex instrument. Precedes the corresponding Complex MSAR Notification. Sequenced.</p>
 */
public final class ComplexMsarLegNotificationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Complex Msar Leg Notification Message";

    /**
     * Seconds portion of the timestamp: whole seconds after midnight, US Eastern Time (0 to 86399)
     */
    private final SecondsField seconds = new SecondsField();

    /**
     * Nanoseconds portion of the timestamp (0 to 999999999)
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * Participant identifier
     */
    private final BadgeField badge = new BadgeField();

    /**
     * Simple Instrument ID
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Leg reference of the strategy involved in the execution: the index of the leg, starting at zero, in the Complex Instrument Directory message
     */
    private final LegIdField legId = new LegIdField();

    /**
     * Leg Instrument ID, 0 (zero) for stock leg
     */
    private final LegInstrumentIdField legInstrumentId = new LegInstrumentIdField();

    /**
     * E=Executed, C=Cancelled
     */
    private final NotificationTypeField notificationType = new NotificationTypeField();

    /**
     * Message ID. Binary data type: any combination of bits.
     */
    private final MessageIdField messageId = new MessageIdField();

    /**
     * The exchange assigned Auction ID as provided in the Auction Notification message if applicable.
     */
    private final AuctionIdField auctionId = new AuctionIdField();

    /**
     * Price at which to sweep
     */
    private final PriceField price = new PriceField();

    /**
     * B=Buy side sweep, S=Sell side sweep
     */
    private final SideField side = new SideField();

    /**
     * B=Buy side sweep (Leg), S=Sell side sweep (Leg)
     */
    private final LegSideField legSide = new LegSideField();

    /**
     * Volume of contracts to sweep
     */
    private final ContractsField contracts = new ContractsField();

    /**
     * Liquidity Indicator
     */
    private final LiquidityIndicatorField liquidityIndicator = new LiquidityIndicatorField();

    /**
     * Identifies the execution. Can be matched with the Cross Id in the Clearing Trade Interface (CTI) messages
     */
    private final CrossIdField crossId = new CrossIdField();

    /**
     * Identifies the component of an execution
     */
    private final MatchIdField matchId = new MatchIdField();

    /**
     * Execution Price (6.6 format)
     */
    private final Price6Field price6 = new Price6Field();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(seconds, nanoseconds, badge, instrumentId, legId, legInstrumentId, notificationType, messageId, auctionId, price, side, legSide, contracts, liquidityIndicator, crossId, matchId, price6);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Seconds portion of the timestamp: whole seconds after midnight, US Eastern Time (0 to 86399)
     *
     * @return the Seconds field
     */
    public SecondsField seconds() {
        return seconds;
    }

    /**
     * Nanoseconds portion of the timestamp (0 to 999999999)
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * Participant identifier
     *
     * @return the Badge field
     */
    public BadgeField badge() {
        return badge;
    }

    /**
     * Simple Instrument ID
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Leg reference of the strategy involved in the execution: the index of the leg, starting at zero, in the Complex Instrument Directory message
     *
     * @return the LegId field
     */
    public LegIdField legId() {
        return legId;
    }

    /**
     * Leg Instrument ID, 0 (zero) for stock leg
     *
     * @return the LegInstrumentId field
     */
    public LegInstrumentIdField legInstrumentId() {
        return legInstrumentId;
    }

    /**
     * E=Executed, C=Cancelled
     *
     * @return the NotificationType field
     */
    public NotificationTypeField notificationType() {
        return notificationType;
    }

    /**
     * Message ID. Binary data type: any combination of bits.
     *
     * @return the MessageId field
     */
    public MessageIdField messageId() {
        return messageId;
    }

    /**
     * The exchange assigned Auction ID as provided in the Auction Notification message if applicable.
     *
     * @return the AuctionId field
     */
    public AuctionIdField auctionId() {
        return auctionId;
    }

    /**
     * Price at which to sweep
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * B=Buy side sweep, S=Sell side sweep
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * B=Buy side sweep (Leg), S=Sell side sweep (Leg)
     *
     * @return the LegSide field
     */
    public LegSideField legSide() {
        return legSide;
    }

    /**
     * Volume of contracts to sweep
     *
     * @return the Contracts field
     */
    public ContractsField contracts() {
        return contracts;
    }

    /**
     * Liquidity Indicator
     *
     * @return the LiquidityIndicator field
     */
    public LiquidityIndicatorField liquidityIndicator() {
        return liquidityIndicator;
    }

    /**
     * Identifies the execution. Can be matched with the Cross Id in the Clearing Trade Interface (CTI) messages
     *
     * @return the CrossId field
     */
    public CrossIdField crossId() {
        return crossId;
    }

    /**
     * Identifies the component of an execution
     *
     * @return the MatchId field
     */
    public MatchIdField matchId() {
        return matchId;
    }

    /**
     * Execution Price (6.6 format)
     *
     * @return the Price6 field
     */
    public Price6Field price6() {
        return price6;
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
        if (!seconds.parse(data, cursor)) {
            return false;
        }
        cursor += SecondsField.BYTE_LENGTH;
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!badge.parse(data, cursor)) {
            return false;
        }
        cursor += BadgeField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!legId.parse(data, cursor)) {
            return false;
        }
        cursor += LegIdField.BYTE_LENGTH;
        if (!legInstrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += LegInstrumentIdField.BYTE_LENGTH;
        if (!notificationType.parse(data, cursor)) {
            return false;
        }
        cursor += NotificationTypeField.BYTE_LENGTH;
        if (!messageId.parse(data, cursor)) {
            return false;
        }
        cursor += MessageIdField.BYTE_LENGTH;
        if (!auctionId.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!legSide.parse(data, cursor)) {
            return false;
        }
        cursor += LegSideField.BYTE_LENGTH;
        if (!contracts.parse(data, cursor)) {
            return false;
        }
        cursor += ContractsField.BYTE_LENGTH;
        if (!liquidityIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityIndicatorField.BYTE_LENGTH;
        if (!crossId.parse(data, cursor)) {
            return false;
        }
        cursor += CrossIdField.BYTE_LENGTH;
        if (!matchId.parse(data, cursor)) {
            return false;
        }
        cursor += MatchIdField.BYTE_LENGTH;
        return price6.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = seconds.encode(data, cursor);
        cursor = nanoseconds.encode(data, cursor);
        cursor = badge.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = legId.encode(data, cursor);
        cursor = legInstrumentId.encode(data, cursor);
        cursor = notificationType.encode(data, cursor);
        cursor = messageId.encode(data, cursor);
        cursor = auctionId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = legSide.encode(data, cursor);
        cursor = contracts.encode(data, cursor);
        cursor = liquidityIndicator.encode(data, cursor);
        cursor = crossId.encode(data, cursor);
        cursor = matchId.encode(data, cursor);
        cursor = price6.encode(data, cursor);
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
            case "Seconds" -> Optional.of(seconds);
            case "Nanoseconds" -> Optional.of(nanoseconds);
            case "Badge" -> Optional.of(badge);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "LegId" -> Optional.of(legId);
            case "LegInstrumentId" -> Optional.of(legInstrumentId);
            case "NotificationType" -> Optional.of(notificationType);
            case "MessageId" -> Optional.of(messageId);
            case "AuctionId" -> Optional.of(auctionId);
            case "Price" -> Optional.of(price);
            case "Side" -> Optional.of(side);
            case "LegSide" -> Optional.of(legSide);
            case "Contracts" -> Optional.of(contracts);
            case "LiquidityIndicator" -> Optional.of(liquidityIndicator);
            case "CrossId" -> Optional.of(crossId);
            case "MatchId" -> Optional.of(matchId);
            case "Price6" -> Optional.of(price6);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ComplexMsarLegNotificationMessage message)) {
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
        if (!(other instanceof ComplexMsarLegNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
