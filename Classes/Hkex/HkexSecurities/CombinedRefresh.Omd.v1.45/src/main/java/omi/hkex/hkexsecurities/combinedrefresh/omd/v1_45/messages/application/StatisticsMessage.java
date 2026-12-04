package omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.fields.HighPriceField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.fields.LastPriceField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.fields.LowPriceField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.fields.SecurityCodeField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.fields.SharesTradedField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.fields.ShortSellSharesTradedField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.fields.ShortSellTurnoverField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.fields.TurnoverField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.fields.VwapField;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.types.Field;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.types.Message;
import omi.hkex.hkexsecurities.combinedrefresh.omd.v1_45.types.PrintOptions;

/**
 * Represents the StatisticsMessage message from the CombinedRefresh protocol.
 *
 * <p>The Statistics message provides statistics including volume-weighted average price and turnover. Generated (excluding overseas trades) once after CTS/auction match, manual trade, odd lot trade, or trade cancel. VWAP is not populated for SS (OMD Securities Standard) clients.</p>
 */
public final class StatisticsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Statistics Message";

    /**
     * Uniquely identifies a security available for trading.
     */
    private final SecurityCodeField securityCode = new SecurityCodeField();

    /**
     * Number of shares traded for a security.
     */
    private final SharesTradedField sharesTraded = new SharesTradedField();

    /**
     * Current turnover. 3 implied decimal places.
     */
    private final TurnoverField turnover = new TurnoverField();

    /**
     * Highest trade price currently performed for a security. 3 implied decimal places.
     */
    private final HighPriceField highPrice = new HighPriceField();

    /**
     * Lowest trade price currently performed for a security. 3 implied decimal places.
     */
    private final LowPriceField lowPrice = new LowPriceField();

    /**
     * Last trade price for a security. 3 implied decimal places.
     */
    private final LastPriceField lastPrice = new LastPriceField();

    /**
     * Volume-Weighted Average Price. 3 implied decimal places.
     */
    private final VwapField vwap = new VwapField();

    /**
     * Number of short-sell shares traded for a security.
     */
    private final ShortSellSharesTradedField shortSellSharesTraded = new ShortSellSharesTradedField();

    /**
     * Current short-sell turnover for a security. 3 implied decimal places.
     */
    private final ShortSellTurnoverField shortSellTurnover = new ShortSellTurnoverField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(securityCode, sharesTraded, turnover, highPrice, lowPrice, lastPrice, vwap, shortSellSharesTraded, shortSellTurnover);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Uniquely identifies a security available for trading.
     *
     * @return the SecurityCode field
     */
    public SecurityCodeField securityCode() {
        return securityCode;
    }

    /**
     * Number of shares traded for a security.
     *
     * @return the SharesTraded field
     */
    public SharesTradedField sharesTraded() {
        return sharesTraded;
    }

    /**
     * Current turnover. 3 implied decimal places.
     *
     * @return the Turnover field
     */
    public TurnoverField turnover() {
        return turnover;
    }

    /**
     * Highest trade price currently performed for a security. 3 implied decimal places.
     *
     * @return the HighPrice field
     */
    public HighPriceField highPrice() {
        return highPrice;
    }

    /**
     * Lowest trade price currently performed for a security. 3 implied decimal places.
     *
     * @return the LowPrice field
     */
    public LowPriceField lowPrice() {
        return lowPrice;
    }

    /**
     * Last trade price for a security. 3 implied decimal places.
     *
     * @return the LastPrice field
     */
    public LastPriceField lastPrice() {
        return lastPrice;
    }

    /**
     * Volume-Weighted Average Price. 3 implied decimal places.
     *
     * @return the Vwap field
     */
    public VwapField vwap() {
        return vwap;
    }

    /**
     * Number of short-sell shares traded for a security.
     *
     * @return the ShortSellSharesTraded field
     */
    public ShortSellSharesTradedField shortSellSharesTraded() {
        return shortSellSharesTraded;
    }

    /**
     * Current short-sell turnover for a security. 3 implied decimal places.
     *
     * @return the ShortSellTurnover field
     */
    public ShortSellTurnoverField shortSellTurnover() {
        return shortSellTurnover;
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
        if (!securityCode.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityCodeField.BYTE_LENGTH;
        if (!sharesTraded.parse(data, cursor)) {
            return false;
        }
        cursor += SharesTradedField.BYTE_LENGTH;
        if (!turnover.parse(data, cursor)) {
            return false;
        }
        cursor += TurnoverField.BYTE_LENGTH;
        if (!highPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceField.BYTE_LENGTH;
        if (!lowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowPriceField.BYTE_LENGTH;
        if (!lastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastPriceField.BYTE_LENGTH;
        if (!vwap.parse(data, cursor)) {
            return false;
        }
        cursor += VwapField.BYTE_LENGTH;
        if (!shortSellSharesTraded.parse(data, cursor)) {
            return false;
        }
        cursor += ShortSellSharesTradedField.BYTE_LENGTH;
        return shortSellTurnover.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = securityCode.encode(data, cursor);
        cursor = sharesTraded.encode(data, cursor);
        cursor = turnover.encode(data, cursor);
        cursor = highPrice.encode(data, cursor);
        cursor = lowPrice.encode(data, cursor);
        cursor = lastPrice.encode(data, cursor);
        cursor = vwap.encode(data, cursor);
        cursor = shortSellSharesTraded.encode(data, cursor);
        cursor = shortSellTurnover.encode(data, cursor);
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
            case "SecurityCode" -> Optional.of(securityCode);
            case "SharesTraded" -> Optional.of(sharesTraded);
            case "Turnover" -> Optional.of(turnover);
            case "HighPrice" -> Optional.of(highPrice);
            case "LowPrice" -> Optional.of(lowPrice);
            case "LastPrice" -> Optional.of(lastPrice);
            case "Vwap" -> Optional.of(vwap);
            case "ShortSellSharesTraded" -> Optional.of(shortSellSharesTraded);
            case "ShortSellTurnover" -> Optional.of(shortSellTurnover);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof StatisticsMessage message)) {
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
        if (!(other instanceof StatisticsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
