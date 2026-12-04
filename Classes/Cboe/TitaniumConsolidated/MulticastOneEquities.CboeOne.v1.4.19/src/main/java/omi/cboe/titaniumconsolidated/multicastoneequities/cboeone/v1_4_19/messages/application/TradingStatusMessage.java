package omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.fields.MarketCenterField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.fields.RegShoActionField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.fields.SymbolField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.fields.TimestampField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.fields.TradingStatusField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.types.Field;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.types.Message;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.types.PrintOptions;

/**
 * Represents the TradingStatusMessage message from the MulticastOneEquities protocol.
 *
 * <p>The Trading Status message is used to indicate the current trading status of a security on a Cboe exchange.</p>
 */
public final class TradingStatusMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * Timestamp of when the Market Status changed for the specified Market Center. Encoded as the number of nanoseconds since epoch.
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Symbol right padded with spaces.
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * * = All Cboe Markets for this feed Y=BYX Z=BZX A=EDGA X=EDGX
     */
    private final MarketCenterField marketCenter = new MarketCenterField();

    /**
     * A=Accepting Orders for Queuing E=Early Trading (BYX, BZX, and EDGA only) (Effective 02/01/27) H=Halted L=Late / Post-Market Trading (Effective 02/01/27) O=Overnight Trading (EDGX only) (Effective 02/01/27) P=Pre-Market Trading(Effective 02/01/27) Q=Quote-Only (Cboe listings) S=Exchange Specific Suspension T=Trading(Effective 02/01/27, Regular Trading Hours)
     */
    private final TradingStatusField tradingStatus = new TradingStatusField();

    /**
     * 0=No price test in effect 1=Reg SHO price test restriction in effect
     */
    private final RegShoActionField regShoAction = new RegShoActionField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, symbol, marketCenter, tradingStatus, regShoAction);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Timestamp of when the Market Status changed for the specified Market Center. Encoded as the number of nanoseconds since epoch.
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Symbol right padded with spaces.
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * * = All Cboe Markets for this feed Y=BYX Z=BZX A=EDGA X=EDGX
     *
     * @return the MarketCenter field
     */
    public MarketCenterField marketCenter() {
        return marketCenter;
    }

    /**
     * A=Accepting Orders for Queuing E=Early Trading (BYX, BZX, and EDGA only) (Effective 02/01/27) H=Halted L=Late / Post-Market Trading (Effective 02/01/27) O=Overnight Trading (EDGX only) (Effective 02/01/27) P=Pre-Market Trading(Effective 02/01/27) Q=Quote-Only (Cboe listings) S=Exchange Specific Suspension T=Trading(Effective 02/01/27, Regular Trading Hours)
     *
     * @return the TradingStatus field
     */
    public TradingStatusField tradingStatus() {
        return tradingStatus;
    }

    /**
     * 0=No price test in effect 1=Reg SHO price test restriction in effect
     *
     * @return the RegShoAction field
     */
    public RegShoActionField regShoAction() {
        return regShoAction;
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
        return Optional.ofNullable(timestampField.value());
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!marketCenter.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCenterField.BYTE_LENGTH;
        if (!tradingStatus.parse(data, cursor)) {
            return false;
        }
        cursor += TradingStatusField.BYTE_LENGTH;
        return regShoAction.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = marketCenter.encode(data, cursor);
        cursor = tradingStatus.encode(data, cursor);
        cursor = regShoAction.encode(data, cursor);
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
            case "Timestamp" -> Optional.of(timestampField);
            case "Symbol" -> Optional.of(symbol);
            case "MarketCenter" -> Optional.of(marketCenter);
            case "TradingStatus" -> Optional.of(tradingStatus);
            case "RegShoAction" -> Optional.of(regShoAction);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradingStatusMessage message)) {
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
        if (!(other instanceof TradingStatusMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
