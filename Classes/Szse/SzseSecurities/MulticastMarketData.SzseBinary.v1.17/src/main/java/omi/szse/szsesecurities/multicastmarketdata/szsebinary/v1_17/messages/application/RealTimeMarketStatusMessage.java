package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.AmountsStatusField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ChannelNoField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MarketIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.MarketSegmentIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.OrigTimeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.PosAmtField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.ThredholdAmountField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TradSesEndTimeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TradSesStartTimeField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TradSesStatusField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TradingSessionIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.fields.TradingSessionSubIdField;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Field;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.PrintOptions;

/**
 * Represents the RealTimeMarketStatusMessage message from the MulticastMarketData protocol.
 *
 * <p>Released every 3 seconds, carrying the trading session state of a market and, for stock connect, the daily quota balance.</p>
 */
public final class RealTimeMarketStatusMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 69;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Real Time Market Status Message";

    /**
     * Originated time of data
     */
    private final OrigTimeField origTime = new OrigTimeField();

    /**
     * Channel code
     */
    private final ChannelNoField channelNo = new ChannelNoField();

    /**
     * Market code
     */
    private final MarketIdField marketId = new MarketIdField();

    /**
     * Market segment ID, reserved
     */
    private final MarketSegmentIdField marketSegmentId = new MarketSegmentIdField();

    /**
     * Trading session ID
     */
    private final TradingSessionIdField tradingSessionId = new TradingSessionIdField();

    /**
     * Trading session sub-ID
     */
    private final TradingSessionSubIdField tradingSessionSubId = new TradingSessionSubIdField();

    /**
     * Trading session status, reserved
     */
    private final TradSesStatusField tradSesStatus = new TradSesStatusField();

    /**
     * Starting time of a trading session, reserved
     */
    private final TradSesStartTimeField tradSesStartTime = new TradSesStartTimeField();

    /**
     * Ending time of a trading session, reserved
     */
    private final TradSesEndTimeField tradSesEndTime = new TradSesEndTimeField();

    /**
     * Daily initial amount
     */
    private final ThredholdAmountField thredholdAmount = new ThredholdAmountField();

    /**
     * Intraday remaining amount, fixed at 0.0000 when the amount is not available
     */
    private final PosAmtField posAmt = new PosAmtField();

    /**
     * Status of the amount
     */
    private final AmountsStatusField amountsStatus = new AmountsStatusField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(origTime, channelNo, marketId, marketSegmentId, tradingSessionId, tradingSessionSubId, tradSesStatus, tradSesStartTime, tradSesEndTime, thredholdAmount, posAmt, amountsStatus);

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
     * Market code
     *
     * @return the MarketId field
     */
    public MarketIdField marketId() {
        return marketId;
    }

    /**
     * Market segment ID, reserved
     *
     * @return the MarketSegmentId field
     */
    public MarketSegmentIdField marketSegmentId() {
        return marketSegmentId;
    }

    /**
     * Trading session ID
     *
     * @return the TradingSessionId field
     */
    public TradingSessionIdField tradingSessionId() {
        return tradingSessionId;
    }

    /**
     * Trading session sub-ID
     *
     * @return the TradingSessionSubId field
     */
    public TradingSessionSubIdField tradingSessionSubId() {
        return tradingSessionSubId;
    }

    /**
     * Trading session status, reserved
     *
     * @return the TradSesStatus field
     */
    public TradSesStatusField tradSesStatus() {
        return tradSesStatus;
    }

    /**
     * Starting time of a trading session, reserved
     *
     * @return the TradSesStartTime field
     */
    public TradSesStartTimeField tradSesStartTime() {
        return tradSesStartTime;
    }

    /**
     * Ending time of a trading session, reserved
     *
     * @return the TradSesEndTime field
     */
    public TradSesEndTimeField tradSesEndTime() {
        return tradSesEndTime;
    }

    /**
     * Daily initial amount
     *
     * @return the ThredholdAmount field
     */
    public ThredholdAmountField thredholdAmount() {
        return thredholdAmount;
    }

    /**
     * Intraday remaining amount, fixed at 0.0000 when the amount is not available
     *
     * @return the PosAmt field
     */
    public PosAmtField posAmt() {
        return posAmt;
    }

    /**
     * Status of the amount
     *
     * @return the AmountsStatus field
     */
    public AmountsStatusField amountsStatus() {
        return amountsStatus;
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
        if (!marketId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketIdField.BYTE_LENGTH;
        if (!marketSegmentId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketSegmentIdField.BYTE_LENGTH;
        if (!tradingSessionId.parse(data, cursor)) {
            return false;
        }
        cursor += TradingSessionIdField.BYTE_LENGTH;
        if (!tradingSessionSubId.parse(data, cursor)) {
            return false;
        }
        cursor += TradingSessionSubIdField.BYTE_LENGTH;
        if (!tradSesStatus.parse(data, cursor)) {
            return false;
        }
        cursor += TradSesStatusField.BYTE_LENGTH;
        if (!tradSesStartTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradSesStartTimeField.BYTE_LENGTH;
        if (!tradSesEndTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradSesEndTimeField.BYTE_LENGTH;
        if (!thredholdAmount.parse(data, cursor)) {
            return false;
        }
        cursor += ThredholdAmountField.BYTE_LENGTH;
        if (!posAmt.parse(data, cursor)) {
            return false;
        }
        cursor += PosAmtField.BYTE_LENGTH;
        return amountsStatus.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = origTime.encode(data, cursor);
        cursor = channelNo.encode(data, cursor);
        cursor = marketId.encode(data, cursor);
        cursor = marketSegmentId.encode(data, cursor);
        cursor = tradingSessionId.encode(data, cursor);
        cursor = tradingSessionSubId.encode(data, cursor);
        cursor = tradSesStatus.encode(data, cursor);
        cursor = tradSesStartTime.encode(data, cursor);
        cursor = tradSesEndTime.encode(data, cursor);
        cursor = thredholdAmount.encode(data, cursor);
        cursor = posAmt.encode(data, cursor);
        cursor = amountsStatus.encode(data, cursor);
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
            case "MarketId" -> Optional.of(marketId);
            case "MarketSegmentId" -> Optional.of(marketSegmentId);
            case "TradingSessionId" -> Optional.of(tradingSessionId);
            case "TradingSessionSubId" -> Optional.of(tradingSessionSubId);
            case "TradSesStatus" -> Optional.of(tradSesStatus);
            case "TradSesStartTime" -> Optional.of(tradSesStartTime);
            case "TradSesEndTime" -> Optional.of(tradSesEndTime);
            case "ThredholdAmount" -> Optional.of(thredholdAmount);
            case "PosAmt" -> Optional.of(posAmt);
            case "AmountsStatus" -> Optional.of(amountsStatus);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RealTimeMarketStatusMessage message)) {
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
        if (!(other instanceof RealTimeMarketStatusMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
