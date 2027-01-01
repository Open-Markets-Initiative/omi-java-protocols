package omi.sse.ssesecurities.mdgw.is120.v0_63.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.sse.ssesecurities.mdgw.is120.v0_63.branches.MarketDataSnapshotMessageExtendfields;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.LastupdatetimeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.MarketDataSnapshotMessageSecuritytypeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.MarketDataSnapshotMessageTotalvaluetradedField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.MdstreamidField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.NumtradesField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.PreclosepxField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.SecurityidField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.SymbolField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.TotalvolumetradedField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.TradedateField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.TradingphasecodeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.fields.TradsesmodeField;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Field;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.Message;
import omi.sse.ssesecurities.mdgw.is120.v0_63.types.PrintOptions;

/**
 * Represents the MarketDataSnapshotMessage message from the Mdgw protocol.
 *
 * <p>The market data snapshot message publishes market data for securities. The exchange publishes full snapshot messages periodically and sends incremental snapshot messages when market data changes. Snapshot messages have no data dependency on one another; the client does not need to tell full and incremental messages apart and can replace its current data directly.</p>
 */
public final class MarketDataSnapshotMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 73;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market Data Snapshot Message";

    /**
     * Security type
     */
    private final MarketDataSnapshotMessageSecuritytypeField marketDataSnapshotMessageSecuritytype = new MarketDataSnapshotMessageSecuritytypeField();

    /**
     * Trading session mode
     */
    private final TradsesmodeField tradsesmode = new TradsesmodeField();

    /**
     * Trade date YYYYMMDD
     */
    private final TradedateField tradedate = new TradedateField();

    /**
     * Last update time HHMMSSsss
     */
    private final LastupdatetimeField lastupdatetime = new LastupdatetimeField();

    /**
     * Market data category
     */
    private final MdstreamidField mdstreamid = new MdstreamidField();

    /**
     * Product code
     */
    private final SecurityidField securityid = new SecurityidField();

    /**
     * Product short name
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Previous close
     */
    private final PreclosepxField preclosepx = new PreclosepxField();

    /**
     * Trade volume
     */
    private final TotalvolumetradedField totalvolumetraded = new TotalvolumetradedField();

    /**
     * Number of trades
     */
    private final NumtradesField numtrades = new NumtradesField();

    /**
     * Trade value
     */
    private final MarketDataSnapshotMessageTotalvaluetradedField marketDataSnapshotMessageTotalvaluetraded = new MarketDataSnapshotMessageTotalvaluetradedField();

    /**
     * Real-time phase and flags
     */
    private final TradingphasecodeField tradingphasecode = new TradingphasecodeField();

    /**
     * Branch
     */
    private final MarketDataSnapshotMessageExtendfields marketDataSnapshotMessageExtendfields = new MarketDataSnapshotMessageExtendfields();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(marketDataSnapshotMessageSecuritytype, tradsesmode, tradedate, lastupdatetime, mdstreamid, securityid, symbol, preclosepx, totalvolumetraded, numtrades, marketDataSnapshotMessageTotalvaluetraded, tradingphasecode);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Security type
     *
     * @return the MarketDataSnapshotMessageSecuritytype field
     */
    public MarketDataSnapshotMessageSecuritytypeField marketDataSnapshotMessageSecuritytype() {
        return marketDataSnapshotMessageSecuritytype;
    }

    /**
     * Trading session mode
     *
     * @return the Tradsesmode field
     */
    public TradsesmodeField tradsesmode() {
        return tradsesmode;
    }

    /**
     * Trade date YYYYMMDD
     *
     * @return the Tradedate field
     */
    public TradedateField tradedate() {
        return tradedate;
    }

    /**
     * Last update time HHMMSSsss
     *
     * @return the Lastupdatetime field
     */
    public LastupdatetimeField lastupdatetime() {
        return lastupdatetime;
    }

    /**
     * Market data category
     *
     * @return the Mdstreamid field
     */
    public MdstreamidField mdstreamid() {
        return mdstreamid;
    }

    /**
     * Product code
     *
     * @return the Securityid field
     */
    public SecurityidField securityid() {
        return securityid;
    }

    /**
     * Product short name
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Previous close
     *
     * @return the Preclosepx field
     */
    public PreclosepxField preclosepx() {
        return preclosepx;
    }

    /**
     * Trade volume
     *
     * @return the Totalvolumetraded field
     */
    public TotalvolumetradedField totalvolumetraded() {
        return totalvolumetraded;
    }

    /**
     * Number of trades
     *
     * @return the Numtrades field
     */
    public NumtradesField numtrades() {
        return numtrades;
    }

    /**
     * Trade value
     *
     * @return the MarketDataSnapshotMessageTotalvaluetraded field
     */
    public MarketDataSnapshotMessageTotalvaluetradedField marketDataSnapshotMessageTotalvaluetraded() {
        return marketDataSnapshotMessageTotalvaluetraded;
    }

    /**
     * Real-time phase and flags
     *
     * @return the Tradingphasecode field
     */
    public TradingphasecodeField tradingphasecode() {
        return tradingphasecode;
    }

    /**
     * Branch
     *
     * @return the MarketDataSnapshotMessageExtendfields record
     */
    public MarketDataSnapshotMessageExtendfields marketDataSnapshotMessageExtendfields() {
        return marketDataSnapshotMessageExtendfields;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + marketDataSnapshotMessageExtendfields.byteLength() - MarketDataSnapshotMessageExtendfields.MINIMUM_BYTE_LENGTH;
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!marketDataSnapshotMessageSecuritytype.parse(data, cursor)) {
            return false;
        }
        cursor += MarketDataSnapshotMessageSecuritytypeField.BYTE_LENGTH;
        if (!tradsesmode.parse(data, cursor)) {
            return false;
        }
        cursor += TradsesmodeField.BYTE_LENGTH;
        if (!tradedate.parse(data, cursor)) {
            return false;
        }
        cursor += TradedateField.BYTE_LENGTH;
        if (!lastupdatetime.parse(data, cursor)) {
            return false;
        }
        cursor += LastupdatetimeField.BYTE_LENGTH;
        if (!mdstreamid.parse(data, cursor)) {
            return false;
        }
        cursor += MdstreamidField.BYTE_LENGTH;
        if (!securityid.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityidField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!preclosepx.parse(data, cursor)) {
            return false;
        }
        cursor += PreclosepxField.BYTE_LENGTH;
        if (!totalvolumetraded.parse(data, cursor)) {
            return false;
        }
        cursor += TotalvolumetradedField.BYTE_LENGTH;
        if (!numtrades.parse(data, cursor)) {
            return false;
        }
        cursor += NumtradesField.BYTE_LENGTH;
        if (!marketDataSnapshotMessageTotalvaluetraded.parse(data, cursor)) {
            return false;
        }
        cursor += MarketDataSnapshotMessageTotalvaluetradedField.BYTE_LENGTH;
        if (!tradingphasecode.parse(data, cursor)) {
            return false;
        }
        cursor += TradingphasecodeField.BYTE_LENGTH;
        if (!marketDataSnapshotMessageExtendfields.parseFrom(mdstreamid, data, cursor, end)) {
            return false;
        }
        cursor += marketDataSnapshotMessageExtendfields.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        marketDataSnapshotMessageExtendfields.writeKey(mdstreamid);
        int cursor = offset;
        cursor = marketDataSnapshotMessageSecuritytype.encode(data, cursor);
        cursor = tradsesmode.encode(data, cursor);
        cursor = tradedate.encode(data, cursor);
        cursor = lastupdatetime.encode(data, cursor);
        cursor = mdstreamid.encode(data, cursor);
        cursor = securityid.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = preclosepx.encode(data, cursor);
        cursor = totalvolumetraded.encode(data, cursor);
        cursor = numtrades.encode(data, cursor);
        cursor = marketDataSnapshotMessageTotalvaluetraded.encode(data, cursor);
        cursor = tradingphasecode.encode(data, cursor);
        cursor = marketDataSnapshotMessageExtendfields.encode(data, cursor);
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
        marketDataSnapshotMessageExtendfields.clear();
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
            if (field != mdstreamid && !field.isRecognized()) {
                return false;
            }
        }
        return marketDataSnapshotMessageExtendfields.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != mdstreamid && !field.isValid()) {
                return false;
            }
        }
        if (!marketDataSnapshotMessageExtendfields.isValid()) {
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
            case "MarketDataSnapshotMessageSecuritytype" -> Optional.of(marketDataSnapshotMessageSecuritytype);
            case "Tradsesmode" -> Optional.of(tradsesmode);
            case "Tradedate" -> Optional.of(tradedate);
            case "Lastupdatetime" -> Optional.of(lastupdatetime);
            case "Mdstreamid" -> Optional.of(mdstreamid);
            case "Securityid" -> Optional.of(securityid);
            case "Symbol" -> Optional.of(symbol);
            case "Preclosepx" -> Optional.of(preclosepx);
            case "Totalvolumetraded" -> Optional.of(totalvolumetraded);
            case "Numtrades" -> Optional.of(numtrades);
            case "MarketDataSnapshotMessageTotalvaluetraded" -> Optional.of(marketDataSnapshotMessageTotalvaluetraded);
            case "Tradingphasecode" -> Optional.of(tradingphasecode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketDataSnapshotMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(marketDataSnapshotMessageExtendfields.diffFields(message.marketDataSnapshotMessageExtendfields));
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
            builder.append(", ");
            marketDataSnapshotMessageExtendfields.toFormattedString(builder, options);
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
        marketDataSnapshotMessageExtendfields.toFormattedString(builder, nested);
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
        if (!(other instanceof MarketDataSnapshotMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && marketDataSnapshotMessageExtendfields.equals(message.marketDataSnapshotMessageExtendfields);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, marketDataSnapshotMessageExtendfields);
    }
}
