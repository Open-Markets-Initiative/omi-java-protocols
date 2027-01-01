package omi.euronext.optiq.marketdatagateway.sbe.v6_71.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.BookStateField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.ChangeTypeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.EventTimeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.InstrumentStateField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.OrderEntryQualifierField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.PhaseQualifierField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.PriceLimitsField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.QuoteSpreadMultiplierField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.ScheduledEventField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.ScheduledEventTimeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.SessionField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.StatusReasonField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.SymbolIndexField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.TradingPeriodOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.TradingPhaseField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.fields.TradingSideField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.types.Field;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.types.GroupEntry;
import omi.euronext.optiq.marketdatagateway.sbe.v6_71.types.PrintOptions;

/**
 * One entry of the MarketStatesGroup repeating group.
 *
 * <p>MarketStates</p>
 */
public final class MarketStatesGroupEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * The width of this entry's fixed part, which its block length states on the wire.
     */
    public static final int ROOT_BYTE_LENGTH = 34;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MarketStatesGroup";

    /**
     * changeType
     */
    private final ChangeTypeField changeType = new ChangeTypeField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * eventTime
     */
    private final EventTimeField eventTime = new EventTimeField();

    /**
     * bookState
     */
    private final BookStateField bookState = new BookStateField();

    /**
     * statusReason
     */
    private final StatusReasonField statusReason = new StatusReasonField();

    /**
     * PhaseQualifier_set bit set
     */
    private final PhaseQualifierField phaseQualifier = new PhaseQualifierField();

    /**
     * tradingPeriod
     */
    private final TradingPeriodOptionalField tradingPeriodOptional = new TradingPeriodOptionalField();

    /**
     * tradingSide
     */
    private final TradingSideField tradingSide = new TradingSideField();

    /**
     * priceLimits
     */
    private final PriceLimitsField priceLimits = new PriceLimitsField();

    /**
     * quoteSpreadMultiplier
     */
    private final QuoteSpreadMultiplierField quoteSpreadMultiplier = new QuoteSpreadMultiplierField();

    /**
     * orderEntryQualifier
     */
    private final OrderEntryQualifierField orderEntryQualifier = new OrderEntryQualifierField();

    /**
     * session
     */
    private final SessionField session = new SessionField();

    /**
     * scheduledEvent
     */
    private final ScheduledEventField scheduledEvent = new ScheduledEventField();

    /**
     * scheduledEventTime
     */
    private final ScheduledEventTimeField scheduledEventTime = new ScheduledEventTimeField();

    /**
     * instrumentState
     */
    private final InstrumentStateField instrumentState = new InstrumentStateField();

    /**
     * tradingPhase
     */
    private final TradingPhaseField tradingPhase = new TradingPhaseField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(changeType, symbolIndex, eventTime, bookState, statusReason, phaseQualifier, tradingPeriodOptional, tradingSide, priceLimits, quoteSpreadMultiplier, orderEntryQualifier, session, scheduledEvent, scheduledEventTime, instrumentState, tradingPhase);

    private byte[] buffer;

    private boolean decoded;

    /**
     * changeType
     *
     * @return the ChangeType field
     */
    public ChangeTypeField changeType() {
        return changeType;
    }

    /**
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * eventTime
     *
     * @return the EventTime field
     */
    public EventTimeField eventTime() {
        return eventTime;
    }

    /**
     * bookState
     *
     * @return the BookState field
     */
    public BookStateField bookState() {
        return bookState;
    }

    /**
     * statusReason
     *
     * @return the StatusReason field
     */
    public StatusReasonField statusReason() {
        return statusReason;
    }

    /**
     * PhaseQualifier_set bit set
     *
     * @return the PhaseQualifier field
     */
    public PhaseQualifierField phaseQualifier() {
        return phaseQualifier;
    }

    /**
     * tradingPeriod
     *
     * @return the TradingPeriodOptional field
     */
    public TradingPeriodOptionalField tradingPeriodOptional() {
        return tradingPeriodOptional;
    }

    /**
     * tradingSide
     *
     * @return the TradingSide field
     */
    public TradingSideField tradingSide() {
        return tradingSide;
    }

    /**
     * priceLimits
     *
     * @return the PriceLimits field
     */
    public PriceLimitsField priceLimits() {
        return priceLimits;
    }

    /**
     * quoteSpreadMultiplier
     *
     * @return the QuoteSpreadMultiplier field
     */
    public QuoteSpreadMultiplierField quoteSpreadMultiplier() {
        return quoteSpreadMultiplier;
    }

    /**
     * orderEntryQualifier
     *
     * @return the OrderEntryQualifier field
     */
    public OrderEntryQualifierField orderEntryQualifier() {
        return orderEntryQualifier;
    }

    /**
     * session
     *
     * @return the Session field
     */
    public SessionField session() {
        return session;
    }

    /**
     * scheduledEvent
     *
     * @return the ScheduledEvent field
     */
    public ScheduledEventField scheduledEvent() {
        return scheduledEvent;
    }

    /**
     * scheduledEventTime
     *
     * @return the ScheduledEventTime field
     */
    public ScheduledEventTimeField scheduledEventTime() {
        return scheduledEventTime;
    }

    /**
     * instrumentState
     *
     * @return the InstrumentState field
     */
    public InstrumentStateField instrumentState() {
        return instrumentState;
    }

    /**
     * tradingPhase
     *
     * @return the TradingPhase field
     */
    public TradingPhaseField tradingPhase() {
        return tradingPhase;
    }

    private int wireBlock = ROOT_BYTE_LENGTH;

    private byte[] blockTrailer = new byte[0];

    /**
     * Sets the width the wire gives this entry's fixed part, as the list holding it states.
     *
     * @param wireBlock the width in bytes
     */
    public void wireBlock(int wireBlock) {
        this.wireBlock = wireBlock;
    }

    /**
     * Returns the bytes of this entry's known fields that lie wholly inside its block.
     *
     * @return the width in bytes; a field past it is absent
     */
    public int knownBytes() {
        if (wireBlock >= 34) {
            return 34;
        }
        if (wireBlock >= 33) {
            return 33;
        }
        if (wireBlock >= 32) {
            return 32;
        }
        if (wireBlock >= 24) {
            return 24;
        }
        if (wireBlock >= 23) {
            return 23;
        }
        if (wireBlock >= 22) {
            return 22;
        }
        if (wireBlock >= 21) {
            return 21;
        }
        if (wireBlock >= 20) {
            return 20;
        }
        if (wireBlock >= 19) {
            return 19;
        }
        if (wireBlock >= 18) {
            return 18;
        }
        if (wireBlock >= 17) {
            return 17;
        }
        if (wireBlock >= 15) {
            return 15;
        }
        if (wireBlock >= 14) {
            return 14;
        }
        if (wireBlock >= 13) {
            return 13;
        }
        if (wireBlock >= 5) {
            return 5;
        }
        if (wireBlock >= 1) {
            return 1;
        }
        return 0;
    }

    /**
     * Returns what this entry's block held past the fields this class knows.
     *
     * @return a copy of those bytes, empty when the block held no more
     */
    public byte[] blockTrailer() {
        return blockTrailer.clone();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH - ROOT_BYTE_LENGTH + wireBlock;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        return parseBlock(data, offset, end, ROOT_BYTE_LENGTH);
    }

    /**
     * Decodes this entry given the width the wire states for its fixed part.
     *
     * @param data   the buffer to decode from
     * @param offset the index of this entry's first byte
     * @param end    the index just past the last byte this entry may read
     * @param block  the width of the fixed part
     * @return true when every field inside the block, and what follows it, decoded
     */
    public boolean parseBlock(byte[] data, int offset, int end, int block) {
        clear();
        this.wireBlock = block;
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH - ROOT_BYTE_LENGTH + wireBlock) {
            return false;
        }

        int cursor = offset;
        int known = knownBytes();
        if (known >= 1) {
            if (!changeType.parse(data, cursor)) {
                return false;
            }
            cursor += ChangeTypeField.BYTE_LENGTH;
        }
        if (known >= 5) {
            if (!symbolIndex.parse(data, cursor)) {
                return false;
            }
            cursor += SymbolIndexField.BYTE_LENGTH;
        }
        if (known >= 13) {
            if (!eventTime.parse(data, cursor)) {
                return false;
            }
            cursor += EventTimeField.BYTE_LENGTH;
        }
        if (known >= 14) {
            if (!bookState.parse(data, cursor)) {
                return false;
            }
            cursor += BookStateField.BYTE_LENGTH;
        }
        if (known >= 15) {
            if (!statusReason.parse(data, cursor)) {
                return false;
            }
            cursor += StatusReasonField.BYTE_LENGTH;
        }
        if (known >= 17) {
            if (!phaseQualifier.parse(data, cursor)) {
                return false;
            }
            cursor += PhaseQualifierField.BYTE_LENGTH;
        }
        if (known >= 18) {
            if (!tradingPeriodOptional.parse(data, cursor)) {
                return false;
            }
            cursor += TradingPeriodOptionalField.BYTE_LENGTH;
        }
        if (known >= 19) {
            if (!tradingSide.parse(data, cursor)) {
                return false;
            }
            cursor += TradingSideField.BYTE_LENGTH;
        }
        if (known >= 20) {
            if (!priceLimits.parse(data, cursor)) {
                return false;
            }
            cursor += PriceLimitsField.BYTE_LENGTH;
        }
        if (known >= 21) {
            if (!quoteSpreadMultiplier.parse(data, cursor)) {
                return false;
            }
            cursor += QuoteSpreadMultiplierField.BYTE_LENGTH;
        }
        if (known >= 22) {
            if (!orderEntryQualifier.parse(data, cursor)) {
                return false;
            }
            cursor += OrderEntryQualifierField.BYTE_LENGTH;
        }
        if (known >= 23) {
            if (!session.parse(data, cursor)) {
                return false;
            }
            cursor += SessionField.BYTE_LENGTH;
        }
        if (known >= 24) {
            if (!scheduledEvent.parse(data, cursor)) {
                return false;
            }
            cursor += ScheduledEventField.BYTE_LENGTH;
        }
        if (known >= 32) {
            if (!scheduledEventTime.parse(data, cursor)) {
                return false;
            }
            cursor += ScheduledEventTimeField.BYTE_LENGTH;
        }
        if (known >= 33) {
            if (!instrumentState.parse(data, cursor)) {
                return false;
            }
            cursor += InstrumentStateField.BYTE_LENGTH;
        }
        if (known >= 34) {
            if (!tradingPhase.parse(data, cursor)) {
                return false;
            }
            cursor += TradingPhaseField.BYTE_LENGTH;
        }
        if (wireBlock > known) {
            this.blockTrailer = Arrays.copyOfRange(data, offset + known, offset + wireBlock);
        }
        cursor = offset + wireBlock;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        int known = knownBytes();
        if (known >= 1) {
            cursor = changeType.encode(data, cursor);
        }
        if (known >= 5) {
            cursor = symbolIndex.encode(data, cursor);
        }
        if (known >= 13) {
            cursor = eventTime.encode(data, cursor);
        }
        if (known >= 14) {
            cursor = bookState.encode(data, cursor);
        }
        if (known >= 15) {
            cursor = statusReason.encode(data, cursor);
        }
        if (known >= 17) {
            cursor = phaseQualifier.encode(data, cursor);
        }
        if (known >= 18) {
            cursor = tradingPeriodOptional.encode(data, cursor);
        }
        if (known >= 19) {
            cursor = tradingSide.encode(data, cursor);
        }
        if (known >= 20) {
            cursor = priceLimits.encode(data, cursor);
        }
        if (known >= 21) {
            cursor = quoteSpreadMultiplier.encode(data, cursor);
        }
        if (known >= 22) {
            cursor = orderEntryQualifier.encode(data, cursor);
        }
        if (known >= 23) {
            cursor = session.encode(data, cursor);
        }
        if (known >= 24) {
            cursor = scheduledEvent.encode(data, cursor);
        }
        if (known >= 32) {
            cursor = scheduledEventTime.encode(data, cursor);
        }
        if (known >= 33) {
            cursor = instrumentState.encode(data, cursor);
        }
        if (known >= 34) {
            cursor = tradingPhase.encode(data, cursor);
        }
        int kept = Math.min(blockTrailer.length, wireBlock - known);
        System.arraycopy(blockTrailer, 0, data, offset + known, kept);
        Arrays.fill(data, offset + known + kept, offset + wireBlock, (byte) 0);
        cursor = offset + wireBlock;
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
        this.blockTrailer = new byte[0];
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
            if ((!decoded || field.hasValue()) && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if ((!decoded || field.hasValue()) && !field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "ChangeType" -> Optional.of(changeType);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "EventTime" -> Optional.of(eventTime);
            case "BookState" -> Optional.of(bookState);
            case "StatusReason" -> Optional.of(statusReason);
            case "PhaseQualifier" -> Optional.of(phaseQualifier);
            case "TradingPeriodOptional" -> Optional.of(tradingPeriodOptional);
            case "TradingSide" -> Optional.of(tradingSide);
            case "PriceLimits" -> Optional.of(priceLimits);
            case "QuoteSpreadMultiplier" -> Optional.of(quoteSpreadMultiplier);
            case "OrderEntryQualifier" -> Optional.of(orderEntryQualifier);
            case "Session" -> Optional.of(session);
            case "ScheduledEvent" -> Optional.of(scheduledEvent);
            case "ScheduledEventTime" -> Optional.of(scheduledEventTime);
            case "InstrumentState" -> Optional.of(instrumentState);
            case "TradingPhase" -> Optional.of(tradingPhase);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MarketStatesGroupEntry message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof MarketStatesGroupEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
