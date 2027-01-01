package omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.BookTypeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.InstrumentTypeField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.SymbolField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.TokenField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.groups.MbpBuyLevelEntry;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.groups.MbpBuyLevelList;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.groups.MbpSellLevelEntry;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.groups.MbpSellLevelList;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Field;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Message;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.PrintOptions;

/**
 * Represents the InterestRateAssetsMessage message from the Broadcast protocol.
 *
 * <p>Broadcasts the five best buy and sell prices of an interest rate asset</p>
 */
public final class InterestRateAssetsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 222;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Interest Rate Assets Message";

    /**
     * The number of entries that MbpBuyLevel carries on the wire.
     */
    public static final int MBP_BUY_LEVEL_COUNT = 5;

    /**
     * The number of entries that MbpSellLevel carries on the wire.
     */
    public static final int MBP_SELL_LEVEL_COUNT = 5;

    /**
     * Token number of the security, unique for a symbol and series
     */
    private final TokenField token = new TokenField();

    /**
     * Symbol of the security last traded
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Type of order of the underlying asset
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Instrument type of the underlying asset
     */
    private final InstrumentTypeField instrumentType = new InstrumentTypeField();

    /**
     * MbpBuy Level
     */
    private final MbpBuyLevelList mbpBuyLevel = new MbpBuyLevelList(MBP_BUY_LEVEL_COUNT);

    /**
     * MbpSell Level
     */
    private final MbpSellLevelList mbpSellLevel = new MbpSellLevelList(MBP_SELL_LEVEL_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, symbol, bookType, instrumentType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the security, unique for a symbol and series
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Symbol of the security last traded
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Type of order of the underlying asset
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * Instrument type of the underlying asset
     *
     * @return the InstrumentType field
     */
    public InstrumentTypeField instrumentType() {
        return instrumentType;
    }

    /**
     * MbpBuy Level
     *
     * <p>This list always holds 5 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the MbpBuyLevel entries
     */
    public MbpBuyLevelList mbpBuyLevel() {
        return mbpBuyLevel;
    }

    /**
     * MbpSell Level
     *
     * <p>This list always holds 5 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the MbpSellLevel entries
     */
    public MbpSellLevelList mbpSellLevel() {
        return mbpSellLevel;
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
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!mbpBuyLevel.parse(data, cursor, end - 108, MBP_BUY_LEVEL_COUNT)) {
            return false;
        }
        cursor += mbpBuyLevel.byteLength();
        if (!mbpSellLevel.parse(data, cursor, end - 8, MBP_SELL_LEVEL_COUNT)) {
            return false;
        }
        cursor += mbpSellLevel.byteLength();
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        return instrumentType.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = mbpBuyLevel.encode(data, cursor);
        cursor = mbpSellLevel.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = instrumentType.encode(data, cursor);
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
        mbpBuyLevel.clear();
        mbpSellLevel.clear();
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
        if (!mbpBuyLevel.isRecognized()) {
            return false;
        }
        return mbpSellLevel.isRecognized();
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
        if (!mbpBuyLevel.isValid()) {
            return false;
        }
        if (!mbpSellLevel.isValid()) {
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
        if (!token.isDecoded()) {
            return Optional.of(token);
        }
        if (!symbol.isDecoded()) {
            return Optional.of(symbol);
        }
        if (!mbpBuyLevel.isDecoded()) {
            return mbpBuyLevel.failedEntry().flatMap(MbpBuyLevelEntry::failedAt);
        }
        if (!mbpSellLevel.isDecoded()) {
            return mbpSellLevel.failedEntry().flatMap(MbpSellLevelEntry::failedAt);
        }
        if (!bookType.isDecoded()) {
            return Optional.of(bookType);
        }
        if (!instrumentType.isDecoded()) {
            return Optional.of(instrumentType);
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
            case "Token" -> Optional.of(token);
            case "Symbol" -> Optional.of(symbol);
            case "BookType" -> Optional.of(bookType);
            case "InstrumentType" -> Optional.of(instrumentType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof InterestRateAssetsMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(mbpBuyLevel.diffFields(message.mbpBuyLevel));
        changed.addAll(mbpSellLevel.diffFields(message.mbpSellLevel));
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
            mbpBuyLevel.toFormattedString(builder, options);
            builder.append(", ");
            mbpSellLevel.toFormattedString(builder, options);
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
        mbpBuyLevel.toFormattedString(builder, nested);
        mbpSellLevel.toFormattedString(builder, nested);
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
        if (!(other instanceof InterestRateAssetsMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && mbpBuyLevel.equals(message.mbpBuyLevel) && mbpSellLevel.equals(message.mbpSellLevel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, mbpBuyLevel, mbpSellLevel);
    }
}
