package omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.fields.CboeTradeTimingIndicatorField;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.fields.CurrencyField;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.fields.ExecutionVenueField;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.fields.ExtendedTradeFlagsField;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.fields.PriceLongField;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.fields.SharesExtendedField;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.fields.SymbolExtendedField;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.fields.TradeDateField;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.fields.TradeIdField;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.fields.TradeTimeField;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.Field;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.Message;
import omi.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.PrintOptions;

/**
 * Represents the TradeMessageUnknownSymbol message from the TcpDepthOfBook protocol.
 *
 * <p>Only used on the Cboe European Trade Reporting Facility. This provides details of trades reported to Cboe, but traded on a symbol not currently known to Cboe.</p>
 */
public final class TradeMessageUnknownSymbol implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'k';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 93;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Message Unknown Symbol";

    /**
     * Number of shares executed.
     */
    private final SharesExtendedField sharesExtended = new SharesExtendedField();

    /**
     * Symbol in ISIN
     */
    private final SymbolExtendedField symbolExtended = new SymbolExtendedField();

    /**
     * Order price (long format).
     */
    private final PriceLongField priceLong = new PriceLongField();

    /**
     * Cboe generated identifier of this trade. This identifier is guaranteed to be unique for at least 7 calendar days.
     */
    private final TradeIdField tradeId = new TradeIdField();

    /**
     * Date on which the trade occurred, in the form YYYYMMDD.
     */
    private final TradeDateField tradeDate = new TradeDateField();

    /**
     * Time at which the trade occurred, encoded as the number of milliseconds since midnight, on the day represented by Trade date, London time.
     */
    private final TradeTimeField tradeTime = new TradeTimeField();

    /**
     * The venue on which the trade executed, when applicable. This will contain the MIC representing the venue on which the trade occurred, where applicable. e.g. for Cboe NT trades, this shall be the segment MIC BATF for BXE off-book trades, CHIO for CXE off-book trades and BARO for REGM off-book trades. This will contain SINT if the trade occurred on a Systematic Internaliser or XOFF if OTC. Cboe LIS trades have the value LISX.
     */
    private final ExecutionVenueField executionVenue = new ExecutionVenueField();

    /**
     * Traded currency.
     */
    private final CurrencyField currency = new CurrencyField();

    /**
     * '1' The trade was reported to Cboe 'late', '2' The trade was reported to Cboe out of the Main Session, '3' The trade was reported to Cboe late and out of the Main Session, '-' otherwise.
     */
    private final CboeTradeTimingIndicatorField cboeTradeTimingIndicator = new CboeTradeTimingIndicatorField();

    /**
     * Type flags based on the MMT v3.04 standard.
     */
    private final ExtendedTradeFlagsField extendedTradeFlags = new ExtendedTradeFlagsField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sharesExtended, symbolExtended, priceLong, tradeId, tradeDate, tradeTime, executionVenue, currency, cboeTradeTimingIndicator, extendedTradeFlags);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Number of shares executed.
     *
     * @return the SharesExtended field
     */
    public SharesExtendedField sharesExtended() {
        return sharesExtended;
    }

    /**
     * Symbol in ISIN
     *
     * @return the SymbolExtended field
     */
    public SymbolExtendedField symbolExtended() {
        return symbolExtended;
    }

    /**
     * Order price (long format).
     *
     * @return the PriceLong field
     */
    public PriceLongField priceLong() {
        return priceLong;
    }

    /**
     * Cboe generated identifier of this trade. This identifier is guaranteed to be unique for at least 7 calendar days.
     *
     * @return the TradeId field
     */
    public TradeIdField tradeId() {
        return tradeId;
    }

    /**
     * Date on which the trade occurred, in the form YYYYMMDD.
     *
     * @return the TradeDate field
     */
    public TradeDateField tradeDate() {
        return tradeDate;
    }

    /**
     * Time at which the trade occurred, encoded as the number of milliseconds since midnight, on the day represented by Trade date, London time.
     *
     * @return the TradeTime field
     */
    public TradeTimeField tradeTime() {
        return tradeTime;
    }

    /**
     * The venue on which the trade executed, when applicable. This will contain the MIC representing the venue on which the trade occurred, where applicable. e.g. for Cboe NT trades, this shall be the segment MIC BATF for BXE off-book trades, CHIO for CXE off-book trades and BARO for REGM off-book trades. This will contain SINT if the trade occurred on a Systematic Internaliser or XOFF if OTC. Cboe LIS trades have the value LISX.
     *
     * @return the ExecutionVenue field
     */
    public ExecutionVenueField executionVenue() {
        return executionVenue;
    }

    /**
     * Traded currency.
     *
     * @return the Currency field
     */
    public CurrencyField currency() {
        return currency;
    }

    /**
     * '1' The trade was reported to Cboe 'late', '2' The trade was reported to Cboe out of the Main Session, '3' The trade was reported to Cboe late and out of the Main Session, '-' otherwise.
     *
     * @return the CboeTradeTimingIndicator field
     */
    public CboeTradeTimingIndicatorField cboeTradeTimingIndicator() {
        return cboeTradeTimingIndicator;
    }

    /**
     * Type flags based on the MMT v3.04 standard.
     *
     * @return the ExtendedTradeFlags field
     */
    public ExtendedTradeFlagsField extendedTradeFlags() {
        return extendedTradeFlags;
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
        if (!sharesExtended.parse(data, cursor)) {
            return false;
        }
        cursor += SharesExtendedField.BYTE_LENGTH;
        if (!symbolExtended.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolExtendedField.BYTE_LENGTH;
        if (!priceLong.parse(data, cursor)) {
            return false;
        }
        cursor += PriceLongField.BYTE_LENGTH;
        if (!tradeId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdField.BYTE_LENGTH;
        if (!tradeDate.parse(data, cursor)) {
            return false;
        }
        cursor += TradeDateField.BYTE_LENGTH;
        if (!tradeTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTimeField.BYTE_LENGTH;
        if (!executionVenue.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionVenueField.BYTE_LENGTH;
        if (!currency.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyField.BYTE_LENGTH;
        if (!cboeTradeTimingIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += CboeTradeTimingIndicatorField.BYTE_LENGTH;
        return extendedTradeFlags.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sharesExtended.encode(data, cursor);
        cursor = symbolExtended.encode(data, cursor);
        cursor = priceLong.encode(data, cursor);
        cursor = tradeId.encode(data, cursor);
        cursor = tradeDate.encode(data, cursor);
        cursor = tradeTime.encode(data, cursor);
        cursor = executionVenue.encode(data, cursor);
        cursor = currency.encode(data, cursor);
        cursor = cboeTradeTimingIndicator.encode(data, cursor);
        cursor = extendedTradeFlags.encode(data, cursor);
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
            case "SharesExtended" -> Optional.of(sharesExtended);
            case "SymbolExtended" -> Optional.of(symbolExtended);
            case "PriceLong" -> Optional.of(priceLong);
            case "TradeId" -> Optional.of(tradeId);
            case "TradeDate" -> Optional.of(tradeDate);
            case "TradeTime" -> Optional.of(tradeTime);
            case "ExecutionVenue" -> Optional.of(executionVenue);
            case "Currency" -> Optional.of(currency);
            case "CboeTradeTimingIndicator" -> Optional.of(cboeTradeTimingIndicator);
            case "ExtendedTradeFlags" -> Optional.of(extendedTradeFlags);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeMessageUnknownSymbol message)) {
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
        if (!(other instanceof TradeMessageUnknownSymbol message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
