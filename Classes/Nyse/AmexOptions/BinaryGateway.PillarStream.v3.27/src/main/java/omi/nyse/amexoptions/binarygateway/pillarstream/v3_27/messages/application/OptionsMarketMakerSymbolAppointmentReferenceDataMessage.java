package omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.AppointmentStatusField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.MarketMakerField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.MmTypeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.MpidField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.NyseSymbolField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.SymbolIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.TransactTimeTimestampField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.PrintOptions;

/**
 * Represents the OptionsMarketMakerSymbolAppointmentReferenceDataMessage message from the BinaryGateway protocol.
 *
 * <p>Publishes appointment information for market makers for each appointed underlying symbol</p>
 */
public final class OptionsMarketMakerSymbolAppointmentReferenceDataMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 102;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Options Market Maker Symbol Appointment Reference Data Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 52, 50 };

    /**
     * Exchange application time
     */
    private final TransactTimeTimestampField transactTimeTimestamp = new TransactTimeTimestampField();

    /**
     * Identifier of the security; both sides of a cross must match
     */
    private final SymbolIdField symbolId = new SymbolIdField();

    /**
     * Pillar market data symbology
     */
    private final NyseSymbolField nyseSymbol = new NyseSymbolField();

    /**
     * Market maker identifier required for market maker capacity
     */
    private final MarketMakerField marketMaker = new MarketMakerField();

    /**
     * Firm identifier; must match original order on cancel/replace
     */
    private final MpidField mpid = new MpidField();

    /**
     * Market maker role/type for the appointed symbol
     */
    private final MmTypeField mmType = new MmTypeField();

    /**
     * Indicates whether the market maker is appointed for the underlying symbol
     */
    private final AppointmentStatusField appointmentStatus = new AppointmentStatusField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(transactTimeTimestamp, symbolId, nyseSymbol, marketMaker, mpid, mmType, appointmentStatus);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Exchange application time
     *
     * @return the TransactTimeTimestamp field
     */
    public TransactTimeTimestampField transactTimeTimestamp() {
        return transactTimeTimestamp;
    }

    /**
     * Identifier of the security; both sides of a cross must match
     *
     * @return the SymbolId field
     */
    public SymbolIdField symbolId() {
        return symbolId;
    }

    /**
     * Pillar market data symbology
     *
     * @return the NyseSymbol field
     */
    public NyseSymbolField nyseSymbol() {
        return nyseSymbol;
    }

    /**
     * Market maker identifier required for market maker capacity
     *
     * @return the MarketMaker field
     */
    public MarketMakerField marketMaker() {
        return marketMaker;
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Market maker role/type for the appointed symbol
     *
     * @return the MmType field
     */
    public MmTypeField mmType() {
        return mmType;
    }

    /**
     * Indicates whether the market maker is appointed for the underlying symbol
     *
     * @return the AppointmentStatus field
     */
    public AppointmentStatusField appointmentStatus() {
        return appointmentStatus;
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
        return Optional.ofNullable(transactTimeTimestamp.value());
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
        if (!transactTimeTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeTimestampField.BYTE_LENGTH;
        if (!symbolId.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIdField.BYTE_LENGTH;
        if (!nyseSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += NyseSymbolField.BYTE_LENGTH;
        if (!marketMaker.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!mmType.parse(data, cursor)) {
            return false;
        }
        cursor += MmTypeField.BYTE_LENGTH;
        if (!appointmentStatus.parse(data, cursor)) {
            return false;
        }
        cursor += AppointmentStatusField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = transactTimeTimestamp.encode(data, cursor);
        cursor = symbolId.encode(data, cursor);
        cursor = nyseSymbol.encode(data, cursor);
        cursor = marketMaker.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = mmType.encode(data, cursor);
        cursor = appointmentStatus.encode(data, cursor);
        if (buffer != null && buffer.length >= 102) {
            System.arraycopy(buffer, 52, data, cursor, 50); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 50, (byte) 0); // padding
        }
        cursor += 50;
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
            case "TransactTimeTimestamp" -> Optional.of(transactTimeTimestamp);
            case "SymbolId" -> Optional.of(symbolId);
            case "NyseSymbol" -> Optional.of(nyseSymbol);
            case "MarketMaker" -> Optional.of(marketMaker);
            case "Mpid" -> Optional.of(mpid);
            case "MmType" -> Optional.of(mmType);
            case "AppointmentStatus" -> Optional.of(appointmentStatus);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OptionsMarketMakerSymbolAppointmentReferenceDataMessage message)) {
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
        if (!(other instanceof OptionsMarketMakerSymbolAppointmentReferenceDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
