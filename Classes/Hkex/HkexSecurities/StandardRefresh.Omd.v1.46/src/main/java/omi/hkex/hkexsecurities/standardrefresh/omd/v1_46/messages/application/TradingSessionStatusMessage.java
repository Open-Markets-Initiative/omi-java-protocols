package omi.hkex.hkexsecurities.standardrefresh.omd.v1_46.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexsecurities.standardrefresh.omd.v1_46.fields.EndDateTimeField;
import omi.hkex.hkexsecurities.standardrefresh.omd.v1_46.fields.MarketCodeField;
import omi.hkex.hkexsecurities.standardrefresh.omd.v1_46.fields.StartDateTimeField;
import omi.hkex.hkexsecurities.standardrefresh.omd.v1_46.fields.TradingSesControlFlagField;
import omi.hkex.hkexsecurities.standardrefresh.omd.v1_46.fields.TradingSesStatusField;
import omi.hkex.hkexsecurities.standardrefresh.omd.v1_46.fields.TradingSessionSubIdField;
import omi.hkex.hkexsecurities.standardrefresh.omd.v1_46.types.Field;
import omi.hkex.hkexsecurities.standardrefresh.omd.v1_46.types.Message;
import omi.hkex.hkexsecurities.standardrefresh.omd.v1_46.types.PrintOptions;

/**
 * Represents the TradingSessionStatusMessage message from the StandardRefresh protocol.
 *
 * <p>The Trading Session Status provides information on the status of a market segment. It is sent whenever there is change of trading session. This message may be sent on a separate multicast channel from order and trade data and therefore may not be synchronized.</p>
 */
public final class TradingSessionStatusMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trading Session Status Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 4, 1, 8, 4 };

    /**
     * Market segment identifier.
     */
    private final MarketCodeField marketCode = new MarketCodeField();

    /**
     * Trading session sub-identifier.
     */
    private final TradingSessionSubIdField tradingSessionSubId = new TradingSessionSubIdField();

    /**
     * Status of the current trading session.
     */
    private final TradingSesStatusField tradingSesStatus = new TradingSesStatusField();

    /**
     * Indicates how control of trading session and sub-session transitions are performed.
     */
    private final TradingSesControlFlagField tradingSesControlFlag = new TradingSesControlFlagField();

    /**
     * Start time of the trading status. Nanoseconds since Unix epoch UTC, precision to the nearest second. 0 if no time is available.
     */
    private final StartDateTimeField startDateTime = new StartDateTimeField();

    /**
     * End time of the trading status. Nanoseconds since Unix epoch UTC, precision to the nearest second. 0 if no time is available.
     */
    private final EndDateTimeField endDateTime = new EndDateTimeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(marketCode, tradingSessionSubId, tradingSesStatus, tradingSesControlFlag, startDateTime, endDateTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Market segment identifier.
     *
     * @return the MarketCode field
     */
    public MarketCodeField marketCode() {
        return marketCode;
    }

    /**
     * Trading session sub-identifier.
     *
     * @return the TradingSessionSubId field
     */
    public TradingSessionSubIdField tradingSessionSubId() {
        return tradingSessionSubId;
    }

    /**
     * Status of the current trading session.
     *
     * @return the TradingSesStatus field
     */
    public TradingSesStatusField tradingSesStatus() {
        return tradingSesStatus;
    }

    /**
     * Indicates how control of trading session and sub-session transitions are performed.
     *
     * @return the TradingSesControlFlag field
     */
    public TradingSesControlFlagField tradingSesControlFlag() {
        return tradingSesControlFlag;
    }

    /**
     * Start time of the trading status. Nanoseconds since Unix epoch UTC, precision to the nearest second. 0 if no time is available.
     *
     * @return the StartDateTime field
     */
    public StartDateTimeField startDateTime() {
        return startDateTime;
    }

    /**
     * End time of the trading status. Nanoseconds since Unix epoch UTC, precision to the nearest second. 0 if no time is available.
     *
     * @return the EndDateTime field
     */
    public EndDateTimeField endDateTime() {
        return endDateTime;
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
        return Optional.ofNullable(startDateTime.value());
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
        if (!marketCode.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCodeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!tradingSessionSubId.parse(data, cursor)) {
            return false;
        }
        cursor += TradingSessionSubIdField.BYTE_LENGTH;
        if (!tradingSesStatus.parse(data, cursor)) {
            return false;
        }
        cursor += TradingSesStatusField.BYTE_LENGTH;
        if (!tradingSesControlFlag.parse(data, cursor)) {
            return false;
        }
        cursor += TradingSesControlFlagField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!startDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += StartDateTimeField.BYTE_LENGTH;
        return endDateTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = marketCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 5) {
            System.arraycopy(buffer, 4, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = tradingSessionSubId.encode(data, cursor);
        cursor = tradingSesStatus.encode(data, cursor);
        cursor = tradingSesControlFlag.encode(data, cursor);
        if (buffer != null && buffer.length >= 12) {
            System.arraycopy(buffer, 8, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = startDateTime.encode(data, cursor);
        cursor = endDateTime.encode(data, cursor);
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
            case "MarketCode" -> Optional.of(marketCode);
            case "TradingSessionSubId" -> Optional.of(tradingSessionSubId);
            case "TradingSesStatus" -> Optional.of(tradingSesStatus);
            case "TradingSesControlFlag" -> Optional.of(tradingSesControlFlag);
            case "StartDateTime" -> Optional.of(startDateTime);
            case "EndDateTime" -> Optional.of(endDateTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradingSessionStatusMessage message)) {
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
        if (!(other instanceof TradingSessionStatusMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
