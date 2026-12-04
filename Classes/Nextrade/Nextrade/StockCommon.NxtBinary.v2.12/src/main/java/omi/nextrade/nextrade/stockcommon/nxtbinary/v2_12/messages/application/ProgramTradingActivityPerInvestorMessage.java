package omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.fields.BuySideArbitrageValueField;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.fields.BuySideArbitrageVolumeField;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.fields.BuySideNonArbitrageValueField;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.fields.BuySideNonArbitrageVolumeField;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.fields.CalculationTimeField;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.fields.EndKeywordField;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.fields.InvestorCodeField;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.fields.SellSideArbitrageValueField;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.fields.SellSideArbitrageVolumeField;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.fields.SellSideNonArbitrageValueField;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.fields.SellSideNonArbitrageVolumeField;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.types.Field;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.types.Message;
import omi.nextrade.nextrade.stockcommon.nxtbinary.v2_12.types.PrintOptions;

/**
 * Represents the ProgramTradingActivityPerInvestorMessage message from the StockCommon protocol.
 *
 * <p>Program Trading Activity per Investor.</p>
 */
public final class ProgramTradingActivityPerInvestorMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 110;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Program Trading Activity Per Investor Message";

    /**
     * Time for statistical calcultation.
     */
    private final CalculationTimeField calculationTime = new CalculationTimeField();

    /**
     * Investor code 1000: Financial Investment 2000: Insurance 3000: Investment Trust 3100: Private Placement 4000: Bank 5000: Other Finance 6000: Pension Fund 7000: Unclassified 7100: Other Corporation 800.
     */
    private final InvestorCodeField investorCode = new InvestorCodeField();

    /**
     * Sell-side Arbitrage Volume.
     */
    private final SellSideArbitrageVolumeField sellSideArbitrageVolume = new SellSideArbitrageVolumeField();

    /**
     * Sell-side Arbitrage Value.
     */
    private final SellSideArbitrageValueField sellSideArbitrageValue = new SellSideArbitrageValueField();

    /**
     * Sell-side Non-arbitrage Volume.
     */
    private final SellSideNonArbitrageVolumeField sellSideNonArbitrageVolume = new SellSideNonArbitrageVolumeField();

    /**
     * Sell-side Non-arbitrage Value.
     */
    private final SellSideNonArbitrageValueField sellSideNonArbitrageValue = new SellSideNonArbitrageValueField();

    /**
     * Buy-side Arbitrage Volume.
     */
    private final BuySideArbitrageVolumeField buySideArbitrageVolume = new BuySideArbitrageVolumeField();

    /**
     * Buy-side Arbitrage Value.
     */
    private final BuySideArbitrageValueField buySideArbitrageValue = new BuySideArbitrageValueField();

    /**
     * Buy-side Non-arbitrage Volume.
     */
    private final BuySideNonArbitrageVolumeField buySideNonArbitrageVolume = new BuySideNonArbitrageVolumeField();

    /**
     * Buy-side Non-arbitrage Value.
     */
    private final BuySideNonArbitrageValueField buySideNonArbitrageValue = new BuySideNonArbitrageValueField();

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(calculationTime, investorCode, sellSideArbitrageVolume, sellSideArbitrageValue, sellSideNonArbitrageVolume, sellSideNonArbitrageValue, buySideArbitrageVolume, buySideArbitrageValue, buySideNonArbitrageVolume, buySideNonArbitrageValue, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time for statistical calcultation.
     *
     * @return the CalculationTime field
     */
    public CalculationTimeField calculationTime() {
        return calculationTime;
    }

    /**
     * Investor code 1000: Financial Investment 2000: Insurance 3000: Investment Trust 3100: Private Placement 4000: Bank 5000: Other Finance 6000: Pension Fund 7000: Unclassified 7100: Other Corporation 800.
     *
     * @return the InvestorCode field
     */
    public InvestorCodeField investorCode() {
        return investorCode;
    }

    /**
     * Sell-side Arbitrage Volume.
     *
     * @return the SellSideArbitrageVolume field
     */
    public SellSideArbitrageVolumeField sellSideArbitrageVolume() {
        return sellSideArbitrageVolume;
    }

    /**
     * Sell-side Arbitrage Value.
     *
     * @return the SellSideArbitrageValue field
     */
    public SellSideArbitrageValueField sellSideArbitrageValue() {
        return sellSideArbitrageValue;
    }

    /**
     * Sell-side Non-arbitrage Volume.
     *
     * @return the SellSideNonArbitrageVolume field
     */
    public SellSideNonArbitrageVolumeField sellSideNonArbitrageVolume() {
        return sellSideNonArbitrageVolume;
    }

    /**
     * Sell-side Non-arbitrage Value.
     *
     * @return the SellSideNonArbitrageValue field
     */
    public SellSideNonArbitrageValueField sellSideNonArbitrageValue() {
        return sellSideNonArbitrageValue;
    }

    /**
     * Buy-side Arbitrage Volume.
     *
     * @return the BuySideArbitrageVolume field
     */
    public BuySideArbitrageVolumeField buySideArbitrageVolume() {
        return buySideArbitrageVolume;
    }

    /**
     * Buy-side Arbitrage Value.
     *
     * @return the BuySideArbitrageValue field
     */
    public BuySideArbitrageValueField buySideArbitrageValue() {
        return buySideArbitrageValue;
    }

    /**
     * Buy-side Non-arbitrage Volume.
     *
     * @return the BuySideNonArbitrageVolume field
     */
    public BuySideNonArbitrageVolumeField buySideNonArbitrageVolume() {
        return buySideNonArbitrageVolume;
    }

    /**
     * Buy-side Non-arbitrage Value.
     *
     * @return the BuySideNonArbitrageValue field
     */
    public BuySideNonArbitrageValueField buySideNonArbitrageValue() {
        return buySideNonArbitrageValue;
    }

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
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
        if (!calculationTime.parse(data, cursor)) {
            return false;
        }
        cursor += CalculationTimeField.BYTE_LENGTH;
        if (!investorCode.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorCodeField.BYTE_LENGTH;
        if (!sellSideArbitrageVolume.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideArbitrageVolumeField.BYTE_LENGTH;
        if (!sellSideArbitrageValue.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideArbitrageValueField.BYTE_LENGTH;
        if (!sellSideNonArbitrageVolume.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideNonArbitrageVolumeField.BYTE_LENGTH;
        if (!sellSideNonArbitrageValue.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideNonArbitrageValueField.BYTE_LENGTH;
        if (!buySideArbitrageVolume.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideArbitrageVolumeField.BYTE_LENGTH;
        if (!buySideArbitrageValue.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideArbitrageValueField.BYTE_LENGTH;
        if (!buySideNonArbitrageVolume.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideNonArbitrageVolumeField.BYTE_LENGTH;
        if (!buySideNonArbitrageValue.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideNonArbitrageValueField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = calculationTime.encode(data, cursor);
        cursor = investorCode.encode(data, cursor);
        cursor = sellSideArbitrageVolume.encode(data, cursor);
        cursor = sellSideArbitrageValue.encode(data, cursor);
        cursor = sellSideNonArbitrageVolume.encode(data, cursor);
        cursor = sellSideNonArbitrageValue.encode(data, cursor);
        cursor = buySideArbitrageVolume.encode(data, cursor);
        cursor = buySideArbitrageValue.encode(data, cursor);
        cursor = buySideNonArbitrageVolume.encode(data, cursor);
        cursor = buySideNonArbitrageValue.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
            case "CalculationTime" -> Optional.of(calculationTime);
            case "InvestorCode" -> Optional.of(investorCode);
            case "SellSideArbitrageVolume" -> Optional.of(sellSideArbitrageVolume);
            case "SellSideArbitrageValue" -> Optional.of(sellSideArbitrageValue);
            case "SellSideNonArbitrageVolume" -> Optional.of(sellSideNonArbitrageVolume);
            case "SellSideNonArbitrageValue" -> Optional.of(sellSideNonArbitrageValue);
            case "BuySideArbitrageVolume" -> Optional.of(buySideArbitrageVolume);
            case "BuySideArbitrageValue" -> Optional.of(buySideArbitrageValue);
            case "BuySideNonArbitrageVolume" -> Optional.of(buySideNonArbitrageVolume);
            case "BuySideNonArbitrageValue" -> Optional.of(buySideNonArbitrageValue);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ProgramTradingActivityPerInvestorMessage message)) {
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
        if (!(other instanceof ProgramTradingActivityPerInvestorMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
