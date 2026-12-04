package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ChannelNoField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MdStreamIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.NoComplexEventTimesField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.NoMdEntriesField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.NumTradesField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.OrigTimeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.PrevClosePxField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SecurityIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.SecurityIdSourceField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TotalValueTradeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TotalVolumeTradeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TradingPhaseCodeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.groups.ComplexEventTimesEntry;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.groups.ComplexEventTimesList;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.groups.HkStocksMdEntriesEntry;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.groups.HkStocksMdEntriesList;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Field;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.PrintOptions;

/**
 * Represents the SnapshotDataOfEligibleHkStocksMessage message from the MulticastMarketData protocol.
 *
 * <p>Snapshot carrying market data category 630, real time market data of eligible Hong Kong stocks, including the cooling-off periods of the Volatility Control Mechanism.</p>
 */
public final class SnapshotDataOfEligibleHkStocksMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 73;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Snapshot Data Of Eligible Hk Stocks Message";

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
     * Number of market data entries
     */
    private final NoMdEntriesField noMdEntries = new NoMdEntriesField();

    /**
     * Number of cooling-off periods of VCM. 1 means it is in the cooling-off period of VCM, followed by the starting and ending time of the period
     */
    private final NoComplexEventTimesField noComplexEventTimes = new NoComplexEventTimesField();

    /**
     * Market data entries carrying a price, a quantity and a book level
     */
    private final HkStocksMdEntriesList hkStocksMdEntries = new HkStocksMdEntriesList();

    /**
     * The starting and ending time of each cooling-off period of VCM
     */
    private final ComplexEventTimesList complexEventTimes = new ComplexEventTimesList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(origTime, channelNo, mdStreamId, securityId, securityIdSource, tradingPhaseCode, prevClosePx, numTrades, totalVolumeTrade, totalValueTrade, noMdEntries, noComplexEventTimes);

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
     * Number of market data entries
     *
     * @return the NoMdEntries field
     */
    public NoMdEntriesField noMdEntries() {
        return noMdEntries;
    }

    /**
     * Number of cooling-off periods of VCM. 1 means it is in the cooling-off period of VCM, followed by the starting and ending time of the period
     *
     * @return the NoComplexEventTimes field
     */
    public NoComplexEventTimesField noComplexEventTimes() {
        return noComplexEventTimes;
    }

    /**
     * Market data entries carrying a price, a quantity and a book level
     *
     * <p>Encode writes this list's size to the NoMdEntries field.</p>
     *
     * @return the HkStocksMdEntries entries
     */
    public HkStocksMdEntriesList hkStocksMdEntries() {
        return hkStocksMdEntries;
    }

    /**
     * The starting and ending time of each cooling-off period of VCM
     *
     * <p>Encode writes this list's size to the NoComplexEventTimes field.</p>
     *
     * @return the ComplexEventTimes entries
     */
    public ComplexEventTimesList complexEventTimes() {
        return complexEventTimes;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + hkStocksMdEntries.byteLength() + complexEventTimes.byteLength();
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
        if (!noMdEntries.parse(data, cursor)) {
            return false;
        }
        cursor += NoMdEntriesField.BYTE_LENGTH;
        if (!hkStocksMdEntries.parse(data, cursor, end - 4, noMdEntries.value())) {
            return false;
        }
        cursor += hkStocksMdEntries.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!noComplexEventTimes.parse(data, cursor)) {
            return false;
        }
        cursor += NoComplexEventTimesField.BYTE_LENGTH;
        if (!complexEventTimes.parse(data, cursor, end, noComplexEventTimes.value())) {
            return false;
        }
        cursor += complexEventTimes.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        noMdEntries.value(hkStocksMdEntries.size());
        noComplexEventTimes.value(complexEventTimes.size());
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
        cursor = noMdEntries.encode(data, cursor);
        cursor = hkStocksMdEntries.encode(data, cursor);
        cursor = noComplexEventTimes.encode(data, cursor);
        cursor = complexEventTimes.encode(data, cursor);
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
        hkStocksMdEntries.clear();
        complexEventTimes.clear();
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
            if (field != noMdEntries && field != noComplexEventTimes && !field.isRecognized()) {
                return false;
            }
        }
        if (!hkStocksMdEntries.isRecognized()) {
            return false;
        }
        return complexEventTimes.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != noMdEntries && field != noComplexEventTimes && !field.isValid()) {
                return false;
            }
        }
        if (!hkStocksMdEntries.isValid()) {
            return false;
        }
        if (!complexEventTimes.isValid()) {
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
        if (!origTime.isDecoded()) {
            return Optional.of(origTime);
        }
        if (!channelNo.isDecoded()) {
            return Optional.of(channelNo);
        }
        if (!mdStreamId.isDecoded()) {
            return Optional.of(mdStreamId);
        }
        if (!securityId.isDecoded()) {
            return Optional.of(securityId);
        }
        if (!securityIdSource.isDecoded()) {
            return Optional.of(securityIdSource);
        }
        if (!tradingPhaseCode.isDecoded()) {
            return Optional.of(tradingPhaseCode);
        }
        if (!prevClosePx.isDecoded()) {
            return Optional.of(prevClosePx);
        }
        if (!numTrades.isDecoded()) {
            return Optional.of(numTrades);
        }
        if (!totalVolumeTrade.isDecoded()) {
            return Optional.of(totalVolumeTrade);
        }
        if (!totalValueTrade.isDecoded()) {
            return Optional.of(totalValueTrade);
        }
        if (!noMdEntries.isDecoded()) {
            return Optional.of(noMdEntries);
        }
        if (!hkStocksMdEntries.isDecoded()) {
            return Optional.of(hkStocksMdEntries.failedEntry().flatMap(HkStocksMdEntriesEntry::failedAt).orElse(noMdEntries));
        }
        if (!noComplexEventTimes.isDecoded()) {
            return Optional.of(noComplexEventTimes);
        }
        if (!complexEventTimes.isDecoded()) {
            return Optional.of(complexEventTimes.failedEntry().flatMap(ComplexEventTimesEntry::failedAt).orElse(noComplexEventTimes));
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
            case "NoMdEntries" -> Optional.of(noMdEntries);
            case "NoComplexEventTimes" -> Optional.of(noComplexEventTimes);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SnapshotDataOfEligibleHkStocksMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(hkStocksMdEntries.diffFields(message.hkStocksMdEntries));
        changed.addAll(complexEventTimes.diffFields(message.complexEventTimes));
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
            hkStocksMdEntries.toFormattedString(builder, options);
            builder.append(", ");
            complexEventTimes.toFormattedString(builder, options);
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
        hkStocksMdEntries.toFormattedString(builder, nested);
        complexEventTimes.toFormattedString(builder, nested);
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
        if (!(other instanceof SnapshotDataOfEligibleHkStocksMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && hkStocksMdEntries.equals(message.hkStocksMdEntries) && complexEventTimes.equals(message.complexEventTimes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, hkStocksMdEntries, complexEventTimes);
    }
}
