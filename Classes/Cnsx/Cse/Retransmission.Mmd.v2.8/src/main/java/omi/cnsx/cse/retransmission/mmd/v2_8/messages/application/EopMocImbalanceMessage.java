package omi.cnsx.cse.retransmission.mmd.v2_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.ExchangeTimestampField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.MocAndLocOnlyImbalanceSideField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.MocAndLocOnlyImbalanceVolumeField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.MocImbalanceReferencePriceField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.SymbolField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.SystemEventField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.TimeOffsetField;
import omi.cnsx.cse.retransmission.mmd.v2_8.types.Field;
import omi.cnsx.cse.retransmission.mmd.v2_8.types.Message;
import omi.cnsx.cse.retransmission.mmd.v2_8.types.PrintOptions;

/**
 * Represents the EopMocImbalanceMessage message from the Retransmission protocol.
 *
 * <p>The market-on-close imbalance during an Extended Offset Period, which affects only symbols in a Closing Delayed state. Transmitted once, after the MOC closing price calculation is complete.</p>
 */
public final class EopMocImbalanceMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'L';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Eop Moc Imbalance Message";

    /**
     * Nanoseconds since last Timestamp-Seconds message.
     */
    private final TimeOffsetField timeOffset = new TimeOffsetField();

    /**
     * The state of the symbol "E" Closing Delayed.
     */
    private final SystemEventField systemEvent = new SystemEventField();

    /**
     * Symbol.
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * The MOC Reference Price (MRP).
     */
    private final MocImbalanceReferencePriceField mocImbalanceReferencePrice = new MocImbalanceReferencePriceField();

    /**
     * Marker to indicate which side has a Volume Imbalance for Market-on-Close (MOC).
     */
    private final MocAndLocOnlyImbalanceSideField mocAndLocOnlyImbalanceSide = new MocAndLocOnlyImbalanceSideField();

    /**
     * Identifies the volume of shares of the Imbalance side of MOC.
     */
    private final MocAndLocOnlyImbalanceVolumeField mocAndLocOnlyImbalanceVolume = new MocAndLocOnlyImbalanceVolumeField();

    /**
     * Official exchange time. Milliseconds since EPOCH (Jan 1, 0:0:0, 1970).
     */
    private final ExchangeTimestampField exchangeTimestamp = new ExchangeTimestampField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timeOffset, systemEvent, symbol, mocImbalanceReferencePrice, mocAndLocOnlyImbalanceSide, mocAndLocOnlyImbalanceVolume, exchangeTimestamp);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the TimeOffset field
     */
    public TimeOffsetField timeOffset() {
        return timeOffset;
    }

    /**
     * The state of the symbol "E" Closing Delayed.
     *
     * @return the SystemEvent field
     */
    public SystemEventField systemEvent() {
        return systemEvent;
    }

    /**
     * Symbol.
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * The MOC Reference Price (MRP).
     *
     * @return the MocImbalanceReferencePrice field
     */
    public MocImbalanceReferencePriceField mocImbalanceReferencePrice() {
        return mocImbalanceReferencePrice;
    }

    /**
     * Marker to indicate which side has a Volume Imbalance for Market-on-Close (MOC).
     *
     * @return the MocAndLocOnlyImbalanceSide field
     */
    public MocAndLocOnlyImbalanceSideField mocAndLocOnlyImbalanceSide() {
        return mocAndLocOnlyImbalanceSide;
    }

    /**
     * Identifies the volume of shares of the Imbalance side of MOC.
     *
     * @return the MocAndLocOnlyImbalanceVolume field
     */
    public MocAndLocOnlyImbalanceVolumeField mocAndLocOnlyImbalanceVolume() {
        return mocAndLocOnlyImbalanceVolume;
    }

    /**
     * Official exchange time. Milliseconds since EPOCH (Jan 1, 0:0:0, 1970).
     *
     * @return the ExchangeTimestamp field
     */
    public ExchangeTimestampField exchangeTimestamp() {
        return exchangeTimestamp;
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
        if (!timeOffset.parse(data, cursor)) {
            return false;
        }
        cursor += TimeOffsetField.BYTE_LENGTH;
        if (!systemEvent.parse(data, cursor)) {
            return false;
        }
        cursor += SystemEventField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!mocImbalanceReferencePrice.parse(data, cursor)) {
            return false;
        }
        cursor += MocImbalanceReferencePriceField.BYTE_LENGTH;
        if (!mocAndLocOnlyImbalanceSide.parse(data, cursor)) {
            return false;
        }
        cursor += MocAndLocOnlyImbalanceSideField.BYTE_LENGTH;
        if (!mocAndLocOnlyImbalanceVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MocAndLocOnlyImbalanceVolumeField.BYTE_LENGTH;
        return exchangeTimestamp.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timeOffset.encode(data, cursor);
        cursor = systemEvent.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = mocImbalanceReferencePrice.encode(data, cursor);
        cursor = mocAndLocOnlyImbalanceSide.encode(data, cursor);
        cursor = mocAndLocOnlyImbalanceVolume.encode(data, cursor);
        cursor = exchangeTimestamp.encode(data, cursor);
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
            case "TimeOffset" -> Optional.of(timeOffset);
            case "SystemEvent" -> Optional.of(systemEvent);
            case "Symbol" -> Optional.of(symbol);
            case "MocImbalanceReferencePrice" -> Optional.of(mocImbalanceReferencePrice);
            case "MocAndLocOnlyImbalanceSide" -> Optional.of(mocAndLocOnlyImbalanceSide);
            case "MocAndLocOnlyImbalanceVolume" -> Optional.of(mocAndLocOnlyImbalanceVolume);
            case "ExchangeTimestamp" -> Optional.of(exchangeTimestamp);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof EopMocImbalanceMessage message)) {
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
        if (!(other instanceof EopMocImbalanceMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
