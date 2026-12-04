package omi.hkex.hkexsecurities.combinedrefresh.omd.v1_44.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_44.fields.BuySellTurnoverField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_44.fields.BuyTurnoverField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_44.fields.SellTurnoverField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_44.fields.StockConnectMarketField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_44.fields.TradingDirectionField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.Field;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.Message;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.PrintOptions;

/**
 * Represents the StockConnectMarketTurnoverMessage message from the CombinedRefresh protocol.
 *
 * <p>Provides aggregate turnover under Shanghai-Hong Kong and Shenzhen-Hong Kong Stock Connect programs. Aggregate turnover provided separately for Northbound and Southbound trading. For Northbound, Buy+Sell Turnover only provided after market close (typically by 16:00). For Southbound, updates disseminated around every minute during trading hours.</p>
 */
public final class StockConnectMarketTurnoverMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Stock Connect Market Turnover Message";

    /**
     * Markets connected under Stock Connect Program.
     */
    private final StockConnectMarketField stockConnectMarket = new StockConnectMarketField();

    /**
     * Trading Direction.
     */
    private final TradingDirectionField tradingDirection = new TradingDirectionField();

    /**
     * Total turnover of Buy trades from Southbound trading, rounded down to integer. HKD for Southbound; Null for Northbound.
     */
    private final BuyTurnoverField buyTurnover = new BuyTurnoverField();

    /**
     * Total turnover of Sell trades from Southbound trading, rounded down to integer. HKD for Southbound; Null for Northbound.
     */
    private final SellTurnoverField sellTurnover = new SellTurnoverField();

    /**
     * Sum of BuyTurnover and SellTurnover, rounded down to integer. RMB for Northbound, HKD for Southbound.
     */
    private final BuySellTurnoverField buySellTurnover = new BuySellTurnoverField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(stockConnectMarket, tradingDirection, buyTurnover, sellTurnover, buySellTurnover);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Markets connected under Stock Connect Program.
     *
     * @return the StockConnectMarket field
     */
    public StockConnectMarketField stockConnectMarket() {
        return stockConnectMarket;
    }

    /**
     * Trading Direction.
     *
     * @return the TradingDirection field
     */
    public TradingDirectionField tradingDirection() {
        return tradingDirection;
    }

    /**
     * Total turnover of Buy trades from Southbound trading, rounded down to integer. HKD for Southbound; Null for Northbound.
     *
     * @return the BuyTurnover field
     */
    public BuyTurnoverField buyTurnover() {
        return buyTurnover;
    }

    /**
     * Total turnover of Sell trades from Southbound trading, rounded down to integer. HKD for Southbound; Null for Northbound.
     *
     * @return the SellTurnover field
     */
    public SellTurnoverField sellTurnover() {
        return sellTurnover;
    }

    /**
     * Sum of BuyTurnover and SellTurnover, rounded down to integer. RMB for Northbound, HKD for Southbound.
     *
     * @return the BuySellTurnover field
     */
    public BuySellTurnoverField buySellTurnover() {
        return buySellTurnover;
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
        if (!stockConnectMarket.parse(data, cursor)) {
            return false;
        }
        cursor += StockConnectMarketField.BYTE_LENGTH;
        if (!tradingDirection.parse(data, cursor)) {
            return false;
        }
        cursor += TradingDirectionField.BYTE_LENGTH;
        if (!buyTurnover.parse(data, cursor)) {
            return false;
        }
        cursor += BuyTurnoverField.BYTE_LENGTH;
        if (!sellTurnover.parse(data, cursor)) {
            return false;
        }
        cursor += SellTurnoverField.BYTE_LENGTH;
        return buySellTurnover.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = stockConnectMarket.encode(data, cursor);
        cursor = tradingDirection.encode(data, cursor);
        cursor = buyTurnover.encode(data, cursor);
        cursor = sellTurnover.encode(data, cursor);
        cursor = buySellTurnover.encode(data, cursor);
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
            case "StockConnectMarket" -> Optional.of(stockConnectMarket);
            case "TradingDirection" -> Optional.of(tradingDirection);
            case "BuyTurnover" -> Optional.of(buyTurnover);
            case "SellTurnover" -> Optional.of(sellTurnover);
            case "BuySellTurnover" -> Optional.of(buySellTurnover);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof StockConnectMarketTurnoverMessage message)) {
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
        if (!(other instanceof StockConnectMarketTurnoverMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
