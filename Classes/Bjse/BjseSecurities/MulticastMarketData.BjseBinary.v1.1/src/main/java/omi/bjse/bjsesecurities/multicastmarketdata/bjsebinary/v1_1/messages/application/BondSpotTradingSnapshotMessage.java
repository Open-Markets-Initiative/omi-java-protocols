package omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.AuctionValueTradeField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.AuctionVolumeTradeField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.ChannelNoField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.MdStreamIdField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.NoMdEntriesField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.NoSubTradingPhaseCodesField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.NumTradesField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.OrigTimeField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.PreClosePxField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.SecurityIdField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.SecurityIdSourceField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.TotalValueTradeField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.TotalVolumeTradeField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.TradeTimeField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.fields.TradingPhaseCodeField;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.groups.MdEntriesEntry;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.groups.MdEntriesList;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.groups.SubTradingPhaseCodesEntry;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.groups.SubTradingPhaseCodesList;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.Field;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.Message;
import omi.bjse.bjsesecurities.multicastmarketdata.bjsebinary.v1_1.types.PrintOptions;

/**
 * Represents the BondSpotTradingSnapshotMessage message from the MulticastMarketData protocol.
 *
 * <p>Snapshot of spot bond trading, market data category 010, published every 3 seconds.</p>
 */
public final class BondSpotTradingSnapshotMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 97;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Bond Spot Trading Snapshot Message";

    /**
     * Time the channel heartbeat was generated
     */
    private final OrigTimeField origTime = new OrigTimeField();

    /**
     * Channel code
     */
    private final ChannelNoField channelNo = new ChannelNoField();

    /**
     * Market data category
     */
    private final MdStreamIdField mdStreamId = new MdStreamIdField();

    /**
     * Security code, six digits behind two leading spaces
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * Security code source, behind one leading space
     */
    private final SecurityIdSourceField securityIdSource = new SecurityIdSourceField();

    /**
     * Trading phase code of the product. Only the first two characters are used: character 0 is the phase, S = start before the open, O = opening call auction, T = continuous trading, E = closed, H = temporary halt, V = volatility interruption; character 1 is 0 = cannot trade normally (before the open, suspended all day or after the close) or 1 = can trade normally
     */
    private final TradingPhaseCodeField tradingPhaseCode = new TradingPhaseCodeField();

    /**
     * Previous close price
     */
    private final PreClosePxField preClosePx = new PreClosePxField();

    /**
     * Number of trades
     */
    private final NumTradesField numTrades = new NumTradesField();

    /**
     * Total trade volume
     */
    private final TotalVolumeTradeField totalVolumeTrade = new TotalVolumeTradeField();

    /**
     * Total trade value
     */
    private final TotalValueTradeField totalValueTrade = new TotalValueTradeField();

    /**
     * Number of market data entries
     */
    private final NoMdEntriesField noMdEntries = new NoMdEntriesField();

    /**
     * Number of trading phase subdivisions, reserved
     */
    private final NoSubTradingPhaseCodesField noSubTradingPhaseCodes = new NoSubTradingPhaseCodesField();

    /**
     * Matching trade volume
     */
    private final AuctionVolumeTradeField auctionVolumeTrade = new AuctionVolumeTradeField();

    /**
     * Matching trade value
     */
    private final AuctionValueTradeField auctionValueTrade = new AuctionValueTradeField();

    /**
     * Time of the most recent trade
     */
    private final TradeTimeField tradeTime = new TradeTimeField();

    /**
     * Market data entries disclosing the order book, with the orders at each price level nested inside
     */
    private final MdEntriesList mdEntries = new MdEntriesList();

    /**
     * One entry per trading phase subdivision, giving its code and trading type
     */
    private final SubTradingPhaseCodesList subTradingPhaseCodes = new SubTradingPhaseCodesList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(origTime, channelNo, mdStreamId, securityId, securityIdSource, tradingPhaseCode, preClosePx, numTrades, totalVolumeTrade, totalValueTrade, noMdEntries, noSubTradingPhaseCodes, auctionVolumeTrade, auctionValueTrade, tradeTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time the channel heartbeat was generated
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
     * Market data category
     *
     * @return the MdStreamId field
     */
    public MdStreamIdField mdStreamId() {
        return mdStreamId;
    }

    /**
     * Security code, six digits behind two leading spaces
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * Security code source, behind one leading space
     *
     * @return the SecurityIdSource field
     */
    public SecurityIdSourceField securityIdSource() {
        return securityIdSource;
    }

    /**
     * Trading phase code of the product. Only the first two characters are used: character 0 is the phase, S = start before the open, O = opening call auction, T = continuous trading, E = closed, H = temporary halt, V = volatility interruption; character 1 is 0 = cannot trade normally (before the open, suspended all day or after the close) or 1 = can trade normally
     *
     * @return the TradingPhaseCode field
     */
    public TradingPhaseCodeField tradingPhaseCode() {
        return tradingPhaseCode;
    }

    /**
     * Previous close price
     *
     * @return the PreClosePx field
     */
    public PreClosePxField preClosePx() {
        return preClosePx;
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
     * Total trade volume
     *
     * @return the TotalVolumeTrade field
     */
    public TotalVolumeTradeField totalVolumeTrade() {
        return totalVolumeTrade;
    }

    /**
     * Total trade value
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
     * Number of trading phase subdivisions, reserved
     *
     * @return the NoSubTradingPhaseCodes field
     */
    public NoSubTradingPhaseCodesField noSubTradingPhaseCodes() {
        return noSubTradingPhaseCodes;
    }

    /**
     * Matching trade volume
     *
     * @return the AuctionVolumeTrade field
     */
    public AuctionVolumeTradeField auctionVolumeTrade() {
        return auctionVolumeTrade;
    }

    /**
     * Matching trade value
     *
     * @return the AuctionValueTrade field
     */
    public AuctionValueTradeField auctionValueTrade() {
        return auctionValueTrade;
    }

    /**
     * Time of the most recent trade
     *
     * @return the TradeTime field
     */
    public TradeTimeField tradeTime() {
        return tradeTime;
    }

    /**
     * Market data entries disclosing the order book, with the orders at each price level nested inside
     *
     * <p>Encode writes this list's size to the NoMdEntries field.</p>
     *
     * @return the MdEntries entries
     */
    public MdEntriesList mdEntries() {
        return mdEntries;
    }

    /**
     * One entry per trading phase subdivision, giving its code and trading type
     *
     * <p>Encode writes this list's size to the NoSubTradingPhaseCodes field.</p>
     *
     * @return the SubTradingPhaseCodes entries
     */
    public SubTradingPhaseCodesList subTradingPhaseCodes() {
        return subTradingPhaseCodes;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + mdEntries.byteLength() + subTradingPhaseCodes.byteLength();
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
        if (!preClosePx.parse(data, cursor)) {
            return false;
        }
        cursor += PreClosePxField.BYTE_LENGTH;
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
        if (!mdEntries.parse(data, cursor, end - 28, noMdEntries.value())) {
            return false;
        }
        cursor += mdEntries.byteLength();
        if (end - cursor < 28) {
            return false;
        }
        if (!noSubTradingPhaseCodes.parse(data, cursor)) {
            return false;
        }
        cursor += NoSubTradingPhaseCodesField.BYTE_LENGTH;
        if (!subTradingPhaseCodes.parse(data, cursor, end - 24, noSubTradingPhaseCodes.value())) {
            return false;
        }
        cursor += subTradingPhaseCodes.byteLength();
        if (end - cursor < 24) {
            return false;
        }
        if (!auctionVolumeTrade.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionVolumeTradeField.BYTE_LENGTH;
        if (!auctionValueTrade.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionValueTradeField.BYTE_LENGTH;
        return tradeTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        noMdEntries.value(mdEntries.size());
        noSubTradingPhaseCodes.value(subTradingPhaseCodes.size());
        int cursor = offset;
        cursor = origTime.encode(data, cursor);
        cursor = channelNo.encode(data, cursor);
        cursor = mdStreamId.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = securityIdSource.encode(data, cursor);
        cursor = tradingPhaseCode.encode(data, cursor);
        cursor = preClosePx.encode(data, cursor);
        cursor = numTrades.encode(data, cursor);
        cursor = totalVolumeTrade.encode(data, cursor);
        cursor = totalValueTrade.encode(data, cursor);
        cursor = noMdEntries.encode(data, cursor);
        cursor = mdEntries.encode(data, cursor);
        cursor = noSubTradingPhaseCodes.encode(data, cursor);
        cursor = subTradingPhaseCodes.encode(data, cursor);
        cursor = auctionVolumeTrade.encode(data, cursor);
        cursor = auctionValueTrade.encode(data, cursor);
        cursor = tradeTime.encode(data, cursor);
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
        mdEntries.clear();
        subTradingPhaseCodes.clear();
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
            if (field != noMdEntries && field != noSubTradingPhaseCodes && !field.isRecognized()) {
                return false;
            }
        }
        if (!mdEntries.isRecognized()) {
            return false;
        }
        return subTradingPhaseCodes.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != noMdEntries && field != noSubTradingPhaseCodes && !field.isValid()) {
                return false;
            }
        }
        if (!mdEntries.isValid()) {
            return false;
        }
        if (!subTradingPhaseCodes.isValid()) {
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
        if (!preClosePx.isDecoded()) {
            return Optional.of(preClosePx);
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
        if (!mdEntries.isDecoded()) {
            return Optional.of(mdEntries.failedEntry().flatMap(MdEntriesEntry::failedAt).orElse(noMdEntries));
        }
        if (!noSubTradingPhaseCodes.isDecoded()) {
            return Optional.of(noSubTradingPhaseCodes);
        }
        if (!subTradingPhaseCodes.isDecoded()) {
            return Optional.of(subTradingPhaseCodes.failedEntry().flatMap(SubTradingPhaseCodesEntry::failedAt).orElse(noSubTradingPhaseCodes));
        }
        if (!auctionVolumeTrade.isDecoded()) {
            return Optional.of(auctionVolumeTrade);
        }
        if (!auctionValueTrade.isDecoded()) {
            return Optional.of(auctionValueTrade);
        }
        if (!tradeTime.isDecoded()) {
            return Optional.of(tradeTime);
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
            case "PreClosePx" -> Optional.of(preClosePx);
            case "NumTrades" -> Optional.of(numTrades);
            case "TotalVolumeTrade" -> Optional.of(totalVolumeTrade);
            case "TotalValueTrade" -> Optional.of(totalValueTrade);
            case "NoMdEntries" -> Optional.of(noMdEntries);
            case "NoSubTradingPhaseCodes" -> Optional.of(noSubTradingPhaseCodes);
            case "AuctionVolumeTrade" -> Optional.of(auctionVolumeTrade);
            case "AuctionValueTrade" -> Optional.of(auctionValueTrade);
            case "TradeTime" -> Optional.of(tradeTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof BondSpotTradingSnapshotMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(mdEntries.diffFields(message.mdEntries));
        changed.addAll(subTradingPhaseCodes.diffFields(message.subTradingPhaseCodes));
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
            mdEntries.toFormattedString(builder, options);
            builder.append(", ");
            subTradingPhaseCodes.toFormattedString(builder, options);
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
        mdEntries.toFormattedString(builder, nested);
        subTradingPhaseCodes.toFormattedString(builder, nested);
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
        if (!(other instanceof BondSpotTradingSnapshotMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && mdEntries.equals(message.mdEntries) && subTradingPhaseCodes.equals(message.subTradingPhaseCodes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, mdEntries, subTradingPhaseCodes);
    }
}
