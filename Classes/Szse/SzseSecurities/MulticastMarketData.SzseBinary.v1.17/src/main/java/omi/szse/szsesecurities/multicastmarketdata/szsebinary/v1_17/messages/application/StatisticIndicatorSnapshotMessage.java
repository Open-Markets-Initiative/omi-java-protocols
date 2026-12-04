package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ChannelNoField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MdStreamIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.NumTradesField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.OrigTimeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.PrevClosePxField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SecurityIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SecurityIdSourceField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.StockNumField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TotalValueTradeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TotalVolumeTradeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TradingPhaseCodeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Field;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.PrintOptions;

/**
 * Represents the StatisticIndicatorSnapshotMessage message from the MulticastMarketData protocol.
 *
 * <p>Snapshot carrying market data category 910, statistic indicators.</p>
 */
public final class StatisticIndicatorSnapshotMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 69;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Statistic Indicator Snapshot Message";

    /**
     * Originated time of data
     */
    private final OrigTimeField origTime = new OrigTimeField();

    /**
     * Channel code
     */
    private final ChannelNoField channelNo = new ChannelNoField();

    /**
     * Category of market data
     */
    private final MdStreamIdField mdStreamId = new MdStreamIdField();

    /**
     * Security code
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * Source of security code
     */
    private final SecurityIdSourceField securityIdSource = new SecurityIdSourceField();

    /**
     * Trading phase code of the product. The No.0 digit carries the trading phase, S=start before the market opened, O=Opening call auction, T=Continuous bidding, B=Closed, C=Closing call auction, E=Closed market, H=Temporary trading halts, A=After-hours Dealing, V=Volatility interruption. The No.1 digit carries the sub phase, 0=normal status, 1=All day suspension
     */
    private final TradingPhaseCodeField tradingPhaseCode = new TradingPhaseCodeField();

    /**
     * Previous close price
     */
    private final PrevClosePxField prevClosePx = new PrevClosePxField();

    /**
     * Number of trades
     */
    private final NumTradesField numTrades = new NumTradesField();

    /**
     * Total volume of trades
     */
    private final TotalVolumeTradeField totalVolumeTrade = new TotalVolumeTradeField();

    /**
     * Total value of trades
     */
    private final TotalValueTradeField totalValueTrade = new TotalValueTradeField();

    /**
     * Number of stocks
     */
    private final StockNumField stockNum = new StockNumField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(origTime, channelNo, mdStreamId, securityId, securityIdSource, tradingPhaseCode, prevClosePx, numTrades, totalVolumeTrade, totalValueTrade, stockNum);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Originated time of data
     *
     * @return the OrigTime field
     */
    public OrigTimeField origTime() {
        return origTime;
    }

    /**
     * Channel code
     *
     * @return the ChannelNo field
     */
    public ChannelNoField channelNo() {
        return channelNo;
    }

    /**
     * Category of market data
     *
     * @return the MdStreamId field
     */
    public MdStreamIdField mdStreamId() {
        return mdStreamId;
    }

    /**
     * Security code
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * Source of security code
     *
     * @return the SecurityIdSource field
     */
    public SecurityIdSourceField securityIdSource() {
        return securityIdSource;
    }

    /**
     * Trading phase code of the product. The No.0 digit carries the trading phase, S=start before the market opened, O=Opening call auction, T=Continuous bidding, B=Closed, C=Closing call auction, E=Closed market, H=Temporary trading halts, A=After-hours Dealing, V=Volatility interruption. The No.1 digit carries the sub phase, 0=normal status, 1=All day suspension
     *
     * @return the TradingPhaseCode field
     */
    public TradingPhaseCodeField tradingPhaseCode() {
        return tradingPhaseCode;
    }

    /**
     * Previous close price
     *
     * @return the PrevClosePx field
     */
    public PrevClosePxField prevClosePx() {
        return prevClosePx;
    }

    /**
     * Number of trades
     *
     * @return the NumTrades field
     */
    public NumTradesField numTrades() {
        return numTrades;
    }

    /**
     * Total volume of trades
     *
     * @return the TotalVolumeTrade field
     */
    public TotalVolumeTradeField totalVolumeTrade() {
        return totalVolumeTrade;
    }

    /**
     * Total value of trades
     *
     * @return the TotalValueTrade field
     */
    public TotalValueTradeField totalValueTrade() {
        return totalValueTrade;
    }

    /**
     * Number of stocks
     *
     * @return the StockNum field
     */
    public StockNumField stockNum() {
        return stockNum;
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
        if (!origTime.parse(data, cursor)) {
            return false;
        }
        cursor += OrigTimeField.BYTE_LENGTH;
        if (!channelNo.parse(data, cursor)) {
            return false;
        }
        cursor += ChannelNoField.BYTE_LENGTH;
        if (!mdStreamId.parse(data, cursor)) {
            return false;
        }
        cursor += MdStreamIdField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!securityIdSource.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdSourceField.BYTE_LENGTH;
        if (!tradingPhaseCode.parse(data, cursor)) {
            return false;
        }
        cursor += TradingPhaseCodeField.BYTE_LENGTH;
        if (!prevClosePx.parse(data, cursor)) {
            return false;
        }
        cursor += PrevClosePxField.BYTE_LENGTH;
        if (!numTrades.parse(data, cursor)) {
            return false;
        }
        cursor += NumTradesField.BYTE_LENGTH;
        if (!totalVolumeTrade.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeTradeField.BYTE_LENGTH;
        if (!totalValueTrade.parse(data, cursor)) {
            return false;
        }
        cursor += TotalValueTradeField.BYTE_LENGTH;
        return stockNum.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = origTime.encode(data, cursor);
        cursor = channelNo.encode(data, cursor);
        cursor = mdStreamId.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = securityIdSource.encode(data, cursor);
        cursor = tradingPhaseCode.encode(data, cursor);
        cursor = prevClosePx.encode(data, cursor);
        cursor = numTrades.encode(data, cursor);
        cursor = totalVolumeTrade.encode(data, cursor);
        cursor = totalValueTrade.encode(data, cursor);
        cursor = stockNum.encode(data, cursor);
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
            case "OrigTime" -> Optional.of(origTime);
            case "ChannelNo" -> Optional.of(channelNo);
            case "MdStreamId" -> Optional.of(mdStreamId);
            case "SecurityId" -> Optional.of(securityId);
            case "SecurityIdSource" -> Optional.of(securityIdSource);
            case "TradingPhaseCode" -> Optional.of(tradingPhaseCode);
            case "PrevClosePx" -> Optional.of(prevClosePx);
            case "NumTrades" -> Optional.of(numTrades);
            case "TotalVolumeTrade" -> Optional.of(totalVolumeTrade);
            case "TotalValueTrade" -> Optional.of(totalValueTrade);
            case "StockNum" -> Optional.of(stockNum);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof StatisticIndicatorSnapshotMessage message)) {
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
        if (!(other instanceof StatisticIndicatorSnapshotMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
